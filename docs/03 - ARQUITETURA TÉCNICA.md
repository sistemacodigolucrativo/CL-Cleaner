# 03 — ARQUITETURA TÉCNICA

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada, homologação integral/lançamento pendentes (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução; C02-01 IMPLEMENTADO / VALIDADO AUTOMATICAMENTE, aguardando aceite físico quando aplicável. Revisão funcional `a08112b656f526097e7a8a410273cc526426bc81`. [Run original 47584968720](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47584968720) FAIL global por interrupção do emulador (system_server SIGSEGV/DeadSystemException): 29/29 unitários, lint 0 erros/78 avisos, build/16 KB, instalação, privacidade, backup e rede PASS. [Revalidação focal 47588084448](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47588084448) SUCCESS: navegação e diagnóstico/benchmark/compartilhamento/cancelamento 2/2 PASS no mesmo APK original, sem recompilar, hash/proveniência verificados. Aprovação automatizada composta 5/5 grupos runtime e 29/29 unitários, sem alterar o FAIL histórico. Referência técnica Ciclo 01: 4e9d51b, run 47581328958 PASS. Próxima prioridade do Ciclo 02 ainda não implementada/definida; retomar pelo doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Arquitetura atual: CleanerApplication registra última falha Java/Kotlin em LocalErrorReport (AtomicFile/noBackupFilesDir; sem envio automático) e delega handler anterior; MainActivity → KernelXApp → KernelXViewModel → coletores, DataStore e UpdateChecker. OfficialCommunity valida destinos HTTPS. UI abre Intents externos somente por ação do usuário; sem backend próprio declarado. Instrumentação NetworkAuditTest separada da produção. Caminhos históricos com com.example continuam válidos; não confundir namespace com applicationId.

C02-01: KernelXViewModel centraliza gravações com PreferenceWriteFeedback.kt (completePreferenceWrite e PreferenceOperation); Channel.BUFFERED/receiveAsFlow emite mensagens únicas consumidas pelo LaunchedEffect no KernelXApp. SettingsScreen apenas solicita gravação/reset, sem confirmação antecipada. DataStore/arquitetura preservados; registro PREFERENCES em falhas; cancelamento propagado.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).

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
