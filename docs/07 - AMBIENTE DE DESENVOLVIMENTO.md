# 07 — AMBIENTE DE DESENVOLVIMENTO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Preparação
Clone oficial e confira commit/status. CI usa Ubuntu latest, Temurin JDK 21, Gradle 9.3.1. Instale SDK compile 36 minor 1 e ferramentas via Android Studio/SDK Manager. Wrapper properties presente sem scripts/JAR; use Gradle instalado ou planeje wrapper autorizado. .env.example é modelo, não publicar segredos; .env local. Plugins Secrets e Google Services WARN. Release usa KEYSTORE_PATH, STORE_PASSWORD, KEY_PASSWORD, alias upload; chave fora do Git. Debug exige debug.keystore. Não reutilizar chave debug em produção. Ambiente local não verificado. [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts), [`.github/workflows/build.yml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml). [8 — BUILD E COMPILAÇÃO](08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
