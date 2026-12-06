# 29 — RECUPERAÇÃO E ROLLBACK

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 VALIDADO AUTOMATICAMENTE: revisão 7de7d25, run 47596719041 SUCCESS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB, rede PASS; ZIPs 15966160562 e 15965093744 e hashes individuais dos APKs conferidos; ambos APKs contêm os PNGs com SHA-256 idênticos ao patch. Prévia estática de máscaras circular/arredondada/quadrada e legado inspecionada; telefone e raio preservados. Titular respondeu "Aprovado." ao pedido de aceite visual da C02-04 e autorizou prosseguir; aceite visual declarado pelo titular, sem comprovação independente de todas as máscaras/APIs/temas. 97 blobs não Markdown idênticos entre revisão testada e HEAD b4a7406. C02-05 VALIDADO AUTOMATICAMENTE: revisão 85620e5, [run 47599306692](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47599306692) SUCCESS; 43/43 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime 16 KB e rede PASS; ZIP de evidências 15966876177 conferido. 99 blobs não Markdown idênticos entre revisão testada e HEAD 06b0543; não repetir CI para consolidação documental. C02-06 IMPLEMENTADO / EM REVALIDAÇÃO: run 47602805958 FAILURE; 52/52 unitários (9/9 novos), lint 0 erros/78 avisos, build/alinhamento 16 KB e rede PASS. Runtime 1 FAIL (abertura/Visão Geral não localizada), 4 BLOCKED; 12 XMLs mostram launcher Android e crash-log registra falhas em processos Google Play Services, sem causa definitiva atribuída ao aplicativo. ZIP 15967703763 conferido. Correção restrita a tools/audit/android_runtime.py: evidências da abertura, uma nova tentativa somente se launcher confirmado, sem crash do pacote observado, mantendo exigência de Visão Geral no pacote correto e demais critérios. Kotlin e dependências preservados. Nova validação pendente; não iniciar C02-07. Ver doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-06:** 52/52 unitários e 9/9 específicos aprovados; runtime inicial FAIL/BLOCKED. Correção do procedimento de abertura e nova validação pendente; doc 38.

**Atualização C02-05:** aceite visual C02-04 declarado pelo titular. Coordenador de benchmark validado automaticamente: 43/43 unitários, 7/7 novos, CI SUCCESS. C02-06 em revalidação; ver doc 38.

**Atualização C02-03:** DT-05 validado automaticamente no run 47593918468; evidências no doc 38. C02-04: validada automaticamente, aceite visual declarado pelo titular.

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
