# 31 — MATRIZ DE RASTREABILIDADE

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Matriz
Cada ID CL- preserva requisito B/A/M/P; sem correções implementadas. Critérios e arquivos potenciais no [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md). Evidência de origem AUD-001, árvore 460aa320c1c684ed838668b84c08e91c599634b6. Atualizar linha a cada mudança.

| Requisito | Tarefa | Implementação | Arquivos modificados | Teste/critério previsto | Resultado/evidência | Commit correção | Homologação |
| --- | --- | --- | --- | --- | --- | --- | --- |
| B01 | CL-B01 | Minuta / bloqueado | docs/09,16,33 | Texto reflete dados, finalidade, retenção, exclusão, segurança, contato e identidade; revisão pelo responsável | Proprietário declarado Marcelo R. Souza e contato confirmados; servidor/retenção, backup e aprovação da política pendentes; declaração 05/12/2026 | da2c57796ebcfc2696037b808fc8f41ac7780cb5 | Não homologado |
| B02 | CL-B02 | Bloqueado | docs/09,16,33 | Abrir URL pública sem login, geobloqueio ou edição pelo visitante; não PDF | Aguardando política final e hospedagem pública | Lote 02 (Git) | Não homologado |
| B03 | CL-B03 | Validação/implementação parcial | SettingsScreen.kt, app/build.gradle.kts, KernelXTestSuite.kt | Link ou texto acessível; testar abertura e tema claro/escuro | Link por PRIVACY_POLICY_URL implementado; URL oficial/aprovação e CI pendentes; lote 03/34 | 5be5e833123e175a9f07a23e708dd24964f612b0 | Não homologado |
| B04 | CL-B04 | Implementação parcial / bloqueado | docs/09,16,33 | bundleRelease produz AAB; registrar logs e hash, instalar APK derivado | Candidato AAB gerado; AAB oficial bloqueado por titularidade/chave/versão; AUD-004/34 | Lote 02 (Git) | Não homologado |
| B05 | CL-B05 | Bloqueado | docs/09,16,33 | Verificar assinatura e certificado, sem segredo | Chave CI não é chave de upload; certificado oficial pendente | Lote 02 (Git) | Não homologado |
| B06 | CL-B06 | Bloqueado | docs/09,16,33 | Evidência de configuração e certificado | Requer configuração Play App Signing no Console | Lote 02 (Git) | Não homologado |
| B07 | CL-B07 | Validado no candidato / revisão | docs/09,16,33 | Inspecionar manifesto final e registrar componentes/permissões | Manifestos do candidato auditados; revalidar artefato final; AUD-004/34 | Lote 02 (Git) | Não homologado |
| B08 | CL-B08 | Validado no candidato / revisão | docs/09,16,33 | Comparar fonte/final e justificar permissões | Permissão transitiva signature identificada e justificada; revalidar final; AUD-004/34 | Lote 02 (Git) | Não homologado |
| B09 | CL-B09 | Validado no candidato / revisão | docs/09,16,33 | Inventariar ABIs, comprovar ausência de nativos ou suporte exigido | arm64-v8a/x86_64 presentes, 32 bits correspondentes; revalidar final; AUD-004/34 | Lote 02 (Git) | Não homologado |
| B10 | CL-B10 | Validação/implementação parcial | .github/workflows/conformidade.yml, tools/audit/android_runtime.py | Inspecionar nativos/alinhamento; testar ambiente 16 KB | Alinhamento estático PASS; runtime 16 KB acionado no CI; lote 03/34 | a3c017d896173e0c8b802366d860edabd2b0a9f8 | Não homologado |
| B11 | CL-B11 | Validado no candidato / revisão | docs/09,16,33 | Relatório releaseRuntimeClasspath e conteúdo final; classificar SDKs | Relatório releaseRuntimeClasspath e entradas AAB analisados; revalidar final; AUD-004/34 | Lote 02 (Git) | Não homologado |
| B12 | CL-B12 | Validação/implementação parcial | docs/09,16,33 | Mapa por origem, destino, finalidade, retenção, consentimento; confrontar tráfego | Inventário atualizado com TLS real local; backup, servidor e artefato final pendentes; lote 03/34 | Lote 02 (Git) | Não homologado |
| B13 | CL-B13 | Bloqueado | docs/09,16,33 | Respostas correspondentes a inventário e SDKs; evidência redigida | Data Safety preliminar no 33; não enviado | Lote 02 (Git) | Não homologado |
| A01 | CL-A01 | Validação/implementação parcial | tools/audit/TlsAudit.kt, test_tls.sh | Testar HTTP/HTTPS/erro; exigir transporte seguro se dados pessoais/sensíveis; preservar função | HTTPS real JVM isolado PASS; rede Android e serviço real pendentes; lote 03/34 | b0cd06bfc40a425f94ab863860fc34b20751ab62 | Não homologado |
| A02 | CL-A02 | Validação/implementação parcial | tools/audit/TlsAudit.kt, test_tls.sh | Inspecionar requisição e tráfego controlado; identificar IP, cabeçalhos e dados | 5 grupos TLS real JVM PASS; tráfego Android/endpoint de produção pendentes; lote 03/34 | b0cd06bfc40a425f94ab863860fc34b20751ab62 | Não homologado |
| A03 | CL-A03 | Bloqueado | docs/09,16,33 | Obter documentação/logs redigidos ou registrar bloqueio | Obter logs/retenção do operador do endpoint | Lote 02 (Git) | Não homologado |
| A04 | CL-A04 | Análise/validação | docs/09,16,33 | Inventariar fontes/destinos CPU, GPU, RAM, armazenamento, bateria, temperatura | Inventário de hardware no 09; revisão | Lote 02 (Git) | Não homologado |
| A05 | CL-A05 | Análise/validação | docs/09,16,33 | Registrar processos visíveis e limites do Android | Inventário de processos no 09; revisão | Lote 02 (Git) | Não homologado |
| A06 | CL-A06 | Análise/validação | docs/09,16,33 | Mapear geração, persistência, cópia e compartilhamento | Inventário de diagnóstico no 09; revisão | Lote 02 (Git) | Não homologado |
| A07 | CL-A07 | Análise/validação | docs/09,16,33 | Distinguir build fingerprint de ID único; mapear relatório/destinos | Fingerprint ausente nos textos exportáveis; revisão | Lote 02 (Git) | Não homologado |
| A08 | CL-A08 | Validação/implementação parcial | DiagnosticsScreen.kt, KernelXTestSuite.kt, tools/audit/android_runtime.py | Testar cópia e Sharesheet por ação explícita, conteúdo e cancelamento | Teste clipboard/chooser e smoke em emulador acionados; lote 03/34 | b0cd06bfc40a425f94ab863860fc34b20751ab62 | Não homologado |
| A09 | CL-A09 | Implementação parcial/validação | app/src/main/assets/licenses/* | Inventário com licença/autorização verificável | OFL/avisos adicionados; autoria imagens/ícones e proveniência TTF pendentes | becf4ad47b837edb1a60ad7deb6754e400e69aa5 | Não homologado |
| A10 | CL-A10 | Validado no candidato / revisão | DiagnosticsScreen.kt, SystemTelemetryRepository.kt, ExampleRobolectricTest.kt | Conferir rótulos/capacidade real; testar indisponibilidade | Rótulos corrigidos, teste de ausência/pressão aprovado; revisão funcional; AUD-004/34 | 2ae7d978d6acdfe133d2f22267ef6c7d8374178e | Não homologado |
| A11 | CL-A11 | Validação/implementação parcial | CreatorDashboardScreen.kt | Revisar textos e imagens; comprovar autorização se alegada | Selo de verificação sem comprovação removido; CI, ficha e titularidade pendentes; lote 03/34 | 5be5e833123e175a9f07a23e708dd24964f612b0 | Não homologado |
| A12 | CL-A12 | Validação/implementação parcial | .github/workflows/conformidade.yml, tools/audit/android_runtime.py | Testes locais, nove rotas e F01–F16; guardar logs | Candidato AAB em teste no emulador; release oficial e cobertura integral pendentes; lote 03/34 | a3c017d896173e0c8b802366d860edabd2b0a9f8 | Não homologado |
| A13 | CL-A13 | Validação/implementação parcial | docs/09,16,33 | Inspecionar código, permissões, rede, instalação; registrar limites | Runtime candidato acionado; depende de artefato final, servidor e homologação; lote 03/34 | Lote 02 (Git) | Não homologado |
| M01 | CL-M01 | Validação/implementação parcial | .github/workflows/conformidade.yml, tools/audit/android_runtime.py | Testar backup/restauração; documentar categorias | Teste local de backup/restauração acionado; cloud/D2D não comprovados; lote 03/34 | a3c017d896173e0c8b802366d860edabd2b0a9f8 | Não homologado |
| M02 | CL-M02 | Validado no candidato / revisão | docs/09,16,33 | Listar chaves, defaults e reset; testar persistência | Persistência/reset DataStore Robolectric aprovado; homologação; AUD-004/34 | Lote 02 (Git) | Não homologado |
| M03 | CL-M03 | Implementado; em testes | strings.xml, SettingsScreen.kt, CreatorDashboardScreen.kt, KernelXApp.kt, DiagnosticsScreen.kt, AndroidSystemScreen.kt, SystemTelemetryRepository.kt, metadata.json e testes | Conferir titular; não editar marca sem autorização | Nome e contato oficiais implementados; créditos históricos preservados; testes da revisão e direitos específicos pendentes; declaração 05/12/2026 | da2c57796ebcfc2696037b808fc8f41ac7780cb5 | Não homologado |
| M04 | CL-M04 | Bloqueado | docs/09,16,33 | Comparar versionCode com histórico real | VersionCode 1; histórico Play desconhecido | Lote 02 (Git) | Não homologado |
| M05 | CL-M05 | Validado no candidato / revisão | docs/09,16,33 | Distinguir catálogo, plugin e SDK ativo; não remover automaticamente | Sem Firebase/GMS/Billing na árvore release examinada; repetir final; AUD-004/34 | Lote 02 (Git) | Não homologado |
| M06 | CL-M06 | Validado no candidato / revisão | .github/workflows/conformidade.yml | Se autorizado, pipeline produz AAB sem expor segredos e sem publicar | CI de candidato com testes/lint/AAB/relatórios executado; assinatura oficial separada; AUD-004/34 | ed7b8d9fd244b94c93b3cdbfa1b85b47133b6f9b | Não homologado |
| P01 | CL-P01 | Preparação; bloqueado Console | docs/33 | Campo salvo e URL acessível | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P02 | CL-P02 | Preparação; bloqueado Console | docs/33 | Questionário coerente, classificação registrada | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P03 | CL-P03 | Preparação; bloqueado Console | docs/33 | Público definido pelo responsável; validar famílias se aplicável | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P04 | CL-P04 | Preparação; bloqueado Console | docs/33 | Resposta coerente com AAB final | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P05 | CL-P05 | Preparação; bloqueado Console | docs/33 | Resposta conforme funções, evidência do formulário | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P06 | CL-P06 | Preparação; bloqueado Console | docs/33 | Resposta conforme funções; saúde da bateria não é saúde humana | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P07 | CL-P07 | Preparação; bloqueado Console | docs/33 | Instruções e ausência de login confirmadas | Preliminar; não enviada | Lote 02 (Git) | Não homologado |
| P08 | CL-P08 | Preparação; bloqueado Console | docs/33 | Ficha fiel, sem promessa ou identidade enganosa | Nome CL-Cleaner aplicado; ficha final e direitos específicos pendentes; declaração 05/12/2026 | da2c57796ebcfc2696037b808fc8f41ac7780cb5 | Não homologado |
| P09 | CL-P09 | Preparação; bloqueado Console | docs/33 | Estado de verificação comprovado; sem documento pessoal no Git | Propriedade declarada; verificação da conta Play Console pendente; declaração 05/12/2026 | da2c57796ebcfc2696037b808fc8f41ac7780cb5 | Não homologado |
| P10 | CL-P10 | Preparação; bloqueado Console | docs/33 | Contatos corretos e verificados | Contato oficial implementado; verificar no Play Console; declaração 05/12/2026 | da2c57796ebcfc2696037b808fc8f41ac7780cb5 | Não homologado |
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


## Atualização após inspeção dos relatórios CI
**Atualização de evidência:** run 47548745158 success, artifact 15945180268 baixado e lido, 18 testes PASS, lint 0 erros/70 avisos, AAB gerado com hash SHA256 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508. Manifesto/SDKs/ABIs/licenças examinados, assinatura de teste não autorizada para Play. Run 47549128098 (bundletool/16 KB) em execução na última consulta, não inferir sucesso. Detalhes versionados no [34](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Evidência de candidato não é homologação final. 


## Atualização final da auditoria estática do candidato — 05/12/2026

Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098), commit `df902074134813a84858149e109cf340324098a9`, concluído com sucesso. Artifact 15945635113 baixado e inspecionado; SHA-256 do ZIP conferido: `7b3c778f416e8d39fca3dab13a5db24d0c5d1c6cc3168cce2c027b1b75e8ff56`. AAB de auditoria SHA-256 `914d98e2253b23f6c1be13f50e1f0a8630b4f55952b33c8c60cb1601f0838ea7`. `bundletool validate` PASS; configuração `PAGE_ALIGNMENT_16K`; relatório `elf-16kb.txt` termina em `ELF 16 KB static checks: PASS`; APK universal derivado, `zipalign -c -P 16 -v 4`: `Verification successful`. A validação estática do candidato passou; instalação e execução em ambiente Android com páginas de 16 KB não realizadas. CL-B10 permanece EM TESTES. AAB assinado com chave descartável de auditoria, não de publicação.

Situação do ciclo 01: 47 controles avaliados — 13 AGUARDANDO HOMOLOGAÇÃO, 27 BLOQUEADO, 3 EM TESTES, 3 EM ANÁLISE, 1 EM DESENVOLVIMENTO, 0 HOMOLOGADO. Não declarar ciclo encerrado. Pendências externas: titular/nome oficial e contato de privacidade, confirmação do serviço de atualização e tratamento/retenção de dados, titularidade/licenças dos recursos, aprovação e URL pública da política, evidências e declarações do Play Console, configuração segura da assinatura de publicação (não compartilhar chaves/senhas), validação em dispositivo/emulador Android inclusive 16 KB. Sem merge, tag, release ou publicação.


## Lote 03 — 05/12/2026
- Base a810ccee0c4167aa351550c906aa9f4be06dd577. Autorizado continuar ciclo 01, sem merge/publicação.
- [a3c017d](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/a3c017d896173e0c8b802366d860edabd2b0a9f8): CI de emulador 16 KB e tools/audit/android_runtime.py. Instala APK universal de auditoria assinado com chave descartável, exige PAGE_SIZE=16384 e emulador isolado; navegação 9 rotas, diagnóstico, benchmark, copiar, abrir/cancelar chooser, aviso privacidade, backup/restauração/reset com transporte local e preferência sintética. Sem conta real, envio de relatório ou backup cloud/D2D.
- [b0cd06b](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/b0cd06bfc40a425f94ab863860fc34b20751ab62): teste Robolectric de conteúdo do clipboard e chooser; tag semântica lista diagnóstico; scripts test_tls.sh/TlsAudit.kt. Teste realizado localmente em JDK 21.0.12.1/Kotlin JVM 1.9.0, fonte UpdateChecker hash Git 8826eb791a30d0eecc4a2f204179a04de6ebdeb9 igual ao remoto. Cinco grupos PASS: rejeição de certificado não confiável antes de requisição, TLS 1.3 GET query sintética/corpo 0 bytes, sem Authorization/Cookie, cabeçalhos Accept/Connection/Host/User-agent, IP 127.0.0.1 e resposta limitada a 300 caracteres, redirect HTTPS, bloqueio de downgrade HTTP e HTTP direto. Confiança de certificado sintético só no processo de teste; sem alteração TLS de produção. Não prova tráfego Android ou retenção de produção. Scripts reproduzem protocolo; execução do clone exato ainda não comprovada.
- [5be5e83](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/5be5e833123e175a9f07a23e708dd24964f612b0): retirado selo e descrição “Desenvolvedor verificado” sem prova; créditos e contatos preservados. PRIVACY_POLICY_URL por propriedade Gradle/variável de ambiente, vazia por padrão, valida HTTPS/host sem credenciais/fragmento; botão condicional e teste com URL sintética, sem publicar minuta. URL real e aprovação pendentes.
- CI [47550669300](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550669300), [47550779017](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550779017), [47550909948](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550909948). Última corresponde ao HEAD de código 5be5e83; na consulta estavam em execução. Não declarar novos testes aprovados sem resultado. Baseline anterior run 47549128098: 18 testes, lint 0 erros/70 avisos, AAB e 16 KB estático PASS. Não é homologação da revisão atual.
- Fontes oficiais consultadas 05/12/2026: [16 KB](https://developer.android.com/guide/practices/page-sizes), [backup/restore](https://developer.android.com/identity/data/testingbackup), [UI Automator](https://developer.android.com/training/testing/other-components/ui-automator), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469).

Estado corrente: 27 BLOQUEADO; 13 AGUARDANDO HOMOLOGAÇÃO; 6 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. B01 bloqueado por fatos essenciais, não cancelado. A12 em testes no candidato, não release oficial. A02/A11 em testes. Próximo: verificar CI do HEAD, corrigir falhas comprovadas, obter informações do titular, endpoint/logs, direitos, política pública, assinatura e Console. Sem encerrar ciclo 01 ou iniciar 02.


## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. O responsável confirmou posteriormente a propriedade do projeto (ver atualização mais recente); a declaração não comprova documentalmente a titularidade da conta Google Play nem cessão de direitos autorais de terceiros. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.

Estado corrente após confirmação e implementação de identidade: 26 BLOQUEADO; 13 AGUARDANDO HOMOLOGAÇÃO; 7 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. M03 passa de BLOQUEADO para EM TESTES. Não considerar a declaração de proprietário como homologação dos direitos de terceiros. Próximo desbloqueio: confirmar se existe servidor de atualização próprio; se sim, operador, dados/logs, retenção e exclusão, sem segredos. Política e URL oficial continuam pendentes de aprovação.
