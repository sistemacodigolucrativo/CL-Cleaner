[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Roadmap](../docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

# Estado único de execução

## Corte de 07/12/2026 — ciclo 002

Última revisão de produto comprovada: `6e3bbdd`, CI 47859798487 SUCCESS. Última revisão de testes em correcoes: `b4d996502f610490e00ca3195ba7c68444c19aba`, CI 47867663829 tentativa 1 FAILURE por hierarquia UI indisponível, retry tentativa 2 em andamento no emulador. Sem homologação física ou aceite formal.

| Escopo | Estado |
|---|---|
| F01 / L01 | ET-01.01 a .03 concluídas na base transversal. |
| F01 / L02 | ET-01.04 parcial; validade geral publicada, testes específicos em CI; preparo adicional de consumidores isolado. ET-01.05 em preparação isolada, não integrada. |
| L03 e F02–F04 | Sem fechamento; dependências não satisfeitas. |
| Achados | 0/25 encerrados; AT-24 transversal, AT-25 suspenso. |

Total fechado de 3/44 critérios (6,82%), 1/12 lotes e 0/4 fases, sem novo fechamento neste ciclo. Contagem sem ponderação de esforço.

## Ciclo PMCE 002 — F01 / L02 — 07/12/2026

- Revisão de produto `6e3bbdde425843cc19f96e88b8c2481ca021f629`: [run 47859798487](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47859798487) SUCCESS; job 146770506117, unitários/lint/build/16 KB e 6 grupos de runtime PASS (incluindo armazenamento em pausa), rede sintética 12 requisições PASS. Artefatos 16079647411 (evidências) e 16078481080 (APK candidato); logs consultados, XML individual não inspecionado neste ciclo. Sem aceite físico/formal.
- Revisão de testes `b4d996502f610490e00ca3195ba7c68444c19aba`: [run 47867663829](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47867663829), tentativa 1, job 146798265899: FAILURE no teste inicial `install_launch_16kb` por `UI hierarchy unavailable`. Build, lint, 16 KB e rede sintética PASS; novo cenário não executado. Artefatos 16082282103 e 16082580280. Causa raiz não comprovada. Retry do mesmo SHA solicitado com sucesso, tentativa 2, job 146803560800; IN_PROGRESS, etapa de emulador; logs finais ainda indisponíveis. Não repetir indefinidamente nem mascarar falhas.

**Preparação isolada:**

- [wip/et01-04-consumidores](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/et01-04-consumidores), SHA `123aaf12d40ac16a0c0dfc84b2966eefd345bf1e`: três testes Robolectric propostos para diagnóstico/relatório em validade e expirados e marcação histórica; identificação da data da última execução de diagnóstico e benchmark na UI e exportação. Não integrado em correcoes, sem compilação Android.
- [wip/et01-05-historico](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/et01-05-historico), SHA `93867aeb3a5a7c5b23049a62ed42fc5771d7d0`: histórico limitado, amostra original, lacunas, cache, regressão de relógio, identidade tipada e projeção por tempo; gate reaproveitado de wip/et01-05-publicacao e ligação proposta no ViewModel/ManualRefreshCoordinator/BenchmarkCoordinator. 13 testes JUnit propostos (4 histórico, 5 gate, 1 adaptador, 3 projeção). Kotlin/JVM 1.9.0: harness isolado PASS para histórico (9 comportamentos), adaptador (contrato MetricReading com blob remoto conferido), projeção (tempo/lacunas/identidade) e gate (inversão/cancelamento); coordenadores reais compilados e exercitados com modelos substitutos, hashes Git conferidos. Não equivale a compilação Android ou execução JUnit/Compose. Histórico ainda desconectado dos coletores e gráficos. Integração depende do gate .04, revisar sem merge indiscriminado.

Retomada: verificar resultado e logs da tentativa 2 do run 47867663829; distinguir falha de infraestrutura de falha do produto ou fixture. Após análise, revisar diff da preparação .04 e integrar apenas o escopo necessário à correcoes com CI do SHA novo; provar validade por origem/consumidor, navegação, pausa, erro/cancelamento, diagnóstico e relatório. Só então integrar .05: identidade de origem real de RAM e grandeza de CPU sem classificar fallbacks como uso global; alimentar histórico de snapshots aceitos, marcar pausa/contexto, integrar os gráficos com segmentos e eixo monotônico, testar concorrência e cancelamento real do ViewModel. .06 exige gate integrado. L04–L06 não liberados.

Aplicar [PMCE · documento 18](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md#pmce). Verificação final: trabalho autorizado dependente aguarda CI; alternativas independentes executadas e preservadas; nenhuma fase ou lote adicional liberado; antecipados fixtures, histórico, projeção, gate e consumidores; ambiente local sem SDK/Gradle, DNS Git indisponível, CI remoto ainda sem evidência final e sem acesso aos arquivos temporários da outra sessão. Não promover preparações sem teste Android. A decisão de isolamento preserva as dependências e evita CI concorrente redundante.

## Ciclos PMCE

Contagem iniciada na adoção, sem reconstruir ciclos anteriores. O total é o número de IDs distintos na tabela. Acrescentar uma linha por ciclo, consolidando atualizações intermediárias no mesmo ID. Separar ciclos documentais dos de desenvolvimento nas comparações.

| ID, data e escopo | ET concluídas | ET parciais | Lotes fechados | Fases trabalhadas | Bloqueios | Intervenções solicitadas | Encerramento | Retomada |
|---|---|---|---|---|---|---|---|---|
| 001 · 07/12/2026 · documentação PMCE | 0 | 0 | 0 | 0 | Nenhum no escopo | 0 | Escopo documental atendido | F01 / L02 / ET-01.04, conferir diferenças e validade por consumidor |
| 002 · 07/12/2026 · desenvolvimento F01/L02 | 0 | 2 (ET-01.04; ET-01.05 preparo isolado) | 0 | 1 (F01) | CI tentativa 1 falhou; tentativa 2 em andamento; SDK/Gradle local indisponível | 0 | Gate externo pendente; preparação independente preservada | Conferir run 47867663829, revisar wip/et01-04-consumidores, depois ET-01.05/06 |

Informar quantidade e IDs distintos quando aplicável. Contar apenas avanços do ciclo. Uma ET trabalhada que termina aberta entra em parciais, uma fechada entra apenas em concluídas. Registrar reaberturas no estado. Fase percorrida exige trabalho efetivo e pode continuar aberta. Identificar bloqueio e condição de liberação. Contar pedidos de decisão ou ação humana, excluindo informes. Vincular provas já registradas.

Comparar ciclos de escopo e risco semelhantes. Investigar esperas recorrentes, reaberturas e intervenções evitáveis para ajustar a fila e a automação. Evitar cotas. Volume de commits, arquivos ou linhas isoladamente não mede produtividade.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/20%20-%20PROGRESSO%20DO%20PROJETO.md).

[Arquivo da transição](../docs/historico/20%20-%20PROGRESSO%20DO%20PROJETO.md). Para navegar pelos links originais use a versão anterior acima.
