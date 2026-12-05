# 32 — MINUTA DE POLÍTICA DE PRIVACIDADE

**MINUTA PARA REVISÃO DO PROPRIETÁRIO — NÃO É POLÍTICA VIGENTE NEM APROVADA.** CL-B01. Revisão 05/12/2026. Identidade e inexistência de backend próprio declaradas pelo proprietário. O texto a seguir descreve o comportamento identificado no código e deve ser confrontado com o AAB final, testes de backup e tráfego e declarações do responsável antes da publicação. Não configurar URL oficial nem enviar ao Console até aprovação.

---

# Política de Privacidade — CL-Cleaner

## 1. Responsável e contato
CL-Cleaner (identificador Android candidato: com.sistemacodigolucrativo.clcleaner) é um aplicativo de monitoramento, diagnóstico e benchmark do Android. Proprietário e responsável técnico: Marcelo R. Souza. O CL-Cleaner é desenvolvido de forma independente, sem parceria oficial com o Google. Contato de suporte e privacidade: sistemacodigolucrativo@gmail.com.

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
Quando possível, o aplicativo registra localmente o último erro técnico, com operação, instante, versão do aplicativo, versão API Android e informações limitadas de classe, método e linha da exceção. Não inclui mensagens brutas de exceção nem lê os logs gerais de outros aplicativos. O registro fica em armazenamento privado excluído do backup, é substituído pelo erro posterior e pode ser apagado pelo usuário. Não há envio automático ao desenvolvedor. Em Definições → Enviar relatório de erro, o usuário revisa o conteúdo e pode abrir seu aplicativo de e-mail com destinatário, assunto e texto preenchidos, editar, cancelar ou enviar a mensagem. Se não for possível abrir o e-mail, pode copiar o relatório. A entrega e eventual armazenamento da mensagem dependem do serviço de e-mail utilizado e da ação do usuário. A caixa postal de suporte não é um backend do aplicativo. As mensagens efetivamente enviadas ao suporte são tratadas conforme a seção 8.

## 7. Segurança
O aplicativo utiliza armazenamento privado do Android para preferências e HTTPS na consulta opcional de atualização. As proteções dependem também do sistema operacional e da segurança dos serviços escolhidos pelo usuário. Não há promessa de segurança absoluta, criptografia de todos os dados locais ou exclusão de dados sob controle de terceiros.

## 8. Solicitações de privacidade e suporte
Solicitações relativas ao tratamento de dados e dúvidas podem ser encaminhadas a sistemacodigolucrativo@gmail.com. Ao enviar mensagem por iniciativa própria, o usuário fornece ao destinatário o conteúdo enviado e seu endereço de contato. Não envie dados sensíveis desnecessários. O conteúdo das mensagens de suporte e o endereço de contato podem ser conservados para responder às solicitações, investigar falhas e consultar o histórico de atendimento quando necessário. A conservação deve se limitar às finalidades legítimas que a justifiquem, inclusive obrigações legais aplicáveis. Não há prazo fixo de retenção aprovado. Solicitações de acesso, correção ou exclusão de informações pessoais podem ser enviadas ao e-mail oficial indicado acima. Cada solicitação será avaliada de acordo com os direitos e obrigações aplicáveis, inclusive eventual necessidade legítima de conservação. O atendimento não permite apagar cópias que estejam sob controle de terceiros.

## 9. Alterações da política
A versão vigente e a data de atualização serão informadas no endereço oficial da política quando publicado. O acesso à política está preparado por configuração de build, a ser preenchida com a URL HTTPS aprovada.

---

## Checklist interno de aprovação (não faz parte do texto público)
- [x] Nome oficial, proprietário declarado e contato fornecidos.
- [x] Ausência de backend próprio declarada pelo proprietário; fonte compatível.
- [x] Processamento local, URL opcional, exportação e backup Android descritos.
- [x] Q2/Q3: conservar histórico de suporte para consultas futuras, sem prazo fixo declarado; receber pedidos de exclusão pelo e-mail oficial. Critérios de necessidade e avaliação de direitos propostos para aprovação no texto.
- [ ] Revalidar AAB final, dependências, rede, backup e demais fluxos; B12/B13.
- [ ] Aprovação expressa do texto, seguida de autorização separada para hospedagem GitHub Pages (opção selecionada), vigência e URL pública válida, sem login ou PDF; B02/B03/P01.
- [ ] Revisar declarações Data Safety e conta Play; não enviar sem autorização.

Fontes oficiais reconsultadas em 05/12/2026: [User Data](https://support.google.com/googleplay/android-developer/answer/10144311?hl=en), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469). Referências: [inventário 09](09%20-%20SEGURAN%C3%87A%20E%20PRIVACIDADE.md), [backlog 21](21%20-%20BACKLOG%20DE%20TAREFAS.md), [checklist 33](33%20-%20CHECKLIST%20PLAY%20CONSOLE%20E%20EVID%C3%8ANCIAS.md). Histórico das minutas preservado no Git; esta revisão substitui o texto-base anterior.


Revisão conforme questionário de 05/12/2026: público pretendido 13+, distribuição mundial onde permitido; verificar requisitos regionais de proteção de menores. Respostas Q2/Q3/Q12 confirmadas. Texto consolidado para aprovação; testes finais, data de vigência e hospedagem ainda pendentes. Não publicar.




## Encerramento das dúvidas do questionário — 05/12/2026
Q2: proprietário optou por guardar mensagens de suporte para consultas futuras. Não foi definido prazo fixo nem retenção ilimitada; proposta de política para aprovação: conservar enquanto justificadamente necessárias ao histórico de suporte, investigação de falhas e obrigações aplicáveis, revisar necessidade e excluir quando não houver fundamento para manter. Não inventar prazo, rotina já implementada ou obrigação de exclusão absoluta. Q3: aceita receber pedidos de exclusão pelo e-mail oficial. Q12: confirma desenvolvedor independente, sem parceria oficial com Google. Q24: conferir exigência de testes somente no cadastro Play. Os três links de comunidade ficam para o final; não interromper desenvolvimento para pedi-los. Backup em nuvem continua adiado; configuração Android existente mantida e descrita. Não voltar a perguntar fatos confirmados; agrupar somente decisões essenciais e apresentar política para aprovação expressa. Hospedagem, merge, chave definitiva e AAB oficial ainda não autorizados.
Evidência técnica nova: runs [47560544639](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560544639) (comunidades), [47560697328](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560697328) (relatório de erro) e [47560871971](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560871971) (correção AVD) têm etapas de testes unitários/lint, dependências release, compilação AAB descartável, inventário e verificações estáticas 16 KB concluídas com sucesso. Primeira encerrou com falha no emulador; outras duas ainda em execução na consulta. Não afirmar runtime aprovado nem homologar candidato. Os resultados específicos dos testes e artefatos devem ser inspecionados ao término. S01/S02 mantidos EM TESTES.
