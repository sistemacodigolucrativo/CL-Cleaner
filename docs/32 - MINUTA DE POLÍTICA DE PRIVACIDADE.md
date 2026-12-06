# 32 — MINUTA DE POLÍTICA DE PRIVACIDADE

**Aceite da política revisada CL-B01 — 06/12/2026 (estado operacional vigente e prevalente):** o titular respondeu literalmente “Novo texto aprovado.” à proposta integral de 11 seções registrada no doc 33 do commit `91911b837134873eaccdcf7ac90dd800fa2fff73`. A revisão foi aceita expressamente, sem ressalvas textuais; o texto foi transferido integralmente, sem mudanças de redação, para o doc 32, preservando a versão anterior no Git. Aprovação do texto não equivale a vigência, hospedagem ou homologação integral do controle. CL-B01 permanece AGUARDANDO HOMOLOGAÇÃO até conferência do AAB oficial e práticas efetivas de suporte, backup e tratamento de dados. 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares em validação parcial. Próxima atividade recomendada, mediante autorização específica: CL-B02, preparação e hospedagem da política em página pública isolada, com definição de vigência e verificação da URL, sem expor a documentação interna. CL-B03/P01 e Data Safety permanecem pendentes; não configurar URL, gerar chave/AAB oficial, fazer merge, submeter ou publicar o aplicativo sem autorização. Desenvolvimento congelado. Este registro prevalece sobre as próximas ações e estados históricos anteriores.

> Nota interna: texto aprovado pelo titular em 06/12/2026. Não vigente; data de vigência e autorização de hospedagem pendentes. A versão anterior está preservada no [commit de revisão](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/91911b837134873eaccdcf7ac90dd800fa2fff73/docs/32%20-%20MINUTA%20DE%20POL%C3%8DTICA%20DE%20PRIVACIDADE.md). Somente o trecho delimitado abaixo constitui o texto aprovado; não publicar notas internas.

---

# Política de Privacidade — CL-Cleaner

**Versão do aplicativo:** 1.0.0 FINAL  
**Data de vigência:** a definir antes da publicação oficial.

## 1. Responsável e contato

O CL-Cleaner (com.sistemacodigolucrativo.clcleaner) é um aplicativo de monitoramento, diagnóstico e testes de desempenho de dispositivos Android, desenvolvido de forma independente, sem parceria oficial com o Google.

O proprietário e responsável pelo aplicativo e pelo tratamento dos dados recebidos no suporte é Marcelo R. Souza.

Contato para suporte e assuntos de privacidade: sistemacodigolucrativo@gmail.com.

## 2. Informações acessadas e suas finalidades

Para apresentar informações sobre o funcionamento do dispositivo, o CL-Cleaner utiliza dados técnicos, incluindo:

- Processador, GPU, memória RAM e armazenamento;
- Bateria, temperatura e condições térmicas;
- Fabricante, modelo, arquitetura, versão do Android, kernel e informações da compilação do sistema;
- Processos que o Android permite consultar, incluindo nomes, identificadores de processo e informações de uso de memória, quando disponíveis;
- Resultados de diagnósticos e testes de desempenho.

Essas informações são processadas no dispositivo para exibir métricas, identificar condições de funcionamento e medir desempenho. A disponibilidade e a precisão das métricas dependem do aparelho e das limitações do Android.

O Build.FINGERPRINT identifica uma compilação do sistema Android. Ele é exibido na tela de informações do sistema e não é incluído nos relatórios textuais de diagnóstico ou no resumo copiável do sistema. A pontuação de diagnóstico não representa garantia de segurança do dispositivo.

## 3. Contas, servidores e publicidade

O aplicativo não exige cadastro, conta ou login. O CL-Cleaner não possui backend próprio para receber ou armazenar as métricas do dispositivo.

Esta versão é gratuita e não exibe anúncios. Não utiliza serviços integrados de publicidade, acompanhamento de utilização ou envio automático de relatórios de falhas ao desenvolvedor.

As funções principais de monitoramento, diagnóstico e benchmark não dependem de conexão com servidores do desenvolvedor. As comunicações opcionais e as mensagens enviadas ao suporte são descritas a seguir.

## 4. Consulta opcional de atualização e serviços externos

O usuário pode informar um endereço de atualização e solicitar manualmente uma consulta. Sem endereço configurado, essa consulta não é realizada.

A comunicação utiliza uma requisição GET por HTTPS. O aplicativo não adiciona explicitamente métricas de hardware ou resultados de diagnóstico ao corpo da requisição.

O servidor consultado e eventuais destinos de redirecionamento HTTPS podem receber o endereço IP, o endereço solicitado, seus parâmetros e cabeçalhos técnicos da conexão, que podem incluir a versão do Android, o modelo do dispositivo e informações da compilação do sistema.

O aplicativo rejeita HTTP, credenciais embutidas na URL, fragmentos e redirecionamentos inseguros. Não inclua senhas, tokens ou informações pessoais no endereço configurado.

O usuário escolhe o serviço consultado. Suas práticas de armazenamento, utilização e retenção de dados não são controladas pelo CL-Cleaner.

Ao acessar a política de privacidade, links oficiais de comunidades ou opções de contato, o usuário poderá abrir um navegador, aplicativo de mensagens ou serviço de e-mail externo. Esses serviços podem tratar dados de conexão e informações fornecidas pelo usuário de acordo com suas próprias políticas.

## 5. Relatórios e compartilhamento voluntário

O usuário pode copiar informações técnicas para a área de transferência ou compartilhar relatórios por meio do seletor de aplicativos do Android.

Os relatórios podem incluir data, informações do dispositivo, métricas de hardware e resultados de diagnóstico e desempenho. A lista de nomes e identificadores de processos não integra o relatório textual de diagnóstico.

O compartilhamento é iniciado pelo usuário. O CL-Cleaner não seleciona automaticamente o destinatário desses relatórios nem os envia para um servidor próprio.

Depois da cópia ou do compartilhamento, as informações poderão ser armazenadas, encaminhadas ou utilizadas pelo aplicativo destinatário conforme suas práticas. O usuário deve avaliar o conteúdo antes de compartilhá-lo.

## 6. Armazenamento local e backup

O tema, o intervalo de monitoramento e o endereço opcional de atualização são armazenados de forma privada no dispositivo por meio do DataStore. Essas preferências permanecem armazenadas até serem modificadas ou apagadas, podendo ser restauradas por backups do Android.

Para redefinir as preferências, utilize Definições → Limpar Preferências Locais ou as opções de armazenamento do Android.

Os resultados de monitoramento e diagnóstico são mantidos em memória. Durante o teste de desempenho, o aplicativo pode criar um arquivo temporário de dados sintéticos no cache privado e tenta excluí-lo ao terminar.

O backup nativo do Android está habilitado. As preferências podem integrar backups locais, em nuvem ou transferências entre dispositivos, conforme a versão do Android, o aparelho, a conta e as configurações do sistema.

O CL-Cleaner não opera um serviço próprio de backup em nuvem. O armazenamento, a retenção e a exclusão das cópias gerenciadas pelo Android dependem do sistema e do provedor de backup utilizado.

A redefinição das preferências não garante a exclusão de cópias anteriores de backup, de informações copiadas para a área de transferência ou de relatórios já compartilhados. Essas cópias devem ser gerenciadas nos respectivos serviços ou configurações do dispositivo.

## 7. Registros de erro e suporte

Quando possível, o aplicativo armazena apenas o último registro técnico de erro, limitado a 12 KiB, em área privada do dispositivo excluída do backup Android.

Esse registro pode conter a operação afetada, a data e hora, a versão do aplicativo, a API do Android, o tipo de exceção e informações limitadas de classe, método e linha do código. Não inclui mensagens brutas de exceção nem logs gerais de outros aplicativos.

O registro pode ser substituído por um erro posterior ou excluído pelo usuário. A captura de todas as falhas possíveis não é garantida.

Em Definições → Enviar relatório de erro, o usuário pode revisar o conteúdo, abrir um rascunho no aplicativo de e-mail, editar, cancelar ou enviar a mensagem. Se não for possível abrir o cliente de e-mail, o relatório poderá ser copiado.

Nenhum relatório é enviado automaticamente.

Ao enviar uma mensagem ao suporte, o usuário fornece seu endereço de e-mail, o conteúdo da mensagem e eventuais informações adicionais que decidir incluir. Essas informações podem ser processadas pelo serviço de e-mail e pelo responsável pelo CL-Cleaner para responder a solicitações, investigar falhas e consultar o histórico de atendimento.

As mensagens serão conservadas enquanto forem justificadamente necessárias a essas finalidades ou ao cumprimento de obrigações legais aplicáveis. Não há prazo fixo de retenção. Pedidos de exclusão serão avaliados conforme os direitos do titular e as hipóteses legais de conservação.

Não envie dados pessoais ou sensíveis desnecessários ao atendimento.

## 8. Segurança e proteção das informações

O CL-Cleaner utiliza armazenamento privado do Android e HTTPS na consulta opcional de atualização. O registro técnico de erro é limitado e mantido fora do backup nativo.

A segurança das informações também depende das proteções do dispositivo, das configurações do usuário e dos serviços externos utilizados. Nenhum sistema oferece garantia absoluta de segurança.

## 9. Privacidade de crianças e adolescentes

O CL-Cleaner destina-se a usuários a partir de 13 anos, observadas as exigências legais aplicáveis em cada localidade.

O aplicativo não solicita cadastro, data de nascimento ou informações de identificação de menores para utilizar suas funções principais. Esta versão não utiliza publicidade personalizada.

Crianças e adolescentes, seus pais ou responsáveis podem encaminhar questões de privacidade ao contato indicado nesta política. O tratamento de eventuais dados pessoais de menores deve observar seu melhor interesse e as exigências legais aplicáveis.

## 10. Direitos de privacidade e exclusão de dados

O usuário pode redefinir preferências e excluir o registro de erro local pelo aplicativo ou gerenciar seus dados pelas configurações do Android.

Para solicitar informações sobre dados pessoais tratados pelo responsável pelo CL-Cleaner, acesso, correção, exclusão ou outros direitos previstos na legislação aplicável, utilize:

sistemacodigolucrativo@gmail.com.

O atendimento considerará a natureza da solicitação, a necessidade de verificar a identidade do solicitante quando apropriado e as obrigações legais aplicáveis.

O CL-Cleaner não possui contas de usuário para exclusão. A exclusão de informações mantidas por serviços externos deve ser solicitada aos respectivos responsáveis.

## 11. Atualizações desta política

Esta política poderá ser atualizada para refletir mudanças nas funcionalidades, práticas de tratamento de dados ou exigências legais. A versão vigente e sua data de atualização serão disponibilizadas no endereço oficial da política.

Alterações relevantes no tratamento de dados serão comunicadas conforme as exigências aplicáveis.

---

## Checklist interno vigente (não integra a política pública)
- [x] Revisão do texto e confronto com código e evidências do candidato.
- [x] Aprovação expressa da revisão integral de 06/12/2026.
- [x] Transferência sem alterações do texto aprovado no doc 33 para o doc 32.
- [ ] Conferência final do AAB oficial, dependências, rede, backup e práticas efetivas de suporte; CL-B01/B12/B13.
- [ ] Autorização específica de hospedagem, data de vigência e URL pública acessível; CL-B02/B03/P01.
- [ ] Data Safety e requisitos regionais na distribuição; não submeter sem autorização.



---

## Histórico e checklist da revisão anterior de 05/12/2026 (não faz parte do texto público; estados superados)
- [x] Nome oficial, proprietário declarado e contato fornecidos.
- [x] Ausência de backend próprio declarada pelo proprietário; fonte compatível.
- [x] Processamento local, URL opcional, exportação e backup Android descritos.
- [x] Q2/Q3: conservar histórico de suporte para consultas futuras, sem prazo fixo declarado; receber pedidos de exclusão pelo e-mail oficial. Critérios de necessidade e avaliação de direitos propostos para aprovação no texto.
- [ ] Revalidar AAB final, dependências, rede, backup e demais fluxos; B12/B13.
- [x] Aprovação expressa do texto atual (05/12/2026), com revisão obrigatória ao final.
- [ ] Revisão final; autorização separada para hospedagem GitHub Pages, vigência e URL pública válida, sem login ou PDF; B02/B03/P01.
- [ ] Revisar declarações Data Safety e conta Play; não enviar sem autorização.

Fontes oficiais reconsultadas em 05/12/2026: [User Data](https://support.google.com/googleplay/android-developer/answer/10144311?hl=en), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469). Referências: [inventário 09](09%20-%20SEGURAN%C3%87A%20E%20PRIVACIDADE.md), [backlog 21](21%20-%20BACKLOG%20DE%20TAREFAS.md), [checklist 33](33%20-%20CHECKLIST%20PLAY%20CONSOLE%20E%20EVID%C3%8ANCIAS.md). Histórico das minutas preservado no Git; esta revisão substitui o texto-base anterior.


Revisão conforme questionário de 05/12/2026: público pretendido 13+, distribuição mundial onde permitido; verificar requisitos regionais de proteção de menores. Respostas Q2/Q3/Q12 confirmadas. Texto consolidado para aprovação; testes finais, data de vigência e hospedagem ainda pendentes. Não publicar.




## Encerramento das dúvidas do questionário — 05/12/2026
Q2: proprietário optou por guardar mensagens de suporte para consultas futuras. Não foi definido prazo fixo nem retenção ilimitada; proposta de política para aprovação: conservar enquanto justificadamente necessárias ao histórico de suporte, investigação de falhas e obrigações aplicáveis, revisar necessidade e excluir quando não houver fundamento para manter. Não inventar prazo, rotina já implementada ou obrigação de exclusão absoluta. Q3: aceita receber pedidos de exclusão pelo e-mail oficial. Q12: confirma desenvolvedor independente, sem parceria oficial com Google. Q24: conferir exigência de testes somente no cadastro Play. Os três links de comunidade ficam para o final; não interromper desenvolvimento para pedi-los. Backup em nuvem continua adiado; configuração Android existente mantida e descrita. Não voltar a perguntar fatos confirmados; agrupar somente decisões essenciais e apresentar política para aprovação expressa. Hospedagem, merge, chave definitiva e AAB oficial ainda não autorizados.
Evidência técnica nova: runs [47560544639](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560544639) (comunidades), [47560697328](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560697328) (relatório de erro) e [47560871971](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560871971) (correção AVD) têm etapas de testes unitários/lint, dependências release, compilação AAB descartável, inventário e verificações estáticas 16 KB concluídas com sucesso. Primeira encerrou com falha no emulador; outras duas ainda em execução na consulta. Não afirmar runtime aprovado nem homologar candidato. Os resultados específicos dos testes e artefatos devem ser inspecionados ao término. S01/S02 mantidos EM TESTES.


## Aprovação do texto e evidências de runtime — 05/12/2026
**Política:** proprietário aprovou o texto da revisão documentada no commit [d861fcca](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/d861fcca5803452700c2da96e06efb75de27e771), com observação expressa de revisar depois de tudo pronto. Aprovação restrita ao texto atual, não à vigência, hospedagem, publicação, envio ao Console ou merge. Preservar texto aprovado e seu histórico; revisão final obrigatória considerando o artefato final e as práticas efetivas, alterações materiais requerem nova aprovação. Não repetir pergunta de aprovação agora. B01 aguarda homologação final; B02/B03 continuam bloqueados. Links de comunidades e decisão sobre nuvem permanecem adiados.
**Evidências:** execução [47560871971](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560871971), commit 4f92422f40b5b43a864f57be67fca63d6e35e0be, job 145801600440 terminou com falha na etapa runtime, não no build. Artefato 15950034251 baixado; SHA256 do ZIP calculado localmente e idêntico ao digest publicado: 373d83b0e60533277afb2c90f98062fc159efbc7284077a5e0a65ee31c6c563c. Relatório HTML testDebugUnitTest: 23 testes, 0 falhas, 0 ignorados; lint XML: 72 warnings, 0 erros. AAB candidato SHA256 c840a2b4b35d5090f06c5c2c9d1036054cefcf4bbc6c5021a6474d94c762437a; assinatura descartável, não release oficial. Etapas estáticas 16 KB PASS. AVD listado, ADB emulator-5554 conectado, boot 27899 ms e getconf PAGE_SIZE=16384. runtime-results.json: install_launch_16kb PASS; nine_routes PASS; diagnostics_benchmark_share_cancel FAIL (elemento Iniciar Teste de Desempenho não localizado); privacy_dialog FAIL (Informações de privacidade não localizada); local_backup_restore_reset FAIL (Sampling selection not confirmed). XML ui-058 e ui-083 mostram região rolável [0,242][1080,1634]; script iniciava gesto em y1850 fora da região. ui-083 mostra 3.0s com checked=true no ancestral do texto; teste verificava somente o filho. XML comprova seleção do chip, não restauração/backup. Diagnóstico exibiu resultado 100/100; não prova benchmark/exportação. crash-log.txt mostra SIGILL em processo de pesquisa do sistema (pid earchbox:search), não identificado como CL-Cleaner; não afirmar ausência total de crashes. [7b5a82f](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/7b5a82f0172320f778846a4dc8a3573b3d40adff) corrige gesto pelos limites reais da área rolável e busca estado selecionado/checked no ancestral; espera confirmação de seleção/reset; nova execução necessária. Nenhuma redução de critérios nem transformação de falha em sucesso. B10 passa a AGUARDANDO HOMOLOGAÇÃO porque ambiente 16 KB, instalação/abertura e nove rotas comprovados no candidato; revalidar release final. A12/A08/M01 e S01/S02 não homologados.
Estado corrente: 18 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 1 EM ANÁLISE; 5 EM TESTES; 0 HOMOLOGADO. 47 controles originais + 2 suplementares; nenhum merge, hospedagem, chave definitiva, AAB oficial ou publicação autorizado. Ciclo 02 não iniciado.
