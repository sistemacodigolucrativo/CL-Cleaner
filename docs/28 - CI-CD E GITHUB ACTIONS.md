# 28 — CI-CD E GITHUB ACTIONS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## CI/CD
[build.yml](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml), Build APK ativo ID 442171942, push main ou workflow_dispatch. Ubuntu latest; checkout@v4, setup-java@v4 Temurin 21, gradle/actions/setup-gradle@v4 Gradle 9.3.1, keytool debug, assembleDebug, upload-artifact@v4 KERNEL-X-debug. Sem teste explícito nem bundleRelease. [Run 47542465842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47542465842) success, head 832e183c85e0d44ea134ed48e994c2e14d4fe1cc, artifact 15942048114 não expirado na consulta. Não baixado; logs não consultados. Branch docs não aciona push main conforme YAML. Não disparar workflow manual. M06 condicional. [Actions](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
