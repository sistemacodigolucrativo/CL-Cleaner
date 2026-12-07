#!/usr/bin/env python3
"""Release APK smoke/backup test. ONLY disposable CI emulator; no real accounts."""
import json
import os
import pathlib
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

APK, directory = sys.argv[1:3]
OUT = pathlib.Path(directory)
OUT.mkdir(parents=True, exist_ok=True)
PKG = "com.sistemacodigolucrativo.clcleaner"
SERIAL = os.environ.get("ANDROID_SERIAL")
assert SERIAL == "emulator-5554", "Only the isolated CI emulator is allowed"
results = []
counter = 0
parents = {}

def adb(*args, timeout=60):
    p = subprocess.run(["adb", "-s", SERIAL, *args], text=True,
                       capture_output=True, timeout=timeout)
    if p.returncode != 0:
        raise RuntimeError("adb " + args[0] + ": " + p.stderr[-600:])
    return p.stdout.strip()

def shell(*args, timeout=60):
    return adb("shell", *args, timeout=timeout)

def ui():
    global counter, parents
    for attempt in range(3):
        try:
            shell("uiautomator", "dump", "/sdcard/kernelx-audit.xml", timeout=35)
            text = adb("exec-out", "cat", "/sdcard/kernelx-audit.xml")
            root = ET.fromstring(text)
            parents = {child: parent for parent in root.iter() for child in parent}
            counter += 1
            (OUT / f"ui-{counter:03}.xml").write_text(text, encoding="utf-8")
            return list(root.iter("node"))
        except (RuntimeError, ET.ParseError, subprocess.TimeoutExpired):
            time.sleep(1)
    raise RuntimeError("UI hierarchy unavailable")

def bounds(node):
    v = [int(x) for x in re.findall(r"\d+", node.get("bounds", ""))]
    if len(v) != 4 or v[2] <= v[0] or v[3] <= v[1]:
        return None
    return v

def match(node, text, exact=True):
    return any((v == text if exact else text in v)
               for v in (node.get("text", ""), node.get("content-desc", "")))

def find(text, scroll=0, exact=True, top=False, drawer=False, reverse=False):
    for i in range(scroll + 1):
        nodes = ui()
        for n in nodes:
            b = bounds(n)
            if not b or not match(n, text, exact):
                continue
            if top and b[1] > 350:
                continue
            if drawer and b[0] > 650:
                continue
            return n, b
        if i < scroll:
            scrollables = [bounds(n) for n in nodes if n.get("scrollable") == "true" and bounds(n)]
            if drawer:
                scrollables = [b for b in scrollables if b[0] < 650]
            assert scrollables, "Área de rolagem não localizada"
            b = max(scrollables, key=lambda v: (v[2]-v[0])*(v[3]-v[1]))
            x = (b[0]+b[2])//2
            h = b[3]-b[1]
            start, end = (.23, .82) if reverse else (.82, .23)
            shell("input", "swipe", str(x), str(b[1]+int(h*start)),
                  str(x), str(b[1]+int(h*end)), "500")
            time.sleep(.5)
    raise AssertionError("Elemento não localizado: " + text)

def selected(node):
    # Compose renders the label as a child of the checkable FilterChip.
    while node is not None:
        if node.get("checked") == "true" or node.get("selected") == "true":
            return True
        if node.get("checkable") == "true":
            return False
        node = parents.get(node)
    return False

def tap(text, **kw):
    _, b = find(text, **kw)
    shell("input", "tap", str((b[0]+b[2])//2), str((b[1]+b[3])//2))
    time.sleep(.65)

def wait_find(text, timeout=40, **kw):
    end = time.monotonic() + timeout
    while True:
        try:
            return find(text, **kw)
        except AssertionError:
            if time.monotonic() >= end:
                raise
            time.sleep(1)

def launch():
    output = shell("am", "start", "-W", "-n", PKG + "/com.example.MainActivity")
    with (OUT / "launch-attempts.txt").open("a", encoding="utf-8") as log:
        log.write(output + "\n---\n")
    assert "Error" not in output and "Status: timeout" not in output, output
    time.sleep(1.5)

def verify_initial_launch():
    # Keep the original acceptance criterion; retry only a confirmed launcher
    # foreground interruption, never an observed app crash or in-app UI failure.
    launch()
    try:
        node, _ = wait_find("Visão Geral", top=True)
        assert node.get("package") == PKG, "Overview not in target app"
        return
    except AssertionError as first_error:
        nodes = ui()
        packages = {n.get("package") for n in nodes if n.get("package")}
        activity = shell("dumpsys", "activity", "activities")
        crashes = adb("logcat", "-b", "crash", "-d")
        (OUT / "initial-launch-activity.txt").write_text(activity, encoding="utf-8")
        (OUT / "initial-launch-crashes.txt").write_text(crashes, encoding="utf-8")
        (OUT / "initial-launch-failure.txt").write_text(
            f"{first_error}\nPackages: {sorted(packages)}\n", encoding="utf-8")
        launcher = "com.google.android.apps.nexuslauncher"
        # A system dialog may obscure the resumed app. Recover only the explicitly
        # identified unrelated Pixel Launcher ANR observed in CI 47871774357.
        events = adb("logcat", "-b", "events", "-d")
        anrs = [line for line in events.splitlines() if "am_anr" in line]
        (OUT / "initial-launch-anrs.txt").write_text("\n".join(anrs), encoding="utf-8")
        app_crash = PKG in crashes
        app_anr = any(PKG in line for line in anrs)
        launcher_dialog = any(n.get("package") == "android"
                              and n.get("resource-id") == "android:id/alertTitle"
                              and n.get("text") == "Pixel Launcher isn't responding" for n in nodes)
        target_resumed = any(PKG + "/com.example.MainActivity" in line
                             for line in activity.splitlines() if "ResumedActivity" in line)
        if PKG in packages or app_crash or app_anr:
            raise
        if launcher_dialog and target_resumed:
            close = [bounds(n) for n in nodes if n.get("package") == "android"
                     and n.get("resource-id") == "android:id/aerr_close" and bounds(n)]
            assert len(close) == 1, "Unrelated launcher dialog could not be identified safely"
            b = close[0]
            shell("input", "tap", str((b[0]+b[2])//2), str((b[1]+b[3])//2))
        elif launcher not in packages:
            raise
        print("Initial launch interrupted by Android launcher; one bounded retry.", flush=True)
        time.sleep(2)
        launch()
        node, _ = wait_find("Visão Geral", top=True)
        assert node.get("package") == PKG, "Overview not in target app"
        # A retry must not turn an observed application crash into a pass.
        retry_crashes = adb("logcat", "-b", "crash", "-d")
        (OUT / "retry-launch-crashes.txt").write_text(retry_crashes, encoding="utf-8")
        assert PKG not in retry_crashes, "Target app crash recorded during launch retry"
        retry_anrs = [line for line in adb("logcat", "-b", "events", "-d").splitlines() if "am_anr" in line]
        (OUT / "retry-launch-anrs.txt").write_text("\n".join(retry_anrs), encoding="utf-8")
        assert not any(PKG in line for line in retry_anrs), "Target app ANR recorded during launch retry"

def navigate(title):
    tap("Abrir menu de navegação")
    find("MENU DE NAVEGAÇÃO", drawer=True)
    tap(title, scroll=6, drawer=True)
    wait_find(title, top=True)

def record(name, fn):
    try:
        fn()
        results.append({"test": name, "status": "PASS"})
    except Exception as e:
        results.append({"test": name, "status": "FAIL", "detail": str(e)})
    print(json.dumps(results[-1], ensure_ascii=False), flush=True)
    (OUT / "runtime-results.json").write_text(json.dumps(results, indent=2, ensure_ascii=False), encoding="utf-8")

def setup():
    assert shell("getprop", "ro.kernel.qemu") == "1", "Not an emulator"
    assert shell("getconf", "PAGE_SIZE") == "16384", "Not a 16 KB environment"
    assert "Success" in adb("install", APK, timeout=120)
    verify_initial_launch()
    tap("Pausar monitorização")
    find("Retomar monitorização")
    find("Monitorização pausada.", exact=False)
    tap("Retomar monitorização")
    find("Pausar monitorização")
    assert not any(match(node, "Monitorização pausada.", exact=False) for node in ui()), \
        "Aviso de pausa persistiu após retomar a monitorização"
    tap("Pausar monitorização")
    find("Monitorização pausada.", exact=False)

def routes():
    for title in ("Memória RAM", "Processador (CPU)", "Armazenamento", "Bateria",
                  "Sistema Android", "Diagnóstico", "Creator Dashboard", "Definições", "Visão Geral"):
        navigate(title)
        if title == "Sistema Android":
            find("As informações dinâmicas podem estar desatualizadas", exact=False)
        elif title not in ("Creator Dashboard", "Definições"):
            find("Monitorização pausada.", exact=False)

def storage_freshness():
    # Observe a real current reading first; never pass solely because it was absent.
    navigate("Armazenamento")
    tap("Retomar monitorização")
    wait_find("OCUPADO", exact=False, timeout=40)
    tap("Pausar monitorização")
    find("Monitorização pausada.", exact=False)
    # The longest existing primary storage TTL is 10 s. Leave time for UI updates.
    time.sleep(12)
    nodes = ui()
    assert any(match(node, "N/D") for node in nodes), "Valor vencido ainda aparece como atual"
    assert not any(match(node, "OCUPADO", exact=False) for node in nodes), "Ocupação vencida ainda visível"
    tap("Retomar monitorização")
    wait_find("OCUPADO", exact=False, timeout=40)

def telemetry_freshness():
    # This test runs only on the disposable emulator guarded by SERIAL and setup().
    # Establish a known battery fixture, observe actual readings before expiry,
    # then change screens and background/restore without resuming collection.
    ram_badges = ("ESTÁVEL", "ATENÇÃO", "CRÍTICO", "MEMÓRIA BAIXA")

    def wait_ram_current(timeout=40):
        deadline = time.monotonic() + timeout
        while True:
            nodes = ui()
            if any(match(n, badge) for n in nodes for badge in ram_badges):
                return
            assert time.monotonic() < deadline, "RAM current reading not observed"
            time.sleep(1)

    try:
        shell("dumpsys", "battery", "set", "level", "73")
        navigate("Bateria")
        tap("Retomar monitorização")
        wait_find("73%", timeout=40)
        navigate("Memória RAM")
        wait_ram_current()
        navigate("Processador (CPU)")
        wait_find("Fonte da medição:", exact=False, timeout=40)
        # Some kernels do not expose global CPU load; preserve that distinction.
        source, _ = find("Fonte da medição:", exact=False)
        (OUT / "cpu-source-before-pause.txt").write_text(
            source.get("text", "") + " " + source.get("content-desc", ""),
            encoding="utf-8")
        navigate("Bateria")
        wait_find("73%", timeout=40)
        tap("Pausar monitorização")
        shell("input", "keyevent", "KEYCODE_HOME")
        time.sleep(12)
        launch()
        wait_find("Bateria", top=True)
        wait_find("LEITURA EXPIRADA", timeout=30)
        nodes = ui()
        assert not any(match(n, "73%") for n in nodes), "Expired battery percentage visible"
        assert any(match(n, "N/D") for n in nodes), "Battery absence not visible"
        navigate("Memória RAM")
        nodes = ui()
        assert not any(match(n, badge) for n in nodes for badge in ram_badges), \
            "Expired RAM still classified as current"
        assert any(match(n, "N/D") for n in nodes), "RAM absence not visible"
        navigate("Processador (CPU)")
        wait_find("Fonte da medição: Leitura expirada", timeout=30)
        navigate("Bateria")
        shell("dumpsys", "battery", "set", "level", "74")
        tap("Retomar monitorização")
        wait_find("74%", timeout=40)
        navigate("Memória RAM")
        wait_ram_current()
    finally:
        shell("dumpsys", "battery", "reset")

def diagnostics():
    navigate("Diagnóstico")
    tap("Executar Diagnóstico Geral")
    wait_find("Disponibilidade e Pressão de Memória", timeout=50)
    tap("Iniciar Teste de Desempenho", scroll=10)
    wait_find("Score Global", scroll=3, timeout=90)
    tap("Copiar", scroll=10)
    # Clipboard content is independently checked in local JVM/UI tests.
    tap("Partilhar", scroll=3)
    time.sleep(1)
    activity = shell("dumpsys", "activity", "activities")
    (OUT / "chooser-activity.txt").write_text(activity, encoding="utf-8")
    resumed = [l for l in activity.splitlines() if "mResumedActivity" in l or "topResumedActivity" in l]
    assert any("ChooserActivity" in l or "ResolverActivity" in l for l in resumed), "Chooser not foreground"
    shell("input", "keyevent", "4")
    wait_find("Diagnóstico", top=True)

def privacy():
    navigate("Definições")
    tap("Informações de privacidade", scroll=8)
    wait_find("Fechar")
    tap("Fechar")

def backup():
    # Manual SAF picker smoke and cancellation; round-trip payload/atomic DataStore
    # covered separately by JVM tests. Actual provider save/import needs physical validation.
    navigate("Visão Geral")
    navigate("Definições")
    tap("3.0s")
    deadline = time.monotonic() + 15
    while True:
        n, _ = find("3.0s")
        if selected(n):
            break
        assert time.monotonic() < deadline, "Sampling selection not confirmed"
        time.sleep(1)
    for label, action in (("Exportar backup", "android.intent.action.CREATE_DOCUMENT"),
                          ("Importar backup", "android.intent.action.OPEN_DOCUMENT")):
        tap(label, scroll=10)
        deadline = time.monotonic() + 25
        while True:
            activity = shell("dumpsys", "activity", "activities")
            nodes = ui()
            packages = {n.get("package", "") for n in nodes}
            picker = any("documentsui" in pkg.lower() for pkg in packages)
            if picker and action in activity:
                (OUT / ("picker-" + action.split(".")[-1] + ".txt")).write_text(activity, encoding="utf-8")
                break
            assert time.monotonic() < deadline, "Native document picker not confirmed: " + action
            time.sleep(1)
        shell("input", "keyevent", "4")
        wait_find("Definições", top=True)
        wait_find(label, scroll=5)
    find("3.0s", scroll=10, reverse=True)
    n, _ = find("3.0s")
    assert selected(n), "Picker cancellation modified preferences"
    tap("Limpar Preferências Locais", scroll=10)
    tap("Limpar")
    navigate("Visão Geral")
    navigate("Definições")
    find("1.5s", scroll=10, reverse=True)
    deadline = time.monotonic() + 15
    while True:
        n, _ = find("1.5s")
        if selected(n):
            break
        assert time.monotonic() < deadline, "Reset not confirmed"
        time.sleep(1)
    (OUT / "backup-manual-picker-reset.txt").write_text(
        "PASS: native CREATE_DOCUMENT/OPEN_DOCUMENT picker opened and cancelled; 3.0s preserved; explicit reset returned to 1.5s. No cloud/D2D or complete provider round-trip claim.\n",
        encoding="utf-8")

record("install_launch_16kb", setup)
if results[0]["status"] == "PASS":
    for name, fn in (("nine_routes", routes), ("storage_freshness_pause_resume", storage_freshness),
                     ("telemetry_freshness_pause_background_resume", telemetry_freshness),
                     ("diagnostics_benchmark_share_cancel", diagnostics),
                     ("privacy_dialog", privacy), ("manual_backup_picker_cancel_reset", backup)):
        # Recover clean activity state after an earlier failure, preserving app preferences.
        try:
            shell("am", "force-stop", PKG)
            launch()
            try:
                tap("Pausar monitorização")
            except AssertionError:
                pass
        except Exception as e:
            print("Restart warning: " + str(e), flush=True)
        record(name, fn)
else:
    for name in ("nine_routes", "storage_freshness_pause_resume", "telemetry_freshness_pause_background_resume", "diagnostics_benchmark_share_cancel", "privacy_dialog", "manual_backup_picker_cancel_reset"):
        results.append({"test": name, "status": "BLOCKED", "detail": "Installation or 16 KB environment failed"})
(OUT / "runtime-results.json").write_text(json.dumps(results, indent=2, ensure_ascii=False), encoding="utf-8")
sys.exit(0 if all(r["status"] == "PASS" for r in results) else 1)
