# 08 — BUILD E COMPILAÇÃO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Procedimento proposto, não executado nesta sessão
- Gerar chave debug conforme workflow em ambiente descartável sem sobrescrever chaves; `gradle assembleDebug --no-daemon`. Saída app/build/outputs/apk/debug/app-debug.apk.
- `gradle :app:testDebugUnitTest`; dispositivo: `gradle :app:connectedDebugAndroidTest`; lint complementar `gradle :app:lintRelease`. Confirmar tarefas/SDK disponíveis.
- Release: chave upload e env autorizadas, `gradle :app:bundleRelease`; esperado app/build/outputs/bundle/release/app-release.aab, não comprovado. Release isMinifyEnabled=false. Inspecionar assinatura, manifesto, ABI/16 KB, SDKs, instalar APK derivado. Registrar logs, SHA fonte e hash artefato; não publicar.

Evidência histórica: [run 47542465842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47542465842), artifact 15942048114 KERNEL-X-debug, 17.756.347 bytes, não expirado na consulta, não baixado. [`.github/workflows/build.yml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml), [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
