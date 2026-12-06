# 25 — DÉBITOS TÉCNICOS

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 IMPLEMENTADO / EM TESTES: integração do patch original do ícone Android (primeira arte do titular) desbloqueada. Dois PNGs (legacy/adaptive) adicionados e três XML de launcher atualizados; cinco hashes Git correspondem exatamente ao patch local conferido. Sem alteração de código Kotlin, manifesto, identidade visual interna, permissões, versões ou dependências. Próxima ação exclusiva: conferir CI da revisão C02-04, evidências e validação visual de máscaras/ícone legado, adaptativo e monocromático quando aplicável; não iniciar C02-05 antes de comprovação. Ver doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-03:** DT-05 validado automaticamente no run 47593918468; evidências no doc 38. C02-04: ícone integrado, em testes.

DT-01/02/03 mitigados no candidato pelo CI release, manifesto/SDKs, 16 KB, rede, backup e exportação aprovados; repetir na versão oficial. DT-04 identidade/recursos adequados, direitos declarados; não confirmação documental externa. DT-05 Wrapper completo validado automaticamente no CI Linux; DT-06 referências inativas mantidas; DT-07 documentação sincronizada por esta rodada. Débito C02-01: confirmação prematura de gravação/reset e tratamento de falhas de DataStore; prioridade alta de confiabilidade, investigar/testar. 78 avisos Lint triados no 37; sem atualização massiva ou remoção automática de assets.

**Atualização C02-01:** DT-C02-01: implementação entregue para confiabilidade da persistência, validação pendente. Wrapper, avisos, dependências e demais débitos não alterados.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS no mesmo APK; aprovação automatizada composta, resultado documentado no 38. Não repetir grupos aprovados sem mudança que invalide evidência.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

DT-C02-02: correção validada automaticamente no CI 47591454842. Outros débitos e 78 avisos preservados. DT-05 é C02-03, validado automaticamente.

## Registros anteriores e referências preservadas
> Estados, datas e ordens de etapas anteriores abaixo são histórico. As regras permanentes, IDs, critérios e tabelas de rastreabilidade vigentes permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Débitos e riscos (não autorização de refatorar)
DT-01: CI sem AAB/suíte (B04/M06/A12); DT-02: sem inventário runtime/manifesto mesclado (B07/B08/B11/B12); DT-03: cobertura específica HTTP, benchmark, exportação e backup não comprovada (A01/A08/M01/A12); DT-04: identidade/licenças pendentes (A09/M03); DT-05: wrapper incompleto, depende Gradle externo (revisar após autorização); DT-06: Firebase/Gemini inativos (M05); DT-07: documentação historicamente ausente, proposta atual aguardando revisão. Riscos: regressão, incompatibilidade ou declaração imprecisa; não alterar automaticamente. [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Lote 02 — revisão
DT-01 mitigado parcialmente por CI candidato; DT-02 manifesto/SDKs auditados no candidato, repetir final; DT-03 testes unitários e Robolectric PASS, testes em dispositivo/rede real/backup pendentes; DT-04 OFL incluídos, direitos/titularidade pendentes; DT-05 wrapper permanece incompleto; DT-06 referências inativas mantidas, runtime auditado. Não atualizar dependências por avisos de lint sem requisito. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Lote 03 — 05/12/2026
DT-03: ampliados testes de runtime e exportação; execução de CI ainda não concluída na última consulta. DT-04: retirado selo sem prova; autoria/titularidade/licenças ainda requerem confirmação. Não encerrar débitos só por implementação.


## Lote de fechamento técnico — 05/12/2026
O titular solicitou conclusão definitiva nesta rodada, sem novos questionários e mantendo autorizações anteriores. Último lote de implementação planejado: [464ea06](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/464ea0602b94e93473934aa9e57f0acb0d69e01e) cria identidade visual vetorial CL (monograma ciano/branco, fundo azul escuro e grafismo de telemetria), substitui imagens de marca nas telas e ícone de launcher em API 24–25 e adaptativo/monocromático em API 26+ (monochrome utilizado quando suportado), sem dependência externa, preservando recursos anteriores no Git e créditos históricos. Remove label redundante do Activity. Novo teste da marca e fluxo de erro (registro sintético, prévia, cancelamento sem Intent, abertura ACTION_SENDTO com campos corretos e exclusão local; sem envio). Resultado do novo código em execução [47562673364](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47562673364). Não afirmar que esta revisão já compilou/passou; validação visual e física pendentes.
Evidência anterior: ZIP 15950034251 conferido SHA-256 373d83b0e60533277afb2c90f98062fc159efbc7284077a5e0a65ee31c6c563c; runtime instalação/abertura 16 KB e nove rotas PASS, 3 grupos FAIL. 23 testes e 0 falhas, 0 erros lint, 72 avisos triados (ver relatório 37). Run 47562118456 com ajuste de testes: testes/lint/build/inventário/validação estática 16 KB PASS, runtime em execução na consulta. Não atualizar dependências em massa para zerar avisos; avaliar target API/exigências e dependências no gate release. Não alegar ausência de vulnerabilidade ou cobertura completa.
Estado: 18 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 1 EM ANÁLISE; 5 EM TESTES; 0 HOMOLOGADO; 47 IDs originais e 2 suplementares preservados. O lote de implementação foi entregue, mas o ciclo NÃO está formalmente concluído: validações técnicas, artefato oficial/Console e homologação pendentes. Separar gate de preparação técnica do gate de publicação sem cancelar/mudar escopo dos controles. Aprovação do relatório e integração main permanecem separadas. Sem ativação Pages, chave definitiva, AAB oficial, submissão, merge ou publicação; Ciclo 02 não iniciado. Próximo ponto único de continuidade: consultar os dois runs, conferir artefatos e resultados de cada teste; registrar resultados e falhas reais no relatório 37, sem criar mais questionários ou iniciar alterações de escopo.
[Relatório de fechamento e critérios de aceite](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md).
