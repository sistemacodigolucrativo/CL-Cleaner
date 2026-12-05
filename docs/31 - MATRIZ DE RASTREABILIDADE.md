# 31 — MATRIZ DE RASTREABILIDADE

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Matriz
Cada ID CL- preserva requisito B/A/M/P; sem correções implementadas. Critérios e arquivos potenciais no [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md). Evidência de origem AUD-001, árvore 460aa320c1c684ed838668b84c08e91c599634b6. Atualizar linha a cada mudança.

| Requisito | Tarefa | Implementação | Arquivos modificados | Teste/critério previsto | Resultado/evidência | Commit correção | Homologação |
| --- | --- | --- | --- | --- | --- | --- | --- |
| B01 | CL-B01 | Inspeção/documentação iniciada | docs/32 | Texto reflete dados, finalidade, retenção, exclusão, segurança, contato e identidade; revisão pelo responsável | Minuta interna 32; confirmar titular, contato, retenção, revisão; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| B02 | CL-B02 | Não iniciada | Nenhum | Abrir URL pública sem login, geobloqueio ou edição pelo visitante; não PDF | Não executado; AUD-001 | — | Não homologado |
| B03 | CL-B03 | Não iniciada | Nenhum | Link ou texto acessível; testar abertura e tema claro/escuro | Não executado; AUD-001 | — | Não homologado |
| B04 | CL-B04 | Não iniciada | Nenhum | bundleRelease produz AAB; registrar logs e hash, instalar APK derivado | Não executado; AUD-001 | — | Não homologado |
| B05 | CL-B05 | Não iniciada | Nenhum | Verificar assinatura e certificado, sem segredo | Não executado; AUD-001 | — | Não homologado |
| B06 | CL-B06 | Não iniciada | Nenhum | Evidência de configuração e certificado | Não executado; AUD-001 | — | Não homologado |
| B07 | CL-B07 | Não iniciada | Nenhum | Inspecionar manifesto final e registrar componentes/permissões | Não executado; AUD-001 | — | Não homologado |
| B08 | CL-B08 | Não iniciada | Nenhum | Comparar fonte/final e justificar permissões | Não executado; AUD-001 | — | Não homologado |
| B09 | CL-B09 | Não iniciada | Nenhum | Inventariar ABIs, comprovar ausência de nativos ou suporte exigido | Não executado; AUD-001 | — | Não homologado |
| B10 | CL-B10 | Não iniciada | Nenhum | Inspecionar nativos/alinhamento se presentes; testar ambiente 16 KB | Não executado; AUD-001 | — | Não homologado |
| B11 | CL-B11 | Não iniciada | Nenhum | Relatório releaseRuntimeClasspath e conteúdo final; classificar SDKs | Não executado; AUD-001 | — | Não homologado |
| B12 | CL-B12 | Inspeção/documentação iniciada | docs/09 | Mapa por origem, destino, finalidade, retenção, consentimento; confrontar tráfego | Inventário estático iniciado; dependências/endpoint/tráfego pendentes; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| B13 | CL-B13 | Não iniciada | Nenhum | Respostas correspondentes a inventário e SDKs; evidência redigida | Não executado; AUD-001 | — | Não homologado |
| A01 | CL-A01 | Não iniciada | Nenhum | Testar HTTP/HTTPS/erro; exigir transporte seguro se dados pessoais/sensíveis; preservar função | Não executado; AUD-001 | — | Não homologado |
| A02 | CL-A02 | Inspeção/documentação iniciada | docs/09 | Inspecionar requisição e tráfego controlado; identificar IP, cabeçalhos e dados | Inspeção GET concluída; tráfego controlado pendente; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A03 | CL-A03 | Não iniciada | Nenhum | Obter documentação/logs redigidos ou registrar bloqueio | Não executado; AUD-001 | — | Não homologado |
| A04 | CL-A04 | Inspeção/documentação iniciada | docs/09 | Inventariar fontes/destinos CPU, GPU, RAM, armazenamento, bateria, temperatura | Inventário estático de fontes/destinos no 09; revisar; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A05 | CL-A05 | Inspeção/documentação iniciada | docs/09 | Registrar processos visíveis e limites do Android | Processos/PID/PSS/importância e destinos no 09; revisar; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A06 | CL-A06 | Inspeção/documentação iniciada | docs/09 | Mapear geração, persistência, cópia e compartilhamento | Relatório/temporário/compartilhamento mapeados no 09; revisar; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A07 | CL-A07 | Inspeção/documentação iniciada | docs/09 | Distinguir build fingerprint de ID único; mapear relatório/destinos | Fingerprint exibido, ausente dos textos exportáveis; revisar; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A08 | CL-A08 | Inspeção/documentação iniciada | docs/09 | Testar cópia e Sharesheet por ação explícita, conteúdo e cancelamento | Fluxos estáticos identificados; teste dispositivo/clipboard pendente; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| A09 | CL-A09 | Não iniciada | Nenhum | Inventário com licença/autorização verificável | Não executado; AUD-001 | — | Não homologado |
| A10 | CL-A10 | Não iniciada | Nenhum | Conferir rótulos/capacidade real; testar indisponibilidade | Não executado; AUD-001 | — | Não homologado |
| A11 | CL-A11 | Não iniciada | Nenhum | Revisar textos e imagens; comprovar autorização se alegada | Não executado; AUD-001 | — | Não homologado |
| A12 | CL-A12 | Não iniciada | Nenhum | Testes locais, nove rotas e F01–F16; guardar logs | Não executado; AUD-001 | — | Não homologado |
| A13 | CL-A13 | Não iniciada | Nenhum | Inspecionar código, permissões, rede, instalação; registrar limites | Não executado; AUD-001 | — | Não homologado |
| M01 | CL-M01 | Inspeção/documentação iniciada | docs/09 | Testar backup/restauração; documentar categorias | Backup habilitado sem regras ativas; teste restauração pendente; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| M02 | CL-M02 | Inspeção/documentação iniciada | docs/09 | Listar chaves, defaults e reset; testar persistência | Chaves/defaults/reset documentados; teste existente não executado; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| M03 | CL-M03 | Não iniciada | Nenhum | Conferir titular; não editar marca sem autorização | Não executado; AUD-001 | — | Não homologado |
| M04 | CL-M04 | Não iniciada | Nenhum | Comparar versionCode com histórico real | Não executado; AUD-001 | — | Não homologado |
| M05 | CL-M05 | Inspeção/documentação iniciada | docs/09 | Distinguir catálogo, plugin e SDK ativo; não remover automaticamente | Plugins/refs separados de runtime; B11 pendente; AUD-003 | Commit do lote 01 (consultar histórico Git) | Não homologado |
| M06 | CL-M06 | Não iniciada | Nenhum | Se autorizado, pipeline produz AAB sem expor segredos e sem publicar | Não executado; AUD-001 | — | Não homologado |
| P01 | CL-P01 | Não iniciada | Nenhum | Campo salvo e URL acessível | Não executado; AUD-001 | — | Não homologado |
| P02 | CL-P02 | Não iniciada | Nenhum | Questionário coerente, classificação registrada | Não executado; AUD-001 | — | Não homologado |
| P03 | CL-P03 | Não iniciada | Nenhum | Público definido pelo responsável; validar famílias se aplicável | Não executado; AUD-001 | — | Não homologado |
| P04 | CL-P04 | Não iniciada | Nenhum | Resposta coerente com AAB final | Não executado; AUD-001 | — | Não homologado |
| P05 | CL-P05 | Não iniciada | Nenhum | Resposta conforme funções, evidência do formulário | Não executado; AUD-001 | — | Não homologado |
| P06 | CL-P06 | Não iniciada | Nenhum | Resposta conforme funções; saúde da bateria não é saúde humana | Não executado; AUD-001 | — | Não homologado |
| P07 | CL-P07 | Não iniciada | Nenhum | Instruções e ausência de login confirmadas | Não executado; AUD-001 | — | Não homologado |
| P08 | CL-P08 | Não iniciada | Nenhum | Ficha fiel, sem promessa ou identidade enganosa | Não executado; AUD-001 | — | Não homologado |
| P09 | CL-P09 | Não iniciada | Nenhum | Estado de verificação comprovado; sem documento pessoal no Git | Não executado; AUD-001 | — | Não homologado |
| P10 | CL-P10 | Não iniciada | Nenhum | Contatos corretos e verificados | Não executado; AUD-001 | — | Não homologado |
| P11 | CL-P11 | Não iniciada | Nenhum | Conferir pacote e titularidade antes de release | Não executado; AUD-001 | — | Não homologado |
| P12 | CL-P12 | Não iniciada | Nenhum | Tipo/data da conta; se aplicável, 12 testadores por 14 dias contínuos | Não executado; AUD-001 | — | Não homologado |
| P13 | CL-P13 | Não iniciada | Nenhum | Registrar aplicabilidade e estado do dispositivo | Não executado; AUD-001 | — | Não homologado |
| P14 | CL-P14 | Não iniciada | Nenhum | Comprovar elegibilidade; sem publicar | Não executado; AUD-001 | — | Não homologado |
| P15 | CL-P15 | Não iniciada | Nenhum | Determinar aplicabilidade/prazo na conta, reconsultar fonte específica | Não executado; AUD-001 | — | Não homologado |

GOV-01–06: ordem de governança → diagnóstico/plano/documentação → prompt/README/30 docs → validação árvore/links/diff → commit documental consultável no Git → revisão pendente. Não autorreferenciar SHA do próprio commit.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Evidência de entrega documental — 05/12/2026
- Branch: `docs/governanca-continuacao`; [commit de criação `274f532a7ed3c5b143cd42df3eea119bdc8ec87c`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/274f532a7ed3c5b143cd42df3eea119bdc8ec87c); [PR #1 em rascunho](https://github.com/sistemacodigolucrativo/CL-Cleaner/pull/1), sem merge.
- Validação da árvore remota: 65 blobs originais preservados byte a byte (mesmos SHAs Git), 32 arquivos Markdown adicionados, 97 blobs no total, árvore não truncada. Diff com main confirma somente adições Markdown. Main permaneceu em `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`.
- Verificação pré-commit: 47 IDs únicos, 16 grupos funcionais, 94 links relativos com destinos existentes; leitura remota do prompt mestre, plano e matriz confirmada. Revisão semântica completa por terceiro e homologação ainda pendentes; nenhum teste Android executado nesta sessão.
- A versão documental final deve ser recuperada pelo HEAD da branch/PR, pois o SHA do próprio commit não pode constar no seu conteúdo. Próxima ação autorizada: nenhuma alteração de aplicativo; aguardar aprovação da documentação e autorização expressa do ciclo.


AUD-003: evidências no 09; minuta 32; nenhum teste Android executado. Aguardando homologação não significa homologado.
