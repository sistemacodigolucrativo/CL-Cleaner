# 40 — Plano técnico de correções do CL-CLEANER

**Data:** 06/12/2026. **Frente:** correção de confiabilidade da telemetria e funcionalidades. **Branch de trabalho:** `correcoes`.  
**Baseline estável:** [main @ db6a0784857b7627dc014c41d8546b8d577051fd](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/db6a0784857b7627dc014c41d8546b8d577051fd).  
**Auditoria integral:** [39 — Auditoria técnica](39%20-%20AUDITORIA%20TECNICA%20DE%20TELEMETRIA%20E%20FUNCIONALIDADES.md), registrada em [3cea4fd2c6ec5db5e015111226aaaf5943fe3f8a](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/3cea4fd2c6ec5db5e015111226aaaf5943fe3f8a), blob `a4135f89e17d6e020de377785dcfff3dc333c56a`.  
**Autorização:** titular determinou criar plano técnico e atualizar continuidade para correções que serão executadas. Planejamento e preparação documental autorizados; código ainda não alterado. A execução inicia pela ET-01 após comando de início; cada etapa e mudança material fora do escopo requer autorização conforme prompt mestre. Não interpretar plano como homologação nem como autorização de merge/publicação.

## 1. Objetivo, limites e prioridades

Resolver os 24 achados técnicos AT-01 a AT-24, com 8 etapas. AT-25 (política de backup) preservado e suspenso, não resolvido por esta frente. Total auditado 25: 12 altas, 13 médias, 0 críticas, 0 baixas; 11 altas e 13 médias no escopo técnico. A auditoria de base é imutável; corrigir diagnósticos eventualmente refutados por nova evidência mediante adendo rastreável, nunca reescrever achado histórico. Números AT e ET não se confundem com 47 controles CL originais nem suplementares S01/S02. Preservar seus estados históricos (7 homologados, 17 aguardando homologação, 23 bloqueados; dois suplementares separados); reavaliar apenas critérios afetados, registrar evidência sem apagar aceites anteriores.

Prioridade: integridade da informação antes de aparência, rapidez e novas funções. Zero real ≠ desconhecido. Valores calculados devem manter significado da grandeza. Não inventar números, estados, score ou alegações de medição. Não obter acesso privilegiado via root, ADB no app, acessibilidade, permissões amplas, APIs ocultas ou bypass. Não acrescentar SDKs, permissões, backend ou dependências sem necessidade demonstrada e aprovação. Manter minSdk 24, target 36, 9 rotas, identidade AJ-02/03/04, backup AJ-01, link WhatsApp, suporte, preferências, relatórios e funções anteriores. Nenhum release, Play Console, chave definitiva, publicação da política ou merge autorizado por este plano. Não distribuir candidato divergente da política vigente.

## 2. Arquitetura-alvo (proposta operacional para ET-01)

Separar aquisição (API pública, arquivo legível, fonte ausente), normalização, cálculo, cache, avaliação e apresentação. Introduzir contrato tipado de métricas sem forçar refatoração ampla antes de analisar código. Definir dimensões independentes: valor/unidade/grandeza (CPU global ≠ frequência ≠ processo), fonte e escopo (global, próprio processo, partição, sensor), qualidade (medida, derivada, estimada), disponibilidade (coletando, disponível, não suportado, restrição comprovada, erro), idade/validade (fresco, cache válido, desatualizado) e motivo sanitizado. Capturar instante monotônico para idade e delta, horário civil para relatórios; não considerar timestamp de publicação global como instante de todos os sensores. Definir política de validade por fonte; cache preserva instante original. Estimativa somente quando representa a mesma grandeza e metodologia explícita, nunca trocar grandeza. Estados desconhecidos sem número: evitar 0, true, 100 e N/D convertido em normal. Não criar valor fictício para manter layout. Validar finitude, intervalo e unidade antes de cálculo. Registrar restrição apenas com evidência; erro não deve ser chamado automaticamente SELinux.

Proposta de interfaces (a detalhar após leitura do código e autorização ET-01): adaptadores injetáveis para coletores, relógio e sistema de arquivos; resultados imutáveis; uma publicação coerente por geração/escopo com cancelamento cooperativo; amostras temporais com lacunas e origem. Separar diagnóstico de coleta, gravidade de cobertura, benchmark de telemetria periódica. Evitar exceções genéricas engolidas e não capturar CancellationException como erro. Manter UX de pausa, refresh explícito e modo estático, indicando dados antigos e erro. Expor origem/horário no detalhe, relatórios e estados acessíveis, não lotar dashboard. Adaptar incrementalmente os consumidores, preservar assinatura/compatibilidade interna onde viável; não manter semântica falsa por compatibilidade. As classes concretas e nomes poderão ser definidos em ET-01, com justificativa e testes; este plano não afirma que já existem.

## 3. Sequência, dependências e estados

| Etapa | Achados primários | Dependência | Estado inicial |
|---|---|---|---|
| ET-01 | AT-02, AT-18, AT-20 | Baseline e autorização da etapa | PLANEJADO |
| ET-02 | AT-01, AT-13 | ET-01 | PLANEJADO |
| ET-03 | AT-04, AT-05, AT-06, AT-07, AT-15 | ET-01 | PLANEJADO |
| ET-04 | AT-12, AT-14, AT-17 | ET-01 | PLANEJADO |
| ET-05 | AT-08, AT-09, AT-10 | ET-01, ET-02, ET-04 | PLANEJADO |
| ET-06 | AT-03, AT-11, AT-16, AT-19 | ET-02, ET-03, ET-04, ET-05 | PLANEJADO |
| ET-07 | AT-21, AT-22, AT-23 | ET-06 | PLANEJADO |
| ET-08 | AT-24 (transversal desde ET-01) | ET-01 a ET-07 | PLANEJADO |
| Frente de políticas | AT-25 | Retomada expressa pelo titular | BLOQUEADO — adiado |

ET-02/03/04 podem ser feitos em paralelo após aceite técnico da fundação, desde que alterações em SystemTelemetryRepository, modelos e testes compartilhados sejam coordenadas por contrato e revisão única; não permitir sobrescritas de trabalho concorrente. ET-05 exige CPU/RAM/disco estabilizados; ET-06 integra todos os consumidores; ET-07 consolida eficiência e ferramentas complementares; ET-08 valida o conjunto. AT-24 é transversal: testes novos por etapa e homologação integrada ao final. Estados por achado e etapa são independentes; planejar não equivale a implementar.

```mermaid
flowchart TD
    A[ET-01 Contrato e estado] --> B[ET-02 CPU]
    A --> C[ET-03 Termica e bateria]
    A --> D[ET-04 RAM armazenamento GPU]
    B --> E[ET-05 Benchmarks]
    D --> E
    B --> F[ET-06 Diagnosticos interface]
    C --> F
    D --> F
    E --> F
    F --> G[ET-07 Eficiencia e ferramentas]
    G --> H[ET-08 Validacao consolidada]
```

## 4. Pacotes de implementação

### ET-01 — Fundação da telemetria (P0)

Entrada: SHA remoto real e árvore comparada com baseline; ler docs 39/40 e fontes citadas; registrar autorização e inventário dos consumidores, testes existentes e ambiente disponível. Preparar fixtures determinísticas, abstrações mínimas para API/arquivo/relógio. Executar primeiro correção de estado inicial/ausente no modelo, avaliação e todas as telas afetadas, sem esperar ET-06; preservar alertas críticos conhecidos. Modelar estados de erro por subsistema, cache/idade, publicação coerente e histórico temporal. Verificar cancelamento, concorrência, navegação e pausa. Arquivos-alvo: SystemTelemetryModels, SystemTelemetryRepository, KernelXViewModel, ManualRefreshCoordinator, BenchmarkCoordinator, DashboardScreen, RamScreen, StorageScreen, CpuScreen, BatteryScreen, AndroidSystemScreen, TelemetryCharts, KernelCards, testes pertinentes. O escopo concreto será limitado pelo diff justificado. Nenhum score artificial novo. Se alterar consumidor compartilhado, manter funcionamento com contratos transicionais explícitos.
Saída: testes de zero/ausência/estado parcial/crítico, erro por fonte, TTL, mudança de fonte, timestamps, concorrência e compatibilidade das nove rotas. Gate técnico antes de paralelizar. Risco: regressão de UI e modelos, amostras duplicadas, pausa; mitigação por migração por consumidores e testes de navegação/relatório.

### ET-02 — CPU (P1)

Substituir a cascata de métricas incompatíveis por resultados separados. Verificar delta /proc/stat, contadores monotônicos/overflow, iowait/guest conforme formato; primeira amostra não tem delta, não gerar fallback. Loadavg como carga média sem conversão para percentual. cpufreq como frequência/posição de escala sem chamar utilização. Process.getElapsedCpuTime com janela e denominador explicitados (por núcleo equivalente ou normalizado à capacidade disponível), sem inferir carga global. Topologia e estado desconhecido não inventados; APIs públicas Build/Runtime apenas com rótulos corretos. Gráficos, tiles, diagnóstico e exportação consomem grandeza correta. Remover alerta de carga global baseado em fonte incompatível já nesta etapa. Testar acesso negado, arquivos ausentes, mudança de núcleos, delta zero/primeiro/reinício, frequência estável com ocupação diferente. Risco: menor disponibilidade de CPU global; comportamento esperado, manter detalhes reais em cards separados.

### ET-03 — Bateria e térmica (P1)

Mapear contratos BatteryManager e PowerManager por API, usar valores nativos com sentinelas e tipos; tratar corrente zero/sinal, estados de saúde/plugged/status, não inferir desgaste. Separar zona/bateria/SoC; ID de zona, unidades por fonte, validade de cache, atualização após navegar e re-sondagem prudente. Pressão térmica oficial tem precedência sobre heurísticas; critérios de alerta por grandeza com justificativa; tratar shutdown e estados desconhecidos. Headroom com cadência compatível com API e resultado indisponível sem reciclar como atual. Manter guardas de API 24+. Testar sensores duplicados, valores-limite, estados 0–6, ausência, transições e envelhecimento. Risco: alertas falsos/ANR de sensor; preservar limites de I/O, testar fornecedor real.

### ET-04 — RAM, armazenamento e GPU (P1)

RAM: diferenciar total disponível ao OS de capacidade física, MemAvailable/availMem e PSS com escopo; não somar processo inacessível/zero ambíguo, informar visibilidade. Armazenamento: declarar partição, espaço disponível ao app vs livre/reservado, deduplicar por identidade de volume, atualizar montagem/remoção, sincronizar resumo e detalhe; unidades consistentes. Avaliar StorageStatsManager/StorageManager em API suportada sem pedir PACKAGE_USAGE_STATS para métrica que não depende disso. GPU: identificar EGL renderer/contexto, não confundir software/hardware nem falha transitória com ausência permanente. Testar fixtures de MemInfo/StatFs, total 0/erro, volumes iguais em tamanho, remoção, EGL inválido/software, API legada. Risco: diferença visual com capacidade comercial; explicar escopo e unidades, não alterar arquivos do usuário.

### ET-05 — Benchmarks (P1)

Criar metodologia versionada antes do código: workload CPU determinístico, contagem operações claramente definida (SHA-256 + primos), resultado consumido; nanos monotônicos, warmup e repetições limitadas, medianas e dispersão; controlar carga concorrente e estado térmico desde este pacote (coordenação final ET-07). RAM medir bytes explicitamente processados, checksum, não anunciar largura física garantida; tamanho de buffer compatível com heap e não forçar alocação excessiva. I/O somente cache privado, tamanho limitado pelo espaço, sync incluído explicitamente, leitura observada/cacheada sem prometer bypass; distinguir taxa de leitura e escrita e MiB/s ou MB/s corretamente. Falha ou cancelamento não gera resultado de sucesso; limpar arquivo em finally e sinalizar falha de limpeza. Score legado não é comparável ao novo protocolo; manter dados brutos e, se score composto necessário, metodologia transparente, sem floor artificial. Não introduzir benchmark GPU/flash físico não solicitado. Testes de contagem bytes/tempo, exceção, disco insuficiente, cancelamento e repetição. Risco: consumo/aquecimento e mudança de score; medir baseline/candidato pareados, adotar limites conservadores de carga; nunca usar números de exemplo como resultados.

### ET-06 — Diagnóstico, indicadores e relatórios (P1)

Reavaliar regras por fonte tipada e cobertura; estado crítico conhecido não diluído por média, ausência não melhora saúde. Manter diagnóstico como avaliação local, não atestação de segurança, teste de desgaste ou malware. Score numérico somente com metodologia explicitada; se não houver cobertura suficiente apresentar inconclusivo. Remover a barra 100 − RAM sem diagnóstico e preenchimento mínimo de 2%; distinguir progresso real, spinner e valor; escalas específicas, acessibilidade e tema. Relatórios informam instante/origem/qualidade/validade de cada bloco, distinguem execução anterior e atual; preservar exportação/compartilhamento e privacidade dos dados. Testar estados completos/ausentes, cores, overflow, fonte ampliada, relatórios com timestamps diferentes e identidade. Risco: dependência nos contratos ET-01 a ET-05; não duplicar regras entre dashboard/telas/relatórios.

### ET-07 — Eficiência, atualização e preferências (P2)

Medir custo por escopo e cadência, reduzir chamadas desnecessárias, suspender polling em pausa/static/background (salvo atualização explícita prevista), coordenar benchmark único/cancelável, restaurar polling somente conforme estado atual; evitar corrida entre operações e leituras antigas. Verificar limites térmicos antes/durante carga e cancelamento cooperativo, sem prometer energia zero. UpdateChecker: antes de implementar, titular decide entre rotular consulta HTTPS existente ou criar protocolo de versão estruturado; não criar serviço/backend, instalação automática, download, endpoint ou nova integração sem autorização. Validador compartilhado para persistência/consulta/backup; tratar preferências legadas, arquivo JSON v1, prévia de URL com informação suficiente sem expor segredo; preservar SAF, DataStore atômico e ausência de rede na importação. Testes: cancelamento, thread/loop, erro provider, preferências inválidas/longas, resposta HTTP sem versão, redirects HTTPS. Risco: regressão de AJ-01; verificar round-trip real e ações de cancelamento/reset.

### ET-08 — Validação multidispositivo e fechamento (gate)

Não concentrar testes de precisão apenas aqui. Integrar evidências por AT e SHA; executar suite aplicável, lint, manifesto mesclado, dependências, 16 KB, emulador e testes físicos dirigidos. Comparar métricas com API/fixture independente, não copiar fórmula sob teste; usar ADB somente como referência externa de laboratório, nunca pressupor privilégio igual. Reconciliar docs e matriz, registrar achados resolvidos, limitações nativas explicitadas, reprovados/bloqueados; nenhuma homologação sem evidência e aceite. Preparar revisão de diff main...correcoes, riscos residuais e proposta de merge, somente executar integração mediante nova autorização. AT-25 bloqueia distribuição, não precisa resolver para diagnóstico técnico; não confundir integração interna com lançamento. Regressão histórica não repetir indiscriminadamente, mas reexecutar testes impactados e suite final por mudança transversal.

## 5. Matriz de rastreabilidade individual

| ID | Criticidade | Etapa | Áreas principais | Entrega técnica prevista | Aceite específico |
|---|---|---|---|---|---|
| AT-01 | Alta | ET-02 | SystemTelemetryRepository.readCpuUsagePercent; CpuCoreInfo; CpuScreen; DashboardScreen; diagnóstico | Separar uso global de loadavg, escala de frequência e CPU do próprio processo; não inferir carga global; delta /proc/stat sem dupla contagem de guest, baseline por fonte. | Fixtures: delta conhecido, primeira amostra, contador reiniciado, proc bloqueado; nenhuma fonte substituta entra no score de CPU global. |
| AT-02 | Alta | ET-01 | SystemOverviewState; RamSnapshot; StorageSnapshot; evaluateSystemHealth | Modelo de leitura com estado inicial/ausente/erro/validade; agregar cobertura e gravidade, sem falso ÓTIMO. | Todas ausentes → não avaliado; parcial sem alertas → parcial; crítico conhecido prevalece; zero válido distinto de ausência. |
| AT-03 | Alta | ET-06 | runFullDiagnostics; DiagnosticReport; DiagnosticsScreen | Separar cobertura e gravidade; score explicável/versionado ou retirar apenas representação numérica enganosa, preservando diagnóstico e resultados. | Matriz PASS/WARNING/CRITICAL/UNAVAILABLE; retirar leitura não melhora estado; crítico não diluído; sem score na ausência de dados. |
| AT-04 | Alta | ET-03 | collectThermalSnapshot; evaluateSystemHealth; runFullDiagnostics; DashboardScreen; BatteryScreen | Priorizar estados PowerManager; separar bateria/SoC/sensor; tabela de severidade única para cada grandeza e fonte. | Todos estados 0–6, API <29, headroom NaN, bateria e SoC distintos; SHUTDOWN crítico; UI/relatório coerentes. |
| AT-05 | Alta | ET-03 | collectThermalSnapshot; cache de zonas e primary | Mesclar leituras por ID e idade, atualizar valor novo mesmo após navegação; invalidação explícita de cache. | Bateria → dashboard → bateria com sensor variável; após TTL sem sucesso stale/indisponível, nunca congelado como atual. |
| AT-06 | Média | ET-03 | collectThermalSnapshot; normalização de temperatura | Conversão baseada em contrato da fonte; miligraus sysfs, décimos no broadcast, rejeitar unidades desconhecidas. | Fixture 1000→1°C, -1000→-1°C, 0→0°C, extremos, unidade desconhecida/valor inválido. |
| AT-07 | Alta | ET-03 | ThermalZoneReading; BatteryScreen LazyColumn | ID estável baseado na zona; tipo apenas rótulo. | Dois sensores do mesmo tipo com IDs distintos renderizam sem chave duplicada; test Compose. |
| AT-08 | Alta | ET-05 | runFullBenchmark memória; BenchmarkResult | Medir operação explícita, bytes lidos/escritos conforme workload, checksum consumido; tempo monotônico em ns; indicar cache e natureza do teste. | Fixture contagem de bytes/tempo exatos; resultado consumido; resultado em MiB/s; workload não anuncia banda física. |
| AT-09 | Alta | ET-05 | runFullBenchmark I/O; arquivo temporário | Medições repetidas, tamanho limitado pelo espaço, sync explicitado, leitura cacheada/observada; cleanup verificado em sucesso/falha/cancelamento. | Bytes reais e tempo por operação; pouco espaço, I/O falha e cancelamento não geram score; nenhum temporário residual ou erro oculto. |
| AT-10 | Média | ET-05 | runFullBenchmark CPU/score; BenchmarkResult; DiagnosticsScreen | Unidades absolutas e protocolo versionado; não saturar artificialmente; pontuação composta só com metodologia e sem comparabilidade entre versões. | Valores monotônicos nas fixtures, sem mínimo falso; histórico com versão; sem apresentar comparação não validada. |
| AT-11 | Alta | ET-06 | DiagnosticsScreen 379–383 | Eliminar barra 100 − RAM sem diagnóstico; estado ocioso, indeterminado ao executar, resultado após conclusão. | Idle/Running/Error/Completed testados; nenhuma barra de saúde/progresso inventado. |
| AT-12 | Média | ET-04 | coleta RAM/processos; RamSnapshot; RamScreen | Escopo de visibilidade explícito; PSS de UID próprio quando válido; zero ambíguo de processo inacessível como indisponível. | Android 10+ com processo próprio e externo; zero válido e indisponível separados; sem solicitação de acesso global. |
| AT-13 | Média | ET-02 | coleta CPU; readCpuCoreInfo; CpuScreen | Distinguir processadores disponíveis ao processo, topologia descoberta e estado online/offline/desconhecido; não presumir true. | Lista de CPU não contígua, cpu0 sem arquivo, acesso negado e mudança de disponibilidade; rótulos honestos. |
| AT-14 | Média | ET-04 | collectStorageSnapshot; safeStatFs; formatBytes; StorageScreen | Identificar volume por UUID/identidade quando suportado; /data é partição; cache coerente; bytes reservados e disponíveis definidos; IEC ou SI consistente. | Falha não vira 0 B; volumes iguais em capacidade não deduplicados por tamanho; inserção/remoção; resumo coerente; teste 1024→1 KiB ou padrão explicitado. |
| AT-15 | Média | ET-03 | collectBatterySnapshot; runFullDiagnostics; BatteryScreen | Estados tipados BatteryManager, suportado/indisponível, corrente 0 válida e sinal; saúde categórica não desgaste. | Todos EXTRA_HEALTH, status/carga, Int.MIN_VALUE, zero, sinal e escala inválida; sem PASS indevido. |
| AT-16 | Média | ET-06 | CircularTelemetryGauge; LinearMetricBar; DashboardScreen; BatteryScreen | Escalas por grandeza e direção; indisponível neutro; zero real sem piso; animação apenas de valor coletado. | Bateria 100% não crítica por carga; RAM alta alerta; zero sem preenchimento e N/D sem porcentagem; claro/escuro. |
| AT-17 | Média | ET-04 | GpuInfoCollector; GpuInfo; runFullDiagnostics; CpuScreen | Identificar renderizador/contexto, não inferir aceleração física; lidar com EGL falho e cache de falha transitória. | Renderer software/virtualizado, EGL inválido e ausência; nenhum PASS de aceleração baseado só em glGetString. |
| AT-18 | Média | ET-01 | históricos CPU/RAM; SystemOverviewState; RealtimeLineChart | Amostras temporais monotônicas com origem, qualidade e lacunas; segmentar por métrica e fonte; limite de memória. | Fonte muda ou pausa → série segmentada; timestamps irregulares preservados; não fabricar amostras; renderização compatível. |
| AT-19 | Média | ET-06 | buildDeviceReport; KernelXViewModel.buildDeviceReport; AndroidSystemScreen | Timestamp próprio por bloco e unidade/origem/estado; relatório com escopo declarado; preservar copy/share. | Snapshot/diagnóstico/benchmark em instantes distintos; não confundir data de exportação com medição; texto copiado = compartilhado. |
| AT-20 | Alta | ET-01 | collectSnapshot; smartTelemetryLoop; ManualRefreshCoordinator; BenchmarkCoordinator; KernelXApp | Falhas isoladas, cancelamento propagado, erros tipados; impedir publicação antiga concorrente; uptime correto ou rotulado com instante. | Falha isolada não trava outras fontes; refresh/navegação/pausa/background não publicam leitura obsoleta; idade indicada; recuperação controlada. |
| AT-21 | Média | ET-07 | smartTelemetryLoop; collectSnapshot; runFullBenchmark; BenchmarkCoordinator; PowerManager | Cadência adaptativa por fonte/escopo, suspender polling concorrente durante benchmark, cancelamento cooperativo e proteção térmica; limitar headroom pela API. | Perfis baseline/candidato sob condições pareadas, pausa/background sem polling periódico, cancelamento sem resultado parcial/arquivo, recuperação sem duplicação. |
| AT-22 | Média | ET-07 | UpdateChecker; UpdateCheckCoordinator; SettingsScreen | Decisão do titular: renomear consulta HTTPS ou definir protocolo de versão verificável; preservar consulta manual e HTTPS. | HTTP 2xx não significa atualização; se protocolo autorizado: atual/mais nova/mais antiga/inválida; sem execução de download ou instalação automática. |
| AT-23 | Média | ET-07 | PreferenceBackup; KernelPreferencesRepository; SettingsScreen; KernelXViewModel | Validador único para save/consulta/restore; não salvar inválido; confirmar destino URL com cuidado (ocultar segredos); compatibilidade JSON v1. | Round-trip de toda configuração permitida; legado inválido tratado sem perda silenciosa; provedor real/cancelamento/falha; sem rede no restore. |
| AT-24 | Alta | ET-08 | testes JVM/Robolectric/Compose; tools/audit/android_runtime.py; workflow conformidade | Testes de precisão desde ET-01, integração e matriz final física; evidências externas independentes. | Casos negativos/fórmulas e fontes bloqueadas, regressões completas; nenhum PASS baseado apenas na presença da tela; evidência por SHA. |
| AT-25 | Alta | POLÍTICAS | doc 32, doc 35, gh-pages; backup manual já consolidado | Preservar proposta AJ-01; revisar texto e publicar apenas com autorização futura. | Correspondência código/artefato/política/declarações; distribuição bloqueada enquanto divergência; não retomar nesta frente. |

Cada linha exige evidência: revisão/arquivo/método/linhas, fixture ou comando, resultado esperado/observado, dispositivo/API quando aplicável, log/run/artefato, restrições. A origem de cada problema está em doc 39 com links fixos; nenhum achado foi corrigido neste registro. As linhas de código podem mudar; preservar referência antiga e acrescentar nova no fechamento.

## 6. Estratégia de testes e gates

**G0 — início:** obter HEAD de main e correcoes; validar diferença, proteção e disponibilidade do ambiente; registrar autorização da etapa e escopo; se main avançou, não mesclar automaticamente, reconciliar. Reaproveitar evidências históricas apenas para componentes idênticos e critérios aplicáveis; não afirmar que CI antigo valida novas métricas.

**G1 — testes determinísticos:** funções puras/injeção de fonte e relógio; valores válidos, zero, ausente, bloqueado, malformado, overflow, stale, mudança de fonte, primeira amostra, falhas isoladas, cancelamento. Assert de valor exato/unidade/estado/fonte/time; evitar apenas faixa 0–100 ou presença de card. Testar erro antes da correção quando viável (vermelho → verde) e contra regressões existentes. Comparar fórmulas por fixture com oracle independente. Tolerância de arredondamento definida antes do teste conforme unidade e formato; sem tolerância arbitrária para encobrir erro.

**G2 — integração e regressão:** executar `./gradlew :app:testDebugUnitTest :app:lintRelease --no-daemon` e `./gradlew :app:assembleDebug --no-daemon` no ambiente compatível com Gradle 9.3.1/JDK 21 e SDK do projeto; comandos previstos, não executados neste plano. CI de conformidade inclui dependências release, manifesto mesclado, AAB descartável, checagem 16 KB, APK de teste, instrumentação e runtime; manter execução sem assinatura definitiva e sem publicação. Não alterar workflow sem escopo autorizado.

**CI específico da branch:** na baseline, `.github/workflows/build.yml` dispara em push de main e workflow_dispatch; `conformidade.yml` dispara em push de docs/governanca-continuacao (paths específicos) e workflow_dispatch. Push em correcoes não garante CI automático. Antes de cada gate técnico, disparar manualmente o workflow existente no ref correcoes quando permitido (por exemplo, `gh workflow run conformidade.yml --ref correcoes`), confirmar head_sha exato e conclusão/logs; se ferramenta/permite dispatch indisponível, declarar gate bloqueado e solicitar execução pelo titular ou autorização específica para ajustar trigger, sem alegar SUCCESS. Não usar revalidação focal histórica C02-01 (tem baseline próprio). Não disparar builds só por este commit documental.

**G3 — validação física/medidas:** registrar modelo, OEM, SoC, API, build, estado de energia, intervalo, versão, SHA/identidade do APK, temperatura inicial e condições. Comparar bateria/temperatura com fonte API correspondente e medição contemporânea; RAM com ActivityManager/contrato OS; espaço com partição/volume equivalente (não comparar diretamente capacidade comercial); CPU global somente se mesma fonte legível e mesma janela; processo próprio separado; headroom por API; identificar renderizador sem inferência. Se referência externa não existir ou não equivaler, classificar limitação, não fabricar tolerância. Matriz API 24/25, 26–28, 29, 30, 31–33, 34–35 e 36; emuladores conforme disponibilidade; aparelhos reais de fabricantes/SoCs distintos (preferencialmente Samsung, Motorola, Xiaomi), anotar cobertura efetiva, não afirmar ter todos. SAF testar exportação local, limpar, importar, reiniciar, invalid/cancel/provider real. UI claro/escuro, 320dp, escala 1,5x, tablet; 9 rotas e fluxos já existentes.

**G4 — desempenho:** protocolo prévio comparativo: mesma unidade física, build e cenário de uso, condições térmicas/energia/rede, intervalo de amostragem e duração; pelo menos 3 repetições pareadas quando viável, reportar mediana/dispersão e dados brutos; medir duração, CPU do processo, memória, latência de UI, cadência de I/O, energia quando instrumento suportar, throttling/temperatura. Propor orçamentos de latência/consumo após baseline, antes de implementação ET-07, aprovação pelo titular; sem limiares quantitativos inventados nem promessa de ganho. Cancelamento não mantém workload ativo nem arquivo temporário; verificar retorno à cadência e ausência de coleta periódica indevida. Critério: nenhuma regressão conhecida relevante; se variação inconclusiva registrar inconclusivo e repetir somente com justificativa. Não afirmar bateria zero.

**G5 — fechamento:** código e testes revisados, evidências por SHA e critérios de aceite, sem regressão conhecida não tratada; atualizar doc 40, 21, 20, 31, 30, prompt mestre e documentos afetados; histórico de correções e pendências; commit próprio e verificação remota quando autorizado. Estados: PLANEJADO → EM DESENVOLVIMENTO → IMPLEMENTADO → EM TESTES → AGUARDANDO HOMOLOGAÇÃO → HOMOLOGADO (exige aceite e evidência); BLOQUEADO/REPROVADO quando aplicável. CI SUCCESS não homologa automaticamente. Se limitações nativas são o comportamento esperado, fechar somente com representação fiel e testes, não prometer liberar acesso. Aprovação física não é substituída por CI. Cada etapa entrega relatório objetivo, SHA, diff, testes, falhas, riscos, próxima etapa e espera orientação. Merge e release requerem autorizações próprias.

## 7. Reversibilidade e governança

Commits pequenos e rastreáveis por ET, sem força, sem reescrever histórico ou apagar registros anteriores. Baseline main preservada; nenhuma nova implementação nela. Se etapa falha, não avançar em dependentes: corrigir sob escopo autorizado ou propor rollback seletivo por revert, nunca reset destrutivo. Se mudanças paralelas, matriz de ownership, revisão do diff integrado e suite de regressão, um contrato comum. Não mudar pacote, versão de distribuição, política publicada, links ou branding sem autorização. Reavaliar controles CL afetados sem resetar homologações não afetadas; não iniciar Play. Se problema exigir remover função, alterar política, permissão, dependência ou comportamento não previsto, apresentar impacto e pedir autorização antes.

## 8. Estado de continuidade

- Baseline principal: main @ db6a0784857b7627dc014c41d8546b8d577051fd; correcoes criada e auditoria registrada @ 3cea4fd2c6ec5db5e015111226aaaf5943fe3f8a.
- 25 achados auditados; 24 PLANEJADOS na frente técnica; AT-25 BLOQUEADO/ADIADO; 8 etapas PLANEJADAS; 0 iniciadas, 0 implementadas, 0 homologadas.
- Nova documentação e plano constituem preparação, não código ou aceite técnico. Testes novos não executados. Decisões de metodologia e limites quantitativos serão fechadas com evidência durante as etapas.
- Próxima atividade: **ET-01 — Fundação da confiabilidade da telemetria**, após autorização de início. Aguardar comando do titular.

## 9. Execução coordenada em fluxo contínuo — adendo operacional autorizado em 06/12/2026

O titular solicitou que cada ET contenha atividades múltiplas e que o tempo de execução dos testes remotos seja aproveitado para desenvolver tarefas independentes. Esta seção complementa as seções 1–8 e prevalece sobre qualquer interpretação de espera passiva ou serialização obrigatória de subtarefas independentes. A autorização atual cobre o planejamento, não inicia código, não muda workflows nem dispensa autorização de início da ET/lote e gates. Uma vez autorizada uma ET, suas subtarefas dentro do escopo podem ser coordenadas sem pedir novo aceite a cada passo; decisões de escopo, riscos materiais, ETs dependentes, mudanças de permissões/workflow não aprovadas e integração final continuam exigindo autorização. Não há trabalho autônomo em segundo plano pelo assistente entre respostas; somente jobs do GitHub efetivamente disparados continuam no servidor. Aproveitar a janela do CI durante a sessão ativa; quando não houver mais atividade segura, registrar checkpoint e encerrar com o estado real.

### 9.1 Princípio: duas trilhas, uma integração controlada

| Trilha | Responsabilidade | Regra |
|---|---|---|
| A — Validação remota | CI do candidato congelado por SHA; logs, testes, lint, build, instrumentação, artefatos | A execução pertence à revisão exata. Não cancelar só porque há trabalho novo. |
| B — Desenvolvimento/preparação | Próximas subtarefas independentes autorizadas, testes novos, análise, revisão, documentação de critérios | Não tratar mudança ainda em preparação como integrada ou aprovada. Bloquear implementação dependente de gate ainda aberto. |

Limite inicial de WIP (trabalho em andamento): **1 candidato técnico em validação + 1 lote de trabalho independente em preparação/desenvolvimento**, além de pequenas tarefas de documentação e inspeção. Não abrir múltiplos CI completos sem justificativa de independência, capacidade do runner e autorização. Um único integrador/escritor por branch/arquivo compartilhado; tarefas paralelas são coordenação lógica, não promessa de agentes autônomos. Dentro do lote, agrupar alterações de arquivos independentes; trabalho sobre o mesmo modelo/repositório/consumidor é sequenciado ou integrado por um único responsável.

### 9.2 Ciclo operacional por lote

1. **Selecionar:** verificar HEAD de main/correcoes, situação do CI, autorização, dependências, arquivos e critérios. Classificar passos READY, DEPENDENTE, BLOQUEADO. Registrar baseline e escopo; agrupar passos independentes de uma mesma ET ou lote de ETs expressamente autorizado.
2. **Preparar:** criar testes/fixtures, executar verificação focal quando houver ambiente, implementar e revisar. Congelar candidato C1 com SHA, árvore, lista de passos e AT associados. Commit na branch correcoes ou ramo temporário especificamente autorizado, sem força e sem merge em main.
3. **Disparar:** iniciar CI real conforme seção 9.5. Confirmar run_id, event, ref, head_sha, tentativa, status. Se ainda não há run, estado é aguardando execução, não EM TESTES remoto. Nunca confundir execução de SHA antigo com teste de revisão nova.
4. **Sobrepor:** durante queued/in_progress, revisar logs disponíveis, preparar/implementar o próximo lote autorizado sem dependência não satisfeita, escrever fixtures, analisar fontes, preparar testes, documentação e critérios. Trabalhar em alterações preparadas localmente ou ramo temporário isolado a partir de baseline explícita somente se autorizado e necessário. Se só houver acesso via API e não houver checkout/ramo autorizado, limitar-se a análise, projeto/testes preparados e objetos Git não integrados; não pressupor capacidade de manter alterações em memória entre sessões. Se commit adicional na mesma branch for realmente necessário, documentar SHA distinto, verificar execução anterior vinculada a C1 e testar novamente o candidato integrado C2; não promover C2 com evidência de C1. Preferir manter correcoes no último candidato até conclusão, evitar acúmulo de falhas.
5. **Reconciliar:** consultar estado real, conclusão e logs. SUCCESS de C1 vale somente para C1 e critérios executados; se houver alteração documental posterior, verificar equivalência de toda árvore técnica antes de reutilizar evidência. Se houver alteração técnica, exigir CI focal pertinente e gate integrado do novo SHA. Registar PASS/FAIL/BLOCKED, infra vs defeito, evidências e dependências liberadas. Se falha, interromper integração dependente, investigar e corrigir C1 sob escopo; preservar trabalho independente sem misturar com correção da falha. Rebase/reaplicação só com revisão e lease; não reset/force push. Reexecutar apenas com justificativa (mudança técnica ou infra transitória).
6. **Integrar:** revisar diferenças e ownership; aplicar somente lote pronto/autorizado e sem conflito sobre base atual, executar CI da revisão integrada, atualizar docs de continuidade e tabela de passos. Encerrar ET quando todos seus passos/gates aplicáveis concluídos, ainda distinguindo aprovação técnica de homologação física/formal. Se todos os passos restantes dependem do CI, não inventar atividade nem rodar testes repetidos por rotina. Registrar bloqueio, checkpoint e próxima ação; aguardar orientação, sem promessa de continuação em segundo plano.

### 9.3 Uso da janela de CI por etapa

| CI do candidato | Trabalho seguro enquanto roda | Bloqueado até gate |
|---|---|---|
| ET-01, contrato/estados | Inventário detalhado de CPU, térmica, RAM, volumes/GPU, fixtures, design de consumidores; implementar subtarefas da própria ET sem dependência não satisfeita e com isolamento | Integrar ET-02/03/04 sobre contrato ainda não validado |
| ET-02, CPU | ET-03/04 após ET-01 aprovado e lote paralelo autorizado; revisão/fixtures de benchmark | Integrar ET-05 antes de ET-02 e ET-04 aprovadas |
| ET-03, térmica/bateria | CPU/RAM/disco/GPU autorizados e independentes; preparar matriz de estados e testes de UI | Integrar diagnóstico final dependente |
| ET-04, RAM/disco/GPU | CPU/térmica autorizadas, design do benchmark e referências independentes | Implementar integração do benchmark sobre fonte ainda não aprovada |
| ET-05, benchmarks | Revisar regras diagnósticas, relatório, indicadores, fixtures/UX; subtarefas independentes do próprio benchmark | Integrar ET-06 antes dos gates ET-02/03/04/05 |
| ET-06, diagnósticos/interface | Preparar protocolo de consumo, cenários de perfil, validador de preferências, analisar alternativas de atualização; decisões com titular | Integrar ET-07 antes de ET-06 aprovado |
| ET-07, eficiência/ferramentas | Planejar dispositivos, roteiro físico, matriz, testes de regressão e evidências ET-08 | Fechar ET-08 sem revisão integrada validada |
| ET-08, validação final | Conferir evidências, documentação, diff e riscos; testes físicos somente com artefato identificado e autorização | Homologar/mergear/publicar antes de critérios e autorização |

Exemplo: C1 de ET-02 em CI; com ET-01 aprovado e ET-02/03/04 autorizadas como lote, preparar conversões térmicas/testes de armazenamento sem tocar no mesmo trecho de SystemTelemetryRepository. Se for necessário alterar arquivo compartilhado, produzir revisão única coordenada ou manter patch isolado. Se C1 passar, integrar trabalho independente revisto, congelar C2 e testar C2. Se falhar, não declarar ET-02 concluída; preservar trabalho que não depende dela. A economia é de tempo ocioso e retrabalho, não uma promessa de duração ou aprovação.

### 9.4 Subdivisão operacional — 44 passos

Todos os passos abaixo estão **PLANEJADOS / não iniciados** nesta atualização. Pré-requisitos numéricos de dois dígitos referem-se a passos da própria ET; pré-requisitos ET-xx.yy são gates externos. Preparação, análise e criação de fixtures podem antecipar dependências; implementação integrada e liberação de gate não podem. AT-24 transversal desde a primeira etapa; ET-08 fecha cobertura. AT-25 permanece suspenso. O gate de cada ET deve validar todo o lote técnico da etapa, inclusive alterações feitas durante CI anterior.

| ID | Atividade | Pré-requisitos de execução técnica | Entrega / verificação | Achados |
|---|---|---|---|---|
| ET-01.01 | Mapeamento, baseline e gate do CI | — | Inventário de coletores/consumidores, HEAD, autorização, fixtures e confirmação do meio de iniciar CI; gatilho automático da branch somente se autorizado. | AT-02/18/20/24 |
| ET-01.02 | Contrato unificado de leitura | 01 | Grandeza, unidade, origem, escopo, qualidade, disponibilidade, validade, relógio; contrato testável e compatível com consumidores. | AT-02/18/20 |
| ET-01.03 | Estados de disponibilidade e falha | 02 | Zero distinto de ausente, estado parcial/inconclusivo e crítico prevalente; isolamento e erro tipado. | AT-02/20 |
| ET-01.04 | Cache e validade temporal | 02 | Timestamp original, TTL por fonte, leitura stale explícita; não renovar timestamp de cache. | AT-18/20 |
| ET-01.05 | Histórico, concorrência e integração | 03,04 | Séries temporais, lacunas, mudança de fonte, geração de snapshot, cancelamento, pausa e navegação; integrar consumidores. | AT-18/20 |
| ET-01.06 | Gate técnico ET-01 | 05 | Fixtures exatas, erros, validade, concorrência, regressão de rotas; CI da revisão integrada. Liberar ET-02/03/04 somente após gate. | AT-02/18/20/24 |
| ET-02.01 | Utilização global da CPU | ET-01.06 | Delta correto de fonte equivalente; primeira amostra, contador reiniciado e restrição explícita. | AT-01 |
| ET-02.02 | Separação de métricas alternativas | ET-01.06 | Loadavg, frequência e processo próprio como grandezas distintas; sem fallback para CPU global. | AT-01 |
| ET-02.03 | Topologia e estado dos núcleos | ET-01.06 | Núcleos disponíveis/identificados, online/offline/desconhecido; CPU não contígua. | AT-13 |
| ET-02.04 | Integração de consumidores | 01,02,03 | Telas, gráficos, diagnóstico e relatório sem confundir métricas; sem alertas derivados de fonte inadequada. | AT-01/13 |
| ET-02.05 | Gate técnico ET-02 | 04 | Testes de precisão, acesso negado, topologia, transição e regressão; CI integrado. | AT-01/13/24 |
| ET-03.01 | Coleta térmica e estados oficiais | ET-01.06 | Mapear sensores e PowerManager, API guards, estados 0–6 e headroom indisponível. | AT-04 |
| ET-03.02 | Conversões e validação térmica | 01 | Unidade por fonte, 1000→1°C em miligraus, extremos e inválidos. | AT-06 |
| ET-03.03 | Identidade dos sensores | 01 | ID estável da zona, chaves únicas e tipos repetidos suportados. | AT-07 |
| ET-03.04 | Cache, renovação e severidade | 01,02,03 | Mesclar por ID, validade, precedência térmica oficial, distinguir bateria/SoC e critérios coerentes. | AT-04/05 |
| ET-03.05 | Coleta e saúde da bateria | ET-01.06 | Sentinelas, corrente zero/sinal, estados BatteryManager e distinção de desgaste; integrar com 04. | AT-15/04 |
| ET-03.06 | Gate técnico ET-03 | 04,05 | Testes térmicos, bateria, duplicidade, navegação, API guards, CI integrado; física dirigida registrada. | AT-04/05/06/07/15/24 |
| ET-04.01 | RAM global e memória disponível | ET-01.06 | Total do OS, disponível, zero/erro e unidades coerentes. | AT-12/02 |
| ET-04.02 | Processos acessíveis e PSS | ET-01.06 | Visibilidade explícita, UID e ausência distinguida de zero válido. | AT-12 |
| ET-04.03 | Armazenamento e identidade de volumes | ET-01.06 | Partição, disponível/reservado, volumes montados, cache e unidades. | AT-14 |
| ET-04.04 | Identificação GPU e contexto EGL | ET-01.06 | Renderer/contexto sem alegar aceleração física; falha transitória e software. | AT-17 |
| ET-04.05 | Gate técnico ET-04 | 01,02,03,04 | Integração dos consumidores, fixtures, Android legado, montagem/remoção e CI integrado. | AT-12/14/17/24 |
| ET-05.01 | Metodologia versionada | ET-02.05, ET-04.05 | Definir workloads, contagens, unidade, relógio, repetições, limites térmicos/recursos e comparabilidade. | AT-08/09/10 |
| ET-05.02 | Benchmark CPU | 01 | Workload verificável, operações e tempo exatos, resultado consumido. | AT-10 |
| ET-05.03 | Benchmark RAM | 01 | Contagem de bytes coerente, checksum e limite de memória; não prometer banda física. | AT-08 |
| ET-05.04 | Benchmark de I/O | 01 | Taxas observadas, sync/cache, pouco espaço, cancelamento e cleanup. | AT-09 |
| ET-05.05 | Pontuação e apresentação de resultados | 02,03,04 | Protocolo versionado, resultados absolutos, sem pisos/saturação enganosa; preservar ferramenta. | AT-08/09/10 |
| ET-05.06 | Gate técnico ET-05 | 05 | Fixtures de contagem/tempo, repetibilidade, exceções/cancelamento, arquivos temporários e CI integrado. | AT-08/09/10/24 |
| ET-06.01 | Regras de diagnóstico e cobertura | ET-02.05, ET-03.06, ET-04.05, ET-05.06 | Gravidade separada de cobertura, ausência não melhora saúde; não atestação. | AT-03 |
| ET-06.02 | Pontuações e classificação | 01 | Metodologia transparente/versionada ou inconclusivo; crítico não diluído. | AT-03 |
| ET-06.03 | Indicadores, gráficos e barras | 01 | Remover barra artificial e piso; escala por métrica, zero e N/D distintos; acessibilidade. | AT-11/16 |
| ET-06.04 | Relatórios e exportação | 01 | Origem/instante/validade por bloco, escopo explícito, copy/share preservado. | AT-19 |
| ET-06.05 | Gate técnico ET-06 | 02,03,04 | Testes de estado, cores, fonte ampliada, relatórios e regressões; CI integrado. | AT-03/11/16/19/24 |
| ET-07.01 | Otimização da cadência e escopos | ET-06.05 | Perfil inicial pareado, coleta por necessidade, pausa/static/background, TTL e cadência API. | AT-21 |
| ET-07.02 | Controle de consumo e concorrência | 01 | Orçamentos após baseline e autorização; reduzir trabalho, evitar interferência no benchmark. | AT-21 |
| ET-07.03 | Cancelamento e proteção térmica | 01 | Operação única, cancelamento cooperativo, condição térmica, cleanup e recuperação conforme estado. | AT-21 |
| ET-07.04 | Verificação de atualização | ET-06.05 + decisão titular | Decidir consulta HTTPS vs protocolo de versão; sem backend/instalação automática não autorizados. | AT-22 |
| ET-07.05 | Validação de preferências e backup | ET-06.05 | Validador compartilhado, URL, JSON v1, restore sem rede, erros/cancelamento. | AT-23 |
| ET-07.06 | Gate técnico ET-07 | 02,03,04,05 | Perfis antes/depois, testes segurança/concor­rência, backup e update, CI integrado; bloqueio se decisão faltar. | AT-21/22/23/24 |
| ET-08.01 | Testes automatizados consolidados | ET-01.06 a ET-07.06 (gates finais reais de cada ET) | Suite, lint, dependências, manifesto, 16 KB, runtime e precisão por SHA. | AT-24 |
| ET-08.02 | Compatibilidade Android | 01 (preparação pode ocorrer antes) | Matriz API 24–36 e dispositivos disponíveis, fontes bloqueadas e regressão. | AT-24 |
| ET-08.03 | Homologação física dirigida | 01 (preparação paralela a 02) | APK identificado, medições independentes, SAF real, identidade/links; registrar cobertura e limitações. | AT-24 |
| ET-08.04 | Auditoria final de regressões e desempenho | 01,02,03 | Comparar baseline/candidato, perfis pareados, riscos, evidências, divergências e diff. | AT-24 |
| ET-08.05 | Fechamento técnico e documental | 04 | Conferir todos AT e ET, aceite formal separado, proposta de PR/merge mediante autorização nova. | AT-24 |

Total: 44 passos (6 + 5 + 6 + 5 + 6 + 5 + 6 + 5). Não são 44 builds obrigatórios: executar testes focais sempre que possível, agrupar mudanças coerentes por candidato e rodar CI completo por gate/alteração relevante, sem reduzir cobertura. Não duplicar testes de rotina; revalidar revisão integrada. O gate externo da ET-08.01 significa ET-01.06, ET-02.05, ET-03.06, ET-04.05, ET-05.06, ET-06.05 e ET-07.06.

### 9.5 CI no ref correto — pré-requisito operacional

Na revisão atual, push em correcoes **não** dispara automaticamente conformidade.yml nem build.yml: o primeiro filtra docs/governanca-continuacao, o segundo main; ambos aceitam workflow_dispatch. A integração GitHub disponível nesta sessão permite consultar execuções, logs/artefatos e reexecutar falhas, mas não foi encontrada ação para disparar um workflow novo diretamente. Não confundir rerun de SHA antigo com CI do candidato novo. Alternativas:

- Preferida para fluxo contínuo: na ET-01.01, solicitar autorização específica para acrescentar correcoes ao filtro de branches do workflow conformidade.yml, preservando filtros de paths, verificações, assinatura descartável e permissões existentes; não alterar main, gh-pages, release ou workflow focal antigo. Verificar diff de YAML e que a execução real corresponde ao SHA novo. Manter cache-read-only inicialmente conforme configuração existente, sem ampliar permissões ou mudar política de cache por conveniência. Não configurar cancel-in-progress que invalide candidato em teste. Ajuste ainda não realizado, depende de autorização.
- Alternativa sem alteração de workflow: responsável dispara Actions → Conformidade Android → Run workflow → correcoes, ou `gh workflow run conformidade.yml --ref correcoes` com credencial apropriada; congelar ref até confirmar head_sha retornado. GitHub documenta workflow_dispatch no branch/ref selecionado e consulta por head_sha. A conta precisa ter acesso adequado e o workflow estar disponível no branch padrão. Se dispatch indisponível, gate remoto BLOQUEADO; preparar trabalho seguro sem avançar dependentes.
- Monitorar com Actions/integração disponível ou `gh run view <run_id>`; vincular run, attempt, SHA, logs e artefatos, não assumir conclusão por tempo transcorrido. Nenhum teste ou workflow foi executado para este adendo exclusivamente documental.

Referências oficiais: [Manual workflow dispatch](https://docs.github.com/en/actions/how-tos/manage-workflow-runs/manually-run-a-workflow), [Events / workflow_dispatch](https://docs.github.com/en/actions/reference/workflows-and-actions/events-that-trigger-workflows), [Workflow syntax / concurrency](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax), [API de workflow runs e head_sha](https://docs.github.com/en/rest/actions/workflow-runs). A existência de concorrência no GitHub não garante capacidade ilimitada nem autoriza modificar configurações de Actions.

### 9.6 Controle vivo e checkpoint de retomada

Registrar nas próximas atualizações do doc 20/21/30/31 ou no registro de execução vinculado, por lote e passo: ID, ET/AT, autorização, estado, dependências, ownership/arquivos, baseline, SHA candidato, run_id/attempt, resultado focal/integrado/físico, evidência, risco, bloqueio e próxima ação. Estados de tarefa: PLANEJADO, EM ANÁLISE, EM DESENVOLVIMENTO, IMPLEMENTADO, EM TESTES, AGUARDANDO HOMOLOGAÇÃO, HOMOLOGADO, BLOQUEADO, REPROVADO, CANCELADO. Substatus de CI separado: NÃO DISPARADO, QUEUED, IN_PROGRESS, SUCCESS, FAILURE, CANCELLED, INFRA/BLOQUEADO. Preparação não conta como implementação; CI SUCCESS não equivale a homologação. Revisão em teste e revisão em preparação são distintas, nunca somar seus resultados.

| Trilha | Lote/step | SHA / run | Estado inicial |
|---|---|---|---|
| A — CI | — | — | NÃO DISPARADO |
| B — trabalho | ET-01.01 | — | PLANEJADO, aguarda autorização |
| Gate da próxima ET | ET-01.06 | — | BLOQUEADO por dependência |

Antes de terminar sessão, persistir registro das ações já realizadas e do próximo passo autorizado, com referência remota quando aplicável, sem alegar execução futura. Na nova conversa, ler prompt mestre e doc 40, verificar HEADs e runs pendentes e retomar o checkpoint, não repetir auditoria ou CI sem motivo. Nenhum lote de implementação, branch temporária, workflow, assinatura, merge ou publicação foi iniciado por este planejamento. A política/AT-25 e os 47 controles CL históricos + 2 suplementares continuam separados.
