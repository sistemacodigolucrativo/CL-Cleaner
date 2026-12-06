# 1 - LEIA-ME - PROMPT DE CONTINUAÇÃO

## Estado operacional vigente — checkpoint ET-01.03-A (06/12/2026)

Este bloco prevalece sobre estados operacionais anteriores; preserve o histórico. Titular autorizou continuar ET-01. **ET-01.01 e ET-01.02 concluídas tecnicamente; 2/44 passos (4,55%), 2/6 na ET-01 (33,33%), 0/8 ETs fechadas, 0/25 AT solucionados.** ET-01.02 fecha o contrato e suas verificações, não a integração dos consumidores. O run [47636513484](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47636513484), SHA `82c00b681e153a9956c62e7ae7920ce15db647bd`, concluiu SUCCESS em 06/12/2026 10:16:48 UTC. Job 146040842076: 20/20 etapas success; artefato `conformidade-evidencias` 15982094030 baixado e inspecionado: 74 testes, 0 falhas, 0 ignorados; MetricReadingTest 9/9, lint 78 avisos; runtime 5/5 e rede PASS. A comparação com correcoes antes do novo commit mostrou apenas 16 Markdown alterados em dois commits (evidência técnica equivalente). Não reutilizar como aprovação de candidato posterior. APK de homologação 15982262520, não distribuição.

**ET-01.03-A IMPLEMENTADA / EM TESTES:** commit [4790b8b](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/4790b8bdebd43c5423ef22fc2b0f23a91c5b53c3), exclusivamente na branch correcoes; cinco arquivos: HealthCoverage.kt (novo, blob cd9cf299e6f7a945494d4d9d096baab0931732ed), HealthCoverageTest.kt (novo, seis JUnit definidos), SystemTelemetryModels.kt, SystemTelemetryRepository.kt, DashboardScreen.kt. Estado inicial NÃO AVALIADO; agregação separa gravidade de cobertura (CRÍTICO > ATENÇÃO > ausência/parcial/normal), resumo explicita quantidade de verificações disponíveis. RAM usa par total/disponível válido de uma única fonte, aceita disponível=0; fallback proc somente se ambas chaves presentes e válidas. Armazenamento interno valida par StatFs e mantém flag de disponibilidade em cópias. Flags usageAvailable são transitórias; representação tipada por leitura/TTL e migração completa ainda pendentes. Avaliação geral não usa fallback de CPU como carga global; preserva limiares anteriores de temperatura e reconhece estados oficiais elevados/críticos/shutdown via rótulos legados, sem declarar normalidade térmica por temperatura da bateria isolada. ET-02/03/04 continuam responsáveis pela precisão das fontes, identidade e critérios definitivos. Dashboard usa cor neutra em NÃO AVALIADO/PARCIAL; não houve redesenho.

Verificação local: protótipo independente de agregação e expiração TTL, 16 checks PASS. Após commit, HealthCoverage.kt copiado e git hash-object conferido com blob remoto cd9cf299e6f7a945494d4d9d096baab0931732ed; compilado Kotlin/JVM 1.9.0 com JRE 21.0.12.1, harness independente 16 PASS (7 casos de agregação, 9 pares de capacidade/ausência/limites). Esses checks **não são os seis JUnit, build Android, testes de coletores/UI ou homologação**. Trilha A: novo [run 47638109649](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47638109649), SHA `4790b8bdebd43c5423ef22fc2b0f23a91c5b53c3`, job 146045907817, IN_PROGRESS; unit/lint em execução na consulta. Não promover alterações dependentes antes de verificar resultado, relatório e equivalência da árvore. Trilha B: preparação do sublote ET-01.03-B/04 conforme critérios abaixo. ET-01.03 não fechada; ET-01.04–06 pendentes. Não declarar AT-02/18/20 corrigidos: UI de RAM/disco, relatórios, gráficos, isolamento de falhas, validade/cache e concorrência ainda não migrados. AT-24 transversal; AT-25 suspenso. Main baseline db6a0784857b7627dc014c41d8546b8d577051fd preservada; não mergear, publicar, alterar políticas, workflow, permissões ou dependências.

Monitoramento: tarefa horária anteriormente registrada (ID 6b1534c2eb4c8191b09c744cd5f8f893); tentativa de consultar definição na sessão retornou NOT_FOUND/404 antes da ação. Não foi possível comprovar funcionamento, última execução ou acesso agendado ao GitHub. Não criar tarefa duplicada sem verificar situação; consulta direta ao GitHub funciona. Não afirmar monitoramento em tempo real ou trabalho autônomo. Um candidato em CI + preparação independente, integrador único. A primeira tentativa de leitura pelo SHA documental e compare retornou 404; leitura pela branch e comparação por nome confirmaram estado; atualização de ref fast-forward com expected_sha, sem force.

### Trilha B — especificação de implementação seguinte (preparada, não integrada)

- ET-01.03-B: após confirmar CI 47638109649, consumir usageAvailable em Dashboard (gauge existente aceita Float?), RamScreen, StorageScreen e exportação. Formatar N/D sem converter ausência em zero; preservar tags, navegação, dimensões e copy/share. DashboardMetricTile deve aceitar progresso nullable e evitar barra artificial; StorageDonutChart deve representar ausência com trilha neutra e N/D ou placeholder do mesmo tamanho; não usar 0 como preenchimento substituto. RamScreen badge não deve declarar ESTÁVEL se leitura ausente (pressão crítica conhecida prevalece); manter limiar crítico como leitura separada. Relatórios e diagnósticos devem distinguir ausente de zero; diagnóstico existente com fixture RamSnapshot(totalBytes=1000, usagePercent=96) precisará de disponibilidade explícita quando migrado, preservando verificação CRITICAL. Não antecipar reestruturação do score ET-06 (AT-03/11/16/19).
- Ainda ET-01.03: isolar falhas recuperáveis dos coletores, propagar CancellationException e Error, separar bateria/térmica para que falha de uma não descarte a outra; preservar dados válidos sem emitir falso normal. Não capturar Throwable indiscriminadamente; não rotular toda falha como restrição. Definir teste de falha de um filho e cancelamento do pai com fonte injetável. Novas métricas específicas e limiares ficam nas ETs respectivas.
- Históricos ainda adicionam ram.usagePercent mesmo quando indisponível (e alternativas CPU); nenhum AT-18 resolvido. Evitar zero artificial e conexão fictícia entre lacunas; preparar teste determinístico com duas amostras RAM válidas (KernelXTestSuite 587–598), fixture ActivityManager controlada, além de ausência/pausa. Não enfraquecer teste original; segmentação temporal completa ET-01.05.
- ET-01.04: reutilizar MetricReading.Available.freshnessAt/currentValueAt/cached, não criar segunda lógica de validade; identidade + grandeza + fonte por amostra. Validar TTL com relógio monotônico, não renovar timestamps de volumes secundários ao ler /data; manter instante original, cache válido explícito, expirado indisponível para avaliação ao vivo. Preparar fixtures fronteira TTL e relógio regressivo (já verificadas em protótipo local), cache por identidade distinta e falha após cache. Cadências existentes 2s RAM detalhes, 1,2s núcleos, 4/10s disco, 3s térmica completa; são constantes legadas, não prova de TTL correto por fonte. Não inventar orçamentos/novas fontes. ET-01.05 depende de 03/04; 06 valida integração.


## Adendo operacional — monitoramento agendado e preparação na janela CI (06/12/2026)

O titular solicitou uso de recursos oficiais da OpenAI para monitoramento em background e paralelismo. Tarefa agendada "Monitor CI CL-CLEANER" criada e ativa, recorrência horária condicional, com consulta read-only ao GitHub da branch correcoes, comparação por SHA/run/attempt, alerta de conclusão/falha e preparação independente de testes. Não é monitoramento em tempo real; acesso ao GitHub pela primeira execução agendada ainda não comprovado. Consulta de fontes de eventos/webhooks retornou 404; não há gatilho de conclusão de Actions configurado. Não há ferramenta de delegação Codex Cloud/Work invocável nesta sessão; produto disponível separadamente conforme elegibilidade. A automação não modifica código, não dispara CI e não concorre com o integrador. Referências: https://help.openai.com/pt-br/articles/10291617-scheduled-tasks-in-chatgpt e https://help.openai.com/pt-br/articles/20001545-using-codex-cloud.

Trilha A: run [47636513484](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47636513484), SHA 82c00b681e153a9956c62e7ae7920ce15db647bd; última inspeção de jobs: testes unitários/lint, AAB descartável, inventário, alinhamento 16 KB, APK e compilação de instrumentação aprovados; emulador em andamento; não declarar SUCCESS integrado antes do resultado. ET-01.02 continua em validação; 1/44 passos fechados, 0/8 ETs e 0/25 ATs solucionados. ET-01.03/04 aguardam gate para integração técnica. Main e demais restrições preservadas.


## Estado operacional vigente — checkpoint ET-01.02 (06/12/2026)

Este bloco substitui **somente o estado operacional** dos registros abaixo; preservar histórico e demais regras. Titular autorizou prosseguir após diagnóstico. Main preservada em `db6a0784857b7627dc014c41d8546b8d577051fd`; correcoes é a frente ativa. ET-01.01 concluída (1/44 passos, 0/8 ETs, 0/25 ATs solucionados). Run [47631946741](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47631946741), SHA `78913511bb3bd66524ce948c304ccbc5c8f959d7`, SUCCESS: relatório HTML do artefato `conformidade-evidencias` ID 15980183802 inspecionado, 71 testes, 0 falhas, 0 ignorados; classe MetricReadingTest 6/6; lint 78 avisos, runtime 5/5 grupos e instrumentação de rede PASS. Evidência equivalente ao HEAD documental anterior c976928, não ao novo candidato. Não repetir testes da revisão anterior sem justificativa.

ET-01.02: novo commit [82c00b6](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/82c00b681e153a9956c62e7ae7920ce15db647bd) acrescenta identidade tipada de núcleo, volume e zona térmica a MetricReading, exige instância compatível em leituras disponíveis multivaloradas, permite identidade desconhecida na falha de descoberta, preserva identidade em cache e adiciona três testes JUnit (9 métodos definidos, ainda não confirmados para este SHA). Chaves opacas locais, sem caminhos brutos ou identificadores de dispositivo; obtenção estável por adaptadores permanece ET-02/03/04. Nenhum coletor/tela migrado, nenhuma métrica em execução corrigida. AT-02/18/20 em preparação e AT-24 transversal; AT-25 suspenso. Não há homologação física/formal, merge, release, nova permissão ou alteração de política.

Trilha A: [run 47636513484](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47636513484), push automático, head_sha `82c00b681e153a9956c62e7ae7920ce15db647bd`, estado IN_PROGRESS na consulta de checkpoint. Confirmar conclusão, jobs, relatórios de teste e árvore técnica antes de liberar ET-01.02. Não atribuir os 71 PASS anteriores ao novo SHA. Trilha B: preparação independente de ET-01.03/04 (inventário e critérios abaixo); implementação integrada dependente aguarda validação da ET-01.02. ET-01.05/06 ainda dependentes. Limite WIP 1 candidato + 1 lote independente. Não alegar trabalho em background. Consultar remoto no início de cada sessão; commits exclusivamente Markdown não acionam CI técnico.

### Preparação de ET-01.03/04 na janela de CI (não implementada)

- SystemTelemetryModels.kt 5–8, 157–169: acrescentar estado não avaliado/parcial e disponibilidade explícita, sem usar zero como sentinela. SystemTelemetryRepository.kt 117–199: isolar falha recuperável de cada subsistema, propagar CancellationException e evitar capturar Error como dado; bateria e térmica devem poder falhar independentemente. Avaliação 880–917: crítico conhecido prevalece, alerta conhecido preservado, nenhuma leitura válida = não avaliado, cobertura incompleta sem alerta = parcial; só declarar normalidade dos checks realmente disponíveis. Não criar limiares novos nem validar CPU global por fallback de grandeza diferente.
- RAM 208–292: distinguir sucesso ActivityManager (zero disponível válido) de fallback proc com chaves presentes/ausentes; não misturar total e disponível de fontes diferentes sem prova de equivalência. Storage 517–630: falha StatFs não vira 0 B; cache precisa manter instante original por leitura, não por publicação. TTL por fonte/escopo a definir a partir das cadências e constantes existentes, não inventar valores. Não corrigir fórmulas/topologia/identidades de adaptadores fora da ET responsável.
- Consumidores: Dashboard 75–78, 197–249, 329–358; RamScreen 65–89; StorageScreen 62–83; relatório 1156–1217; diagnósticos 919–1005; gráficos e histórico 173–180. Renderizar N/D neutro e não desenhar percentual fictício; manter fluxo e identidade visual. Diagnóstico/relatório devem pelo menos não repetir indisponibilidade como zero/PASS; reestruturação de scores permanece ET-06. Diagnósticos 379–383 tem barra artificial já registrada AT-11; evitar alteração ampla fora do escopo.
- Fixtures obrigatórias: estado inicial vazio; todos indisponíveis; parcial sem alerta; crítico + ausente; aviso + ausente; zero legítimo; erro isolado e cancelamento propagado; amostra nova, cache válido, limite exato TTL, relógio monotônico regressivo, falha após cache, fonte/instância distinta; UI inicial e relatório sem zeros artificiais. KernelXTestSuite 587–598 pressupõe duas amostras RAM por duas coletas: preservar a finalidade de teste de cache/atualização, revisar expectativa somente se ausência real precisar virar lacuna, sem enfraquecer cobertura. ExampleRobolectricTest 46–61 já exige diagnóstico RAM/disco UNAVAILABLE e RAM elevada CRITICAL. Manter regressões de pausa, navegação, backup, rede e nove rotas.
- Sequência após gate ET-01.02: ET-01.03 estados/coleta/consumidores, ET-01.04 validade/cache em arquivos coordenados por integrador único, CI do lote; durante CI preparar ET-01.05 (histórico e geração), sem integrar dependências até sucesso; ET-01.06 CI integrado e testes de precisão. Nenhuma execução dependente foi iniciada neste checkpoint.


## ET-01.01 — disparo automático confirmado (06/12/2026)

**ET-01.01 CONCLUÍDA quanto ao inventário inicial e à habilitação do CI.** O push de [`78913511bb3bd66524ce948c304ccbc5c8f959d7`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/78913511bb3bd66524ce948c304ccbc5c8f959d7) em correcoes disparou [run 47631946741](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47631946741), evento push, head_sha exatamente `78913511bb3bd66524ce948c304ccbc5c8f959d7`, job 146026278217. Última consulta: IN_PROGRESS, configuração do job, checkout, Java, Gradle, wrapper e geração de chaves descartáveis concluídos com success; testes unitários e lint em execução. Nenhuma conclusão final ainda. ET-01.02 em validação CI; ET-01.03–06 ainda pendentes, nenhuma correção funcional de AT homologada. Trilha A: candidato fixado no SHA acima e run identificado. Trilha B: preparar a migração dos estados e cache sem alterar o candidato em teste; verificar resultado antes de integrar mudanças dependentes. Novo commit exclusivamente documental não aciona outro run pelos paths existentes; a evidência permanece ligada ao SHA técnico testado, não ao HEAD documental. Conferir equivalência dos arquivos técnicos ao reutilizá-la. Estado anterior de bloqueio por ausência de gatilho superado; não confundir disparo confirmado com aprovação dos testes. Main, gh-pages e políticas preservadas.


## ET-01.01 — gatilho automático de CI autorizado (06/12/2026)

O titular autorizou expressamente ("Habilite.") a extensão do gatilho de push de `.github/workflows/conformidade.yml` à branch `correcoes`. Alteração exclusiva da lista de branches: `[docs/governanca-continuacao]` → `[docs/governanca-continuacao, correcoes]`. Permanecem intactos filtros de paths, workflow_dispatch, jobs, testes, permissões contents: read, cache-read-only, chaves descartáveis, timeout e verificações de conformidade; build.yml e demais workflows não alterados. A inclusão do próprio workflow nos filtros deve disparar o primeiro run neste commit; verificar run_id, head_sha e status reais após atualização do ref. Não presumir execução nem SUCCESS até conferência remota. Se somente documentos forem modificados, não haverá disparo automático pelos filtros existentes. ET-01.01: configuração implementada, confirmação de execução pendente. ET-01.02: contrato inicial e testes JUnit adicionados no commit `93c29ef85e785fce25eaf313317df6801f357d8c`; verificação focal anterior não equivale à validação integrada. Aguardar evidência do CI para liberar gate; ET-01.03–06 continuam conforme plano, podendo preparar trabalho independente autorizado durante CI. Não há nova correção funcional neste commit. Main e gh-pages preservadas; AT-25 e Google Play suspensos. Este registro substitui as instruções anteriores sobre ausência de gatilho automático, sem apagar histórico. A execução do CI continua no GitHub mesmo após a sessão, mas não significa desenvolvimento autônomo pelo assistente.


## ET-01 — início autorizado e checkpoint de execução (06/12/2026)

Titular autorizou iniciar ET-01 ("Vamos iniciar"). Branch correcoes, revisão anterior `e02ce3728424f2de6381aeaadcc4a0517cb33d1b`; main preservada em `db6a0784857b7627dc014c41d8546b8d577051fd`. ET-01.01: inventário inicial realizado, gate remoto ainda BLOQUEADO pela ausência de gatilho automático na branch e de ação de novo dispatch identificada; ajuste específico do workflow não autorizado separadamente, nenhuma mudança em Actions. ET-01.02: primeira implementação do contrato independente do Android em `app/src/main/java/com/example/data/model/MetricReading.kt` (blob `dd445f1b26b882cc15dc4bc3663e06c3ea63991c`), com grandeza, unidade, escopo, fonte permitida, disponibilidade, qualidade, tempo monotônico/civil, validade, cache e motivo tipado. 18 grandezas iniciais, Available/Missing, ausência sem substituto numérico, validação de fontes incompatíveis e valores inválidos; não implica migração de coletores ou correção funcional dos AT. A lista inicial é extensível: identidades de instâncias/volumes/sensores e política de TTL por fonte serão definidas na migração. CPU do processo representada no contrato como percentual normalizado 0–100; denominador a explicitar na ET-02, não confundir com carga global. Adaptadores Android ainda não migrados. `MetricReadingTest.kt` (blob `e22c3a122a65f170191f8f57607e232b71f0d90c`) contém seis testes JUnit de contrato, ainda não executados pelo Gradle. Compilação JVM isolada com Kotlin 1.9.0/JRE 21 e harness independente de seis grupos de checks executada localmente: 6 PASS (zero vs ausência, fontes CPU incompatíveis, validade e monotonicidade, valores inválidos, corrente com sinal/zero e fonte térmica distinta, estados inconsistentes). SHA do arquivo local conferido com blob remoto; não confundir checks do harness com execução dos seis JUnit, Gradle do projeto, Android ou CI completo. SDK Android/Gradle do projeto não disponíveis no ambiente local. ET-01.02 IMPLEMENTADO PARCIALMENTE / em validação focal; ET-01.03–06 PLANEJADOS. 0/44 passos fechados, 0/8 ETs concluídas; 0 AT resolvidos/homologados; AT-25 suspenso. Não declarar correção de métricas em execução antes de conectar os consumidores e validar.

Inventário ET-01.01: `SystemTelemetryRepository.collectSnapshot` (baseline 117–199) serializa coletas com Mutex e cria quatro async, mas a falha de filho pode cancelar outros. Coletores RAM 208–292, CPU 365–516, armazenamento 517–630, bateria 631–708, térmica 709–828, sistema 829–879; avaliação 880–917, diagnóstico 919–1065, benchmark 1067–1155, relatório 1156–1217. Modelos `SystemTelemetryModels.kt`: RAM/armazenamento iniciam em zero, overview 157–169 em OPTIMAL e históricos List<Float>. Consumidores: Dashboard (75–78 status; 197–249 RAM/CPU; 265–295 térmica/bateria; 329–353 armazenamento), RamScreen (47,98–102), CpuScreen (46,105), StorageScreen (44), BatteryScreen (41–42), AndroidSystemScreen (49,150), DiagnosticsScreen (292,381), TelemetryCharts (59,198), KernelCards (208). ViewModel: quatro caminhos de publicação (benchmark 83–90, refresh manual 110–117, polling 141–184, diagnóstico 207–225). ManualRefreshCoordinator já invalida token ao mudar contexto, BenchmarkCoordinator separa sucesso do refresh; preservar testes existentes e coordenar concorrência global ET-01.05, não pressupor falha reproduzida. A migração deve ser incremental: primeiro integrar estados sem falso ótimo e indisponibilidade nos consumidores, depois cache e séries/coleta concorrente, com testes por lote.

Trilha A: nenhum CI novo disparado; nenhum SUCCESS remoto para este candidato. Trilha B: contrato preparado/implementação inicial e validação focal. Solicitado monitoramento contínuo pelo titular como preferência; consulta a fontes de eventos da automação retornou 404, sem monitor em tempo real configurado. Automação periódica pode ser avaliada separadamente; não afirmar execução autônoma nem prometer continuidade entre mensagens. Próximo ato: autorizar extensão restrita do trigger de `conformidade.yml` à correcoes ou realizar dispatch manual do candidato; seguir ET-01.03 (estados e isolamento) e ET-01.04 (cache), após revisão do contrato; preservar gates. Este registro prevalece sobre estados PLANEJADOS anteriores apenas para ET-01.01/02. Nenhum merge, assinatura, publicação ou mudança de política. Os controles CL históricos e 2 suplementares permanecem separados.


## Finalidade universal e autoridade

Este é o documento mestre do CL-CLEANER, aplicável a qualquer frente: diagnóstico, correções, desenvolvimento, arquitetura, desempenho, UX, segurança, testes, documentação, conformidade e publicação. O repositório remoto e suas evidências verificáveis são a fonte de verdade; não utilizar memória de IA ou conversa antiga como substituto. Ler integralmente este documento e as referências operacionais pertinentes antes de executar. Se evidência, código e documentação divergirem, identificar a divergência, verificar o estado real e registrar a resolução; não presumir que instruções históricas sejam vigentes. Autorizações são específicas: planejamento não equivale a implementação, CI não equivale a homologação, merge não equivale a release.

## Estado operacional vigente — 06/12/2026

| Campo | Situação |
|---|---|
| Repositório | https://github.com/sistemacodigolucrativo/CL-Cleaner |
| Branch estável / referência consolidada | main |
| Baseline fixada da auditoria | `db6a0784857b7627dc014c41d8546b8d577051fd` |
| Branch de trabalho da frente ativa | correcoes |
| Registro da auditoria | `3cea4fd2c6ec5db5e015111226aaaf5943fe3f8a` |
| Frente ativa | Correção de confiabilidade de telemetria e funcionalidades |
| Inventário | AT-01 a AT-25: 12 altas, 13 médias; 24 técnicas planejadas, AT-25 adiado |
| Plano vigente | ET-01 em desenvolvimento; ET-02 a ET-08 PLANEJADOS; 0/44 passos fechados |
| Próxima atividade | ET-01.03/04 após revisão do contrato; verificar primeiro CI automático da ET-01.01 |
| Frente políticas / Google Play | Temporariamente suspensa; não iniciar |

Os SHAs acima são referências históricas, não presumir HEAD futuro. A `main` permanece baseline estável e fonte oficial da versão integrada; a branch `correcoes` é a fonte oficial da frente ativa e deve ser consultada e atualizada para todas as atividades autorizadas deste ciclo. Não trabalhar diretamente em main, docs/governanca-continuacao (histórico integrado) ou gh-pages; não sincronizar/mergear automaticamente. Se main avançar, reconciliar e pedir autorização antes de integração. Nenhum código foi alterado nesta fase documental. Preservar os 104 arquivos técnicos da baseline até a primeira implementação autorizada.

**Leia primeiro:** [39 — Auditoria técnica integral](docs/39%20-%20AUDITORIA%20TECNICA%20DE%20TELEMETRIA%20E%20FUNCIONALIDADES.md), [40 — Plano técnico de correções](docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md), [30 — Handoff](docs/30%20-%20HANDOFF%20DE%20DESENVOLVIMENTO.md), [20 — Progresso](docs/20%20-%20PROGRESSO%20DO%20PROJETO.md), [18 — Plano de implementação](docs/18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md), [21 — Backlog](docs/21%20-%20BACKLOG%20DE%20TAREFAS.md), [31 — Matriz de rastreabilidade](docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md), [16 — Testes](docs/16%20-%20TESTES%20E%20HOMOLOGA%C3%87%C3%83O.md). Depois 02–06, 09–10, 13–15, 17, 23–25, 28–29 conforme tarefa. A documentação de políticas 09/11/32/33/35 e evidências 34/37/38 permanece disponível, sem reabrir etapas concluídas.

## Procedimento obrigatório de início e encerramento

1. Identificar a solicitação e a frente ativa. Verificar branch, HEAD, status, remoto, alterações locais/remotas, regras de proteção, diff e autorizações. Se houver checkout, usar git status --short --branch, git rev-parse HEAD, git remote -v e fetch autorizado. Não sobrescrever terceiros.
2. Ler o prompt mestre, o handoff, plano, backlog, progresso, matriz e documentos pertinentes. Confrontar com código e evidências atuais; identificar testes anteriores, dependências, estados e bloqueios. Apresentar resumo técnico antes de alterar.
3. Para cada atividade, fixar escopo, ID, arquivos, riscos, critérios, testes e autorização. Trabalhar na branch da frente, preservar baseline e funcionalidades. Não remover operações válidas, não simular resultados e não ampliar permissões/dependências sem aprovação. Executar ET ou lote autorizado com múltiplas subtarefas coordenadas, usando a sobreposição segura de desenvolvimento e CI definida no doc 40, seção 9; não avançar dependentes sem gate. Autorizar lote de ETs paralelas quando cabível; um integrador para arquivos compartilhados. A autorização de planejamento não libera alteração técnica. Diagnóstico read-only não autoriza commit.
4. Executar somente etapa autorizada, com alterações mínimas e suficientes; validar fórmulas, fonte, estados, erros, compatibilidade, segurança e regressões. Registrar comandos/ambiente/SHA/resultados/limites. Testes históricos só reutilizar com equivalência técnica e critério; repetir se impactados ou justificável.
5. Atualizar documentação afetada (progresso, plano, backlog, histórico, funcionalidades, testes, problemas, débitos, ADRs, changelog, matriz, handoff e demais pertinentes); registrar solicitado, realizado, criados/modificados/removidos, testes, evidências, falhas, riscos, pendências, commits, homologação, próxima tarefa. Commit e verificação remota quando autorizados. Não depender da memória da IA. Encerrar informando resultado e aguardar orientação.
6. Não mergear, publicar, gerar chave definitiva/AAB oficial, alterar política pública ou acionar Console sem autorização expressa específica. Build/candidato de teste não é release. Se precisar mudar a frente, fechar/pausar status no repositório, preservar histórico, atualizar este ponto operacional e as referências; não apagar registros.

## Regras invioláveis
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

## Definition of Done
Escopo e critérios atendidos; testes executados e registrados; sem regressões conhecidas introduzidas; riscos/limites documentados; docs atualizados; rastreabilidade e versionamento. HOMOLOGADO exige aprovação e evidência. Estados: NÃO INICIADO; EM ANÁLISE; PLANEJADO; EM DESENVOLVIMENTO; IMPLEMENTADO; EM TESTES; AGUARDANDO HOMOLOGAÇÃO; HOMOLOGADO; BLOQUEADO; REPROVADO; CANCELADO.

## Regras específicas da frente ativa

- Protocolo de métricas: valor, unidade, origem, escopo, qualidade, disponibilidade, timestamp e validade distintos; zero não equivale a indisponível. Proibido apresentar frequência, carga média ou consumo próprio como CPU global; ausência de dados não significa normalidade. Diagnósticos, gráficos e benchmarks devem representar o que realmente foi medido. Nenhum mock, valor artificial, barra de progresso fictícia ou promessa de precisão não sustentada. Limitações Android são requisitos de representação fiel, não motivo para bypass.
- A auditoria (39) preserva diagnóstico histórico; plano (40) detalha todos os AT, ET, dependências, critérios e gates. Alterações futuras devem registrar evidência por AT e revisão. Testes de precisão desde ET-01; manter regressões e testes físicos dirigidos. Não declarar homologação com base em CI apenas.
- ET-01 primeiro; ET-02/03/04 coordenáveis após sua conclusão técnica; ET-05 depende de ET-02/04; ET-06 integra ET-02/03/04/05; ET-07 eficiência; ET-08 validação consolidada. Leia as dependências e critérios completos no doc 40.
- O workflow de conformidade da baseline não tem push automático para correcoes. Validar manualmente no ref correto via workflow_dispatch quando autorizado/disponível; conferir SHA e logs. Se não puder disparar, declarar bloqueio; não modificar workflow sem autorização. Workflow histórico C02-01 não serve para esta frente.
- Preservar API 24+, target 36, 9 rotas, preferências, backup manual, identidade visual, suporte, WhatsApp, links e licenças; não criar novas funções fora do escopo. Não adicionar permissões amplas, root, acessibilidade, backend ou dependências por conveniência.
- AT-25 (política de backup) fica bloqueado/adiado até retomada expressa. Pendências AJ-01 de homologação física e aceite da política, inspeção visual dos AJ-02/03/04, abertura real de links e Telegram quando fornecido permanecem documentadas; não distribuir com divergência de política. Os 47 controles anteriores (7 homologados históricos, 17 aguardando, 23 bloqueados) e 2 suplementares permanecem separados dos 25 AT. Reavaliar evidências dos afetados sem apagar histórico.
- Toda etapa deve ter teste de precisão, regressão, critérios objetivos, resultado confirmado e estado real; não inventar resultados de hardware, não repetir testes só por rotina. Autorizar merge futuro separadamente, não confundir com lançamento.

## Modelo operacional de execução — fluxo contínuo

O doc 40, seção 9, é a referência operacional vigente: 8 ETs, 44 passos numerados (ET-01.01 a ET-08.05 conforme a tabela), todos PLANEJADOS. O titular autorizou planejamento do paralelismo; executar uma ET/lote após autorização de início. Dentro do escopo autorizado, não pedir confirmação por subtarefa independente. Usar duas trilhas: uma revisão congelada em CI, um lote independente autorizado em preparação/desenvolvimento; um único integrador; sem avançar dependentes sem aprovação do gate. Registrar SHA, run_id/attempt, estado, arquivos, dependências e evidências; testar novamente revisão técnica integrada. Se o CI falhar, isolar falha, não promover alterações dependentes. Sem trabalho autônomo do assistente após encerrar sessão; somente jobs remotos disparados continuam; persistir checkpoint e retomar pela leitura do remoto. O workflow ainda não dispara automaticamente em correcoes e a integração atual não oferece disparo novo identificado: ET-01.01 deve tratar este pré-requisito, preferencialmente extensão restrita de trigger com autorização específica ou dispatch pelo titular. Nenhum workflow alterado neste planejamento. Nenhuma ET iniciada. AT-25 e Play permanecem suspensos.

## Histórico preservado e índice

O documento mestre anterior foi preservado integralmente, byte a byte, como [41 — Histórico do prompt de continuação](docs/41%20-%20HISTORICO%20DO%20PROMPT%20DE%20CONTINUACAO.md). Referência original permanente: [main @ db6a0784857b7627dc014c41d8546b8d577051fd](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md). O doc 41 contém decisões, registros, evidências, estados e instruções históricas anteriores; não executar comandos históricos como se fossem atuais. Outros documentos mantêm seções históricas. A nova orientação acima prevalece nesta branch. Nenhuma decisão anterior foi apagada; a frente de políticas está suspensa, não encerrada integralmente.

### Índice operacional permanente
- [2 — VISÃO GERAL DO PROJETO](docs/02%20-%20VIS%C3%83O%20GERAL%20DO%20PROJETO.md)
- [3 — ARQUITETURA TÉCNICA](docs/03%20-%20ARQUITETURA%20T%C3%89CNICA.md)
- [4 — MAPEAMENTO DE FUNCIONALIDADES](docs/04%20-%20MAPEAMENTO%20DE%20FUNCIONALIDADES.md)
- [5 — ESTRUTURA DE DIRETÓRIOS](docs/05%20-%20ESTRUTURA%20DE%20DIRET%C3%93RIOS.md)
- [6 — TECNOLOGIAS E DEPENDÊNCIAS](docs/06%20-%20TECNOLOGIAS%20E%20DEPEND%C3%8ANCIAS.md)
- [7 — AMBIENTE DE DESENVOLVIMENTO](docs/07%20-%20AMBIENTE%20DE%20DESENVOLVIMENTO.md)
- [8 — BUILD E COMPILAÇÃO](docs/08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md)
- [9 — SEGURANÇA E PRIVACIDADE](docs/09%20-%20SEGURAN%C3%87A%20E%20PRIVACIDADE.md)
- [10 — PERMISSÕES ANDROID](docs/10%20-%20PERMISS%C3%95ES%20ANDROID.md)
- [11 — CONFORMIDADE GOOGLE PLAY](docs/11%20-%20CONFORMIDADE%20GOOGLE%20PLAY.md)
- [12 — MONETIZAÇÃO E INTEGRAÇÕES](docs/12%20-%20MONETIZA%C3%87%C3%83O%20E%20INTEGRA%C3%87%C3%95ES.md)
- [13 — PADRÕES DE DESENVOLVIMENTO](docs/13%20-%20PADR%C3%95ES%20DE%20DESENVOLVIMENTO.md)
- [14 — REGRAS DE NEGÓCIO](docs/14%20-%20REGRAS%20DE%20NEG%C3%93CIO.md)
- [15 — INTERFACE E EXPERIÊNCIA DO USUÁRIO](docs/15%20-%20INTERFACE%20E%20EXPERI%C3%8ANCIA%20DO%20USU%C3%81RIO.md)
- [16 — TESTES E HOMOLOGAÇÃO](docs/16%20-%20TESTES%20E%20HOMOLOGA%C3%87%C3%83O.md)
- [17 — AUDITORIAS TÉCNICAS](docs/17%20-%20AUDITORIAS%20T%C3%89CNICAS.md)
- [18 — PLANO DE IMPLEMENTAÇÃO](docs/18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md)
- [19 — ROADMAP DE DESENVOLVIMENTO](docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md)
- [20 — PROGRESSO DO PROJETO](docs/20%20-%20PROGRESSO%20DO%20PROJETO.md)
- [21 — BACKLOG DE TAREFAS](docs/21%20-%20BACKLOG%20DE%20TAREFAS.md)
- [22 — HISTÓRICO DE IMPLEMENTAÇÕES](docs/22%20-%20HIST%C3%93RICO%20DE%20IMPLEMENTA%C3%87%C3%95ES.md)
- [23 — DECISÕES ARQUITETURAIS](docs/23%20-%20DECIS%C3%95ES%20ARQUITETURAIS.md)
- [24 — PROBLEMAS CONHECIDOS](docs/24%20-%20PROBLEMAS%20CONHECIDOS.md)
- [25 — DÉBITOS TÉCNICOS](docs/25%20-%20D%C3%89BITOS%20T%C3%89CNICOS.md)
- [26 — CHANGELOG](docs/26%20-%20CHANGELOG.md)
- [27 — VERSIONAMENTO E RELEASES](docs/27%20-%20VERSIONAMENTO%20E%20RELEASES.md)
- [28 — CI-CD E GITHUB ACTIONS](docs/28%20-%20CI-CD%20E%20GITHUB%20ACTIONS.md)
- [29 — RECUPERAÇÃO E ROLLBACK](docs/29%20-%20RECUPERA%C3%87%C3%83O%20E%20ROLLBACK.md)
- [30 — HANDOFF DE DESENVOLVIMENTO](docs/30%20-%20HANDOFF%20DE%20DESENVOLVIMENTO.md)
- [31 — MATRIZ DE RASTREABILIDADE](docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md)
- [32 — MINUTA DE POLÍTICA DE PRIVACIDADE](docs/32%20-%20MINUTA%20DE%20POL%C3%8DTICA%20DE%20PRIVACIDADE.md)
- [33 — CHECKLIST PLAY CONSOLE E EVIDÊNCIAS](docs/33%20-%20CHECKLIST%20PLAY%20CONSOLE%20E%20EVID%C3%8ANCIAS.md)
- [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](docs/34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md)
- [35 — REGISTRO DE DECISÕES E FICHA PRELIMINAR](docs/35%20-%20REGISTRO%20DE%20DECIS%C3%95ES%20E%20FICHA%20PRELIMINAR.md)
- [36 — SUPORTE LOCAL E COMUNIDADES OFICIAIS](docs/36%20-%20SUPORTE%20LOCAL%20E%20COMUNIDADES%20OFICIAIS.md)
- [37 — RELATÓRIO DE FECHAMENTO TÉCNICO DO CICLO 01](docs/37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md)
- [38 — ABERTURA DO CICLO 02](docs/38%20-%20ABERTURA%20DO%20CICLO%2002.md)
- [39 — AUDITORIA TÉCNICA DE TELEMETRIA E FUNCIONALIDADES](docs/39%20-%20AUDITORIA%20TECNICA%20DE%20TELEMETRIA%20E%20FUNCIONALIDADES.md)
- [40 — PLANO TÉCNICO DE CORREÇÕES](docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)
- [41 — HISTÓRICO DO PROMPT DE CONTINUAÇÃO](docs/41%20-%20HISTORICO%20DO%20PROMPT%20DE%20CONTINUACAO.md)

## Ponto exato de retomada — registro histórico superado

Planejamento documentado, nenhuma correção iniciada. Antes de qualquer nova sessão, consulte HEAD remoto de correcoes e main. Leia doc 39 e doc 40; retome ET-01 somente após autorização de início. Relate situação e aguarde comando; não reiniciar auditoria inteira sem razão, não implementar todas as etapas simultaneamente e não iniciar publicação. Atualizar este ponto ao concluir cada etapa autorizada.
