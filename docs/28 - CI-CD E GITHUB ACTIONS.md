# 28 — CI-CD E GITHUB ACTIONS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## CI/CD
[build.yml](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml), Build APK ativo ID 442171942, push main ou workflow_dispatch. Ubuntu latest; checkout@v4, setup-java@v4 Temurin 21, gradle/actions/setup-gradle@v4 Gradle 9.3.1, keytool debug, assembleDebug, upload-artifact@v4 KERNEL-X-debug. Sem teste explícito nem bundleRelease. [Run 47542465842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47542465842) success, head 832e183c85e0d44ea134ed48e994c2e14d4fe1cc, artifact 15942048114 não expirado na consulta. Não baixado; logs não consultados. Branch docs não aciona push main conforme YAML. Não disparar workflow manual. M06 condicional. [Actions](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Novo workflow conformidade.yml
Dispara em push de código na branch de trabalho, sem segredos de produção ou publicação. Testes debug/Robolectric, lint release, dependências, manifesto, AAB, assinatura de teste, inventário. Versão ampliada usa bundletool oficial 1.18.3 (SHA256 a099cfa1543f55593bc2ed16a70a7c67fe54b1747bb7301f37fdfd6d91028e29), validate/dump config/manifest, ELF 64-bit e zipalign -P 16 em APK derivado. Só artefatos de evidência. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.
