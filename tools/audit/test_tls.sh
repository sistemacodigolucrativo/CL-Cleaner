#!/usr/bin/env bash
# JVM-only local test; no secrets or network endpoint required.
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
src=app/src/main/java/com/example/data
: "${KOTLIN_HOME:=$(dirname "$(dirname "$(command -v kotlinc)")")}"
coroutines="$KOTLIN_HOME/lib/kotlinx-coroutines-core-jvm.jar"
test -f "$coroutines"
python3 - "$src/model/SystemTelemetryModels.kt" "$tmp/UpdateCheckResult.kt" <<'PY'
import pathlib, re, sys
s = pathlib.Path(sys.argv[1]).read_text()
m = re.search(r"sealed interface UpdateCheckResult\s*\{", s)
assert m, "Model declaration not found"
start = m.start()
i = m.end()
level = 1
while level and i < len(s):
    level += (s[i] == "{") - (s[i] == "}")
    i += 1
assert level == 0
pathlib.Path(sys.argv[2]).write_text("package com.example.data.model\n" + s[start:i] + "\n")
PY
keytool -genkeypair -alias audit -keystore "$tmp/fixture.p12" -storetype PKCS12 -storepass audit-only -keypass audit-only -keyalg RSA -keysize 2048 -validity 2 -dname 'CN=localhost' -ext SAN=dns:localhost,ip:127.0.0.1 >/dev/null 2>&1
kotlinc "$src/update/UpdateChecker.kt" "$tmp/UpdateCheckResult.kt" tools/audit/TlsAudit.kt -cp "$coroutines" -include-runtime -d "$tmp/audit.jar"
git hash-object "$src/update/UpdateChecker.kt"
java -cp "$tmp/audit.jar:$coroutines" com.example.data.update.TlsAuditKt "$tmp/fixture.p12"
