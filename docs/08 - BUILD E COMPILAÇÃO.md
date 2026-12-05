# 08 — BUILD E COMPILAÇÃO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Procedimento proposto, não executado nesta sessão
- Gerar chave debug conforme workflow em ambiente descartável sem sobrescrever chaves; `gradle assembleDebug --no-daemon`. Saída app/build/outputs/apk/debug/app-debug.apk.
- `gradle :app:testDebugUnitTest`; dispositivo: `gradle :app:connectedDebugAndroidTest`; lint complementar `gradle :app:lintRelease`. Confirmar tarefas/SDK disponíveis.
- Release: chave upload e env autorizadas, `gradle :app:bundleRelease`; esperado app/build/outputs/bundle/release/app-release.aab, não comprovado. Release isMinifyEnabled=false. Inspecionar assinatura, manifesto, ABI/16 KB, SDKs, instalar APK derivado. Registrar logs, SHA fonte e hash artefato; não publicar.

Evidência histórica: [run 47542465842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47542465842), artifact 15942048114 KERNEL-X-debug, 17.756.347 bytes, não expirado na consulta, não baixado. [`.github/workflows/build.yml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml), [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## CI de auditoria
Workflow conformidade.yml executa testes unitários/debug, lint release, releaseRuntimeClasspath, processReleaseMainManifest, bundleRelease, hash, jarsigner, inventário de manifestos, entradas AAB e bibliotecas nativas. Chave efêmera não é chave de upload. Novo passo bundletool oficial 1.18.3 pinado com SHA256, validate/dump, ELF e zipalign -c -P 16. Produção: titular e versionCode verificados, chave de upload em ambiente seguro e certificado correto, bundleRelease e validação final; nunca publicar candidato. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Lote 03 — 05/12/2026
Para versão real com política aprovada, usar -PPRIVACY_POLICY_URL=<URL HTTPS pública real> ou variável de ambiente PRIVACY_POLICY_URL. Valor vazio no candidato, não atende publicação. Formato validado no build, disponibilidade pública deve ser verificada separadamente. Assinatura oficial ainda exige chave/certificado autorizados. Não compartilhar keystore ou senha no Git. CI emulador usa somente candidato descartável.
