# 14 — REGRAS DE NEGÓCIO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Regras observadas
- Polling foreground, não pausado e não STATIC; intervalo limitado 750–5000 ms, default 1500; amostra imediata, segunda após 350 ms, warm-up GPU após 900 ms. Refresh força amostra.
- Saúde: RAM crítica lowMemory ou >=92%, aviso >=80%; armazenamento crítico >=95%, aviso >=85%; temperatura crítica >=52 °C, aviso >=43 °C; CPU >=90% aviso. Crítico prevalece. Não é diagnóstico clínico.
- Diagnóstico/benchmark com guard Running; benchmark usa 1–16 núcleos, 25.000 operações/thread, buffer 4 MiB, I/O 4 MiB em cache; temporário removido em finally; score interno não padrão externo.
- DataStore: tema escuro true, intervalo 1500, URL vazia, trim, reset. GET manual, vazio NotConfigured, timeout 6s, sucesso 2xx, resposta até 300 caracteres, erro Error. Não instala APK.
- Relatório texto, copiar/compartilhar por ação explícita; links criador fixos. Não alterar sem autorização.

[`app/src/main/java/com/example/ui/KernelXViewModel.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXViewModel.kt), [`app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt), [`app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt), [`app/src/main/java/com/example/data/update/UpdateChecker.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/update/UpdateChecker.kt).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Regras vigentes após lote 02
Update somente HTTPS (URL sem esquema recebe https://); rejeita HTTP, credenciais, fragmentos e downgrade; limite de 5 redirecionamentos e 300 caracteres; sem mudança de propósito. Erros sanitizados; URL atual editada. Diagnóstico mantém limiares, cálculo e score; descrições informam dados indisponíveis e ausência de atestação. Backup continua habilitado. Aviso de privacidade interno não substitui política aprovada.
