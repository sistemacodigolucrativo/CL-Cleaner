#!/usr/bin/env python3
"""Run the release UpdateChecker against synthetic localhost-only endpoints on CI."""
import base64
from collections import Counter
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
import json
import os
from pathlib import Path
import re
import ssl
import subprocess
import sys
import tempfile
import threading

APK, TEST_APK, directory = sys.argv[1:4]
out = Path(directory)
out.mkdir(parents=True, exist_ok=True)
serial = os.environ.get("ANDROID_SERIAL")
assert serial == "emulator-5554", "Only isolated CI emulator allowed"
pkg = "com.sistemacodigolucrativo.clcleaner"
records = []
servers = []
reverses = []
result = {"status": "FAIL", "scope": "release instrumentation; synthetic localhost HTTPS/HTTP endpoints"}

def run(*args, timeout=120):
    p = subprocess.run(args, capture_output=True, text=True, timeout=timeout)
    if p.returncode:
        raise RuntimeError(f"{args[0]} failed ({p.returncode}): {p.stderr[-1000:]}")
    return p.stdout.strip()

def adb(*args, timeout=120):
    return run("adb", "-s", serial, *args, timeout=timeout)

class Handler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def log_message(self, *_):
        pass

    def handle_request(self):
        size = int(self.headers.get("Content-Length", "0"))
        # Synthetic requests only; never store payload or secrets.
        body = self.rfile.read(min(size, 8192)) if size else b""
        tls = isinstance(self.connection, ssl.SSLSocket)
        records.append({
            "transport": "HTTPS" if tls else "HTTP",
            "tls": self.connection.version() if tls else None,
            "method": self.command, "path": self.path,
            "body_bytes": len(body), "declared_body_bytes": size,
            "headers": dict(self.headers.items()),
        })
        status, data, location = 200, b"synthetic-ok", None
        if self.path == "/redirect":
            status, data, location = 302, b"", "/ok?audit=redirect"
        elif self.path == "/long":
            data = b"x" * 512
        elif self.path == "/downgrade":
            status, data, location = 302, b"", "http://127.0.0.1:18080/never"
        elif self.path == "/failure":
            status, data = 503, b"synthetic-error"
        elif self.path == "/loop":
            status, data, location = 302, b"", "/loop"
        self.send_response(status)
        self.send_header("Content-Type", "text/plain")
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Cache-Control", "no-store")
        self.send_header("Connection", "close")
        if location:
            self.send_header("Location", location)
        self.end_headers()
        try:
            self.wfile.write(data)
        except (BrokenPipeError, ConnectionResetError):
            pass

    do_GET = do_POST = do_PUT = do_DELETE = do_HEAD = handle_request

def serve(context=None):
    server = ThreadingHTTPServer(("127.0.0.1", 0), Handler)
    if context is not None:
        server.socket = context.wrap_socket(server.socket, server_side=True)
    servers.append(server)
    threading.Thread(target=server.serve_forever, daemon=True).start()
    return server.server_address[1]

try:
    assert adb("shell", "getprop", "ro.kernel.qemu") == "1"
    assert adb("shell", "getconf", "PAGE_SIZE") == "16384"
    with tempfile.TemporaryDirectory(prefix="cl-network-") as temp:
        cert, key = Path(temp)/"cert.pem", Path(temp)/"key.pem"
        run("openssl", "req", "-x509", "-newkey", "rsa:2048", "-nodes",
            "-keyout", str(key), "-out", str(cert), "-days", "1",
            "-subj", "/CN=127.0.0.1", "-addext", "subjectAltName=IP:127.0.0.1",
            "-addext", "basicConstraints=critical,CA:TRUE")
        context = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
        context.minimum_version = ssl.TLSVersion.TLSv1_2
        context.load_cert_chain(cert, key)
        for device_port, host_port in [(18443, serve(context)), (18080, serve())]:
            adb("reverse", f"tcp:{device_port}", f"tcp:{host_port}")
            reverses.append(device_port)
        encoded = base64.b64encode(ssl.PEM_cert_to_DER_cert(cert.read_text())).decode()
        assert "Success" in adb("install", "-r", APK)
        assert "Success" in adb("install", "-r", "-t", TEST_APK)
        report = adb("shell", "am", "instrument", "-w", "-r",
                     "-e", "class", "com.example.NetworkAuditTest",
                     "-e", "audit_cert", encoded,
                     pkg + ".test/androidx.test.runner.AndroidJUnitRunner", timeout=180)
        (out/"instrumentation.txt").write_text(report, encoding="utf-8")
        assert re.search(r"OK\s*\(1 test\)", report) and "INSTRUMENTATION_CODE: -1" in report, report[-3000:]
        expected = Counter({"/ok?audit=synthetic": 1, "/redirect": 1, "/ok?audit=redirect": 1,
                            "/long": 1, "/downgrade": 1, "/failure": 1, "/loop": 6})
        assert Counter(r["path"] for r in records) == expected, records
        for r in records:
            assert r["transport"] == "HTTPS" and r["tls"] in ("TLSv1.2", "TLSv1.3"), r
            assert r["method"] == "GET" and r["body_bytes"] == r["declared_body_bytes"] == 0, r
            h = {k.lower(): v for k, v in r["headers"].items()}
            assert h.get("accept") == "application/json, text/plain", h
            assert not ({"authorization", "cookie", "proxy-authorization", "transfer-encoding"} & h.keys()), h
        result.update(status="PASS", requests=len(records), https_only=True, get_only=True,
                      empty_bodies=True, no_auth_or_cookie=True, redirect_limit=5,
                      untrusted_certificate_rejected=True, cleartext_rejected=True)
except Exception as e:
    result["detail"] = str(e)
finally:
    for port in reverses:
        try:
            adb("reverse", "--remove", f"tcp:{port}")
        except Exception:
            pass
    for server in servers:
        server.shutdown()
        server.server_close()
    (out/"requests.json").write_text(json.dumps(records, indent=2), encoding="utf-8")
    (out/"network-results.json").write_text(json.dumps(result, indent=2), encoding="utf-8")
    print(json.dumps(result), flush=True)
sys.exit(0 if result["status"] == "PASS" else 1)
