[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Roadmap](../docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Estado](../docs/20%20-%20PROGRESSO%20DO%20PROJETO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)



> Para execução e progresso prevalecem os documentos 19, 20 e 31. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/39%20-%20AUDITORIA%20TECNICA%20DE%20TELEMETRIA%20E%20FUNCIONALIDADES.md).


---

## Acervo anterior à reorganização

# 39 — Auditoria técnica de telemetria e funcionalidades do CL-CLEANER

**Data:** 06/12/2026.  
**Base oficial auditada:** [main @ db6a0784857b7627dc014c41d8546b8d577051fd](https://github.com/sistemacodigolucrativo/CL-Cleaner/tree/db6a0784857b7627dc014c41d8546b8d577051fd).  
**Escopo:** confiabilidade das métricas, efetividade das operações, limitações do Android, inconsistências funcionais e riscos técnicos.  
**Android mínimo:** API 24 (Android 7.0); **target:** API 36 (Android 16).  
**Registro:** transposição integral do diagnóstico apresentado ao titular, com exemplos interativos convertidos em exemplos estáticos em Markdown e evidências vinculadas ao commit auditado. Nenhuma implementação autorizada. A criação da branch e deste registro foi autorizada separadamente após a auditoria. Os identificadores AT/ET, prioridades e arquitetura permanecem propostas, não homologações.

## 1. Diagnóstico preliminar

A suspeita de utilização de dados simulados é hipótese investigativa, não conclusão antecipada. É necessário distinguir dados inventados de dados reais interpretados incorretamente.

Foram identificados problemas envolvendo:
- Substituição da utilização global da CPU por métricas de significado diferente.
- Possibilidade de indicar condições normais quando informações estão indisponíveis.
- Cálculos de benchmark que podem superestimar o desempenho.
- Dados em cache sem indicação adequada de idade.
- Pontuações de diagnóstico arbitrárias.
- Indicadores visuais sem medição correspondente.

O problema central não é simplesmente a ausência de permissões, mas a confiabilidade da cadeia Android/hardware → coletores (fallbacks, cache, disponibilidade) → interpretação (conversões, estimativas, pontuações) → interface e relatórios. A maior preocupação está na interpretação e na representação da indisponibilidade.

Análise estática fundamentada no código-fonte; não equivale a novas medições em dispositivos físicos.

## 2. Permissões e limitações do Android

### 2.1 Permissões atuais

O manifesto declara somente:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

Evidência: [AndroidManifest.xml — linhas 5–6](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/AndroidManifest.xml#L5-L6). São permissões normais, sem confirmação individual em tempo de execução. Trata-se do manifesto-fonte, não de uma nova inspeção do manifesto mesclado do artefato.

### 2.2 Informações e fontes nativas

| Informação | Fonte utilizada | Restrição |
|---|---|---|
| Nível da bateria | BatteryManager | Disponibilidade depende do hardware |
| Temperatura da bateria | ACTION_BATTERY_CHANGED | Sensor informado pelo sistema |
| Tensão e corrente | BatteryManager e broadcast da bateria | Propriedades podem não ser suportadas |
| RAM total e disponível | ActivityManager.MemoryInfo | Não representa todos os detalhes físicos |
| RAM de outros processos | getProcessMemoryInfo() | Fortemente restrita desde Android 10 |
| Carga global da CPU | /proc/stat | Acesso pode ser bloqueado pelo sistema |
| Frequências da CPU | /sys/devices/system/cpu/ | Dependente do kernel e fabricante |
| Temperaturas CPU/SoC | /sys/class/thermal/ | Acesso não garantido |
| Estado térmico | PowerManager | API 29 ou superior |
| Thermal headroom | PowerManager | API 30 ou superior e suporte do dispositivo |
| Identificação gráfica | EGL/OpenGL ES | Não comprova aceleração física por si só |
| Modelo e versão Android | Build | Não exige acesso a identificadores privados |

Fontes oficiais: [ActivityManager](https://developer.android.com/reference/android/app/ActivityManager), [BatteryManager](https://developer.android.com/reference/android/os/BatteryManager), [StatFs](https://developer.android.com/reference/android/os/StatFs), [PowerManager](https://developer.android.com/reference/android/os/PowerManager), [HardwarePropertiesManager](https://developer.android.com/reference/android/os/HardwarePropertiesManager).

Não adicionar permissões indiscriminadamente. HardwarePropertiesManager restringe certas métricas a entidades privilegiadas, como proprietário gerenciado do dispositivo e serviços VR autorizados. Permissão comum não resolve a limitação.

## 3. Inventário dos problemas identificados

IDs provisórios AT-01 a AT-25. A gravidade considera informação incorreta, impacto funcional e confiança do usuário. Criticidade crítica/alta/média/baixa; distinguir defeito comprovado, limitação nativa, risco condicional e dependência de teste físico.

### AT-01 — Utilização global da CPU substituída por métricas diferentes

**Alta — problema comprovado.**

O método readCpuUsagePercent() possui quatro alternativas, nesta ordem:

| Fonte | O que realmente representa |
|---|---|
| /proc/stat | Atividade global derivada dos contadores do kernel |
| /proc/loadavg | Carga média do sistema, não percentual de ocupação |
| cpufreq | Posição da frequência atual entre limites mínimo e máximo |
| Process.getElapsedCpuTime() | Tempo de CPU consumido pelo próprio CL-Cleaner |

Todas alimentam cpu.usagePercent, apesar de significados distintos.

Evidências: [SystemTelemetryRepository.kt — linhas 442–515](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L442-L515); [SystemTelemetryModels.kt — linhas 54–60](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/model/SystemTelemetryModels.kt#L54-L60); [CpuScreen.kt — linhas 71–113](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/CpuScreen.kt#L71-L113).

Exemplo ilustrativo (não leitura de dispositivo): mínimo 600 MHz, máximo 2.400 MHz, atual 2.200 MHz. O fallback (2.200 − 600)/(2.400 − 600) × 100 = 88,9%. Variando a frequência entre os limites, o resultado varia de 0 a 100%, mas a ocupação global real não é determinável somente pela frequência. Frequência elevada não comprova ocupação elevada. scaling_cur_freq pode representar frequência solicitada pelo mecanismo de controle, não necessariamente frequência física instantânea ([Linux CPUFreq](https://docs.kernel.org/admin-guide/pm/cpufreq.html)). A origem é informada em partes da interface, mas os resultados ainda são usados como carga da CPU nos diagnósticos.

**Impacto:** percentuais incorretos e alertas indevidos de sobrecarga.  
**Correção:** separar utilização global, carga média, frequência e utilização do aplicativo. Se a utilização global estiver indisponível, informar a limitação sem substituir silenciosamente a métrica.  
**Aceite:** nenhum fallback de frequência ou processo próprio apresentado como utilização global.

### AT-02 — Estado geral otimista na ausência de dados

**Alta — problema comprovado.**

Modelos de RAM e armazenamento começam em zero, estado geral em OPTIMAL. evaluateSystemHealth() retorna ótimo quando não encontra valores acima dos limites, sem estado de coleta incompleta.

Evidências: [SystemTelemetryModels.kt — linhas 30–43](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/model/SystemTelemetryModels.kt#L30-L43); [SystemTelemetryModels.kt — linhas 97–103](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/model/SystemTelemetryModels.kt#L97-L103); [SystemTelemetryModels.kt — linhas 157–169](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/model/SystemTelemetryModels.kt#L157-L169); [SystemTelemetryRepository.kt — linhas 880–917](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L880-L917).

| Condição | Resultado potencial atual |
|---|---|
| RAM não coletada | 0% |
| Armazenamento não coletado | 0% |
| CPU indisponível | Desconsiderada na avaliação |
| Temperatura indisponível | Desconsiderada na avaliação |
| Ausência de alertas calculáveis | ÓTIMO |

**Impacto:** falsa sensação de normalidade.  
**Correção:** estados de inicialização, indisponibilidade, erro, leitura parcial e desatualizada.  
**Aceite:** falha ou ausência de dados nunca produz, por si só, diagnóstico positivo.

### AT-03 — Pontuação geral de diagnóstico arbitrária

**Alta — problema comprovado.**

| Resultado | Pontos |
|---|---:|
| Aprovado | 100 |
| Atenção | 65 |
| Crítico | 25 |
| Indisponível | Excluído |

Evidência: [SystemTelemetryRepository.kt — linhas 1047–1058](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1047-L1058). A pontuação pode aumentar porque uma informação ficou indisponível; falha crítica pode ser diluída na média de resultados positivos.

**Impacto:** score não é porcentagem cientificamente validada de saúde.  
**Correção:** metodologia transparente, separar gravidade e cobertura, impedir que média esconda falhas críticas.  
**Aceite:** informar subsistemas avaliados e indisponíveis em resultados incompletos.

### AT-04 — Diagnóstico térmico inconsistente

**Alta — problema comprovado.**

| Área | Atenção | Crítico |
|---|---:|---:|
| Dashboard | 40 °C | 48 °C |
| Estado geral | 43 °C | 52 °C |
| Diagnóstico térmico | 43 °C | 50 °C |
| Zonas térmicas | 43 °C | 55 °C |

O mesmo sensor pode receber classificações diferentes entre telas. O primeiro sensor considerado CPU/SoC, ou outro sensor disponível, ou a temperatura da bateria é usado como temperatura principal. São grandezas físicas distintas, não deveriam compartilhar limites indiscriminadamente.

Evidências: [SystemTelemetryRepository.kt — linhas 805–816](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L805-L816), [SystemTelemetryRepository.kt — linhas 902–906](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L902-L906), [SystemTelemetryRepository.kt — linhas 1006–1021](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1006-L1021); [DashboardScreen.kt — linhas 265–277](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/DashboardScreen.kt#L265-L277); [BatteryScreen.kt — linhas 161–170](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/BatteryScreen.kt#L161-L170).

THERMAL_STATUS_SHUTDOWN ("Corte Térmico") não é contemplado entre os estados críticos do diagnóstico; dependendo da temperatura, pode resultar em PASS.

**Impacto:** alertas contraditórios e possibilidade de classificar condição térmica grave como normal.  
**Correção:** classificar bateria, CPU/SoC e estado térmico oficial separadamente; priorizar PowerManager para pressão térmica.  
**Aceite:** todos os estados térmicos oficiais tratados coerentemente, inclusive emergência, desligamento e indisponibilidade.

### AT-05 — Temperaturas armazenadas em cache podem permanecer congeladas

**Alta — problema comprovado.**

collectThermalSnapshot() pode priorizar zonas antigas mesmo após leitura nova, quando não executa varredura completa. Evidência: [SystemTelemetryRepository.kt — linhas 746–825](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L746-L825), especialmente linha 805.

Sequência possível: usuário acessa bateria, registra temperaturas, retorna ao Dashboard, nova temperatura é lida, mas lista anterior continua prioritária.

**Impacto:** temperatura potencialmente congelada apresentada como atual.  
**Correção:** atualização individual de sensores, horário por leitura e prazo de validade.  
**Aceite:** mudanças observadas chegam à interface; dados antigos identificados como desatualizados.

### AT-06 — Conversão de unidades térmicas baseada em heurística

**Média — problema comprovado; ocorrência dependente do dispositivo.**

```kotlin
val celsius =
    if (rawTemp > 1000L || rawTemp < -1000L)
        rawTemp / 1000f
    else
        rawTemp.toFloat()
```

Evidências: [SystemTelemetryRepository.kt — linhas 754–757](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L754-L757); [SystemTelemetryRepository.kt — linhas 765–768](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L765-L768). A unidade é inferida pela magnitude, não pela fonte. Ex.: 1000 miligraus Celsius deveria representar 1 °C; o código interpreta 1000 °C e descarta.

**Impacto:** descarte ou interpretação incorreta de sensores.  
**Correção:** conversão específica por fonte documentada; rejeitar unidade indeterminada.  
**Aceite:** testes positivos, negativos, zero, limites e entradas inválidas.

### AT-07 — Possibilidade de falha na listagem de sensores térmicos

**Alta — risco condicional identificado no código.**

```kotlin
items(thermal.zones, key = { it.type })
```

Evidência: [BatteryScreen.kt — linhas 154–170](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/BatteryScreen.kt#L154-L170). Fabricantes podem disponibilizar sensores distintos com nomes/tipos iguais; o modelo não preserva identificador exclusivo.

**Impacto:** possível erro de composição, comportamento incorreto ou encerramento da tela com chaves duplicadas.  
**Correção:** identificar pelo identificador original da zona, não só pelo tipo.  
**Aceite:** dois ou mais sensores com mesmo nome exibidos sem exceções.

### AT-08 — Benchmark de memória com volume de dados incorreto

**Alta — problema matemático comprovado.**

Buffer 4 MiB, seis passagens, laço de quatro em quatro posições:

```kotlin
for (i in buffer.indices step 4) {
    buffer[i] = ((i + pass) and 0xFF).toByte()
    acc += buffer[i]
}
```

Taxa calculada pelo tamanho integral do buffer vezes seis. Evidência: [SystemTelemetryRepository.kt — linhas 1091–1103](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1091-L1103).

| Volume | Quantidade |
|---|---:|
| Considerado no cálculo | 24 MiB |
| Bytes explicitamente escritos pelo laço | 6 MiB |

O laço também lê posições do buffer. Nenhuma dessas contagens isoladamente comprova tráfego físico de RAM. Operação real, cálculo incompatível com bytes explicitamente processados; acumulador acc não usado no resultado final, risco de otimizações do compilador.

**Impacto:** taxas potencialmente superestimadas e comparação incorreta.  
**Correção:** metodologia com volume correto, resultado verificável, buffers adequados e múltiplas medições.  
**Aceite:** taxa corresponde ao volume efetivamente medido, metodologia e unidade explícitas.

### AT-09 — Benchmark de armazenamento influenciado pelo cache

**Alta — limitação metodológica comprovada.**

Arquivo de 4 MiB no cache do app, FileDescriptor.sync(), leitura imediata do mesmo arquivo. Evidência: [SystemTelemetryRepository.kt — linhas 1105–1137](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1105-L1137). A leitura pode ser atendida parcial ou integralmente pelo cache de páginas.

**Impacto:** resultado pode representar cache/memória em vez de armazenamento físico. Outros problemas: arquivo pequeno, ausência de múltiplas medições, ausência de distinção de leitura com/sem cache, exclusão do temporário não verificada.  
**Correção:** distinguir I/O observado pelo aplicativo de velocidade física, melhorar metodologia e verificar limpeza.  
**Aceite:** resultados reproduzíveis, metodologia documentada, sem alegar velocidade física não comprovada.

### AT-10 — Pontuação artificial do benchmark de CPU e desempenho global

**Média — problema comprovado.**

```kotlin
val cpuScore = (cpuOpsPerSec / 120L).toInt().coerceIn(100, 25000)
```

Score total combina CPU, memória e armazenamento com multiplicadores fixos. Evidências: [SystemTelemetryRepository.kt — linhas 1086–1089](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1086-L1089); [SystemTelemetryRepository.kt — linhas 1139–1140](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1139-L1140). Limites arbitrários fazem dispositivos diferentes receberem pontuação igual ao atingirem os limites.

**Impacto:** score sem referência padronizada ou comparabilidade demonstrada.  
**Correção:** privilegiar resultados absolutos verificáveis; se mantido score composto, versionar e documentar metodologia.  
**Aceite:** rastreabilidade às medições originais; sem apresentar score como classificação universal.

### AT-11 — Barra de diagnóstico sem diagnóstico executado

**Alta — indicador artificial comprovado.**

Na seção de relatórios, sem diagnóstico concluído, a barra recebe:

```kotlin
(100f - state.ram.usagePercent).coerceIn(10f, 100f)
```

Evidência: [DiagnosticsScreen.kt — linhas 374–383](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/DiagnosticsScreen.kt#L374-L383).

Exemplo matemático (não medição): RAM 65% → barra 35%, diagnóstico não executado. RAM 100% → barra 10% por limite inferior. RAM 0% → barra 100%. Não corresponde a diagnóstico nem ao progresso de geração de relatório.

**Impacto:** indicador visual sem significado operacional claro.  
**Correção:** eliminar fallback; resultado somente após diagnóstico, ou indicador indeterminado durante operação real.  
**Aceite:** nenhuma pontuação diagnóstica antes da conclusão do diagnóstico.

### AT-12 — Informações de processos limitadas pelo Android

**Média — limitação nativa com tratamento incompleto.**

Fontes: ActivityManager.runningAppProcesses, getProcessMemoryInfo(), Debug.MemoryInfo.totalPss. Evidência: [SystemTelemetryRepository.kt — linhas 237–268](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L237-L268). Desde Android 10 certas informações de memória são restritas a processos do próprio UID; frequência de consulta também limitada ([ActivityManager](https://developer.android.com/reference/android/app/ActivityManager#getProcessMemoryInfo(int%5B%5D))). totalPss é aceito sem distinguir zero medido de zero retornado por restrição.

**Impacto:** lista incompleta e possível consumo 0 B incorreto.  
**Correção:** identificar processos acessíveis, representar indisponibilidade e não anunciar inventário global.  
**Aceite:** processos inacessíveis não mensuráveis, nunca presumidos como zero.

### AT-13 — Informações dos núcleos da CPU presumidas

**Média — problema comprovado.**

Runtime.availableProcessors() é armazenado em cache; não necessariamente representa topologia física completa.

```kotlin
val online = readLongFromFile("$base/online")?.let { it == 1L } ?: true
```

Evidências: [SystemTelemetryRepository.kt — linhas 318–361](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L318-L361); [SystemTelemetryRepository.kt — linhas 427–439](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L427-L439); [CpuScreen.kt — linhas 150–182](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/CpuScreen.kt#L150-L182). Leitura bloqueada resulta em ONLINE.

**Impacto:** quantidade e estado dos núcleos potencialmente incorretos.  
**Correção:** distinguir processadores disponíveis, núcleos identificados e estados desconhecidos.  
**Aceite:** falha de leitura não convertida automaticamente em online.

### AT-14 — Inconsistências nas informações de armazenamento

**Média — problemas comprovados.**

StatFs sobre /data representa o sistema de arquivos consultado, não necessariamente capacidade física comercial.

| Problema | Evidência |
|---|---|
| Zero em caso de falha | [SystemTelemetryRepository.kt — linhas 530–535](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L530-L535) |
| Lista de volumes potencialmente desatualizada em relação ao resumo | [SystemTelemetryRepository.kt — linhas 537–546](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L537-L546) |
| Deduplicação por capacidade e espaço disponível, sem identidade do volume | [SystemTelemetryRepository.kt — linhas 582–608](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L582-L608) |
| Cache dependente de mais de um volume | [SystemTelemetryRepository.kt — linhas 522–527](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L522-L527) |
| Unidades binárias com rótulos GB/MB | [SystemTelemetryRepository.kt — linhas 1258–1268](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1258-L1268) |

**Impacto:** divergência Dashboard/tela de armazenamento/sistema Android.  
**Correção:** identidade estável de volumes, separar capacidade da partição e física, sincronizar dados, padronizar unidades; avaliar [StorageStatsManager](https://developer.android.com/reference/android/app/usage/StorageStatsManager) desde API 26 para complementar informações aplicáveis sem acesso indiscriminado a arquivos.  
**Aceite:** resumo e volumes coerentes, inclusive inserção/remoção de armazenamento externo.

### AT-15 — Classificação incompleta da saúde da bateria

**Média — problema comprovado.**

Diagnóstico considera nível, temperatura e superaquecimento. Bateria degradada, sobretensão e falha não especificada não recebem tratamento equivalente. Evidências: [SystemTelemetryRepository.kt — linhas 677–686](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L677-L686); [SystemTelemetryRepository.kt — linhas 984–1004](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L984-L1004). Corrente zero é descartada:

```kotlin
.takeIf { it != Int.MIN_VALUE && it != 0 }
```

Evidência complementar: [SystemTelemetryRepository.kt — linhas 689–694](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L689-L694). Zero pode ser válido.

**Impacto:** diagnóstico positivo diante de estados anormais e perda de leituras legítimas.  
**Correção:** estados tipados de saúde, distinguir zero de indisponibilidade e indicar sentido da corrente. Saúde nativa não é percentual de desgaste/capacidade original/vida útil restante.  
**Aceite:** testar cada estado de saúde, carga, descarga, corrente zero e propriedade não suportada.

### AT-16 — Cores dos indicadores com significado invertido

**Média — problema comprovado.**

CircularTelemetryGauge aplica alerta a partir de 78% e crítico a partir de 90%, inclusive bateria. LinearMetricBar usa regra semelhante e força preenchimento mínimo de 2% mesmo quando valor é zero. Evidências: [TelemetryCharts.kt — linhas 80–91](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/components/TelemetryCharts.kt#L80-L91); [BatteryScreen.kt — linhas 75–83](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/BatteryScreen.kt#L75-L83); [KernelCards.kt — linhas 220–245](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/components/KernelCards.kt#L220-L245).

**Impacto:** bateria cheia pode receber cores críticas; representação visual contraditória/enganosa.  
**Correção:** escalas específicas por métrica e zero visual real.  
**Aceite:** carga elevada não classificada como problema só pelo percentual.

### AT-17 — Identificação da GPU confundida com aceleração gráfica comprovada

**Média — limitação metodológica comprovada.**

Contexto EGL/OpenGL ES consulta GL_VENDOR, GL_RENDERER, GL_VERSION. Evidência: [GpuInfoCollector.kt — linhas 22–84](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/GpuInfoCollector.kt#L22-L84). Identificação/contexto não comprovam aceleração física; pode haver software/virtualização. Diagnóstico "Aceleração OpenGL ES / GPU" retorna PASS quando identificação disponível ([SystemTelemetryRepository.kt — linhas 1036–1044](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1036-L1044)).

**Impacto:** conclusão gráfica além do que foi medido.  
**Correção:** separar identificação do renderizador, disponibilidade de contexto e desempenho medido.  
**Aceite:** renderização por software não classificada automaticamente como aceleração física confirmada.

### AT-18 — Histórico de métricas sem rastreabilidade temporal

**Média — problema comprovado.**

Histórico armazena somente números, sem instante, fonte, intervalo efetivo, lacunas ou mudanças de metodologia. Gráfico distribui pontos uniformemente e interpola. Evidências: [SystemTelemetryRepository.kt — linhas 70–73](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L70-L73), [SystemTelemetryRepository.kt — linhas 173–181](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L173-L181); [SystemTelemetryModels.kt — linhas 164–165](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/model/SystemTelemetryModels.kt#L164-L165); [TelemetryCharts.kt — linhas 198–218](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/components/TelemetryCharts.kt#L198-L218), [TelemetryCharts.kt — linhas 250–269](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/components/TelemetryCharts.kt#L250-L269). Interpolação não é simulação fraudulenta por si só; problema é continuidade sem indicar intervalos/origens diferentes.

**Impacto:** interpretação temporal incorreta.  
**Correção:** amostras com valor, timestamp, fonte, disponibilidade; separar séries incompatíveis.  
**Aceite:** lacunas/mudanças de fonte não produzem falsa continuidade gráfica.

### AT-19 — Relatórios podem misturar dados de momentos diferentes

**Média — problema comprovado.**

Exportação combina snapshot atual com último diagnóstico e benchmark. Modelos têm timestamps próprios, mas relatório destaca data de geração. Evidências: [KernelXViewModel.kt — linhas 232–235](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/KernelXViewModel.kt#L232-L235); [SystemTelemetryRepository.kt — linhas 1156–1214](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1156-L1214). Relatório anunciado como completo não inclui todas as métricas detalhadas.

**Impacto:** medição antiga pode ser interpretada como atual.  
**Correção:** horário, origem e disponibilidade de cada bloco; definir conteúdo do relatório.  
**Aceite:** distinguir métricas atuais de anteriores e dados ausentes de valores reais.

### AT-20 — Monitoramento desatualizado e tratamento incompleto de erros

**Alta — problemas comprovados.**

Coleta concorrente; algumas falhas ignoradas, outras interrompem coleta integral. Evidências: [SystemTelemetryRepository.kt — linhas 129–168](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L129-L168), [SystemTelemetryRepository.kt — linhas 293–315](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L293-L315), [SystemTelemetryRepository.kt — linhas 622–635](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L622-L635), [SystemTelemetryRepository.kt — linhas 1228–1235](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L1228-L1235); [KernelXViewModel.kt — linhas 141–182](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/KernelXViewModel.kt#L141-L182); [ManualRefreshCoordinator.kt — linhas 44–66](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/ManualRefreshCoordinator.kt#L44-L66). Exceções que chegam ao ViewModel pausam monitoramento sem apresentar motivo específico na tela correspondente. Leituras antigas permanecem; falhas podem ser atribuídas a SELinux sem comprovação; faltam estados de erro individuais. Sistema Android é rota estática apesar de mostrar uptime ([KernelXApp.kt — linhas 152–158](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/KernelXApp.kt#L152-L158)).

**Impacto:** congelamento, coleta parcial sem identificação, retomada manual.  
**Correção:** isolar falhas por coletor, estados de disponibilidade, idade da leitura e recuperação controlada.  
**Aceite:** falha da GPU, por exemplo, não impede bateria/RAM de atualizar.

### AT-21 — Consumo de recursos e interferência nas próprias medições

**Média — risco técnico; impacto quantitativo depende de testes físicos.**

Coleta periódica consulta RAM, CPU, armazenamento, bateria e temperatura mesmo quando usuário está focado em um subsistema. Evidências: [SystemTelemetryRepository.kt — linhas 117–168](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt#L117-L168); [KernelXViewModel.kt — linhas 141–177](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/KernelXViewModel.kt#L141-L177). Cache reduz operações, mas monitoramento utiliza recursos que pretende analisar. Benchmark pode concorrer com coleta.

Não há comprovação de consumo excessivo de bateria nesta auditoria. Riscos: ausência de cancelamento na interface do benchmark; ausência de verificação térmica prévia; benchmark pode continuar fora do primeiro plano enquanto ViewModel estiver ativo; consultas térmicas forçadas podem ultrapassar cadência recomendada do getThermalHeadroom() em alguns dispositivos ([PowerManager](https://developer.android.com/reference/android/os/PowerManager#getThermalHeadroom(int))).

**Impacto:** interferência potencial nas medições, aquecimento/consumo a quantificar.  
**Correção:** coleta adaptativa, suspensão controlada de monitoramento durante benchmark, cancelamento cooperativo e avaliação térmica.  
**Aceite:** medir CPU, memória, temperatura e energia antes/depois com [ferramentas de profiling Android](https://developer.android.com/studio/profile).

### AT-22 — Verificação de atualizações funcionalmente incompleta

**Média — limitação comprovada.**

"Verificar Atualizações" faz GET HTTPS e mostra resposta, sem interpretar versão remota estruturada, comparar com instalada, identificar atualização ou concluir atualizada/desatualizada. Sem serviço padrão. Evidência: [UpdateChecker.kt — linhas 31–93](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/update/UpdateChecker.kt#L31-L93).

**Impacto:** consulta de conectividade/resposta HTTPS, não verificador completo de versões.  
**Correção:** definir se manter consulta de serviço ou complementar com protocolo estruturado; não exige contratar backend adicional para corrigir identificação da função.  
**Aceite:** distinguir servidor acessível, versão atual, atualização disponível e resposta inválida.

### AT-23 — Validação inconsistente entre configurações e backup

**Média — problema comprovado.**

Backup rejeita URLs acima de 2048 caracteres e certas entradas; configuração normal não aplica necessariamente os mesmos critérios. Evidências: [PreferenceBackup.kt — linhas 26–33](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/preferences/PreferenceBackup.kt#L26-L33); [KernelPreferencesRepository.kt — linhas 41–43](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt#L41-L43); [SettingsScreen.kt — linhas 219–228](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/main/java/com/example/ui/screens/SettingsScreen.kt#L219-L228). Pode salvar configuração aceita na interface e rejeitada no backup. Limitações adicionais: exportar/importar com provedores reais; confirmação de importação só informa URL configurada, não o endereço.

**Impacto:** configuração válida pela UI pode não ser exportável/restaurável.  
**Correção:** validador único de preferências e melhor confirmação de restauração.  
**Aceite:** toda configuração aceita pode ser exportada e restaurada.

### AT-24 — Cobertura insuficiente dos testes de precisão

**Alta — lacuna de validação comprovada.**

Testes verificam execução, navegação, estado, disponibilidade e certas condições diagnósticas; aprovação não demonstra precisão integral.

| Evidência | Limitação |
|---|---|
| [ExampleRobolectricTest.kt — linhas 33–43](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/test/java/com/example/ExampleRobolectricTest.kt#L33-L43) | Existência de snapshot, núcleos, score na faixa |
| [BenchmarkCoordinatorTest.kt — linhas 21–39](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/test/java/com/example/BenchmarkCoordinatorTest.kt#L21-L39) | Coordenação com resultado sintético |
| [KernelXTestSuite.kt — linhas 587–598](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/app/src/test/java/com/example/KernelXTestSuite.kt#L587-L598) | Cache e disponibilidade básica |
| [android_runtime.py — linhas 175–190](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/tools/audit/android_runtime.py#L175-L190) | Execução/presença dos resultados, não precisão numérica |
| [android_runtime.py — linhas 198–245](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/tools/audit/android_runtime.py#L198-L245) | Seletor, cancelamento e reset; não ciclo físico completo de exportar/importar |

Dados sintéticos em testes não são evidência de mocks no app distribuído. Testes podem aprovar execução apesar de incorreções metodológicas.

**Impacto:** falsos positivos de validação.  
**Correção:** testes de precisão, fórmulas determinísticas, fontes indisponíveis controladas e referências independentes.  
**Aceite:** cálculo incorreto não aprovado apenas porque tela abriu e apresentou resultado.

### AT-25 — Divergência entre backup implementado e política vigente

**Alta — pendência conhecida e comprovada.**

Backup automático substituído pelo manual; política pública ainda descreve comportamento anterior. Proposta registrada no [doc 35](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/db6a0784857b7627dc014c41d8546b8d577051fd/docs/35%20-%20REGISTRO%20DE%20DECIS%C3%95ES%20E%20FICHA%20PRELIMINAR.md), aguardando aprovação. Frente de políticas temporariamente suspensa, sem intervenção nesta etapa.

**Impacto:** divergência entre comportamento e informações ao usuário na eventual distribuição.  
**Aceite futuro:** correspondência integral entre implementação, política e declarações da loja.

## 4. Consolidação dos problemas

25 achados técnicos e pendências.

| Criticidade | Quantidade |
|---|---:|
| Crítica | 0 |
| Alta | 12 |
| Média | 13 |
| Baixa | 0 |
| Total | 25 |

**Errata de consolidação:** a resposta original mostrava 11 altas e 14 médias; a recontagem dos rótulos individuais AT-01 a AT-25 resulta em 12 altas (AT-01, 02, 03, 04, 05, 07, 08, 09, 11, 20, 24, 25) e 13 médias. Nenhuma classificação individual foi alterada. Não significa que todos os riscos condicionais foram reproduzidos fisicamente.

Não foi identificada evidência suficiente para declarar vulnerabilidade explorável crítica ou perda generalizada de dados. Achados de criticidade alta comprometem a finalidade central: informações confiáveis.

## 5. Existem ferramentas falsas ou simuladas?

| Ferramenta/indicador | Diagnóstico |
|---|---|
| Utilização global da CPU | Parcialmente incorreta por substituição de métricas |
| Frequência dos núcleos | Real quando acessível; online pode ser presumido |
| Temperatura | Origem real quando disponível; cache/interpretação problemáticos |
| RAM | Dados nativos; tratamento insuficiente de indisponibilidade |
| Armazenamento | Dados reais de partições; inconsistências de apresentação |
| Score de saúde | Critérios arbitrários |
| Benchmark CPU | Operações reais; score arbitrário |
| Benchmark RAM | Operações reais; erro de contabilização |
| Benchmark armazenamento | I/O real; influência de cache |
| Barra de relatórios | Fallback artificial comprovado |
| Verificação de atualizações | Implementação parcial |
| Animações de telemetria | Interpolação visual com limitações |
| Indicadores de diagnóstico/benchmark em execução | Vinculados aos estados da operação, sem evidência de temporizador falso nos fluxos examinados |

Não foi encontrada evidência de gerador generalizado de valores aleatórios para simular métricas. Foram encontrados valores presumidos, substituições inadequadas, pontuações artificiais e erros metodológicos capazes de produzir resultados enganosos sem mock explícito.

## 6. Precisamos adicionar permissões?

Recomendação: não adicionar novas permissões na primeira rodada.

| Recurso | Decisão proposta |
|---|---|
| RAM global | Manter API nativa |
| Bateria | Manter API nativa |
| Armazenamento global | Melhorar APIs de consulta |
| Temperatura da bateria | Manter sensor nativo |
| Estado térmico | Priorizar PowerManager |
| CPU global bloqueada | Informar indisponibilidade |
| Consumo do próprio aplicativo | Identificar separadamente |
| Memória de outros aplicativos | Respeitar restrições Android |
| Root | Não exigir |
| Acessibilidade | Não utilizar para contornar restrições |
| Acesso total aos arquivos | Não solicitar |
| Acesso de uso | Avaliar apenas mediante requisito futuro justificado |

Regras SELinux restringem determinados arquivos /proc, inclusive /proc/stat e /proc/loadavg; permissão comum não garante acesso. Referência: [SELinux no Android](https://source.android.com/docs/security/features/selinux). PACKAGE_USAGE_STATS disponibiliza estatísticas de uso autorizadas, mas não libera telemetria global de CPU ou acesso irrestrito à RAM de outros processos. Referência: [UsageStatsManager](https://developer.android.com/reference/android/app/usage/UsageStatsManager).

## 7. Riscos perante a Google Play

Sem reabrir frente de conformidade:

| Risco | Prioridade |
|---|---|
| Estimativa apresentada como medição real | Alta |
| Saúde ótima com dados indisponíveis | Alta |
| Benchmark com metodologia incorreta | Alta |
| Anunciar recursos incompatíveis com restrições Android | Alta |
| Consumo excessivo de bateria, se confirmado | Média |
| Permissões sem necessidade funcional | Preventiva |
| Divergência da política de backup | Alta antes da distribuição |

Políticas Google Play exigem representação precisa de funcionalidades, sem alegações enganosas ([Política de comportamento enganoso](https://support.google.com/googleplay/android-developer/answer/9888077)). Não se afirma rejeição automática; riscos a eliminar antes de submissão.

## 8. Plano de implementação recomendado

Não corrigir 25 itens de maneira isolada/desordenada. Organizar oito etapas e dependências.

| Etapa | Atividade e escopo | Achados | Prioridade |
|---|---|---|---|
| ET-01 | Confiabilidade da arquitetura de telemetria: disponibilidade, origem, timestamp, erros, validade | AT-02, AT-18, AT-20 | Máxima |
| ET-02 | Interpretação CPU: separar carga global, frequência, núcleos e processo | AT-01, AT-13 | Alta |
| ET-03 | Métricas térmicas e bateria: sensores, unidades, cache, limites, estados oficiais | AT-04, AT-05, AT-06, AT-07, AT-15 | Alta |
| ET-04 | RAM, armazenamento e GPU: disponibilidade, volumes, identidade, restrições | AT-12, AT-14, AT-17 | Alta |
| ET-05 | Benchmarks: metodologia, contabilização, repetibilidade, resultados | AT-08, AT-09, AT-10 | Alta |
| ET-06 | Diagnósticos e interface: scores, barras, alertas, relatórios, apresentação confiável | AT-03, AT-11, AT-16, AT-19 | Alta |
| ET-07 | Eficiência e funcionalidades complementares: consumo, cancelamento, atualização, consistência do backup | AT-21, AT-22, AT-23 | Média/alta |
| ET-08 | Validação multidispositivo: precisão, regressões, desempenho, compatibilidade | AT-24 | Obrigatória |

AT-25 permanece na frente de políticas suspensa.

### 8.1 Dependências

```mermaid
flowchart TD
    A[ET-01 Arquitetura de telemetria] --> B[ET-02 CPU]
    A --> C[ET-03 Termica e bateria]
    A --> D[ET-04 RAM disco e GPU]
    B --> E[ET-05 Benchmarks]
    D --> E
    B --> F[ET-06 Diagnosticos e interface]
    C --> F
    D --> F
    E --> F
    F --> G[ET-07 Eficiencia e ferramentas]
    G --> H[ET-08 Homologacao]
```

ET-02/03/04 podem ser coordenadas em paralelo após definição da arquitetura básica. Testes acompanham cada implementação, não só etapa final.

## 9. Proposta arquitetural central

Métricas frequentemente representadas apenas por números e textos. Proposta de contrato comum, sem implementação autorizada:

```kotlin
data class MetricReading<T>(
    val value: T?,
    val source: MetricSource,
    val quality: MetricQuality,
    val timestamp: Long?,
    val status: MetricStatus
)
```

| Estado proposto | Significado |
|---|---|
| MEASURED | Medição da fonte correspondente |
| DERIVED | Valor calculado de dados reais |
| ESTIMATED | Aproximação identificada |
| CACHED | Última leitura válida armazenada |
| UNAVAILABLE | Informação indisponível |
| RESTRICTED | Acesso comprovadamente restrito |
| ERROR | Falha na obtenção |
| STALE | Leitura desatualizada |
| LOADING | Coleta ainda não concluída |

Exemplo de apresentação futura, valores exclusivamente demonstrativos:

| Métrica | Valor | Origem/situação |
|---|---|---|
| Utilização global CPU | N/D | Acesso restrito pelo sistema |
| CPU do próprio aplicativo | 2,3% | Tempo de CPU do processo |
| Temperatura da bateria | 34,2 °C | BatteryManager, leitura disponível |
| Temperatura da CPU | N/D | Sensor não acessível |

Preservar riqueza visual, garantindo significado técnico verificável. Tipos acima são conceituais; qualidade, disponibilidade e validade temporal devem ser especificadas antes de codificar.

## 10. Critérios objetivos de homologação

| Etapa | Critério obrigatório |
|---|---|
| ET-01 | Distinguir zero, indisponibilidade, erro e leitura antiga; ausência não gera ótimo automaticamente |
| ET-02 | Nenhuma frequência ou métrica do processo próprio apresentada como carga global |
| ET-03 | Conversão correta, sensores exclusivos, estados coerentes, ausência de congelamento |
| ET-04 | Coerência fontes nativas, RAM, armazenamento, identificação gráfica |
| ET-05 | Fórmulas verificáveis, volume correto, repetibilidade, limites do cache identificados |
| ET-06 | Nenhum score fictício antes da operação; relatórios com origem e horário |
| ET-07 | Cancelamento seguro, falhas tratadas, preferências compatíveis com backup, ausência de regressão de consumo |
| ET-08 | Testes unitários, integração, emulador e físicos dirigidos aprovados |

### Matriz mínima proposta

| Android | Objetivo |
|---|---|
| 7 — API 24/25 | Compatibilidade mínima declarada |
| 8/9 — API 26–28 | Restrições de telemetria e legado |
| 10 — API 29 | Restrições de memória dos processos, estado térmico |
| 11 — API 30 | Headroom térmico, restrições de armazenamento |
| 12/13 — API 31–33 | Informações SoC, diferenças de comportamento |
| 14/15 — API 34–35 | Restrições e comportamento contemporâneo |
| 16 — API 36 | Compatibilidade com target SDK atual |

Homologação física idealmente inclui Samsung, Motorola e Xiaomi, processadores de plataformas distintas. Comparar com referências independentes; ADB pode ter privilégios diferentes dos do app.

## 11. Regressões a evitar

Preservar nove rotas, identidade visual, temas claro/escuro, pausa/retomada, atualização manual, backup manual e preferências, geração/compartilhamento de relatórios, suporte/canais oficiais, API 24+, documentação/evidências/histórico. Alterações no modelo devem ser coordenadas com coletores, telas, diagnóstico, benchmark, relatórios e testes para evitar inconsistências na transição.

## 12. Parecer técnico final

Corrigir confiabilidade das funcionalidades existentes antes de acrescentar ferramentas. Problema central: tratamento insuficientemente rigoroso de origem, significado, disponibilidade e validade, não falta de permissões.

> É preferível apresentar uma informação indisponível a apresentar uma informação incorreta como se fosse real.

Primeira atividade proposta: ET-01 — Reestruturação do contrato de confiabilidade da telemetria, base das demais correções.

| Atividade | Estado na auditoria |
|---|---|
| Consulta ao repositório | Realizada |
| Rastreamento das principais métricas | Realizado |
| Análise dos cálculos | Realizada |
| Identificação de problemas | Realizada |
| Planejamento das correções | Proposto |
| Testes físicos novos | Não realizados |
| Alterações no código-fonte | Nenhuma |
| Alterações na documentação durante o diagnóstico | Nenhuma |
| Commits durante o diagnóstico | Nenhum |
| Implementações | Não iniciadas |

O diagnóstico permanece exclusivamente diagnóstico. A autorização posterior do titular permite apenas criar a branch de correções a partir da main e registrar esta auditoria. Não autoriza implementar ET-01 ou outras etapas, alterar documentos anteriores, homologar, mergear, gerar release ou publicar. Aguardar definição e autorização expressa de cada próxima atividade.

## Referências técnicas complementares

As evidências de código acima são links permanentes ao SHA auditado. Referências oficiais para limitações e validação: [ActivityManager](https://developer.android.com/reference/android/app/ActivityManager), [BatteryManager](https://developer.android.com/reference/android/os/BatteryManager), [StatFs](https://developer.android.com/reference/android/os/StatFs), [PowerManager](https://developer.android.com/reference/android/os/PowerManager), [HardwarePropertiesManager](https://developer.android.com/reference/android/os/HardwarePropertiesManager), [StorageStatsManager](https://developer.android.com/reference/android/app/usage/StorageStatsManager), [UsageStatsManager](https://developer.android.com/reference/android/app/usage/UsageStatsManager), [SELinux](https://source.android.com/docs/security/features/selinux), [Linux CPUFreq](https://docs.kernel.org/admin-guide/pm/cpufreq.html), [Android profiling](https://developer.android.com/studio/profile), [Google Play — comportamento enganoso](https://support.google.com/googleplay/android-developer/answer/9888077). A análise estática não confirma incidência física, precisão quantitativa, elegibilidade Play ou vulnerabilidade explorável. Não realizar nova homologação sem autorização.
