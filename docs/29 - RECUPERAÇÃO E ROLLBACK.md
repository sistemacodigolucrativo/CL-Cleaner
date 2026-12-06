# 29 — RECUPERAÇÃO E ROLLBACK

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 IMPLEMENTADO / EM TESTES (autorizado pelo titular): DT-05, Gradle Wrapper oficial 9.3.1 completo, SHA-256 do JAR conferido, checksum da distribuição fixado e workflows migrados para ./gradlew. Sem mudanças em app, versões ou dependências. Conferir execução de conformidade desta revisão, registrar resultados no doc 38 e corrigir somente falhas comprovadas; não iniciar C02-04 antes disso. A evidência C02-02 permanece válida para seu binário, não para novo build. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-03:** DT-05 implementado com Wrapper 9.3.1 oficial, JAR verificado, distribuição com SHA-256, CI migra para `./gradlew`. Nenhuma alteração funcional. Aceite: guard de integridade/versão, compilação e testes de conformidade do novo build; evidência pendente. Ver doc 38.

Pontos de recuperação: main original 832e183c85e0d44ea134ed48e994c2e14d4fe1cc; código candidato aprovado 4e9d51b45b22748d5d69924df104f8019111b4c6; estado documental anterior f82d629fa1a571e901341d9f043e521b98776847. Comparação de 86 blobs não Markdown idênticos. Não usar reset/revert destrutivo, não desinstalar aparelho físico, preservar certificados e dados. Recuperar por inspeção de commit/branch separados, autorização expressa para alterações irreversíveis.

**Atualização C02-01 (prevalece sobre a abertura do ciclo):** Se houver regressão em C02-01, comparar com a revisão aprovada 4e9d51b e commit documental 79c1458. Não reverter/desinstalar de modo destrutivo, preservar dados e assinatura.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS, mesmo APK original verificado. Aprovação automatizada composta; ver evidências no doc 38. Próxima tarefa: selecionar prioridade seguinte de estabilidade, não repetir validação sem motivo.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

Referência anterior validada a08112b; documentação de fechamento C02-01 585ab811. Não reverter/desinstalar de forma destrutiva.

## Registros anteriores e referências preservadas
> Estados e instruções de etapas anteriores abaixo são histórico. Regras permanentes, critérios, IDs e tabelas atuais permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Recuperação e rollback
Verificar status/branch, preservar alterações legítimas em commit/backup autorizado; registrar SHA, artefatos e resultados. Inspecionar baseline em clone/branch separado, sem reset destrutivo. Regressão: reproduzir, isolar ID/commit, propor revert em branch/PR; sem executar revert/merge não autorizado. Preservar assinatura/dados. Release: verificar versionCode e trilha, não fazer downgrade/rollback destrutivo por suposição. Restaurar coerência docs e matriz. Segredo exposto: interromper, notificar, não reproduzir; rotação autorizada. Nenhum rollback executado.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
