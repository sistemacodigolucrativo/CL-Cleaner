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

def adb(*args, timeout=60):
    p = subprocess.run(["adb", "-s", SERIAL, *args], text=True,
                       capture_output=True, timeout=timeout)
    if p.returncode != 0:
        raise RuntimeError("adb " + args[0] + ": " + p.stderr[-600:])
    return p.stdout.strip()

def shell(*args, timeout=60):
    return adb("shell", *args, timeout=timeout)

def ui():
    global counter
    for attempt in range(3):
        try:
            shell("uiautomator", "dump", "/sdcard/kernelx-audit.xml", timeout=35)
            text = adb("exec-out", "cat", "/sdcard/kernelx-audit.xml")
            root = ET.fromstring(text)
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

def find(text, scroll=0, exact=True, top=False, drawer=False):
    for i in range(scroll + 1):
        for n in ui():
            b = bounds(n)
            if not b or not match(n, text, exact):
                continue
            if top and b[1] > 350:
                continue
            if drawer and b[0] > 650:
                continue
            return n, b
        if i < scroll:
            x = 320 if drawer else 540
            shell("input", "swipe", str(x), "1850", str(x), "650", "350")
            time.sleep(.4)
    raise AssertionError("Elemento não localizado: " + text)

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
    assert "Error" not in output, output
    time.sleep(1.5)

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
    launch()
    wait_find("Visão Geral", top=True)
    tap("Pausar monitorização")
    find("Retomar monitorização")

def routes():
    for title in ("Memória RAM", "Processador (CPU)", "Armazenamento", "Bateria",
                  "Sistema Android", "Diagnóstico", "Creator Dashboard", "Definições", "Visão Geral"):
        navigate(title)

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
    # Local transport only, no account, no cloud or D2D claim.
    navigate("Visão Geral")
    navigate("Definições")
    tap("3.0s")
    n, _ = find("3.0s")
    assert n.get("selected") == "true" or n.get("checked") == "true", "Sampling selection not confirmed"
    shell("input", "keyevent", "3")
    time.sleep(2)
    shell("bmgr", "enable", "true")
    selected = shell("bmgr", "transport", "com.android.localtransport/.LocalTransport")
    assert "Selected transport" in selected, selected
    shell("settings", "put", "secure", "backup_local_transport_parameters", "is_encrypted=true")
    report = shell("bmgr", "backupnow", PKG, timeout=120)
    (OUT / "backup-local.txt").write_text(report, encoding="utf-8")
    assert f"Package {PKG} with result: Success" in report, report
    assert shell("getprop", "ro.kernel.qemu") == "1"
    assert "Success" in adb("uninstall", PKG)
    assert "Success" in adb("install", APK, timeout=120)
    time.sleep(8)
    launch()
    navigate("Definições")
    deadline = time.monotonic() + 45
    while True:
        n, _ = find("3.0s")
        if n.get("selected") == "true" or n.get("checked") == "true":
            break
        if time.monotonic() > deadline:
            raise AssertionError("Sampling preference not restored")
        time.sleep(2)
    # Explicitly reset via app, never use data from a physical device.
    tap("Limpar Preferências Locais", scroll=10)
    tap("Limpar")
    navigate("Visão Geral")
    navigate("Definições")
    n, _ = wait_find("1.5s")
    assert n.get("selected") == "true" or n.get("checked") == "true", "Reset not confirmed"

record("install_launch_16kb", setup)
if results[0]["status"] == "PASS":
    for name, fn in (("nine_routes", routes), ("diagnostics_benchmark_share_cancel", diagnostics),
                     ("privacy_dialog", privacy), ("local_backup_restore_reset", backup)):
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
    for name in ("nine_routes", "diagnostics_benchmark_share_cancel", "privacy_dialog", "local_backup_restore_reset"):
        results.append({"test": name, "status": "BLOCKED", "detail": "Installation or 16 KB environment failed"})
(OUT / "runtime-results.json").write_text(json.dumps(results, indent=2, ensure_ascii=False), encoding="utf-8")
sys.exit(0 if all(r["status"] == "PASS" for r in results) else 1)
