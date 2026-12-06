#!/usr/bin/env python3
"""One-off C02-01 revalidation of the two interrupted UI groups only.
Derived from tools/audit/android_runtime.py at a08112b; assertions preserved.
No rebuild, no production data, no reuse for unrelated revisions.
"""
import hashlib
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
EXPECTED_APK = "7f0a6b118d3fde8fa0a02dd0e0e807b8a0a43188122f4602397b2d847d0dd1ff"
assert hashlib.sha256(pathlib.Path(APK).read_bytes()).hexdigest() == EXPECTED_APK, "Unexpected APK digest"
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
    for attempt in range(4):
        try:
            # A failed dump must not return an old hierarchy.
            shell("rm", "-f", "/sdcard/kernelx-audit.xml")
            report = shell("uiautomator", "dump", "/sdcard/kernelx-audit.xml", timeout=35)
            if "dumped to" not in report.lower():
                raise RuntimeError("UI dump not confirmed: " + report)
            text = adb("exec-out", "cat", "/sdcard/kernelx-audit.xml")
            root = ET.fromstring(text)
            if not list(root.iter("node")):
                raise RuntimeError("Empty UI hierarchy")
            parents = {child: parent for parent in root.iter() for child in parent}
            counter += 1
            (OUT / f"ui-{counter:03}.xml").write_text(text, encoding="utf-8")
            return list(root.iter("node"))
        except (RuntimeError, ET.ParseError, subprocess.TimeoutExpired) as e:
            with (OUT / "ui-dump-errors.txt").open("a", encoding="utf-8") as log:
                log.write(f"Attempt {attempt + 1}: {e}\n")
            time.sleep(2)
    raise RuntimeError("UI hierarchy unavailable after fresh-dump attempts")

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
            if n.get("package") != PKG or not b or not match(n, text, exact):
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
    assert "Error" not in output, output
    time.sleep(1.5)

def navigate(title):
    wait_find("Abrir menu de navegação", timeout=30)
    tap("Abrir menu de navegação")
    wait_find("MENU DE NAVEGAÇÃO", timeout=20, drawer=True)
    tap(title, scroll=6, drawer=True)
    wait_find(title, top=True)
    wait_find("Abrir menu de navegação", timeout=20)

def record(name, fn):
    try:
        fn()
        results.append({"test": name, "status": "PASS"})
    except Exception as e:
        results.append({"test": name, "status": "FAIL", "detail": str(e)})
    print(json.dumps(results[-1], ensure_ascii=False), flush=True)
    (OUT / "runtime-results.json").write_text(json.dumps(results, indent=2, ensure_ascii=False), encoding="utf-8")

def stable_system():
    # Wait for Android framework and package manager, not just adb transport.
    deadline = time.monotonic() + 120
    last, since = None, time.monotonic()
    while time.monotonic() < deadline:
        try:
            pid = shell("pidof", "system_server")
            ready = shell("getprop", "sys.boot_completed") == "1" and bool(
                shell("pm", "path", "android"))
            if ready and pid:
                if pid != last:
                    last, since = pid, time.monotonic()
                if time.monotonic() - since >= 15:
                    return pid
            else:
                last = None
        except (RuntimeError, subprocess.TimeoutExpired):
            last = None
        time.sleep(2)
    raise RuntimeError("Android framework did not become stable")

def setup():
    assert shell("getprop", "ro.kernel.qemu") == "1", "Not an emulator"
    assert shell("getconf", "PAGE_SIZE") == "16384", "Not a 16 KB environment"
    stable_system()
    assert "Success" in adb("install", APK, timeout=120)

def prepare_group():
    pid = stable_system()
    shell("am", "force-stop", PKG)
    launch()
    wait_find("Visão Geral", top=True, timeout=60)
    # Monitoring state can already be paused after restore or restart.
    deadline = time.monotonic() + 30
    while True:
        nodes = ui()
        if any(n.get("package") == PKG and match(n, "Retomar monitorização") for n in nodes):
            break
        if any(n.get("package") == PKG and match(n, "Pausar monitorização") for n in nodes):
            tap("Pausar monitorização")
            wait_find("Retomar monitorização", timeout=20)
            break
        assert time.monotonic() < deadline, "Monitoring control unavailable"
        time.sleep(1)
    assert shell("pidof", "system_server") == pid, "Framework restarted during preparation"
    return pid

def independent_group(name, fn):
    pid = prepare_group()
    try:
        fn()
    finally:
        after = shell("pidof", "system_server")
        with (OUT / "framework-pids.txt").open("a", encoding="utf-8") as log:
            log.write(f"{name}: before={pid}; after={after}\n")
        assert pid == after, "Android framework restarted during " + name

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

# The install/launch prerequisite is not a rerun of the previously accepted suite.
setup()
for name, fn in (("nine_routes", routes), ("diagnostics_benchmark_share_cancel", diagnostics)):
    record(name, lambda name=name, fn=fn: independent_group(name, fn))
(OUT / "runtime-results.json").write_text(json.dumps(results, indent=2, ensure_ascii=False), encoding="utf-8")
sys.exit(0 if len(results) == 2 and all(r["status"] == "PASS" for r in results) else 1)
