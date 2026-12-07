[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Roadmap](../docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

# Estado único de execução

## Corte de 07/12/2026 — ciclo 005

F01: ET-01.01–.04 com gate técnico aprovado; ET-01.05 integrada na revisão 062f7c3 e ET-01.06 em validação integrada no CI 52 (IN_PROGRESS (Executar candidato em emulador Android de 16 KB)). F01 não fechada. F02: L04/L05/L06 em preparação isolada, ainda sem liberação formal, nenhum critério aceito. F03–F04 dependentes. Progresso formal 4/44 (9,09%), 1/12 lotes, 0/4 fases. AT-25 suspenso.

## Ciclo PMCE 005 — integração F01 e preparação F02 — 07/12/2026

[CI 47871774357](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47871774357), revisão 88cdd85463445d227356c773e3f54fea7399f739, tentativa 2, job 146818104951, SUCCESS; logs confirmam os sete grupos runtime PASS, inclusive pausa/retorno de telemetria, e 12 requisições sintéticas PASS. Testes unitários, lint e build aprovados. ET-01.04: gate anterior satisfeito, aceite técnico de validade com base nessas evidências; sem homologação física. CPU indisponível no emulador não comprova leitura numérica real; fixture de CPU numérica incluída no candidato integrado.

[Commit 062f7c3](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/062f7c3bec5e378811207276a683a9e59a209956) promoveu exatamente os 22 arquivos técnicos de wip/f01-candidato @ 5fe42f232626ff41321ee3b9f759e5fdcfd43d75 sobre HEAD documental c84a4a6, sem reverter documentação. ET-01.05 integrada em correcoes, sem aceite final; ET-01.06 gate [CI 47877465026](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47877465026), job 146832916169, última consulta: IN_PROGRESS (Executar candidato em emulador Android de 16 KB). Testes unitários e lint, AAB e inventário de candidato aprovados na consulta anterior; verificar logs e artefatos finais do SHA exato antes de fechar F01. Main não alterada.

**F02 — preparação independente autorizada, sem integração até aceite F01:**

- L04 / ET-02.01–.03: [wip/f02-cpu](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/f02-cpu), commit a0b40b30b9615c0500da3e72fe592afcf273b711. CpuMeasurementPolicy.kt blob 326ddc4235ad27c5987a24783add183b8a7d9b25. Oito grupos de checks JVM PASS e oito testes JUnit preparados: contadores de convidados sem dupla contagem, zero real, primeira amostra/reinício/sem delta, formato inválido, overflow, load average sem conversão em percentual, capacidade do processo com denominador, cpulist não contígua e estado online desconhecido. Coletor atual ainda mistura fallbacks e presume online; integrar rollback de estado, UI, histórico, diagnósticos e relatório no próximo ciclo autorizado.
- L05 / ET-03.01–.05: [wip/f02-termica-bateria](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/f02-termica-bateria), commit 319a00bb5312ff5f004a025de970ec67bcc18faa. ThermalBatteryPolicy.kt blob 699e67d8f916de4d2bc8f398d029c016beca364b. Seis grupos de checks JVM PASS e seis testes JUnit preparados: conversão por fonte (milésimos para sysfs e décimos para broadcast), nível inválido, corrente com sinal e zero, estados oficiais 0–6, headroom, identidade por índice. Integração futura deve definir limites plausíveis por fonte, preservar estado crítico oficial, diferenciar sensor/bateria e testar cache e API guards. Referências: https://docs.kernel.org/driver-api/thermal/sysfs-api.html ; https://developer.android.com/reference/android/os/BatteryManager ; https://developer.android.com/reference/android/os/PowerManager .
- L06 / ET-04.01–.04: [wip/f02-memoria-volumes-gpu](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/f02-memoria-volumes-gpu), commit acb82507b3efc3d39b5e943cb75e934758ebfe6b. CapacityAndVisibilityPolicy.kt blob 6c60417e2ea7c93bcd9745fd7a28c39c6e0320b4. Cinco grupos de checks JVM PASS e cinco testes JUnit preparados: capacidade RAM do OS, PSS sob restrição de UID/acesso, distinção de espaço livre/reservado/disponível ao app, deduplicação somente por identidade comprovada (não por tamanho), evidência de renderer EGL sem promessa de aceleração física. Integrar identificação real do filesystem e revalidação de montagem, PSS e retentativa de EGL. Referências: https://developer.android.com/reference/android/app/ActivityManager ; https://developer.android.com/reference/android/os/StatFs .

Em todos os módulos WIP, blob local conferido por git hash-object, compilação Kotlin/JVM e harness determinístico com kotlinc <fonte>.kt Check.kt -include-runtime -d checks.jar && java -jar checks.jar. 19/19 grupos PASS, 19 métodos JUnit preparados (não executados via Gradle); sem compilação Android dos módulos F02 e sem integração aos consumidores. Nenhum critério F02 fechado. SDK/Gradle Android local indisponível. Preservar branches auxiliares e integrar seletivamente sem sobrescrever arquivos compartilhados.

Retomada: conferir CI 52 e artefato exato; se todos os gates passarem, fechar ET-01.05/06, L02/L03/F01, atualizar contagem e liberar L04–L06. Integrar os módulos F02 em lotes coordenados, revisar fixtures, estados tipados, cache/rollback e consumidores; não contabilizar preparações como conclusões. Não alterar main, publicar ou avançar AT-25.

Verificação final PMCE: gate .04 superado, candidato .05 integrado e CI .06 iniciado; trabalho independente nas três frentes F02 antecipado com testes e evidências. A promoção de mudanças F02 depende do gate de F01; sem SDK/Gradle local para substituí-lo. Não declarar fechamento antes de aprovação e inspeção da revisão integrada. Nenhuma mudança em produção.

---

## Corte de 07/12/2026 — ciclo 004

Progresso formal permanece 3/44 (6,82%), 1/12 lotes, 0/4 fases. F01: .01–.03 concluídas; .04 integrada em correcoes (88cdd85), gate CI 51 tentativa 2 IN_PROGRESS (Executar candidato em emulador Android de 16 KB); .05 candidato WIP atualizado em `5fe42f232626ff41321ee3b9f759e5fdcfd43d75`, sem CI Android; .06 depende de integração e gate. F02–F04 não liberadas. AT-25 suspenso.

## Ciclo PMCE 004 — fechamento F01 — 07/12/2026

Candidato WIP atualizado: [5fe42f2](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/5fe42f232626ff41321ee3b9f759e5fdcfd43d75), branch wip/f01-candidato, 22 arquivos em relação a 88cdd85. Revisão: falhas de coleta periódica/manual ou refresh pós-benchmark de gerações supersedidas não podem invalidar uma operação nova; somente o token vigente pode publicar falha de polling e pausar. Três testes JUnit adicionais preparados (cancelamento não cooperativo com gate compartilhado, falha manual atrasada, falha de refresh pós-benchmark atrasada), total 22 testes novos propostos no candidato; ainda não executados pelo Gradle.

Validação local JVM executada neste ciclo com código real de SystemTelemetryModels, MetricReading, HealthCoverage, TelemetryCachePolicy, SnapshotFreshness, TemporalHistory, HistoryChartProjection, MetricHistoryAdapter, SnapshotHistoryCoordinator, SnapshotPublicationGate, ManualRefreshCoordinator e BenchmarkCoordinator. Hash Git de cada um conferido contra blob remoto. Apenas anotação Compose @Immutable substituída e declaração BenchmarkUiState reproduzida do ViewModel; fontes/coletas de teste determinísticas. Doze checks PASS: zero e CPU numérica, pausa, ausência, origem/grandeza, TTL térmico independente, expiração exata, prioridade do gate, inversão de quatro produtores, retorno cancelado sem afetar token novo, benchmark em background, falhas tardias de manual e refresh pós-benchmark. Coordenadores finais: blobs 968472d06c95eea9be75fca115735dfd0902a44b e 37676612165c8c985e44f6040adbe0efd36b8c7a. Comandos: kotlinc *.kt -cp kotlinx-coroutines-core-jvm.jar -include-runtime -d concurrency.jar; java -cp concurrency.jar:kotlinx-coroutines-core-jvm.jar ConcurrencyCheckKt; idem IntegratedCheckKt. Harness local /tmp/f01-real-004; não confundir com execução Android, Compose, JUnit ou validação física. O ViewModel e a interface não foram compilados neste ambiente.

[CI 47871774357](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47871774357), SHA 88cdd85463445d227356c773e3f54fea7399f739, tentativa 2, job 146818104951, última consulta: IN_PROGRESS (Executar candidato em emulador Android de 16 KB). Não inferir aceite sem logs/artefatos. Aguardar gate .04; então transferir somente blobs do candidato atualizado sobre HEAD vigente da correcoes, testar CI do SHA integrado e fechar .05/.06 se evidências suficientes. Comparação confirma que diferença do HEAD oficial em relação a 88cdd85 é documental. Sem liberação de F02, sem alteração de main/publicação.

Verificação de continuidade: atividades independentes executadas (revisão e correção de concorrência, testes com modelos reais). Integração depende da evidência externa conforme PMCE; não promover WIP sem gate. Ambiente local sem SDK/Gradle, Git direto falhou por DNS. Nenhum critério formal novo fechado. Preservar candidato e evidências; reavaliar a fila a cada resultado do CI.

---

## Corte de 07/12/2026 — ciclo 003

Última revisão com CI integrado aprovado: b4d9965, run 47867663829 tentativa 2 SUCCESS. Revisão oficial de produto: `88cdd85463445d227356c773e3f54fea7399f739`, run 47871774357 tentativa 1 bloqueada no emulador por ANR externo; tentativa 2 IN_PROGRESS (Preparar APK Release para homologação física). Candidato F01 integrado em WIP: `8882bb9978e9a06960d27f977abd32bc711c0c4f` (sem CI Android).

| Escopo | Estado |
|---|---|
| F01 / L01 | ET-01.01–.03 fechadas conforme estado anterior. |
| F01 / L02 | .04 integrada em correcoes, aceite pendente de runtime; .05 integração proposta no candidato isolado, sem CI. |
| F01 / L03 | .06 aguarda gate integrado. |
| F02–F04 | Dependências não satisfeitas. |
| Achados | 0/25 encerrados; AT-24 transversal, AT-25 suspenso. |

Progresso formal permanece 3/44 (6,82%), 1/12 lotes, 0/4 fases. Sem homologação física/formal ou release. Não contar trabalho WIP como fechado.

## Ciclo PMCE 003 — F01 / L02-L03 — 07/12/2026

- [Run 47867663829](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47867663829), SHA b4d996502f610490e00ca3195ba7c68444c19aba, tentativa 2, job 146803560800: SUCCESS. Artefato 16083283166 baixado e inspecionado: 115 unitários, 0 falhas/ignorados, 7/7 grupos runtime PASS e 12 requisições sintéticas PASS (logs). APK candidato 16081929716. Fixture de bateria e RAM observadas, porém CPU já constava "Não disponível" antes da pausa; não atribuir ao emulador teste de expiração de CPU numérica.
- [Commit 88cdd85](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/88cdd85463445d227356c773e3f54fea7399f739), 5 arquivos: integrar a preparação .04, marcar data/natureza histórica de diagnóstico e benchmark e agendar também TTL de 3 s do fallback térmico de bateria. [Run 47871774357](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47871774357), tentativa 1, job 146812863343: 119 unitários, 0 falhas/ignorados; lint, build, 16 KB e rede sintética PASS, runtime FAILURE na inicialização. Artefato 16084515647 inspecionado: XMLs 013–015 mostram diálogo "Pixel Launcher isn't responding", pacote android; MainActivity do CL-Cleaner retomada em dumpsys, nenhum crash registrado no artefato. Os demais grupos ficaram BLOCKED; não inferir aceite. Retry do mesmo SHA solicitado com sucesso, job 146818104951, tentativa 2, última consulta IN_PROGRESS (Preparar APK Release para homologação física).

[Candidato isolado wip/f01-candidato](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/wip/f01-candidato), SHA `8882bb9978e9a06960d27f977abd32bc711c0c4f`, filho direto de `88cdd85463445d227356c773e3f54fea7399f739`, 22 arquivos. Integração proposta: coleta aceita alimenta histórico RAM identificado (ActivityManager ou /proc/meminfo) e CPU global exclusivamente /proc/stat, lacunas por ausência, pausa e mudança de contexto/fonte, tempo original, máximo 48 eventos por série, gráficos segmentados em quatro consumidores com rótulo histórico e não "Atual". Gate único para quatro produtores, tokens liberados em finally, polling não supersede coleta explícita; resultados de benchmark preservados. Inclui 19 testes JUnit/Robolectric propostos (4 histórico, 1 adaptador, 3 projeção, 6 gate, 3 coordenador, 2 UI). Teste UI de CPU numérica por fixture, não medição física. Teste de lançamento mantém o gate e recupera uma única vez apenas diálogo externo de Pixel Launcher explicitamente identificado, se app retomado e sem ANR/crash registrado do app; não altera workflow ou seus gatilhos. Código reconciliado com ET-01.04 sem merge de branches antigas. Testes locais executados neste ciclo: Kotlin/JVM, gate (blob 5f17785f2831a251983c1ecab30e2c0af6ce6b0e), histórico (35e7797720912f96214999ab307a2dbee2983580), projeção (6ff3cf227f5f6ec314a83c75e4652af287d74129) e coordenador (c8def6619182e946ee0a5ea1d9b9049c09d8111d); hashes exatos comparados, harness PASS; projeção/coordenador exercitados com modelos e adaptador de validade substitutos, sem Android/Compose/JUnit. Nenhuma aprovação integrada atribuída ao candidato.

Conferir tentativa 2 do CI 47871774357 (mesmo SHA), artefatos e cobertura. Após gate .04, rever diff e transferir os blobs do candidato `8882bb9978e9a06960d27f977abd32bc711c0c4f` sobre o HEAD atual de correcoes, preservando documentação e demais alterações; nunca mover ref para trás nem usar merge indiscriminado. CI da revisão integrada obrigatório; conferir cenários de concorrência, cancelamento, lacunas e UI (inclusive CPU numérica), diagnóstico/relatório, regressão das nove rotas, relatório unitário, lint, runtime e artefatos. Fechar .04/.05/.06 e L02/L03/F01 somente com evidência suficiente. ET-02/03/04 não liberadas.

Verificação de continuidade PMCE: trabalho .04 integrado; alternativas independentes de .05 e testes .06 preparadas; sem lote adicional liberado; CI Android necessário antes da promoção; ambiente local sem SDK/Gradle e Git remoto direto sem DNS, harness JVM executado. Candidato preservado, não perder o trabalho; sem alterações de main/produção. Não registrar .04 ou F01 concluída enquanto o gate estiver pendente. Decisão de manter candidato isolado e correção do teste externo limitada ao laboratório, sem reduzir o gate.

---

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
| 003 · 07/12/2026 · fechamento F01 | 0 | 2 (ET-01.04/05) | 0 | 1 (F01) | CI 51 tentativa 1 bloqueada por ANR externo; tentativa 2 IN_PROGRESS (Preparar APK Release para homologação física); sem SDK/Gradle local | 0 | Candidato integrado isolado; gate Android pendente | Conferir run 47871774357; revisar e integrar wip/f01-candidato, CI do SHA integrado e fechar ET-01.06 |
| 004 · 07/12/2026 · fechamento F01 | 0 | 1 (ET-01.05; gate .04/.06 pendente) | 0 | 1 (F01) | CI 51 tentativa 2 IN_PROGRESS (Executar candidato em emulador Android de 16 KB); sem SDK/Gradle local | 0 | Validação JVM real ampliada; candidato WIP protegido; gate externo pendente | Conferir CI 51; integrar 5fe42f2 após gate .04; executar CI integrado e fechar F01 |
| 005 · 07/12/2026 · F01 integração e preparação F02 | 1 (ET-01.04) | 14 (ET-01.05/06; ET-02.01–.03, ET-03.01–.05, ET-04.01–.04 em preparação) | 0 | 2 (F01/F02) | CI 52 IN_PROGRESS (Executar candidato em emulador Android de 16 KB) | 0 | Integração F01 e módulos F02 preservados | Conferir CI 52; liberar F02 só após aceite F01 |

Informar quantidade e IDs distintos quando aplicável. Contar apenas avanços do ciclo. Uma ET trabalhada que termina aberta entra em parciais, uma fechada entra apenas em concluídas. Registrar reaberturas no estado. Fase percorrida exige trabalho efetivo e pode continuar aberta. Identificar bloqueio e condição de liberação. Contar pedidos de decisão ou ação humana, excluindo informes. Vincular provas já registradas.

Comparar ciclos de escopo e risco semelhantes. Investigar esperas recorrentes, reaberturas e intervenções evitáveis para ajustar a fila e a automação. Evitar cotas. Volume de commits, arquivos ou linhas isoladamente não mede produtividade.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/20%20-%20PROGRESSO%20DO%20PROJETO.md).

[Arquivo da transição](../docs/historico/20%20-%20PROGRESSO%20DO%20PROJETO.md). Para navegar pelos links originais use a versão anterior acima.
