# 03 — ARQUITETURA TÉCNICA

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
