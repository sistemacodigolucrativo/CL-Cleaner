# 31 — MATRIZ DE RASTREABILIDADE

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Matriz
Cada ID CL- preserva requisito B/A/M/P; sem correções implementadas. Critérios e arquivos potenciais no [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md). Evidência de origem AUD-001, árvore 460aa320c1c684ed838668b84c08e91c599634b6. Atualizar linha a cada mudança.

| Requisito | Tarefa | Implementação | Arquivos modificados | Teste/critério previsto | Resultado/evidência | Commit correção | Homologação |
| --- | --- | --- | --- | --- | --- | --- | --- |
| B01 | CL-B01 | Análise/validação | docs/09,16,33 | Texto reflete dados, finalidade, retenção, exclusão, segurança, contato e identidade; revisão pelo responsável | Minuta atualizada; titular, contato, retenção e revisão pendentes | Lote 02 (Git) | Não homologado |
| B02 | CL-B02 | Bloqueado | docs/09,16,33 | Abrir URL pública sem login, geobloqueio ou edição pelo visitante; não PDF | Aguardando política final e hospedagem pública | Lote 02 (Git) | Não homologado |
| B03 | CL-B03 | Implementação parcial/validação | SettingsScreen.kt, KernelXTestSuite.kt | Link ou texto acessível; testar abertura e tema claro/escuro | Aviso interno implementado (parcial); falta política oficial/link e teste final | ed7b8d9fd244b94c93b3cdbfa1b85b47133b6f9b | Não homologado |
| B04 | CL-B04 | Análise/validação | docs/09,16,33 | bundleRelease produz AAB; registrar logs e hash, instalar APK derivado | Workflow candidato AAB com chave descartável; falta AAB autorizado para upload | Lote 02 (Git) | Não homologado |
| B05 | CL-B05 | Bloqueado | docs/09,16,33 | Verificar assinatura e certificado, sem segredo | Chave CI não é chave de upload; certificado oficial pendente | Lote 02 (Git) | Não homologado |
| B06 | CL-B06 | Bloqueado | docs/09,16,33 | Evidência de configuração e certificado | Requer configuração Play App Signing no Console | Lote 02 (Git) | Não homologado |
| B07 | CL-B07 | Análise/validação | docs/09,16,33 | Inspecionar manifesto final e registrar componentes/permissões | CI extrai manifesto release; conferir resultado | Lote 02 (Git) | Não homologado |
| B08 | CL-B08 | Análise/validação | docs/09,16,33 | Comparar fonte/final e justificar permissões | Confrontar manifesto final com permissões/SDKs | Lote 02 (Git) | Não homologado |
| B09 | CL-B09 | Análise/validação | docs/09,16,33 | Inventariar ABIs, comprovar ausência de nativos ou suporte exigido | CI inventaria bibliotecas nativas; conferir resultado | Lote 02 (Git) | Não homologado |
| B10 | CL-B10 | Análise/validação | docs/09,16,33 | Inspecionar nativos/alinhamento se presentes; testar ambiente 16 KB | Inventário nativo e teste real 16 KB conforme aplicabilidade | Lote 02 (Git) | Não homologado |
| B11 | CL-B11 | Análise/validação | docs/09,16,33 | Relatório releaseRuntimeClasspath e conteúdo final; classificar SDKs | CI gera releaseRuntimeClasspath e entradas AAB; conferir resultado | Lote 02 (Git) | Não homologado |
| B12 | CL-B12 | Análise/validação | docs/09,16,33 | Mapa por origem, destino, finalidade, retenção, consentimento; confrontar tráfego | Inventário avançado; servidor, retenção, backup e artefato final pendentes | Lote 02 (Git) | Não homologado |
| B13 | CL-B13 | Bloqueado | docs/09,16,33 | Respostas correspondentes a inventário e SDKs; evidência redigida | Data Safety preliminar no 33; não enviado | Lote 02 (Git) | Não homologado |
| A01 | CL-A01 | Implementação parcial/validação | UpdateChecker.kt, SettingsScreen.kt, KernelXViewModel.kt, AndroidManifest.xml, UpdateCheckerTest.kt | Testar HTTP/HTTPS/erro; exigir transporte seguro se dados pessoais/sensíveis; preservar função | HTTPS obrigatório; 11 grupos JVM simulados PASS; rede Android real pendente | ed7b8d9fd244b94c93b3cdbfa1b85b47133b6f9b | Não homologado |
| A02 | CL-A02 | Análise/validação | docs/09,16,33 | Inspecionar requisição e tráfego controlado; identificar IP, cabeçalhos e dados | GET inspecionado e simulado; tráfego real e endpoint pendentes | Lote 02 (Git) | Não homologado |
| A03 | CL-A03 | Bloqueado | docs/09,16,33 | Obter documentação/logs redigidos ou registrar bloqueio | Obter logs/retenção do operador do endpoint | Lote 02 (Git) | Não homologado |
| A04 | CL-A04 | Análise/validação | docs/09,16,33 | Inventariar fontes/destinos CPU, GPU, RAM, armazenamento, bateria, temperatura | Inventário de hardware no 09; revisão | Lote 02 (Git) | Não homologado |
| A05 | CL-A05 | Análise/validação | docs/09,16,33 | Registrar processos visíveis e limites do Android | Inventário de processos no 09; revisão | Lote 02 (Git) | Não homologado |
| A06 | CL-A06 | Análise/validação | docs/09,16,33 | Mapear geração, persistência, cópia e compartilhamento | Inventário de diagnóstico no 09; revisão | Lote 02 (Git) | Não homologado |
| A07 | CL-A07 | Análise/validação | docs/09,16,33 | Distinguir build fingerprint de ID único; mapear relatório/destinos | Fingerprint ausente nos textos exportáveis; revisão | Lote 02 (Git) | Não homologado |
| A08 | CL-A08 | Análise/validação | docs/09,16,33 | Testar cópia e Sharesheet por ação explícita, conteúdo e cancelamento | Fluxo estático identificado; testar clipboard/chooser real | Lote 02 (Git) | Não homologado |
| A09 | CL-A09 | Implementação parcial/validação | app/src/main/assets/licenses/* | Inventário com licença/autorização verificável | OFL/avisos adicionados; autoria imagens/ícones e proveniência TTF pendentes | becf4ad47b837edb1a60ad7deb6754e400e69aa5 | Não homologado |
| A10 | CL-A10 | Implementação parcial/validação | DiagnosticsScreen.kt, SystemTelemetryRepository.kt, ExampleRobolectricTest.kt | Conferir rótulos/capacidade real; testar indisponibilidade | Textos diagnósticos corrigidos; novos testes CI pendentes | 2ae7d978d6acdfe133d2f22267ef6c7d8374178e | Não homologado |
| A11 | CL-A11 | Análise/validação | docs/09,16,33 | Revisar textos e imagens; comprovar autorização se alegada | Revisão das imagens principais e código; ficha/titularidade pendentes | Lote 02 (Git) | Não homologado |
| A12 | CL-A12 | Bloqueado | docs/09,16,33 | Testes locais, nove rotas e F01–F16; guardar logs | CI testa debug/lint; falta release final em dispositivo | Lote 02 (Git) | Não homologado |
| A13 | CL-A13 | Bloqueado | docs/09,16,33 | Inspecionar código, permissões, rede, instalação; registrar limites | Depende do AAB final, runtime, rede e testes | Lote 02 (Git) | Não homologado |
| M01 | CL-M01 | Análise/validação | docs/09,16,33 | Testar backup/restauração; documentar categorias | Backup habilitado; teste restauração real pendente | Lote 02 (Git) | Não homologado |
| M02 | CL-M02 | Análise/validação | docs/09,16,33 | Listar chaves, defaults e reset; testar persistência | DataStore documentado; teste Robolectric em CI | Lote 02 (Git) | Não homologado |
| M03 | CL-M03 | Bloqueado | docs/09,16,33 | Conferir titular; não editar marca sem autorização | Identidade divergente, aguarda titular | Lote 02 (Git) | Não homologado |
| M04 | CL-M04 | Bloqueado | docs/09,16,33 | Comparar versionCode com histórico real | VersionCode 1; histórico Play desconhecido | Lote 02 (Git) | Não homologado |
| M05 | CL-M05 | Análise/validação | docs/09,16,33 | Distinguir catálogo, plugin e SDK ativo; não remover automaticamente | Dependências finais em análise no CI | Lote 02 (Git) | Não homologado |
| M06 | CL-M06 | Implementação parcial/validação | .github/workflows/conformidade.yml | Se autorizado, pipeline produz AAB sem expor segredos e sem publicar | Workflow conformidade.yml implementado e acionado; não usa segredos de produção | ed7b8d9fd244b94c93b3cdbfa1b85b47133b6f9b | Não homologado |
| P01 | CL-P01 | Preparação; bloqueado Console | docs/33 | Campo salvo e URL acessível | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P02 | CL-P02 | Preparação; bloqueado Console | docs/33 | Questionário coerente, classificação registrada | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P03 | CL-P03 | Preparação; bloqueado Console | docs/33 | Público definido pelo responsável; validar famílias se aplicável | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P04 | CL-P04 | Preparação; bloqueado Console | docs/33 | Resposta coerente com AAB final | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P05 | CL-P05 | Preparação; bloqueado Console | docs/33 | Resposta conforme funções, evidência do formulário | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P06 | CL-P06 | Preparação; bloqueado Console | docs/33 | Resposta conforme funções; saúde da bateria não é saúde humana | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P07 | CL-P07 | Preparação; bloqueado Console | docs/33 | Instruções e ausência de login confirmadas | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P08 | CL-P08 | Preparação; bloqueado Console | docs/33 | Ficha fiel, sem promessa ou identidade enganosa | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P09 | CL-P09 | Preparação; bloqueado Console | docs/33 | Estado de verificação comprovado; sem documento pessoal no Git | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P10 | CL-P10 | Preparação; bloqueado Console | docs/33 | Contatos corretos e verificados | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P11 | CL-P11 | Preparação; bloqueado Console | docs/33 | Conferir pacote e titularidade antes de release | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P12 | CL-P12 | Preparação; bloqueado Console | docs/33 | Tipo/data da conta; se aplicável, 12 testadores por 14 dias contínuos | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P13 | CL-P13 | Preparação; bloqueado Console | docs/33 | Registrar aplicabilidade e estado do dispositivo | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P14 | CL-P14 | Preparação; bloqueado Console | docs/33 | Comprovar elegibilidade; sem publicar | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P15 | CL-P15 | Preparação; bloqueado Console | docs/33 | Determinar aplicabilidade/prazo na conta, reconsultar fonte específica | Preliminar; não enviada | Lote 02 (Git) | Não homologado |

GOV-01–06: ordem de governança → diagnóstico/plano/documentação → prompt/README/30 docs → validação árvore/links/diff → commit documental consultável no Git → revisão pendente. Não autorreferenciar SHA do próprio commit.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Evidência de entrega documental — 05/12/2026
- Branch: `docs/governanca-continuacao`; [commit de criação `274f532a7ed3c5b143cd42df3eea119bdc8ec87c`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/274f532a7ed3c5b143cd42df3eea119bdc8ec87c); [PR #1 em rascunho](https://github.com/sistemacodigolucrativo/CL-Cleaner/pull/1), sem merge.
- Validação da árvore remota: 65 blobs originais preservados byte a byte (mesmos SHAs Git), 32 arquivos Markdown adicionados, 97 blobs no total, árvore não truncada. Diff com main confirma somente adições Markdown. Main permaneceu em `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`.
- Verificação pré-commit: 47 IDs únicos, 16 grupos funcionais, 94 links relativos com destinos existentes; leitura remota do prompt mestre, plano e matriz confirmada. Revisão semântica completa por terceiro e homologação ainda pendentes; nenhum teste Android executado nesta sessão.
- A versão documental final deve ser recuperada pelo HEAD da branch/PR, pois o SHA do próprio commit não pode constar no seu conteúdo. Próxima ação autorizada: nenhuma alteração de aplicativo; aguardar aprovação da documentação e autorização expressa do ciclo.


AUD-003: evidências no 09; minuta 32; nenhum teste Android executado. Aguardando homologação não significa homologado.


AUD-004: evidências JVM e CI no 16; 0 homologados.
