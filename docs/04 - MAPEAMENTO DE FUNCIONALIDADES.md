# 04 — MAPEAMENTO DE FUNCIONALIDADES

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Catálogo
Estado de cada ID: IMPLEMENTADO no baseline, não homologado. Caminhos de tela relativos a `app/src/main/java/com/example/ui/screens/` (KernelXApp em ui/). Métodos no collector/ViewModel/preferências/update descritos no 03. Dependências comuns Compose, coroutines, modelos e APIs Android; F14 Internet, F11/F10 intents e ação do usuário; demais sem permissão sensível declarada. Erros: tratar fontes indisponíveis sem inventar, rede retorna Error, diagnóstico/benchmark requerem teste de falha. Cada critério/teste é proposto, não executado. Risco comum: alteração de navegação, nulos, coleta indevida, semântica ou compartilhamento.

| ID | Objetivo | Fluxo/rota | Arquivo | Método | Regra/limite/critério e risco | Teste existente ou pendente |
| --- | --- | --- | --- | --- | --- | --- |
| F01 | Visão geral | overview | DashboardScreen.kt | collectSnapshot / evaluateSystemHealth | Resumo de métricas e saúde; testar valores ausentes e rótulos | UI/navegação |
| F02 | RAM | ram | RamScreen.kt | collectRamSnapshot / parseProcMemInfo | Uso e processos visíveis; testar fallback e limite de acesso | snapshot |
| F03 | CPU | cpu | CpuScreen.kt | collectCpuSnapshot / readCpuUsagePercent / readCpuCoreInfo | Frequências/núcleos/uso; testar delta e fontes bloqueadas | snapshot |
| F04 | Armazenamento | storage | StorageScreen.kt | collectStorageSnapshot / safeStatFs | Volumes/espaço acessível; testar cache e ausência de volumes | snapshot/cache |
| F05 | Bateria e térmica | battery | BatteryScreen.kt | collectBatterySnapshot / collectThermalSnapshot | Nível/saúde/temperatura; testar nulos/unidades | snapshot |
| F06 | Sistema Android | system | AndroidSystemScreen.kt | getOrBuildSystemInfo | Build, kernel, hardware, fingerprint; testar indisponibilidade | snapshot |
| F07 | GPU | overview / diagnostics | DashboardScreen.kt / DiagnosticsScreen.kt | GpuInfoCollector / warmUpGpuMetadata | Inicialização diferida/metadados; testar cache e fallback | GPU/cache |
| F08 | Diagnóstico | diagnostics | DiagnosticsScreen.kt | runDiagnostics / runFullDiagnostics | Ação explícita, checagens e relatório; testar guard de execução | snapshot/diagnóstico |
| F09 | Benchmark | diagnostics | DiagnosticsScreen.kt | runBenchmark / runFullBenchmark | CPU/RAM/I/O privado; testar conclusão, falha e remoção de temporário | dedicado pendente |
| F10 | Exportação de relatório | diagnostics | DiagnosticsScreen.kt | buildDeviceReport | Copiar ou Sharesheet por ação explícita; testar conteúdo/cancelamento | dedicado pendente |
| F11 | Criador e contatos | creator | CreatorDashboardScreen.kt | openExternalUrl / sendEmailToDeveloper | Links fixos, WhatsApp, e-mail; testar ausência de handler | links/UI |
| F12 | Tema | settings | SettingsScreen.kt | setDarkMode | Persistir seleção; testar reinício | preferências |
| F13 | Intervalo de amostragem | settings | SettingsScreen.kt | setSamplingInterval | Persistir; loop limita 750–5000 ms; padrão 1500 | preferências |
| F14 | Consulta de atualizações | settings | SettingsScreen.kt | checkForUpdates / UpdateChecker.check | GET manual, estados; sem instalação; testar rede/erro | preferências; rede pendente |
| F15 | Limpar preferências | settings | SettingsScreen.kt | clearAllPreferences | Confirmação e defaults; não limpa arquivos de terceiros | preferências |
| F16 | Controle de monitoramento | overview / diagnostics | KernelXApp.kt / DiagnosticsScreen.kt | startSmartTelemetryLoop / refreshNow / toggleMonitoringPaused | Suspender background/pausa/tela estática; testar retorno | polling |

Fontes [`app/src/main/java/com/example/ui/KernelXApp.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXApp.kt), [`app/src/main/java/com/example/ui/KernelXViewModel.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXViewModel.kt), [`app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt), [`app/src/test/java/com/example/KernelXTestSuite.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/test/java/com/example/KernelXTestSuite.kt). Privacidade interna ausente, release não comprovado. Referências Firebase/Gemini inativas não são funcionalidades.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Atualização F08/F14/F17
F08: texto de diagnóstico distingue leitura indisponível de valor 0, sem atestação de segurança ou alteração de score. F14: somente HTTPS, host sem esquema, rejeição de credenciais/fragmento/HTTP, até 5 redirects e 300 caracteres; usa URL editada, sem salvar novas inválidas. F17: Definições → Privacidade e dados, diálogo informativo abre/fecha; sem nova rota, sem permissão nova; não substitui política oficial. Teste Robolectric aprovado; dispositivos e política final pendentes. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Lote 03 — 05/12/2026
F10: teste de conteúdo clipboard/chooser por ação explícita; F11: selo de verificação sem prova retirado, créditos/contatos mantidos; F17: link oficial condicional por PRIVACY_POLICY_URL, vazio por padrão; não confundir com política publicada. Novos testes em CI.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.
