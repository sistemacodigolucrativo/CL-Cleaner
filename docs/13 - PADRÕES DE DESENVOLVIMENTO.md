# 13 — PADRÕES DE DESENVOLVIMENTO

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 IMPLEMENTADO / EM TESTES (autorizado pelo titular): DT-05, Gradle Wrapper oficial 9.3.1 completo, SHA-256 do JAR conferido, checksum da distribuição fixado e workflows migrados para ./gradlew. Sem mudanças em app, versões ou dependências. Conferir execução de conformidade desta revisão, registrar resultados no doc 38 e corrigir somente falhas comprovadas; não iniciar C02-04 antes disso. A evidência C02-02 permanece válida para seu binário, não para novo build. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-03:** DT-05 implementado com Wrapper 9.3.1 oficial, JAR verificado, distribuição com SHA-256, CI migra para `./gradlew`. Nenhuma alteração funcional. Aceite: guard de integridade/versão, compilação e testes de conformidade do novo build; evidência pendente. Ver doc 38.

As regras invioláveis e Definition of Done permanecem válidas. Novo procedimento: verificar os documentos com estado operacional vigente antes do histórico; distinguir preparação técnica do aceite formal e lançamento. C02-01 é análise de estabilidade com alteração pequena e teste de falha somente quando autorizada; não gerar novos recursos por inferência. Nunca declarar homologação só porque CI está verde.

**Atualização C02-01:** C02-01 implementado em alteração restrita, revalidação focal pendente; não iniciar nova prioridade antes de analisar evidências.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS no mesmo APK; aprovação automatizada composta, resultado documentado no 38. Não repetir grupos aprovados sem mudança que invalide evidência.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

C02-02 implementada com escopo limitado à consulta manual e concorrência de gravações; não é auditoria completa de toda concorrência do aplicativo.

## Registros anteriores e referências preservadas
> Estados, datas e ordens de etapas anteriores abaixo são histórico. As regras permanentes, IDs, critérios e tabelas de rastreabilidade vigentes permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Governança
1. Ler o prompt mestre.
2. Consultar documentação relacionada.
3. Verificar estado atual do repositório.
4. Identificar alterações locais/remotas não incorporadas.
5. Compreender código antes de modificar.
6. Respeitar escopo autorizado.
7. Preservar funcionalidades.
8. Preservar regras de negócio.
9. Evitar refatoração desnecessária.
10. Não remover funções sem autorização.
11. Não introduzir dependências desnecessárias.
12. Priorizar segurança, desempenho, estabilidade e manutenção.
13. Analisar impactos e regressões.
14. Executar testes aplicáveis.
15. Não declarar teste sem evidência.
16. Não declarar conclusão sem comprovação.
17. Não ocultar erros, falhas ou limitações.
18. Não sobrescrever terceiros.
19. Não expor segredos.
20. Não executar operação destrutiva sem autorização.
21. Não publicar releases/produção sem autorização expressa.
22. Atualizar documentação afetada.
23. Registrar decisões e justificativas.
24. Comunicar inconsistências código/documentação.
25. Não atuar fora do escopo.
26. Não substituir decisão aprovada sem justificativa e autorização.
27. Build bem-sucedido não prova funcionamento.
28. Não inventar informações.

Preservar Kotlin/Compose e separação UI/dados, tratar nulos/erros; alterações pequenas com ID e documentação na mesma unidade de versionamento. Validar testes, riscos, evidências; homologação separada. [16 — TESTES E HOMOLOGAÇÃO](16%20-%20TESTES%20E%20HOMOLOGA%C3%87%C3%83O.md), [23 — DECISÕES ARQUITETURAIS](23%20-%20DECIS%C3%95ES%20ARQUITETURAIS.md), [31 — MATRIZ DE RASTREABILIDADE](31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
