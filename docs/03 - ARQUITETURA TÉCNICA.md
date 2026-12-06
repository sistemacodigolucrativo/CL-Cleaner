# 03 — ARQUITETURA TÉCNICA

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 IMPLEMENTADO / EM TESTES (autorizado pelo titular): DT-05, Gradle Wrapper oficial 9.3.1 completo, SHA-256 do JAR conferido, checksum da distribuição fixado e workflows migrados para ./gradlew. Sem mudanças em app, versões ou dependências. Conferir execução de conformidade desta revisão, registrar resultados no doc 38 e corrigir somente falhas comprovadas; não iniciar C02-04 antes disso. A evidência C02-02 permanece válida para seu binário, não para novo build. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Arquitetura atual: CleanerApplication registra última falha Java/Kotlin em LocalErrorReport (AtomicFile/noBackupFilesDir; sem envio automático) e delega handler anterior; MainActivity → KernelXApp → KernelXViewModel → coletores, DataStore e UpdateChecker. OfficialCommunity valida destinos HTTPS. UI abre Intents externos somente por ação do usuário; sem backend próprio declarado. Instrumentação NetworkAuditTest separada da produção. Caminhos históricos com com.example continuam válidos; não confundir namespace com applicationId.

C02-01: KernelXViewModel centraliza gravações com PreferenceWriteFeedback.kt (completePreferenceWrite e PreferenceOperation); Channel.BUFFERED/receiveAsFlow emite mensagens únicas consumidas pelo LaunchedEffect no KernelXApp. SettingsScreen apenas solicita gravação/reset, sem confirmação antecipada. DataStore/arquitetura preservados; registro PREFERENCES em falhas; cancelamento propagado.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:** UpdateCheckCoordinator, confinado à thread principal do ViewModel, controla Job e token por consulta. Guardar URL/reset invalida e cancela consulta anterior imediatamente; respostas obsoletas não alteram UI/log. Mutex compartilhado serializa as gravações do ViewModel e a persistência da URL da consulta; não mantém lock durante rede. UpdateChecker e DataStore inalterados.

## Registros anteriores e referências preservadas
> As descrições de baseline, contagens e instruções de etapas passadas abaixo são histórico; em caso de divergência prevalece o estado operacional acima. Regras permanentes, critérios de aceitação, catálogo e referências válidas continuam aplicáveis.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Arquitetura
Módulo app único. MainActivity → KernelXApp (Compose, NavHost) → telas/componentes → KernelXViewModel (AndroidViewModel, StateFlow, coroutines) → repositórios/coletores. Modelos em data/model/SystemTelemetryModels.kt. Sem backend próprio, DI dedicada ou Room ativo identificado.

| Camada | Responsabilidade | Fonte |
| --- | --- | --- |
| Entrada | Activity/tema | [`app/src/main/java/com/example/MainActivity.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/MainActivity.kt) |
| UI | Rotas, scaffold, drawer, bottom bar, lifecycle | [`app/src/main/java/com/example/ui/KernelXApp.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXApp.kt) |
| Estado | Coleta por escopo, pausa, diagnóstico/benchmark | [`app/src/main/java/com/example/ui/KernelXViewModel.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXViewModel.kt) |
| Dados | APIs Android e /proc,/sys acessíveis | [`app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt) |
| GPU | Metadados/warm-up | [`app/src/main/java/com/example/data/collector/GpuInfoCollector.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/collector/GpuInfoCollector.kt) |
| Preferências | Flow/DataStore | [`app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt) |
| Rede | GET manual Dispatchers.IO | [`app/src/main/java/com/example/data/update/UpdateChecker.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/update/UpdateChecker.kt) |

Polling suspenso fora de foreground, pausado ou STATIC; refresh explícito. Riscos: ciclo de vida, cache, nulos, formatação e exportação. [14 — REGRAS DE NEGÓCIO](14%20-%20REGRAS%20DE%20NEG%C3%93CIO.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
