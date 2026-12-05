# 28 — CI-CD E GITHUB ACTIONS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## CI/CD
[build.yml](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml), Build APK ativo ID 442171942, push main ou workflow_dispatch. Ubuntu latest; checkout@v4, setup-java@v4 Temurin 21, gradle/actions/setup-gradle@v4 Gradle 9.3.1, keytool debug, assembleDebug, upload-artifact@v4 KERNEL-X-debug. Sem teste explícito nem bundleRelease. [Run 47542465842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47542465842) success, head 832e183c85e0d44ea134ed48e994c2e14d4fe1cc, artifact 15942048114 não expirado na consulta. Não baixado; logs não consultados. Branch docs não aciona push main conforme YAML. Não disparar workflow manual. M06 condicional. [Actions](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Novo workflow conformidade.yml
Dispara em push de código na branch de trabalho, sem segredos de produção ou publicação. Testes debug/Robolectric, lint release, dependências, manifesto, AAB, assinatura de teste, inventário. Versão ampliada usa bundletool oficial 1.18.3 (SHA256 a099cfa1543f55593bc2ed16a70a7c67fe54b1747bb7301f37fdfd6d91028e29), validate/dump config/manifest, ELF 64-bit e zipalign -P 16 em APK derivado. Só artefatos de evidência. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Atualização final da auditoria estática do candidato — 05/12/2026

Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098), commit `df902074134813a84858149e109cf340324098a9`, concluído com sucesso. Artifact 15945635113 baixado e inspecionado; SHA-256 do ZIP conferido: `7b3c778f416e8d39fca3dab13a5db24d0c5d1c6cc3168cce2c027b1b75e8ff56`. AAB de auditoria SHA-256 `914d98e2253b23f6c1be13f50e1f0a8630b4f55952b33c8c60cb1601f0838ea7`. `bundletool validate` PASS; configuração `PAGE_ALIGNMENT_16K`; relatório `elf-16kb.txt` termina em `ELF 16 KB static checks: PASS`; APK universal derivado, `zipalign -c -P 16 -v 4`: `Verification successful`. A validação estática do candidato passou; instalação e execução em ambiente Android com páginas de 16 KB não realizadas. CL-B10 permanece EM TESTES. AAB assinado com chave descartável de auditoria, não de publicação.

Situação do ciclo 01: 47 controles avaliados — 13 AGUARDANDO HOMOLOGAÇÃO, 27 BLOQUEADO, 3 EM TESTES, 3 EM ANÁLISE, 1 EM DESENVOLVIMENTO, 0 HOMOLOGADO. Não declarar ciclo encerrado. Pendências externas: titular/nome oficial e contato de privacidade, confirmação do serviço de atualização e tratamento/retenção de dados, titularidade/licenças dos recursos, aprovação e URL pública da política, evidências e declarações do Play Console, configuração segura da assinatura de publicação (não compartilhar chaves/senhas), validação em dispositivo/emulador Android inclusive 16 KB. Sem merge, tag, release ou publicação.


## Lote 03 — 05/12/2026
Workflow conformidade.yml: timeout de job 65 min, etapa emulador até 30 min, SDK Manager descobre imagem x86_64 de 16 KB, /dev/kvm, getconf PAGE_SIZE=16384, instala APK universal de auditoria. Script Python testa nove rotas, diagnóstico, benchmark, copiar/chooser/cancelar, privacidade e backup local/restore/reset em emulador descartável; gera JSON, XML e logs. Não inclui backup cloud/D2D, assinatura de produção, nem distribuição. Execução do código atual: [47550909948](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550909948); consultar conclusão, não inferir sucesso. TLS isolado reproduzível com tools/audit/test_tls.sh em JVM com kotlinc/coroutines disponíveis, sem alterar confiança Android.
