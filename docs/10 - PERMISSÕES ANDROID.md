# 10 — PERMISSÕES ANDROID

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada, homologação integral/lançamento pendentes (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução; C02-01 IMPLEMENTADO / VALIDADO AUTOMATICAMENTE, aguardando aceite físico quando aplicável. Revisão funcional `a08112b656f526097e7a8a410273cc526426bc81`. [Run original 47584968720](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47584968720) FAIL global por interrupção do emulador (system_server SIGSEGV/DeadSystemException): 29/29 unitários, lint 0 erros/78 avisos, build/16 KB, instalação, privacidade, backup e rede PASS. [Revalidação focal 47588084448](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47588084448) SUCCESS: navegação e diagnóstico/benchmark/compartilhamento/cancelamento 2/2 PASS no mesmo APK original, sem recompilar, hash/proveniência verificados. Aprovação automatizada composta 5/5 grupos runtime e 29/29 unitários, sem alterar o FAIL histórico. Referência técnica Ciclo 01: 4e9d51b, run 47581328958 PASS. Próxima prioridade do Ciclo 02 ainda não implementada/definida; retomar pelo doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Manifesto atual INTERNET, ACCESS_NETWORK_STATE, permissão transitiva signature com.sistemacodigolucrativo.clcleaner.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION; MainActivity launcher exportada, InitializationProvider não exportado, ProfileInstallReceiver protegido por DUMP (evidência de candidato). allowBackup=true, usesCleartextTraffic=false, CleanerApplication. Sem ampliação de permissões sensíveis identificada. Revalidar manifesto oficial antes de lançamento.

Manifesto e permissões inalterados em C02-01.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).

## Registros anteriores e referências preservadas
> As descrições de baseline, contagens e instruções de etapas passadas abaixo são histórico; em caso de divergência prevalece o estado operacional acima. Regras permanentes, critérios de aceitação, catálogo e referências válidas continuam aplicáveis.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Manifesto
INTERNET (consulta de rede) e ACCESS_NETWORK_STATE (uso efetivo específico a confirmar). MainActivity exportada para launcher; sem serviço declarado. Sem SMS/call log, acessibilidade, localização, QUERY_ALL_PACKAGES, MANAGE_EXTERNAL_STORAGE, REQUEST_INSTALL_PACKAGES, mídia, foreground service, alarmes exatos, full-screen intent, câmera/microfone. Manifesto mesclado não verificado. B07/B08: inspecionar permissões/componentes finais, justificar cada permissão, não ampliar sem autorização. [`app/src/main/AndroidManifest.xml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/AndroidManifest.xml). Política consultada 05/12/2026: [Google](https://support.google.com/googleplay/android-developer/answer/12579724).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Manifesto mesclado do candidato
INTERNET, ACCESS_NETWORK_STATE e permissão transitiva com.kernelx.app.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION (signature), usada por AndroidX; sem permissões sensíveis identificadas. MainActivity launcher exportada; InitializationProvider não exportado; ProfileInstallReceiver exportado protegido por android.permission.DUMP. usesCleartextTraffic=false, min24, target36. Repetir no artefato final. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.
