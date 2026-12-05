# 37 — Relatório de fechamento técnico do Ciclo 01

05/12/2026 — **Lote final de implementação entregue; aceite técnico e encerramento formal pendentes.** Não é autorização de publicação.

## 1. Identificação e escopo
- Projeto CL-Cleaner; responsável e proprietário declarado Marcelo R. Souza; código candidato 464ea0602b94e93473934aa9e57f0acb0d69e01e, branch docs/governanca-continuacao, PR [#1](https://github.com/sistemacodigolucrativo/CL-Cleaner/pull/1) em rascunho. Main preservada em 832e183c85e0d44ea134ed48e994c2e14d4fe1cc.
- ApplicationId candidato com.sistemacodigolucrativo.clcleaner; namespace com.example; versionCode 1. Não cadastrado segundo titular; confirmar disponibilidade e registro no Console.
- Escopo original: 47 controles do ciclo 01 e CL-S01/S02 (relatório de erros e comunidades). Nenhum cancelado. Implementação técnica não equivale à homologação formal.
- Aplicativo gratuito, sem publicidade na primeira versão, processamento local, sem backend próprio e sem parceria oficial Google. Público pretendido 13+; distribuição mundial onde permitido. Direitos de uso declarados pelo proprietário, não comprovação documental independente.

## 2. Entrega
## Lote de fechamento técnico — 05/12/2026
O titular solicitou conclusão definitiva nesta rodada, sem novos questionários e mantendo autorizações anteriores. Último lote de implementação planejado: [464ea06](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/464ea0602b94e93473934aa9e57f0acb0d69e01e) cria identidade visual vetorial CL (monograma ciano/branco, fundo azul escuro e grafismo de telemetria), substitui imagens de marca nas telas e ícone de launcher em API 24–25 e adaptativo/monocromático em API 26+ (monochrome utilizado quando suportado), sem dependência externa, preservando recursos anteriores no Git e créditos históricos. Remove label redundante do Activity. Novo teste da marca e fluxo de erro (registro sintético, prévia, cancelamento sem Intent, abertura ACTION_SENDTO com campos corretos e exclusão local; sem envio). Resultado do novo código em execução [47562673364](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47562673364). Não afirmar que esta revisão já compilou/passou; validação visual e física pendentes.
Evidência anterior: ZIP 15950034251 conferido SHA-256 373d83b0e60533277afb2c90f98062fc159efbc7284077a5e0a65ee31c6c563c; runtime instalação/abertura 16 KB e nove rotas PASS, 3 grupos FAIL. 23 testes e 0 falhas, 0 erros lint, 72 avisos triados (ver relatório 37). Run 47562118456 com ajuste de testes: testes/lint/build/inventário/validação estática 16 KB PASS, runtime em execução na consulta. Não atualizar dependências em massa para zerar avisos; avaliar target API/exigências e dependências no gate release. Não alegar ausência de vulnerabilidade ou cobertura completa.
Estado: 18 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 1 EM ANÁLISE; 5 EM TESTES; 0 HOMOLOGADO; 47 IDs originais e 2 suplementares preservados. O lote de implementação foi entregue, mas o ciclo NÃO está formalmente concluído: validações técnicas, artefato oficial/Console e homologação pendentes. Separar gate de preparação técnica do gate de publicação sem cancelar/mudar escopo dos controles. Aprovação do relatório e integração main permanecem separadas. Sem ativação Pages, chave definitiva, AAB oficial, submissão, merge ou publicação; Ciclo 02 não iniciado. Próximo ponto único de continuidade: consultar os dois runs, conferir artefatos e resultados de cada teste; registrar resultados e falhas reais no relatório 37, sem criar mais questionários ou iniciar alterações de escopo.

## 3. Triagem dos 72 avisos de Lint
Fonte: app/build/reports/lint-results-release.xml do artefato 15950034251 (run 47560871971), anterior ao novo ícone. Todos severity Warning; 0 Error. A contagem não representa vulnerabilidades confirmadas.
| Categoria | Qtde | Tratamento |
| --- | ---: | --- |
| GradleDependency | 23 | Atualizações disponíveis; manter versões testadas neste lote, conferir advisories e compatibilidade antes do release; não presumir segurança por ausência de erro |
| NewerVersionAvailable | 9 | Mesma avaliação controlada das versões; evitar migração indiscriminada |
| AndroidGradlePluginVersion | 2 | Manter toolchain auditada; reavaliar em ciclo controlado |
| UnusedResources | 21 | Inventário de recursos; não remover indiscriminadamente sem comprovar uso dinâmico e preservar recursos históricos |
| IconLauncherShape | 6 | Ícone CL vetorial com máscara adaptativa implementado; versões anteriores mantidas no código; confirmar lint e aparência da revisão atual |
| IconLocation | 3 | Novos recursos vetoriais substituem imagens de marca em uso; imagens antigas permanecem, possível aviso residual |
| UseKtx | 5 | Sugestões idiomáticas; não são falhas demonstradas |
| OldTargetApi | 1 | targetSdk 36; validar exigência oficial aplicável no momento de envio, não presumir conformidade |
| RedundantLabel | 1 | Label redundante removida do Activity; nome do application preservado |
| ObsoleteSdkInt | 1 | Ramo de compatibilidade redundante; manter sem alterar lógica de telemetria nesta rodada |
| **Total** | **72** | Recontar na execução da revisão final; não declarar todos eliminados |

## 4. Gates objetivos de fechamento

### Gate A — preparação técnica
- [x] Inventário de funcionalidades e código, governança e rastreabilidade.
- [x] Declarações do proprietário, arquitetura local, direitos de uso e ausência de parceria oficial.
- [x] Texto da política aprovado em 05/12/2026, com revisão obrigatória final; não vigente.
- [x] Candidato de auditoria anterior compilado; manifesto, dependências, 64 bits e alinhamento estático examinados.
- [x] Execução anterior em emulador x86_64 Android 35 16 KB: instalação/abertura e nove rotas.
- [x] Implementação da identidade, canais e suporte local; execução nova ainda não comprovada.
- [ ] Inspecionar resultados de 47562118456 e 47562673364, incluindo hashes, lint e todos testes; corrigir falhas confirmadas, sem ocultar critérios.
- [ ] Diagnóstico/benchmark, cópia/compartilhamento e cancelamento, privacidade, backup/restauração/reset local, prévia de erro e e-mail, comunidades, validação de rede no Android, aparência e regressão. Registrar PASS/FAIL/BLOQUEADO por critério; ausência de backend não comprova tráfego. Teste físico disponibilizado pelo titular quando houver candidato aprovado, sem envio real de e-mail.
- [ ] Revisão final de inventário e texto de privacidade à luz da versão candidata; reportar riscos residuais e diferenças entre candidato e versão final.
- [ ] Apresentar evidências finais e obter homologação expressa (não confundir aprovação do texto com aprovação do app).

### Gate B — publicação e encerramento integral dos requisitos
Permanecem bloqueados por autorização, acesso ao Console, artefato final ou terceiros. Não mover para HOMOLOGADO nem iniciar ciclo 02 sem decisão expressa:
- B02 — Hospedar política de privacidade em URL pública: Hospedagem GitHub Pages escolhida; autorização expressamente não concedida; revisar política ao final
- B03 — Inserir acesso à política dentro do aplicativo: Link configurável; URL pública e autorização separada pendentes
- B04 — Gerar Android App Bundle de release: AAB de auditoria anterior gerado; AAB oficial não autorizado no questionário; chave/URL/registro final pendentes
- B05 — Validar assinatura digital do release: Preferência por chave existente; alias configurável; certificado e configuração segura pendentes
- B06 — Configurar e verificar Play App Signing: Requer configuração Play App Signing no Console
- B13 — Preencher e validar formulário Data Safety: Inventário inclui erro local e e-mail por ação voluntária; avaliar Data Safety no artefato final
- A13 — Validar ausência de comportamentos proibidos no artefato final: Sem backend próprio declarado; runtime e artefato final ainda pendentes
- M04 — Validar histórico de versionamento do aplicativo: Titular declara que CL-Cleaner nunca foi cadastrado; versionCode 1 mantido; confirmar no Console
- P01 — Cadastrar URL da política de privacidade: Preparação no 33; executar na conta do titular
- P02 — Preencher questionário de classificação indicativa IARC: Conteúdo sem violência, apostas, adulto ou UGC declarado; IARC real não preenchido
- P03 — Declarar público-alvo e faixas etárias: Público-alvo 13–15, 16–17 e 18+ confirmado; requisitos para menores por país; Console pendente
- P04 — Preencher declaração de anúncios: Gratuito e sem anúncios nesta versão; publicidade futura fora do ciclo; confirmar AAB e formulário
- P05 — Preencher declaração de funcionalidades financeiras: Titular declara ausência de funcionalidades financeiras; formulário pendente
- P06 — Preencher declaração de funcionalidades de saúde: Titular declara ausência de serviços de saúde humana; formulário pendente
- P07 — Preencher informações de acesso para revisão: Titular declara ausência de cadastro/login/senha; teste e formulário pendentes
- P08 — Validar metadados da ficha do aplicativo: Ficha preliminar; novo fluxo de suporte e canais oficiais sem links; visual e screenshots pendentes
- P09 — Verificar identidade do desenvolvedor: Conta pessoal e identidade verificadas segundo titular; evidência Console pendente
- P10 — Verificar dados de contato do desenvolvedor: E-mail/telefone verificados segundo titular; evidência Console pendente
- P11 — Verificar registro do identificador do aplicativo: CL-Cleaner nunca cadastrado segundo titular; novo ID candidato com.sistemacodigolucrativo.clcleaner no código; registro/disponibilidade não verificados
- P12 — Verificar obrigatoriedade do teste fechado: Conferir exigência no cadastro Play, sem perguntar novamente; Console pendente
- P13 — Verificar obrigatoriedade da validação do dispositivo: Verificação de dispositivo concluída segundo titular; evidência Console pendente
- P14 — Verificar autorização de acesso à produção: Acesso produção confirmado por declaração; evidência Console/app pendente
- P15 — Verificar aplicabilidade da declaração de comerciante: Distribuição mundial onde permitida; titular nunca recebeu solicitação; avaliar declaração regional antes de liberar

Além disso, links das comunidades ao final, revisão do backup em nuvem posteriormente conforme solicitação, validação de chave existente por canal seguro (não pedir senha/arquivo privado), revisão final da política e autorização separada de hospedagem. Geração de AAB oficial não selecionada pelo titular; não realizar sem autorização. Ficha preliminar no documento 35. Integração à main exige autorização específica; nenhuma publicação.

## 5. Estado dos 47 controles
| ID | Estado | Evidência ou pendência atual |
| --- | --- | --- |
| CL-B01 | AGUARDANDO HOMOLOGAÇÃO | Texto aprovado pelo proprietário em 05/12/2026; revisão obrigatória ao final, vigência e publicação pendentes |
| CL-B02 | BLOQUEADO | Hospedagem GitHub Pages escolhida; autorização expressamente não concedida; revisar política ao final |
| CL-B03 | BLOQUEADO | Link configurável; URL pública e autorização separada pendentes |
| CL-B04 | BLOQUEADO | AAB de auditoria anterior gerado; AAB oficial não autorizado no questionário; chave/URL/registro final pendentes |
| CL-B05 | BLOQUEADO | Preferência por chave existente; alias configurável; certificado e configuração segura pendentes |
| CL-B06 | BLOQUEADO | Requer configuração Play App Signing no Console |
| CL-B07 | AGUARDANDO HOMOLOGAÇÃO | Manifestos do candidato auditados; revalidar artefato final |
| CL-B08 | AGUARDANDO HOMOLOGAÇÃO | Permissão transitiva signature identificada e justificada; revalidar final |
| CL-B09 | AGUARDANDO HOMOLOGAÇÃO | arm64-v8a/x86_64 presentes, 32 bits correspondentes; revalidar final |
| CL-B10 | AGUARDANDO HOMOLOGAÇÃO | PASS alinhamento estático, instalação/abertura em Android 35 x86_64 com getconf PAGE_SIZE=16384 e nove rotas; homologação e final pendentes |
| CL-B11 | AGUARDANDO HOMOLOGAÇÃO | Relatório releaseRuntimeClasspath e entradas AAB analisados; revalidar final |
| CL-B12 | EM ANÁLISE | Inventário documentado com suporte e backup; validação por tráfego Android e artefato final permanece pendente |
| CL-B13 | BLOQUEADO | Inventário inclui erro local e e-mail por ação voluntária; avaliar Data Safety no artefato final |
| CL-A01 | AGUARDANDO HOMOLOGAÇÃO | HTTPS real JVM isolado PASS; rede Android e serviço real pendentes |
| CL-A02 | EM TESTES | TLS local JVM 5 grupos PASS; sem servidor próprio declarado; tráfego Android ainda em teste |
| CL-A03 | AGUARDANDO HOMOLOGAÇÃO | Proprietário confirma inexistência de backend próprio; retenção em servidor próprio não aplicável; terceiros escolhidos pelo usuário não controlados |
| CL-A04 | AGUARDANDO HOMOLOGAÇÃO | Inventário de hardware no 09; revisão |
| CL-A05 | AGUARDANDO HOMOLOGAÇÃO | Inventário de processos no 09; revisão |
| CL-A06 | AGUARDANDO HOMOLOGAÇÃO | Inventário de diagnóstico no 09; revisão |
| CL-A07 | AGUARDANDO HOMOLOGAÇÃO | Fingerprint ausente nos textos exportáveis; revisão |
| CL-A08 | EM TESTES | Run 47563225888: diagnóstico/benchmark/cópia/compartilhamento/cancelamento PASS na nova identidade; testes unitários do fluxo de e-mail PASS; homologação pendente |
| CL-A09 | AGUARDANDO HOMOLOGAÇÃO | Proprietário declara possuir direito de utilização de todos os recursos do código-fonte, incluindo nome, ícones e fontes, em resposta à questão sobre uso comercial; avisos OFL incluídos. Evidência declaratória, não verificação documental independente. |
| CL-A10 | AGUARDANDO HOMOLOGAÇÃO | Rótulos corrigidos, teste de ausência/pressão aprovado; revisão funcional |
| CL-A11 | AGUARDANDO HOMOLOGAÇÃO | Independência Google confirmada; selo não comprovado removido e testes/lint candidato aprovados; revisão ficha pendente |
| CL-A12 | EM TESTES | Run 47563225888: 4/5 grupos PASS; backup/restauração comprovados, verificação final reset falhou por posição de rolagem; correção em 214f6c0, novo CI pendente |
| CL-A13 | BLOQUEADO | Sem backend próprio declarado; runtime e artefato final ainda pendentes |
| CL-M01 | EM TESTES | Backup local bmgr Success e 3.0s restaurado após reinstalação (ui-083/084/085); confirmação de reset 1.5s não realizada por rolagem preservada; correção 214f6c0; nuvem adiada |
| CL-M02 | AGUARDANDO HOMOLOGAÇÃO | Persistência/reset DataStore Robolectric aprovado; homologação |
| CL-M03 | EM TESTES | Identidade visual implementada; 24 testes unitários PASS e navegação nove rotas PASS na revisão atual; homologação visual e links finais pendentes |
| CL-M04 | BLOQUEADO | Titular declara que CL-Cleaner nunca foi cadastrado; versionCode 1 mantido; confirmar no Console |
| CL-M05 | AGUARDANDO HOMOLOGAÇÃO | Sem Firebase/GMS/Billing na árvore release examinada; repetir final |
| CL-M06 | AGUARDANDO HOMOLOGAÇÃO | CI de candidato com testes/lint/AAB/relatórios executado; assinatura oficial separada |
| CL-P01 | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P02 | BLOQUEADO | Conteúdo sem violência, apostas, adulto ou UGC declarado; IARC real não preenchido |
| CL-P03 | BLOQUEADO | Público-alvo 13–15, 16–17 e 18+ confirmado; requisitos para menores por país; Console pendente |
| CL-P04 | BLOQUEADO | Gratuito e sem anúncios nesta versão; publicidade futura fora do ciclo; confirmar AAB e formulário |
| CL-P05 | BLOQUEADO | Titular declara ausência de funcionalidades financeiras; formulário pendente |
| CL-P06 | BLOQUEADO | Titular declara ausência de serviços de saúde humana; formulário pendente |
| CL-P07 | BLOQUEADO | Titular declara ausência de cadastro/login/senha; teste e formulário pendentes |
| CL-P08 | BLOQUEADO | Ficha preliminar; novo fluxo de suporte e canais oficiais sem links; visual e screenshots pendentes |
| CL-P09 | BLOQUEADO | Conta pessoal e identidade verificadas segundo titular; evidência Console pendente |
| CL-P10 | BLOQUEADO | E-mail/telefone verificados segundo titular; evidência Console pendente |
| CL-P11 | BLOQUEADO | CL-Cleaner nunca cadastrado segundo titular; novo ID candidato com.sistemacodigolucrativo.clcleaner no código; registro/disponibilidade não verificados |
| CL-P12 | BLOQUEADO | Conferir exigência no cadastro Play, sem perguntar novamente; Console pendente |
| CL-P13 | BLOQUEADO | Verificação de dispositivo concluída segundo titular; evidência Console pendente |
| CL-P14 | BLOQUEADO | Acesso produção confirmado por declaração; evidência Console/app pendente |
| CL-P15 | BLOQUEADO | Distribuição mundial onde permitida; titular nunca recebeu solicitação; avaliar declaração regional antes de liberar |
18 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 1 EM ANÁLISE; 5 EM TESTES; 0 homologadas. CL-S01 e CL-S02 em testes e rastreadas no documento 36. Não reduzir o denominador nem alterar status para acelerar artificialmente.

## 6. Handoff
O único ponto de retomada técnica é a verificação dos dois workflows citados e dos seus artefatos. Fazer correções apenas onde houver evidência, congelar a revisão final para homologação, não repetir perguntas já respondidas. Se as etapas externas permanecerem pendentes, declarar separadamente preparação técnica e encerramento integral. Este relatório registra o estado observado, não promete resultado futuro nem autoriza merge ou publicação.


## Atualização de execução e workflows — 05/12/2026
Inspeção da árvore remota confirmou somente dois workflows no repositório: .github/workflows/build.yml (original, nome Build APK, push main/manual, JDK 21, Gradle 9.3.1, assembleDebug e upload de APK debug denominado KERNEL-X-debug) e .github/workflows/conformidade.yml (adicionado para auditoria da branch, mesmos JDK/Gradle, testes, lint, AAB descartável, bundletool --mode=universal, alinhamento e runtime 16 KB). Não existe workflow chamado Universal Build nessa árvore; eventual sistema externo não verificado. Build original preservado; ambos reutilizam Gradle do projeto; não duplicar ou substituir por suposição. AAB universal de teste refere-se ao APK derivado por bundletool, não a publicação. Run [47562118456](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47562118456) job 145805542086, commit 7b5a82f: testes/lint/build/inventário/alinhamento PASS; runtime install_launch_16kb PASS, nine_routes PASS, diagnostics_benchmark_share_cancel PASS, privacy_dialog PASS, local_backup_restore_reset FAIL por "cannot access local variable 'selected' where it is not associated with a value" antes do backup. Log do job consultado. Corrigida colisão entre função selected e variável de retorno bmgr em [a08bd92](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/a08bd92e4377d2bf0bc9aaf8b029ad8109c415df), variável transport_result; nenhum critério relaxado, nenhuma alteração do aplicativo. Run 47562673364 (nova marca) já passou etapas estáticas, runtime em execução na consulta; nova correção precisa ser testada. Manter estados dos 47 controles (18 aguardando homologação, 5 em testes, 1 análise, 23 bloqueados, 0 homologados). Não declarar backup, release final ou fechamento integral aprovados. Sem merge/publicação/hospedagem.


## Evidência de backup/restauração e correção pontual — 05/12/2026
Run [47563225888](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47563225888), commit a08bd92, job 145809050832, finalizado com falha somente no quinto grupo runtime. Artefato 15951446062 baixado e SHA-256 conferido localmente: 9ce7aab524fbd06f12609dbd32877d5c0636b058981e6af039e47760a9bd1984. AAB candidato SHA-256 75c87ae617a2cceb3bcb94fe5b9323eb2e2fefe227787aa47481e12b1cddf56a. HTML de testes: 24 testes, 0 falhas, 0 ignorados; lint release XML: 78 avisos, 0 erros. Compatibilidade estática 16 KB, instalação/inicialização em PAGE_SIZE=16384, nove rotas, diagnóstico/benchmark/compartilhamento/cancelamento e privacidade PASS. O arquivo backup-local.txt confirma bmgr backupnow com resultado Success para o pacote; após reinstalação, XML ui-083 a ui-085 comprovam chip 3.0s checked=true no ancestral. ui-089 confirma diálogo de reset e ui-090 mostra mensagem de sucesso, mas isso não comprova o valor efetivamente persistido. ui-097 a ui-111 mostram Definições reaberta ainda na área inferior do LazyColumn, sem chip 1.5s visível. O teste falhou por não procurar acima da região visível. Commit [214f6c0](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/214f6c03fb545ba70434595b480e5373a96fc71e) acrescenta rolagem inversa limitada pelos bounds reais e preserva a verificação de seleção do chip 1.5s após reset; registra evidências separadas de restauração/reset somente após verificações reais. Nenhuma alteração no aplicativo, permissões ou backup; nenhum critério relaxado. Nova execução CI requerida para comprovar reset. Não declarar ciclo ou homologação concluídos. Manter 47 IDs e estados atuais. Nenhuma hospedagem, merge ou publicação.
