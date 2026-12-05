# 32 — MINUTA DE POLÍTICA DE PRIVACIDADE

**MINUTA PARA REVISÃO DO PROPRIETÁRIO — NÃO É POLÍTICA VIGENTE NEM APROVADA.** CL-B01. Revisão 05/12/2026. Identidade e inexistência de backend próprio declaradas pelo proprietário. O texto a seguir descreve o comportamento identificado no código e deve ser confrontado com o AAB final, testes de backup e tráfego e declarações do responsável antes da publicação. Não configurar URL oficial nem enviar ao Console até aprovação.

---

# Política de Privacidade — CL-Cleaner

## 1. Responsável e contato
CL-Cleaner (identificador Android candidato: com.sistemacodigolucrativo.clcleaner) é um aplicativo de monitoramento, diagnóstico e benchmark do Android. Proprietário e responsável técnico: Marcelo R. Souza. Contato de suporte e privacidade: sistemacodigolucrativo@gmail.com.

Data de vigência: a definir na aprovação e publicação da versão oficial.

## 2. Informações utilizadas e finalidade
As funções de monitoramento, diagnóstico e benchmark processam informações no próprio dispositivo, tais como processador, GPU, memória, armazenamento, bateria, condições térmicas, versão Android, kernel, fabricante, modelo, arquitetura, compilação e processos visíveis pelas APIs do Android. Essas informações servem para exibir métricas e diagnósticos e medir desempenho. A visibilidade de processos é limitada pelo sistema. A propriedade Build.FINGERPRINT identifica uma compilação do Android e é exibida na tela de sistema. Não consta nos dois textos exportáveis examinados. A pontuação diagnóstica não constitui atestação de segurança.

## 3. Servidores, contas e publicidade
O CL-Cleaner não possui servidor ou backend próprio, conforme declaração do proprietário. O processamento das métricas não depende de conta ou conexão a servidor do desenvolvedor. Não há cadastro de conta identificado na versão examinada. O proprietário confirmou que a primeira versão será gratuita, sem anúncios, e que não contratou serviços de acompanhamento de utilização ou falhas. A inclusão futura de publicidade exigirá revisão prévia desta política. Na árvore de dependências release examinada não foram identificados SDKs ativos de publicidade, Firebase ou Google Play Billing. Essas constatações devem corresponder à versão efetivamente distribuída. Não existe base de dados remota própria destinada a armazenar a telemetria.

## 4. Comunicação externa opcional
O aplicativo possui uma consulta manual de atualização, desativada enquanto não há endereço configurado. Se o usuário informar uma URL e solicitar a consulta, é realizada requisição GET por HTTPS. O código não acrescenta explicitamente métricas de hardware ou diagnóstico à requisição. O serviço escolhido pode observar o endereço IP, cabeçalhos de conexão e informações contidas na URL. O aplicativo recusa HTTP, credenciais embutidas e redirecionamentos para protocolos inseguros. Não insira senhas, tokens ou dados pessoais no endereço. Serviços de terceiros escolhidos pelo usuário possuem práticas próprias de tratamento e retenção, que não são controladas pelo desenvolvedor. Links e contato por e-mail podem abrir serviços externos quando acionados.

## 5. Relatórios e compartilhamento
O usuário pode copiar especificações e relatórios técnicos para a área de transferência ou escolher um aplicativo destinatário pelo seletor de compartilhamento do Android. Os relatórios podem conter métricas, informações do dispositivo, data e resultados de diagnóstico/benchmark. Esse fluxo é iniciado pelo usuário; nenhum destinatário é escolhido automaticamente pelo CL-Cleaner. O conteúdo pode ser armazenado ou encaminhado pelo usuário ou aplicativo destinatário, conforme suas próprias práticas. Os relatórios não são enviados a servidor próprio do desenvolvedor.

## 6. Armazenamento, retenção e exclusão
Tema, intervalo de monitoramento e endereço opcional de atualização são armazenados no armazenamento privado do aplicativo, utilizando DataStore. Essas preferências permanecem até serem modificadas ou apagadas; podem ser restauradas se houver backup do Android. Para redefini-las, utilize Definições → Limpar Preferências Locais ou as opções de armazenamento do Android. As informações de monitoramento e os resultados de diagnóstico são mantidos em memória para utilização pelo aplicativo. O benchmark cria um arquivo temporário com dados sintéticos em cache privado e tenta excluí-lo ao terminar; o Android também pode limpar o cache.

O backup Android das preferências está habilitado na configuração atual. A decisão sobre backup em nuvem foi adiada pelo proprietário; esta descrição deve ser revista se a configuração mudar. Preferências podem integrar backup ou transferência de dispositivo conforme versão, configuração e transporte do sistema. A retenção e exclusão das cópias geridas pelo Android dependem do sistema e serviço de backup utilizados. Redefinir preferências locais não garante apagar cópias anteriores de backup, conteúdo da área de transferência ou dados já compartilhados. Gerencie tais cópias nas configurações do sistema e nos serviços destinatários. Não há conta do CL-Cleaner ou armazenamento remoto próprio para solicitar exclusão.

## 6.1. Registros de erro e envio voluntário
Quando possível, o aplicativo registra localmente o último erro técnico, com operação, instante, versão do aplicativo, versão API Android e informações limitadas de classe, método e linha da exceção. Não inclui mensagens brutas de exceção nem lê os logs gerais de outros aplicativos. O registro fica em armazenamento privado excluído do backup, é substituído pelo erro posterior e pode ser apagado pelo usuário. Não há envio automático ao desenvolvedor. Em Definições → Enviar relatório de erro, o usuário revisa o conteúdo e pode abrir seu aplicativo de e-mail com destinatário, assunto e texto preenchidos, editar, cancelar ou enviar a mensagem. Se não for possível abrir o e-mail, pode copiar o relatório. A entrega e eventual armazenamento da mensagem dependem do serviço de e-mail utilizado e da ação do usuário. A caixa postal de suporte não é um backend do aplicativo. O prazo de retenção das mensagens recebidas e o procedimento formal de exclusão ainda serão definidos pelo responsável.

## 7. Segurança
O aplicativo utiliza armazenamento privado do Android para preferências e HTTPS na consulta opcional de atualização. As proteções dependem também do sistema operacional e da segurança dos serviços escolhidos pelo usuário. Não há promessa de segurança absoluta, criptografia de todos os dados locais ou exclusão de dados sob controle de terceiros.

## 8. Solicitações de privacidade e suporte
Solicitações relativas ao tratamento de dados e dúvidas podem ser encaminhadas a sistemacodigolucrativo@gmail.com. Ao enviar mensagem por iniciativa própria, o usuário fornece ao destinatário o conteúdo enviado e seu endereço de contato. Não envie dados sensíveis desnecessários. O procedimento para solicitações de exclusão e o prazo de retenção das mensagens recebidas por e-mail ainda não foram aprovados pelo responsável. Proposta para revisão, sem vigência: manter somente enquanto necessário para atender à solicitação, respeitadas obrigações legais; pedidos pelo e-mail oficial.

## 9. Alterações da política
A versão vigente e a data de atualização serão informadas no endereço oficial da política quando publicado. O acesso à política está preparado por configuração de build, a ser preenchida com a URL HTTPS aprovada.

---

## Checklist interno de aprovação (não faz parte do texto público)
- [x] Nome oficial, proprietário declarado e contato fornecidos.
- [x] Ausência de backend próprio declarada pelo proprietário; fonte compatível.
- [x] Processamento local, URL opcional, exportação e backup Android descritos.
- [ ] Confirmar Q2/Q3: procedimento/retenção das mensagens na caixa postal de suporte (não no aplicativo).
- [ ] Revalidar AAB final, dependências, rede, backup e demais fluxos; B12/B13.
- [ ] Aprovação expressa do texto, seguida de autorização separada para hospedagem GitHub Pages (opção selecionada), vigência e URL pública válida, sem login ou PDF; B02/B03/P01.
- [ ] Revisar declarações Data Safety e conta Play; não enviar sem autorização.

Fontes oficiais reconsultadas em 05/12/2026: [User Data](https://support.google.com/googleplay/android-developer/answer/10144311?hl=en), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469). Referências: [inventário 09](09%20-%20SEGURAN%C3%87A%20E%20PRIVACIDADE.md), [backlog 21](21%20-%20BACKLOG%20DE%20TAREFAS.md), [checklist 33](33%20-%20CHECKLIST%20PLAY%20CONSOLE%20E%20EVID%C3%8ANCIAS.md). Histórico das minutas preservado no Git; esta revisão substitui o texto-base anterior.


Revisão conforme questionário de 05/12/2026: público pretendido 13+, distribuição mundial onde permitido; verificar requisitos regionais de proteção de menores. Texto ainda não definitivo por Q2/Q3 e verificações finais; não publicar.


## Atualização de requisitos — 05/12/2026
- O titular definiu exclusivamente comunidade WhatsApp, canal Telegram e grupo Telegram. E-mail oficial mantido para suporte. Número de WhatsApp informado não é link de comunidade, pode mudar e não foi incorporado ao código nem registrado neste repositório público. Site informado: OCodigoLucrativo.site (endereço declarado, não validado; separado de redes sociais). Não inventar links, abrir ou aderir a comunidades por conta do usuário.
- Commit [8844beb](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/8844beb30025a4cade8d619b9d2d292578a80780): substitui contatos e redes herdados na interface por três canais configuráveis via WHATSAPP_COMMUNITY_URL, TELEGRAM_CHANNEL_URL e TELEGRAM_GROUP_URL, inicialmente vazios; botões indisponíveis sem URL válida. Hosts permitidos chat.whatsapp.com/t.me, HTTPS; nenhuma conexão automática. Avisos autorais permanecem. Testes novos, resultados pendentes. Não publicar.
- Commit [fdc52f7](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/fdc52f76947171372982752f7b7702b69c482d85): F18 relatório de erro local por solicitação do titular. CleanerApplication instala handler de exceção não tratada e delega ao handler Android anterior; melhor esforço, não captura toda falha nativa, ANR ou encerramento pelo sistema. Operações diagnostic/benchmark/monitoramento/refresh/GPU/update tratadas, cancelamento não convertido em erro. Último registro único AtomicFile em noBackupFilesDir, máximo 12 KiB, classe/método/linha até 24 frames, operação, versão, API Android e instante; sem mensagens brutas, nomes de arquivos, URLs, logcat geral, IDs pessoais ou métricas de outros apps no relatório. Substituição por erro posterior e exclusão explícita. Configurações → Relatório de erro abre prévia e, após ação do usuário, ACTION_SENDTO com destinatário sistemacodigolucrativo@gmail.com, assunto e conteúdo preenchidos; usuário edita/cancela/envia no cliente externo. Se indisponível, tentativa de cópia local e aviso. Nenhuma transmissão automática, SDK de crash analytics ou backend. Testes novos de persistência, limitação, omissão e Intent, execução ainda a confirmar. A função não garante captura de todos os crashes nem entrega de e-mail.
- Q2/Q3/Q12 continuam sem consentimento; explicar de forma simples e permitir resposta personalizada. Q24: verificar exigência no cadastro Play, sem presumir dispensa. Titular adiou decisão sobre backup em nuvem. Configuração existente de backup Android das preferências permanece (pode usar nuvem conforme configurações do sistema); não alterar nem afirmar que está desativada. O novo registro de erro fica fora do backup. Retenção de e-mails na caixa postal do suporte e canal formal de exclusão ainda não definidos; diferenciar dados locais do app e mensagens que o usuário envia voluntariamente. Não afirmar inexistência de dados na caixa postal. Aplicativo não afirma parceria/verificação Google; confirmação formal Q12 ainda pendente.
- Run 47559016240 (identificador candidato): testes/lint/build e validações estáticas concluídos; emulador falhou (exit 124). Artifact 15949586588 baixado e inspecionado; emulator.log mostra Unknown AVD name kernelx-audit e arquivo .ini ausente no diretório pesquisado. Correção de AVD explícito e diagnóstico de processo no CI: e2a87a8 introduziu duplicação YAML e falhou antes de criar job; [4f92422](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/4f92422f40b5b43a864f57be67fca63d6e35e0be) corrige a duplicação, mantém validação de diretório/lista de AVD, ADB e processo. Resultado do runtime ainda pendente.
- Nenhum AAB oficial, geração de chave definitiva, ativação de Pages, registro no Console, merge ou publicação autorizados. F18 e canais oficiais são incrementos solicitados, rastreados como S01/S02 no documento 36 sem alterar a contagem dos 47 controles originais.
