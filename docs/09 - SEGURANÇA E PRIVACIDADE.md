# 09 — SEGURANÇA E PRIVACIDADE

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Fluxo de dados
| Dados | Origem | Tratamento/destino | Tarefa |
| --- | --- | --- | --- |
| CPU/RAM/GPU/armazenamento/bateria/térmica | APIs Android, /proc,/sys | Snapshots em memória; relatório exportável | A04 |
| Processos visíveis | ActivityManager | RAM/relatório, acesso limitado | A05 |
| Build.FINGERPRINT/sistema | Build/propriedades | Informação de build, não ID único presumido; relatório | A07 |
| Diagnóstico/benchmark | Collector | Memória; temporário kernelx_io_bench.tmp no cache removido em finally; cópia/share | A06,A08 |
| Preferências | DataStore kernel_x_prefs | Tema, intervalo, URL; reset; backup potencial | M01,M02 |
| Consulta update | HttpURLConnection GET | URL configurável, Accept JSON/texto, timeout 6s; servidor desconhecido | A01–A03 |
| Contato | Intents | App externo por ação explícita | A08 |

allowBackup=true e regras XML de exemplo, não presumir exclusão de DataStore. URL aceita HTTP/HTTPS; Android pode bloquear cleartext, testar. Sem instalação externa de APK identificada. Sem coleta explícita IMEI/Advertising ID ou login; validar runtime/SDKs. Política de privacidade interna ausente (B01–B03). Não declarar ausência de coleta antes de confirmar servidor e dados. Segredos e logs redigidos. Fontes consultadas 05/12/2026: [Google](https://support.google.com/googleplay/android-developer/answer/10144311), [Google](https://support.google.com/googleplay/android-developer/answer/10787469), [Google](https://support.google.com/googleplay/android-developer/answer/16559646). [`app/src/main/AndroidManifest.xml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/AndroidManifest.xml), [`app/src/main/java/com/example/data/update/UpdateChecker.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/update/UpdateChecker.kt).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
