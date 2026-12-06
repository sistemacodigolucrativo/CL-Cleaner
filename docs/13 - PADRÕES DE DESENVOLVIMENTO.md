# 13 — PADRÕES DE DESENVOLVIMENTO

## Frente de correções — estado operacional vigente (06/12/2026)

A `main` permanece a versão estável integrada; a branch `correcoes` é a referência de trabalho desta frente, criada a partir de main @ `db6a0784857b7627dc014c41d8546b8d577051fd`. Auditoria [39](39%20-%20AUDITORIA%20TECNICA%20DE%20TELEMETRIA%20E%20FUNCIONALIDADES.md) registrada @ `3cea4fd2c6ec5db5e015111226aaaf5943fe3f8a`; [40 — Plano técnico de correções](40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md) define 25 achados (12 altas, 13 médias), 24 correções técnicas planejadas em ET-01 a ET-08 e AT-25 adiado na frente de políticas. Próxima ação: ET-01 após autorização expressa de início. O titular autorizou planejamento e documentação; nenhuma implementação iniciada. Consultar HEAD real de ambas as branches. Preservar histórico, funcionalidades e 47 controles CL (7 homologados, 17 aguardando, 23 bloqueados) e 2 suplementares, separados dos AT. Não retomar Google Play/política, mergear ou publicar sem autorização. O prompt mestre agora é universal; sua versão anterior está preservada integralmente no [doc 41](41%20-%20HISTORICO%20DO%20PROMPT%20DE%20CONTINUACAO.md). Este bloco prevalece sobre orientações operacionais históricas abaixo.

**Regra adicional da frente:** não fabricar fallback numérico, fonte ou resultado; preservar zero válido e indisponibilidade, isolar erros, propagar cancelamento, testar fórmulas e timestamps com fontes independentes. Código somente mediante autorização da etapa; evidência por SHA.


**Aceite formal — 06/12/2026 (estado operacional vigente e prevalente):** após a conciliação individual dos 49 controles no commit `c36f5cfce1334127e216b7bf18cb2950b0fc2a5b`, o titular respondeu expressamente “Aceito.” ao lote de sete controles. CL-A04, CL-A05, CL-A06, CL-A07, CL-A08, CL-A10 e CL-M02 estão HOMOLOGADOS no escopo comprovado do candidato. Estado oficial: 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS (47 originais); CL-S01 e CL-S02 permanecem em validação parcial, separados. Ver termo e matriz no doc 31. Este registro prevalece sobre todas as contagens, estados e próximas ações anteriores, inclusive se intituladas vigentes; preservá-las como histórico. Próxima atividade recomendada, ainda dependente de autorização: revisão final da política de privacidade (doc 32), sem alterar o texto protegido antes de nova aprovação material. Desenvolvimento congelado. Nenhuma autorização de hospedagem, mudança funcional, chave definitiva, AAB oficial, merge, submissão ou publicação. Não repetir testes válidos.


**Conciliação formal — 06/12/2026 (histórico anterior ao aceite):** auditoria dos 47 controles originais e 2 suplementares concluída na revisão-base `4c0c46951f354aba5bd42eb8fa56c692da11dcd5`: 7 aptos para aceite formal (CL-A04, CL-A05, CL-A06, CL-A07, CL-A08, CL-A10, CL-M02), 17 com critérios residuais, 23 bloqueados e 2 suplementares em validação parcial. Estados oficiais preservados: 24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; aceite expresso dos sete ainda necessário. Ver conciliação detalhada no doc 31. Próximo ato: aceite formal conjunto dos sete, sem repetir testes válidos; depois revisão final do texto protegido da política (doc 32) e dependências de lançamento mediante autorização. Desenvolvimento congelado; sem mudança funcional, hospedagem, assinatura definitiva, AAB oficial, merge, submissão ou publicação. Registros anteriores mantidos como histórico e critérios aplicáveis.


## Estado operacional atual
**Estado vigente — 06/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Histórico das entregas validadas do Ciclo 02: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 VALIDADO AUTOMATICAMENTE: revisão 7de7d25, run 47596719041 SUCCESS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB, rede PASS; ZIPs 15966160562 e 15965093744 e hashes individuais dos APKs conferidos; ambos APKs contêm os PNGs com SHA-256 idênticos ao patch. Prévia estática de máscaras circular/arredondada/quadrada e legado inspecionada; telefone e raio preservados. Titular respondeu "Aprovado." ao pedido de aceite visual da C02-04 e autorizou prosseguir; aceite visual declarado pelo titular, sem comprovação independente de todas as máscaras/APIs/temas. 97 blobs não Markdown idênticos entre revisão testada e HEAD b4a7406. C02-05 VALIDADO AUTOMATICAMENTE: revisão 85620e5, [run 47599306692](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47599306692) SUCCESS; 43/43 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime 16 KB e rede PASS; ZIP de evidências 15966876177 conferido. 99 blobs não Markdown idênticos entre revisão testada e HEAD 06b0543; não repetir CI para consolidação documental. C02-06 VALIDADO AUTOMATICAMENTE: revisão 639473d, [run 47604576374](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47604576374) SUCCESS; 52/52 unitários (9/9 específicos), lint 0 erros/78 avisos, build, 16 KB, 5/5 grupos runtime e rede PASS; ZIP 15969215948 verificado. FAILs anteriores 47602805958 e 47604130294 preservados no histórico. 101 blobs não Markdown idênticos entre a revisão testada e HEAD abfa8ac; não repetir CI para consolidação documental. CICLO 02 ENCERRADO TECNICAMENTE em 06/12/2026, por autorização expressa do titular: seis implementações reais C02-01 a C02-06 validadas. C02-07 foi sugestão de continuidade sem requisito/implementação própria; referência anterior preservada como histórico, não é tarefa obrigatória nem teste aprovado. Não criar C02-07/C02-08 artificiais. Desenvolvimento congelado; somente correção de defeito comprovado ou requisito obrigatório mediante autorização. HOMOLOGAÇÃO INICIADA: candidato 639473d/run 47604576374, ZIP APK 15968238179 e hashes dos dois APKs conferidos; checklist de homologação física CONCLUÍDO por declaração do titular em 06/12/2026: 10/10 itens aprovados, 0 pendentes e 0 reprovados; diagnóstico geral aprovado na terceira declaração, sem relato de defeito. Evidência declaratória; modelo/API/hash do APK efetivamente instalado e logs não informados. Reconciliação código/documentação: 101 blobs não Markdown (SHA e modo) idênticos entre HEAD 419f3b6 e revisão testada 639473d; inventário e fontes de build, manifesto, rotas, coletores, preferências, atualização, suporte, backup e CI cotejados. Não repetir CI por alteração documental. Próximo ato autorizado: conciliar os critérios dos 47 controles e 2 suplementares com as evidências existentes e preparar a homologação formal/privacidade; não criar funcionalidades, alterar código, hospedar ou publicar. Ver doc 38. 47 controles originais preservados (24 aguardando homologação, 23 bloqueados, 0 homologados), mais 2 suplementares; aprovação CI não equivale a homologação integral. Ver doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Confronto com o remoto — 06/12/2026 (vigente):** Congelamento de código permanece: mudança exclusivamente documental após aprovação física. Exigir autorização explícita para defeito comprovado/requisito obrigatório; preserve coroutines, DataStore, APIs e rotas. Evidência do CI anterior reaproveitada por igualdade de 101 blobs.


**Fechamento Ciclo 02:** seis tarefas reais validadas, escopo encerrado; checklist físico concluído (10/10 aprovados por declaração), controles preservados. Ver doc 38.

**Atualização C02-05:** aceite visual C02-04 declarado pelo titular. Coordenador de benchmark validado automaticamente: 43/43 unitários, 7/7 novos, CI SUCCESS. C02-06 validada; ver doc 38.

**Atualização C02-03:** DT-05 validado automaticamente no run 47593918468, incluindo guard do Wrapper, compilação e conformidade. C02-04: CI, integridade e aceite visual declarado aprovados; ver doc 38.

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
