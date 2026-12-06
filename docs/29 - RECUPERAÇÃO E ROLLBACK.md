# 29 — RECUPERAÇÃO E ROLLBACK

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada, homologação integral/lançamento pendentes (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução, C02-01 IMPLEMENTADO / EM TESTES, aguardando somente revalidação de dois grupos runtime. Revisão funcional `a08112b656f526097e7a8a410273cc526426bc81`, [run 47584968720](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47584968720) FAIL global: 29/29 unitários, lint 0 erros/78 avisos, build/16 KB, privacidade, backup e rede PASS; navegação e diagnóstico interrompidos por falha do ambiente Android (system_server SIGSEGV e DeadSystemException). [Revalidação focal 47588084448](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47588084448) em execução, reutiliza APK original, sem recompilar. Referência técnica Ciclo 01: 4e9d51b, run 47581328958 PASS. Não declarar homologação integral nem apagar FAIL original. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Pontos de recuperação: main original 832e183c85e0d44ea134ed48e994c2e14d4fe1cc; código candidato aprovado 4e9d51b45b22748d5d69924df104f8019111b4c6; estado documental anterior f82d629fa1a571e901341d9f043e521b98776847. Comparação de 86 blobs não Markdown idênticos. Não usar reset/revert destrutivo, não desinstalar aparelho físico, preservar certificados e dados. Recuperar por inspeção de commit/branch separados, autorização expressa para alterações irreversíveis.

**Atualização C02-01 (prevalece sobre a abertura do ciclo):** Se houver regressão em C02-01, comparar com a revisão aprovada 4e9d51b e commit documental 79c1458. Não reverter/desinstalar de modo destrutivo, preservar dados e assinatura.

**Revalidação focal — estado atual:** C02-01: 29 unitários PASS, demais evidências aprovadas reutilizadas exclusivamente para o mesmo APK original. Somente navegação e diagnóstico serão revalidados no run focal 47588084448; resultado pendente. Ver doc 38.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).

## Registros anteriores e referências preservadas
> Estados e instruções de etapas anteriores abaixo são histórico. Regras permanentes, critérios, IDs e tabelas atuais permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Recuperação e rollback
Verificar status/branch, preservar alterações legítimas em commit/backup autorizado; registrar SHA, artefatos e resultados. Inspecionar baseline em clone/branch separado, sem reset destrutivo. Regressão: reproduzir, isolar ID/commit, propor revert em branch/PR; sem executar revert/merge não autorizado. Preservar assinatura/dados. Release: verificar versionCode e trilha, não fazer downgrade/rollback destrutivo por suposição. Restaurar coerência docs e matriz. Segredo exposto: interromper, notificar, não reproduzir; rotação autorizada. Nenhum rollback executado.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
