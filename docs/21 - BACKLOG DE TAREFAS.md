# 21 — BACKLOG DE TAREFAS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Estados padronizados
- **NÃO INICIADO** — registrada sem execução.
- **EM ANÁLISE** — levantamento técnico.
- **PLANEJADO** — escopo e critérios definidos.
- **EM DESENVOLVIMENTO** — implementação iniciada.
- **IMPLEMENTADO** — código desenvolvido, validação pendente.
- **EM TESTES** — em validação.
- **AGUARDANDO HOMOLOGAÇÃO** — testado, aguardando aprovação.
- **HOMOLOGADO** — validado e aprovado.
- **BLOQUEADO** — dependência impeditiva.
- **REPROVADO** — critérios não atendidos.
- **CANCELADO** — descartado com justificativa.

Critérios, prioridade, dependências, componentes e riscos por ID no [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md); evidências/commits no [31 — MATRIZ DE RASTREABILIDADE](31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md). Nenhum código alterado nem teste de correção executado.

| ID | Descrição | Estado | Próxima ação |
| --- | --- | --- | --- |
| CL-B01 | Elaborar política de privacidade | AGUARDANDO HOMOLOGAÇÃO | Minuta revisada para fluxo voluntário de erro; Q2/Q3/Q12 e aprovação pendentes; backup nuvem adiado |
| CL-B02 | Hospedar política de privacidade em URL pública | BLOQUEADO | GitHub Pages escolhido como opção gratuita; hospedagem não autorizada ainda |
| CL-B03 | Inserir acesso à política dentro do aplicativo | BLOQUEADO | Link configurável implementado; URL oficial e publicação da política aguardam autorização |
| CL-B04 | Gerar Android App Bundle de release | BLOQUEADO | AAB de auditoria anterior gerado; AAB oficial não autorizado no questionário; chave/URL/registro final pendentes |
| CL-B05 | Validar assinatura digital do release | BLOQUEADO | Preferência por chave existente; alias configurável; certificado e configuração segura pendentes |
| CL-B06 | Configurar e verificar Play App Signing | BLOQUEADO | Requer configuração Play App Signing no Console |
| CL-B07 | Auditar manifesto mesclado de release | AGUARDANDO HOMOLOGAÇÃO | Manifestos do candidato auditados; revalidar artefato final |
| CL-B08 | Verificar permissões adicionadas indiretamente pelas dependências | AGUARDANDO HOMOLOGAÇÃO | Permissão transitiva signature identificada e justificada; revalidar final |
| CL-B09 | Comprovar compatibilidade com arquiteturas de 64 bits quando aplicável | AGUARDANDO HOMOLOGAÇÃO | arm64-v8a/x86_64 presentes, 32 bits correspondentes; revalidar final |
| CL-B10 | Comprovar compatibilidade com páginas de memória de 16 KB | EM TESTES | Alinhamento estático PASS; runtime 16 KB acionado no CI |
| CL-B11 | Auditar dependências efetivamente incluídas no AAB | AGUARDANDO HOMOLOGAÇÃO | Relatório releaseRuntimeClasspath e entradas AAB analisados; revalidar final |
| CL-B12 | Concluir inventário de coleta, tratamento e compartilhamento | EM ANÁLISE | Inventário incorpora F18: registro privado noBackupFilesDir e envio voluntário por e-mail; revalidar AAB e tráfego |
| CL-B13 | Preencher e validar formulário Data Safety | BLOQUEADO | Inventário inclui erro local e e-mail por ação voluntária; avaliar Data Safety no artefato final |
| CL-A01 | Avaliar substituição de HTTP por HTTPS no serviço de atualização | AGUARDANDO HOMOLOGAÇÃO | HTTPS real JVM isolado PASS; rede Android e serviço real pendentes |
| CL-A02 | Verificar informações transmitidas ao servidor de atualização | EM TESTES | TLS local JVM 5 grupos PASS; sem servidor próprio declarado; tráfego Android ainda em teste |
| CL-A03 | Verificar armazenamento e retenção pelo servidor externo | AGUARDANDO HOMOLOGAÇÃO | Proprietário confirma inexistência de backend próprio; retenção em servidor próprio não aplicável; terceiros escolhidos pelo usuário não controlados |
| CL-A04 | Documentar tratamento de informações de hardware | AGUARDANDO HOMOLOGAÇÃO | Inventário de hardware no 09; revisão |
| CL-A05 | Documentar tratamento de informações de processos Android | AGUARDANDO HOMOLOGAÇÃO | Inventário de processos no 09; revisão |
| CL-A06 | Documentar tratamento de informações de diagnóstico | AGUARDANDO HOMOLOGAÇÃO | Inventário de diagnóstico no 09; revisão |
| CL-A07 | Documentar utilização de Build.FINGERPRINT | AGUARDANDO HOMOLOGAÇÃO | Fingerprint ausente nos textos exportáveis; revisão |
| CL-A08 | Validar compartilhamento e exportação de relatórios | EM TESTES | Exportação existente e novo relatório de erro via e-mail; testes de novo fluxo pendentes |
| CL-A09 | Comprovar direitos de imagens, fontes, ícones e logotipos | AGUARDANDO HOMOLOGAÇÃO | Proprietário declara possuir direito de utilização de todos os recursos do código-fonte, incluindo nome, ícones e fontes, em resposta à questão sobre uso comercial; avisos OFL incluídos. Evidência declaratória, não verificação documental independente. |
| CL-A10 | Verificar alegações enganosas nas funcionalidades e diagnósticos | AGUARDANDO HOMOLOGAÇÃO | Rótulos corrigidos, teste de ausência/pressão aprovado; revisão funcional |
| CL-A11 | Verificar interpretações de vínculo oficial com Google ou Android | EM TESTES | Nenhuma alegação de vínculo Google; Q12 ainda não compreendida; ficha pendente |
| CL-A12 | Executar testes funcionais da versão release | EM TESTES | Candidato anterior compilado; runtime bloqueado por AVD, workflow corrigido; novo fluxo em testes |
| CL-A13 | Validar ausência de comportamentos proibidos no artefato final | BLOQUEADO | Sem backend próprio declarado; runtime e artefato final ainda pendentes |
| CL-M01 | Verificar comportamento do backup automático Android | EM TESTES | Backup preferências mantido; decisão de backup nuvem adiada pelo titular; erro noBackupFilesDir; testes pendentes |
| CL-M02 | Documentar armazenamento local DataStore | AGUARDANDO HOMOLOGAÇÃO | Persistência/reset DataStore Robolectric aprovado; homologação |
| CL-M03 | Padronizar informações de identificação do desenvolvedor | EM TESTES | Canais herdados substituídos por três comunidades configuráveis; identidade visual pendente e links não fornecidos; testes |
| CL-M04 | Validar histórico de versionamento do aplicativo | BLOQUEADO | Titular declara que CL-Cleaner nunca foi cadastrado; versionCode 1 mantido; confirmar no Console |
| CL-M05 | Verificar referências a Firebase e Gemini não utilizados | AGUARDANDO HOMOLOGAÇÃO | Sem Firebase/GMS/Billing na árvore release examinada; repetir final |
| CL-M06 | Adequar processo de compilação para AAB release caso mantida automação GitHub Actions | AGUARDANDO HOMOLOGAÇÃO | CI de candidato com testes/lint/AAB/relatórios executado; assinatura oficial separada |
| CL-P01 | Cadastrar URL da política de privacidade | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P02 | Preencher questionário de classificação indicativa IARC | BLOQUEADO | Conteúdo sem violência, apostas, adulto ou UGC declarado; IARC real não preenchido |
| CL-P03 | Declarar público-alvo e faixas etárias | BLOQUEADO | Público-alvo 13–15, 16–17 e 18+ confirmado; requisitos para menores por país; Console pendente |
| CL-P04 | Preencher declaração de anúncios | BLOQUEADO | Gratuito e sem anúncios nesta versão; publicidade futura fora do ciclo; confirmar AAB e formulário |
| CL-P05 | Preencher declaração de funcionalidades financeiras | BLOQUEADO | Titular declara ausência de funcionalidades financeiras; formulário pendente |
| CL-P06 | Preencher declaração de funcionalidades de saúde | BLOQUEADO | Titular declara ausência de serviços de saúde humana; formulário pendente |
| CL-P07 | Preencher informações de acesso para revisão | BLOQUEADO | Titular declara ausência de cadastro/login/senha; teste e formulário pendentes |
| CL-P08 | Validar metadados da ficha do aplicativo | BLOQUEADO | Ficha preliminar; novo fluxo de suporte e canais oficiais sem links; visual e screenshots pendentes |
| CL-P09 | Verificar identidade do desenvolvedor | BLOQUEADO | Conta pessoal e identidade verificadas segundo titular; evidência Console pendente |
| CL-P10 | Verificar dados de contato do desenvolvedor | BLOQUEADO | E-mail/telefone verificados segundo titular; evidência Console pendente |
| CL-P11 | Verificar registro do identificador do aplicativo | BLOQUEADO | CL-Cleaner nunca cadastrado segundo titular; novo ID candidato com.sistemacodigolucrativo.clcleaner no código; registro/disponibilidade não verificados |
| CL-P12 | Verificar obrigatoriedade do teste fechado | BLOQUEADO | Titular autorizou conferir obrigatoriedade ao cadastrar; não presumir dispensa; Console pendente |
| CL-P13 | Verificar obrigatoriedade da validação do dispositivo | BLOQUEADO | Verificação de dispositivo concluída segundo titular; evidência Console pendente |
| CL-P14 | Verificar autorização de acesso à produção | BLOQUEADO | Acesso produção confirmado por declaração; evidência Console/app pendente |
| CL-P15 | Verificar aplicabilidade da declaração de comerciante | BLOQUEADO | Distribuição mundial onde permitida; titular nunca recebeu solicitação; avaliar declaração regional antes de liberar |

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Atualização — início do ciclo 1
Autorizado iniciar desenvolvimento, sem merge/release. Lote 01: inventário e minuta. Estados atualizados na tabela; evidências no 09 e 32. Nenhuma alteração no app. Testes reais pendentes por ambiente/serviços externos.


## Atualização lote 02
Estados acima são correntes. B03 é implementação parcial (aviso informativo); B04/M06 candidato de auditoria não distribuível. Não confundir com conclusão da política/assinatura/Console. Evidências e pendências em 09,16,33.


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


## Declaração de arquitetura local — 05/12/2026
O proprietário e responsável técnico Marcelo R. Souza confirmou que o CL-Cleaner funciona exclusivamente no dispositivo Android, sem backend/servidor próprio. Declaração registrada como evidência do responsável, corroborada pela inspeção do código (URL de atualização opcional, vazia por padrão, não há endpoint próprio embutido identificado). A03: armazenamento/retenção em servidor próprio não aplicável, aguardando homologação; não inventar política de retenção de terceiros. A afirmação de funcionamento local refere-se ao processamento de monitoramento, diagnóstico e benchmark, não à ausência absoluta de rede: consulta GET HTTPS por URL indicada pelo usuário, abertura de links/contato e exportação voluntária de relatórios permanecem disponíveis; Android pode realizar backup/transferência das preferências conforme configuração. Não há alteração de código, permissões, backup, links ou funções nesta unidade. O endereço IP, cabeçalhos de conexão e conteúdo da URL podem ser observados pelo operador do serviço escolhido. O proprietário não opera esse servidor; as práticas do terceiro não foram verificadas. O teste TLS local anterior não comprova tráfego Android. Não declarar ausência de coleta/compartilhamento para toda a distribuição sem validação da versão final e avaliação das exceções do formulário.
Fontes oficiais reconsultadas em 05/12/2026: [User Data](https://support.google.com/googleplay/android-developer/answer/10144311?hl=en) e [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469). Processamento somente no dispositivo não é coleta para o formulário quando os dados não saem do dispositivo; ação voluntária de compartilhamento pode se enquadrar na exceção conforme expectativa razoável do usuário. Política deve descrever também práticas fora do escopo do formulário. Não publicar nem enviar declaração ainda.

Estado corrente: 15 AGUARDANDO HOMOLOGAÇÃO; 24 BLOQUEADO; 7 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. A03 e B01 aguardam homologação, não concluídos. B01 é minuta pronta para revisão, sem vigência, URL oficial ou aprovação; revalidar comportamento final antes de publicação.


## Propriedade intelectual — declaração do responsável (05/12/2026)
Marcelo R. Souza, proprietário declarado e responsável técnico do CL-Cleaner, afirmou: “Eu tenho direito a utilização de absolutamente tudo que está no código fonte. Nome, ícones, Fontes...”. A afirmação responde à pergunta sobre autorização de uso comercial de todos os recursos presentes no projeto. Registrar como declaração do proprietário, sem inferir autoria exclusiva, cessão de direitos, registro de marca ou comprovação documental independente. O planejamento do produto distingue-se da autoria e titularidade jurídica dos recursos. Preservar avisos de licença OFL, créditos históricos e condições de uso aplicáveis. Conservar comprovantes de licença/autorização quando disponíveis ou exigidos. CL-A09 passa de BLOQUEADO para AGUARDANDO HOMOLOGAÇÃO; não homologar automaticamente. Nenhuma alteração funcional, remoção de créditos, merge ou publicação autorizada nesta unidade. Estado corrente: 16 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 7 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO; 47 IDs preservados. Próximos passos: revisão da política, definição de práticas de suporte, URL pública autorizada, assinatura/Console e validação de execução Android.


## Decisões do questionário simplificado — 05/12/2026
29 de 33 perguntas respondidas; Q2 (retenção e-mails), Q3 (canal exclusão), Q12 (independência Google) e Q24 (teste fechado) sem resposta. Nenhuma ausência de marcação é consentimento. Ver [35 — Registro de decisões e ficha preliminar](35%20-%20REGISTRO%20DE%20DECIS%C3%95ES%20E%20FICHA%20PRELIMINAR.md). Q1: GitHub Pages selecionado como solução gratuita, sem ativação ou deploy; aprovação do texto e autorização de hospedagem separadas. Q6–9: manter consulta HTTPS manual, backup Android e cópia/compartilhamento; nenhum serviço de análise/falhas contratado. Q10–11: adequar identidade visual e substituir canais antigos pelos oficiais; links/WhatsApp ainda não fornecidos, não inventar. Q13–17: gratuito, anúncios somente no futuro (fora ciclo 01), público 13–15, 16–17 e 18+, distribuição mundial onde permitida; sem adulto, violência, apostas, finanças, saúde humana, chat/UGC, login ou localização declarados. Q18–26: conta pessoal existente, data desconhecida, outros apps publicados, CL-Cleaner nunca cadastrado, identidade/e-mail/telefone/dispositivo e acesso produção declarados verificados; pode tentar providenciar testadores; nunca recebeu solicitação de comerciante. Não inferir dispensa de teste/declaração nem evidência independente. Q27–30: nenhuma chave específica, preferência por chave existente; deseja adequar identificador se possível; possui celular para testes. Q31–33: autorizadas correções, privacidade, conformidade, testes, documentação e preparação de ficha; geração de AAB final NÃO selecionada, não realizar sem autorização; nenhum merge, submissão ou publicação; relatório final e aprovação de integração exigidos.
Implementação na branch: [c1bd8a6](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/c1bd8a673f03ac1fef8a2e1655e8628134737ad1) define applicationId candidato com.sistemacodigolucrativo.clcleaner, conserva namespace com.example, versionCode 1 e versionName atual, atualiza script runtime, teste e nome Gradle; KEY_ALIAS configurável por variável de ambiente (fallback upload). Nenhum segredo, chave real, registro de pacote ou AAB final. Instalações antigas são outro pacote e não são atualizadas/migradas automaticamente. Disponibilidade e registro Google não verificados. O CI automático do candidato descartável não equivale a geração do AAB oficial. Estados históricos mantidos; 47 tarefas: 16 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 7 EM TESTES; 1 EM ANÁLISE; 0 homologadas. Não iniciar Ciclo 02.


## Atualização de requisitos — 05/12/2026
- O titular definiu exclusivamente comunidade WhatsApp, canal Telegram e grupo Telegram. E-mail oficial mantido para suporte. Número de WhatsApp informado não é link de comunidade, pode mudar e não foi incorporado ao código nem registrado neste repositório público. Site informado: OCodigoLucrativo.site (endereço declarado, não validado; separado de redes sociais). Não inventar links, abrir ou aderir a comunidades por conta do usuário.
- Commit [8844beb](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/8844beb30025a4cade8d619b9d2d292578a80780): substitui contatos e redes herdados na interface por três canais configuráveis via WHATSAPP_COMMUNITY_URL, TELEGRAM_CHANNEL_URL e TELEGRAM_GROUP_URL, inicialmente vazios; botões indisponíveis sem URL válida. Hosts permitidos chat.whatsapp.com/t.me, HTTPS; nenhuma conexão automática. Avisos autorais permanecem. Testes novos, resultados pendentes. Não publicar.
- Commit [fdc52f7](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/fdc52f76947171372982752f7b7702b69c482d85): F18 relatório de erro local por solicitação do titular. CleanerApplication instala handler de exceção não tratada e delega ao handler Android anterior; melhor esforço, não captura toda falha nativa, ANR ou encerramento pelo sistema. Operações diagnostic/benchmark/monitoramento/refresh/GPU/update tratadas, cancelamento não convertido em erro. Último registro único AtomicFile em noBackupFilesDir, máximo 12 KiB, classe/método/linha até 24 frames, operação, versão, API Android e instante; sem mensagens brutas, nomes de arquivos, URLs, logcat geral, IDs pessoais ou métricas de outros apps no relatório. Substituição por erro posterior e exclusão explícita. Configurações → Relatório de erro abre prévia e, após ação do usuário, ACTION_SENDTO com destinatário sistemacodigolucrativo@gmail.com, assunto e conteúdo preenchidos; usuário edita/cancela/envia no cliente externo. Se indisponível, tentativa de cópia local e aviso. Nenhuma transmissão automática, SDK de crash analytics ou backend. Testes novos de persistência, limitação, omissão e Intent, execução ainda a confirmar. A função não garante captura de todos os crashes nem entrega de e-mail.
- Q2/Q3/Q12 continuam sem consentimento; explicar de forma simples e permitir resposta personalizada. Q24: verificar exigência no cadastro Play, sem presumir dispensa. Titular adiou decisão sobre backup em nuvem. Configuração existente de backup Android das preferências permanece (pode usar nuvem conforme configurações do sistema); não alterar nem afirmar que está desativada. O novo registro de erro fica fora do backup. Retenção de e-mails na caixa postal do suporte e canal formal de exclusão ainda não definidos; diferenciar dados locais do app e mensagens que o usuário envia voluntariamente. Não afirmar inexistência de dados na caixa postal. Aplicativo não afirma parceria/verificação Google; confirmação formal Q12 ainda pendente.
- Run 47559016240 (identificador candidato): testes/lint/build e validações estáticas concluídos; emulador falhou (exit 124). Artifact 15949586588 baixado e inspecionado; emulator.log mostra Unknown AVD name kernelx-audit e arquivo .ini ausente no diretório pesquisado. Correção de AVD explícito e diagnóstico de processo no CI: e2a87a8 introduziu duplicação YAML e falhou antes de criar job; [4f92422](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/4f92422f40b5b43a864f57be67fca63d6e35e0be) corrige a duplicação, mantém validação de diretório/lista de AVD, ADB e processo. Resultado do runtime ainda pendente.
- Nenhum AAB oficial, geração de chave definitiva, ativação de Pages, registro no Console, merge ou publicação autorizados. F18 e canais oficiais são incrementos solicitados, rastreados como S01/S02 no documento 36 sem alterar a contagem dos 47 controles originais.
