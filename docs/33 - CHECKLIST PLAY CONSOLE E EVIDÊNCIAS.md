# 33 — Checklist Play Console e evidências externas

**AJ-01 — 06/12/2026 (registro operacional vigente):** titular autorizou a próxima implementação: substituição de backup automático por exportação/importação manual de preferências. Base `f5313a3cfe1e8334636b9c5c9e80ffe50270d8e8`; CI do canal oficial WhatsApp 47619602232 SUCCESS. Candidato AJ-01: allowBackup=false e exclusões explícitas dos domínios Android em cloud/D2D e regras antigas; SAF CreateDocument/OpenDocument, ContentResolver, I/O em Dispatchers.IO, JSON UTF-8 versionado limitado a 16 KiB, três preferências (tema, intervalo 1/1,5/3 s, URL opcional de atualização), validação estrita de tipo, campos, versão, formato, duplicidade, tamanho e URL; arquivo sem criptografia própria, pode conter URL e parâmetros, não incluir segredos. Preview, confirmação/cancelamento, restauração atômica DataStore e feedback após operação; nenhuma consulta de rede causada pela importação, nenhuma permissão ampla de armazenamento ou integração de nuvem adicionada. Usuário pode escolher provedor de documentos local ou de nuvem. Testes de codec, round-trip DataStore e confirmação/cancelamento adicionados; smoke de seletor nativo e reset substitui antiga restauração automática no emulador (evidências antigas preservadas). CI do novo candidato a confirmar; teste real de gravar e importar por provedor e exclusões cloud/D2D em aparelhos não comprovados. Texto vigente no doc 32 e gh-pages preservado; proposta de atualização material no doc 35 para aceite antes de publicação, pois nova configuração difere da política publicada. Reavaliar CL-M01/M02, B01/B12/B13 e demais controles impactados no candidato final, sem alterar contagens formais nesta fase: 7 HOMOLOGADOS históricos, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares separados. AJ-02/03/04 pendentes. Telegram e envio à loja adiados até titular definir; sem assinatura definitiva, AAB oficial, merge, submissão ou publicação. Este registro prevalece sobre estados históricos anteriores.


**Diretrizes do titular — 06/12/2026 (registro operacional vigente):** nova rodada de ajustes delimitados, sem reabrir ciclos 00–02 nem iniciar lançamento. CL-S02: titular forneceu canal WhatsApp `https://whatsapp.com/channel/0029VbEFN066xCSN7czBUs3q`; substituir a antiga vaga de comunidade WhatsApp por canal (não acrescentar quarta vaga); `WHATSAPP_CHANNEL_URL` por padrão, host whatsapp.com e caminho /channel/ estritos, validação Gradle e runtime, abertura somente por clique. Canal e grupo Telegram permanecem sem endereço; solicitar apenas quando o titular definir. CI da integração da política CL-B03 (47618334123, revisão `d1c853ae3cbab21254fae15453373adf583a31bd`) terminou SUCCESS; abertura real/pública e dependências formais ainda pendentes. Novo teste do canal e validação restrita adicionados, CI desta revisão a confirmar; nenhuma adesão ao canal. Novo requisito: substituir backup automático/nuvem do Android por exportação/importação manual de arquivo escolhido pelo usuário (detalhes no doc 35), adequar regras cloud/D2D, testes e política; não alterar a política aprovada/publicada antes de revisão e novo aceite. Identidade: aplicar a arte aprovada do ícone nas áreas internas de marca, incluindo barra superior, menu e painel do criador. Créditos de teste “Sílvio Pedro” apontados pelo titular como mockup: corrigir atribuições fictícias visíveis e em relatórios, preservar licenças, créditos legítimos e histórico; rodapés centralizados e responsivos. Esses ajustes de backup/visual/créditos ainda não implementados nesta etapa; execução incremental. Todo o procedimento de envio à loja fica EXPRESSAMENTE ADIADO até o titular dizer que deseja publicar (chave definitiva, AAB oficial, ficha, materiais, questionários, Console, merge e submissão/publicação); não solicitar esses dados agora. 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares separados. Nenhuma alteração no doc 32 ou gh-pages; esta nota prevalece sobre instruções históricas conflitantes.


**CL-B03 — 06/12/2026 (estado operacional vigente e prevalente):** titular autorizou integrar URL da política publicada ao aplicativo e atualizar documentação. URL oficial de ambiente confirmada pelo GitHub Actions (run 47617239556): `https://sistemacodigolucrativo.github.io/CL-Cleaner/`. Configuração padrão `PRIVACY_POLICY_URL` em `app/build.gradle.kts` passa a conter o endereço HTTPS aprovado, mantendo mecanismo de substituição explícita e validação de URL; interface existente `Definições > Privacidade e dados > Política de privacidade` usa `BuildConfig.PRIVACY_POLICY_URL` e `LocalUriHandler` somente após clique. Não houve mudança nas telas, permissões, fluxo de rede, coleta, backup, comunidades ou recursos do aplicativo. Dois testes Robolectric/Compose acrescentados em `KernelXTestSuite.kt` para configuração padrão, visibilidade e entrega da URL exata ao UriHandler em tema claro/escuro, sem acesso espontâneo; teste sintético anterior preservado. Execução CI de conformidade a confirmar após commit; não declarar testes aprovados antes do resultado. Deploy Pages SUCCESS, mas nova tentativa de abertura externa da URL indisponível na ferramenta; ainda confirmar acesso público sem login, HTTPS e abertura real no dispositivo. CL-B03 implementado, estado formal BLOQUEADO preservado por dependências B01/B02, validação e AAB definitivo; B01 aguardando homologação integral; B02 hospedagem executada, validação externa pendente; P01/Data Safety pendentes no Console. 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares separados. Documento 32 aprovado e branch gh-pages preservados. Não autoriza chave definitiva, AAB oficial, merge, submissão, publicação ou mudanças de funcionalidade. CI existente pode gerar apenas artefatos descartáveis de teste; não repetir homologação física completa. Próximo ato: conferir CI e abrir URL pública e botão no candidato atualizado; tratar dependências restantes sem antecipar homologação integral. Este registro prevalece sobre instruções operacionais históricas anteriores.


**CL-B02 — 06/12/2026 (estado operacional vigente e prevalente):** titular autorizou hospedagem no próprio repositório CL-Cleaner. Página estática responsiva criada na branch isolada `gh-pages`, commit `1cb6bb834bbe46bbfa761fa856dc642322211e1d`, árvore publicável com somente `index.html` e `.nojekyll`; sem código ou documentação interna. As 11 seções do doc 32 foram comparadas com o texto renderizado e são idênticas, exceto o preenchimento do campo de vigência: a partir da publicação oficial desta página, sem retroatividade. Revisão textual de 06/12/2026. Sem JavaScript, fontes externas, analytics ou assets remotos inseridos. GitHub Pages passou de has_pages=false a true após criação de gh-pages; deploy [47617239556](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47617239556) SUCCESS; jobs build, report-build-status, deploy concluídos, log do job 145980104666 confirmou sucesso em 06/12/2026 06:18:47 UTC (03:18:47 BRT), URL de ambiente `https://sistemacodigolucrativo.github.io/CL-Cleaner/`. A publicação é confirmada pelo provedor; abertura independente por navegador externo não pôde ser confirmada pela ferramenta (duas tentativas de acesso indisponíveis); não afirmar HTTP 200, certificado validado, acesso sem login ou ausência de geobloqueio sem teste. O texto aprovado do doc 32 permanece intacto; vigência definida pelo evento de publicação confirmado. CL-B02: hospedagem executada, mas estado formal BLOQUEADO preservado até verificação pública da URL e HTTPS e resolução da dependência CL-B01 conforme critérios originais. Próximo ato: titular abrir a URL pública sem sessão autenticada e confirmar exibição; então reconciliar B02 e autorizar separadamente B03. CL-B01 aguardando homologação integral; B03/P01 e Data Safety pendentes. Estados oficiais: 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares separados. Sem merge, alteração técnica na branch de desenvolvimento, configuração de URL do aplicativo, AAB oficial ou publicação na Play Store. Referência [GitHub Pages — fonte de publicação](https://docs.github.com/pt/pages/getting-started-with-github-pages/configuring-a-publishing-source-for-your-github-pages-site). Este registro prevalece sobre instruções operacionais anteriores.


**Aceite da política revisada CL-B01 — 06/12/2026 (estado operacional vigente e prevalente):** o titular respondeu literalmente “Novo texto aprovado.” à proposta integral de 11 seções registrada no doc 33 do commit `91911b837134873eaccdcf7ac90dd800fa2fff73`. A revisão foi aceita expressamente, sem ressalvas textuais; o texto foi transferido integralmente, sem mudanças de redação, para o doc 32, preservando a versão anterior no Git. Aprovação do texto não equivale a vigência, hospedagem ou homologação integral do controle. CL-B01 permanece AGUARDANDO HOMOLOGAÇÃO até conferência do AAB oficial e práticas efetivas de suporte, backup e tratamento de dados. 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares em validação parcial. Próxima atividade recomendada, mediante autorização específica: CL-B02, preparação e hospedagem da política em página pública isolada, com definição de vigência e verificação da URL, sem expor a documentação interna. CL-B03/P01 e Data Safety permanecem pendentes; não configurar URL, gerar chave/AAB oficial, fazer merge, submeter ou publicar o aplicativo sem autorização. Desenvolvimento congelado. Este registro prevalece sobre as próximas ações e estados históricos anteriores.


**Revisão CL-B01 — 06/12/2026 (histórico anterior ao aceite):** revisão do texto aprovado no doc 32 concluída no escopo do candidato, com proposta integral de texto final registrada no doc 33 para aceite expresso do titular. Base `8e9a0dfdb27b82d559910da51b15a8e3f96c6e6f`; manifesto, regras backup, DataStore, UpdateChecker, LocalErrorReport, telas Settings/Creator/AndroidSystem, collector e dependências confrontados; evidências CI 47581328958 e 47604576374 reaproveitadas, sem novo teste. Consultadas fontes oficiais Google Play User Data, Data Safety, Families e Android Auto Backup; LGPD como referência brasileira, sem certificação jurídica multijurisdicional. Ajustes: cabeçalhos de rede, backup nativo, retenção/exclusão, suporte, links externos, público 13+ e direitos. CL-B01 permanece AGUARDANDO HOMOLOGAÇÃO até aceite e conferência final da versão distribuída; 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS; 2 suplementares separados. Próximo ato: titular aprovar texto proposto; alteração do doc 32, vigência, hospedagem, URL, Data Safety, AAB oficial e publicação não autorizados. Nenhum código alterado; desenvolvimento congelado. Este registro prevalece sobre próximas ações anteriores.

### CL-B01 — texto revisado aprovado em 06/12/2026 (registro histórico da proposta; não vigente, não publicar)

O texto abaixo é proposta interna de revisão, não substitui o texto protegido do doc 32. A data de vigência permanece em aberto até autorização. A ausência de backend próprio e a política de retenção do suporte decorrem de declarações do titular (doc 35); os compromissos do texto devem ser aprovados e cumpridos pelo responsável. O backup de nuvem não foi homologado; configuração allowBackup=true mantida. A consulta HTTPS pode transmitir metadados de conexão; não afirmar ausência total de coleta/compartilhamento. Verificar requisitos de menores por território (público 13+) e condições do provedor de hospedagem antes da distribuição; Data Safety, dependências transitivas, manifesto, tráfego e backup do artefato final ainda requerem conferência. A revisão não certifica conformidade legal integral nem garante aprovação do Google Play. Fontes consultadas em 06/12/2026: [Dados do usuário](https://support.google.com/googleplay/android-developer/answer/10144311?hl=pt-BR), [Segurança dos dados](https://support.google.com/googleplay/android-developer/answer/10787469?hl=pt-BR), [Famílias](https://support.google.com/googleplay/android-developer/answer/9893335?hl=pt-BR), [Backup Android](https://developer.android.com/identity/data/autobackup?hl=pt-br), [LGPD](https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709compilado.htm). Não hospedar esta minuta nem configurar URL.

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


**Aceite formal — 06/12/2026 (estado operacional vigente e prevalente):** após a conciliação individual dos 49 controles no commit `c36f5cfce1334127e216b7bf18cb2950b0fc2a5b`, o titular respondeu expressamente “Aceito.” ao lote de sete controles. CL-A04, CL-A05, CL-A06, CL-A07, CL-A08, CL-A10 e CL-M02 estão HOMOLOGADOS no escopo comprovado do candidato. Estado oficial: 7 HOMOLOGADOS, 17 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS (47 originais); CL-S01 e CL-S02 permanecem em validação parcial, separados. Ver termo e matriz no doc 31. Este registro prevalece sobre todas as contagens, estados e próximas ações anteriores, inclusive se intituladas vigentes; preservá-las como histórico. Próxima atividade recomendada, ainda dependente de autorização: revisão final da política de privacidade (doc 32), sem alterar o texto protegido antes de nova aprovação material. Desenvolvimento congelado. Nenhuma autorização de hospedagem, mudança funcional, chave definitiva, AAB oficial, merge, submissão ou publicação. Não repetir testes válidos.


**Conciliação formal — 06/12/2026 (histórico anterior ao aceite):** auditoria dos 47 controles originais e 2 suplementares concluída na revisão-base `4c0c46951f354aba5bd42eb8fa56c692da11dcd5`: 7 aptos para aceite formal (CL-A04, CL-A05, CL-A06, CL-A07, CL-A08, CL-A10, CL-M02), 17 com critérios residuais, 23 bloqueados e 2 suplementares em validação parcial. Estados oficiais preservados: 24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; aceite expresso dos sete ainda necessário. Ver conciliação detalhada no doc 31. Próximo ato: aceite formal conjunto dos sete, sem repetir testes válidos; depois revisão final do texto protegido da política (doc 32) e dependências de lançamento mediante autorização. Desenvolvimento congelado; sem mudança funcional, hospedagem, assinatura definitiva, AAB oficial, merge, submissão ou publicação. Registros anteriores mantidos como histórico e critérios aplicáveis.


## Estado operacional atual
**Estado vigente — 06/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Histórico das entregas validadas do Ciclo 02: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 VALIDADO AUTOMATICAMENTE: revisão 7de7d25, run 47596719041 SUCCESS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB, rede PASS; ZIPs 15966160562 e 15965093744 e hashes individuais dos APKs conferidos; ambos APKs contêm os PNGs com SHA-256 idênticos ao patch. Prévia estática de máscaras circular/arredondada/quadrada e legado inspecionada; telefone e raio preservados. Titular respondeu "Aprovado." ao pedido de aceite visual da C02-04 e autorizou prosseguir; aceite visual declarado pelo titular, sem comprovação independente de todas as máscaras/APIs/temas. 97 blobs não Markdown idênticos entre revisão testada e HEAD b4a7406. C02-05 VALIDADO AUTOMATICAMENTE: revisão 85620e5, [run 47599306692](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47599306692) SUCCESS; 43/43 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime 16 KB e rede PASS; ZIP de evidências 15966876177 conferido. 99 blobs não Markdown idênticos entre revisão testada e HEAD 06b0543; não repetir CI para consolidação documental. C02-06 VALIDADO AUTOMATICAMENTE: revisão 639473d, [run 47604576374](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47604576374) SUCCESS; 52/52 unitários (9/9 específicos), lint 0 erros/78 avisos, build, 16 KB, 5/5 grupos runtime e rede PASS; ZIP 15969215948 verificado. FAILs anteriores 47602805958 e 47604130294 preservados no histórico. 101 blobs não Markdown idênticos entre a revisão testada e HEAD abfa8ac; não repetir CI para consolidação documental. CICLO 02 ENCERRADO TECNICAMENTE em 06/12/2026, por autorização expressa do titular: seis implementações reais C02-01 a C02-06 validadas. C02-07 foi sugestão de continuidade sem requisito/implementação própria; referência anterior preservada como histórico, não é tarefa obrigatória nem teste aprovado. Não criar C02-07/C02-08 artificiais. Desenvolvimento congelado; somente correção de defeito comprovado ou requisito obrigatório mediante autorização. HOMOLOGAÇÃO INICIADA: candidato 639473d/run 47604576374, ZIP APK 15968238179 e hashes dos dois APKs conferidos; checklist de homologação física CONCLUÍDO por declaração do titular em 06/12/2026: 10/10 itens aprovados, 0 pendentes e 0 reprovados; diagnóstico geral aprovado na terceira declaração, sem relato de defeito. Evidência declaratória; modelo/API/hash do APK efetivamente instalado e logs não informados. Reconciliação código/documentação: 101 blobs não Markdown (SHA e modo) idênticos entre HEAD 419f3b6 e revisão testada 639473d; inventário e fontes de build, manifesto, rotas, coletores, preferências, atualização, suporte, backup e CI cotejados. Não repetir CI por alteração documental. Próximo ato autorizado: conciliar os critérios dos 47 controles e 2 suplementares com as evidências existentes e preparar a homologação formal/privacidade; não criar funcionalidades, alterar código, hospedar ou publicar. Ver doc 38. 47 controles originais preservados (24 aguardando homologação, 23 bloqueados, 0 homologados), mais 2 suplementares; aprovação CI não equivale a homologação integral. Ver doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Confronto com o remoto — 06/12/2026 (vigente):** Checklist de lançamento: 10/10 checklist físico aprovado, sem autorização de submissão. Próximos passos: conciliar controles, cotejar texto aprovado e inventário/artefato final, validar links e URL oficial, assinatura/AAB e requisitos do Console no momento autorizado. Não inventar links ou conta verificada.


Checklist de lançamento preservado, não enviado. Candidato tecnicamente validado (CI 47581328958); 23 controles bloqueados e 24 aguardando homologação. Manter identidade/contato e declarações do doc 35; CL-A02/B12 evidenciados no candidato, Data Safety exige conferência da versão final. Ainda sem registro de app confirmado no Console, chave definitiva não criada, URL oficial vazia, política não vigente, links adiados, testes fechados e conta a confirmar pelo titular. Não clicar/enviar/submeter/hospedar por inferência.

**Atualização C02-01 (prevalece sobre a abertura do ciclo):** Nova revisão C02-01 em validação, não é artefato oficial; checklist e dependências externas preservados.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS, mesmo APK original verificado. Aprovação automatizada composta; ver evidências no doc 38. Próxima tarefa: selecionar prioridade seguinte de estabilidade, não repetir validação sem motivo.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

Novo candidato C02-02 validado automaticamente; nenhuma mudança nos requisitos externos ou autorizações.

## Registros anteriores e referências preservadas
> Estados e instruções de etapas anteriores abaixo são histórico. Regras permanentes, critérios, IDs e tabelas atuais permanecem válidos; prevalece o estado operacional acima.

## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. O responsável confirmou posteriormente a propriedade do projeto (ver atualização mais recente); a declaração não comprova documentalmente a titularidade da conta Google Play nem cessão de direitos autorais de terceiros. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.

05/12/2026. Ciclo 1. **Respostas preliminares, não enviadas.** Referência de código becf4ad47b837edb1a60ad7deb6754e400e69aa5. Nenhum acesso autenticado ao Console; todas as tarefas P01–P15/B13 permanecem bloqueadas.

| ID | Preparação | Evidência necessária |
| --- | --- | --- |
| P01 | Minuta 32 ainda não aprovada | URL pública final |
| P02 | Conteúdo sem violência, apostas, adulto ou UGC declarado; IARC real não preenchido | Responder IARC real; não inventar classificação |
| P03 | Público-alvo 13–15, 16–17 e 18+ confirmado; requisitos para menores por país; Console pendente | Titular define faixas; reavaliar famílias |
| P04 | Gratuito e sem anúncios nesta versão; publicidade futura fora do ciclo; confirmar AAB e formulário | Confirmar AAB final/SDKs |
| P05 | Titular declara ausência de funcionalidades financeiras; formulário pendente | Confirmar versão final |
| P06 | Titular declara ausência de serviços de saúde humana; formulário pendente | Confirmar versão final |
| P07 | Titular declara ausência de cadastro/login/senha; teste e formulário pendentes | Teste release e instruções revisor |
| P08 | Ficha preliminar preparada; visual CL-Cleaner, contatos e screenshots pendentes | Ficha, imagens, direitos e identidade |
| P09 | Conta pessoal e identidade verificadas segundo titular; evidência Console pendente | Estado de conta, sem documento pessoal no Git |
| P10 | E-mail/telefone verificados segundo titular; evidência Console pendente | Confirmar contato suporte/privacidade |
| P11 | CL-Cleaner nunca cadastrado segundo titular; novo ID candidato com.sistemacodigolucrativo.clcleaner no código; registro/disponibilidade não verificados | Registro e histórico |
| P12 | Conta pessoal com publicação anterior e acesso produção declarado; data desconhecida; verificar exigência no Console | Tipo/data da conta, teste ou dispensa |
| P13 | Verificação de dispositivo concluída segundo titular; evidência Console pendente | Estado Console |
| P14 | Acesso produção confirmado por declaração; evidência Console/app pendente | Evidência de elegibilidade |
| P15 | Distribuição mundial onde permitida; titular nunca recebeu solicitação; avaliar declaração regional antes de liberar | Condição e requisitos regionais |
| B13 | Data Safety preliminar: processamento local, compartilhamento voluntário, GET HTTPS opcional, DataStore/backup, SDKs pendentes | Tráfego, logs, retenção, segurança, exclusão, dependências |
| B05/B06 | CI assinatura descartável, nunca usar na Play | Certificado/chave upload por canal seguro, Play App Signing |
| A03 | Sem servidor próprio, confirmado pelo proprietário; URL opcional indicada pelo usuário | Retenção em servidor próprio não aplicável; terceiros não controlados; homologação pendente |
| A09 | Declaração do proprietário de direito de uso de todos os recursos; avisos OFL incluídos | Homologação; conservar licenças, créditos e comprovantes quando exigidos |
| B10/A08/M01/A12/A13 | Testes Android reais não comprovados | Emulador/dispositivo, 16 KB se aplicável, backup, clipboard, release e tráfego |

Fontes oficiais: [App content](https://support.google.com/googleplay/android-developer/answer/9859455), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Teste fechado](https://support.google.com/googleplay/android-developer/answer/14151465), [Play App Signing](https://support.google.com/googleplay/android-developer/answer/9842756), [Registro de pacote](https://support.google.com/googleplay/android-developer/answer/16761053), [Central](https://play.google.com/about/developer-content-policy/), [IP](https://support.google.com/googleplay/android-developer/answer/9888072), [Impersonation](https://support.google.com/googleplay/android-developer/answer/9888374). Consultas principais em 05/12/2026; revalidar condições da conta antes de concluir. Não enviar declarações ou publicar sem autorização. [Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md).


## Atualização após inspeção dos relatórios CI
**Atualização de evidência:** run 47548745158 success, artifact 15945180268 baixado e lido, 18 testes PASS, lint 0 erros/70 avisos, AAB gerado com hash SHA256 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508. Manifesto/SDKs/ABIs/licenças examinados, assinatura de teste não autorizada para Play. Run 47549128098 (bundletool/16 KB) em execução na última consulta, não inferir sucesso. Detalhes versionados no [34](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Evidência de candidato não é homologação final. 
P04: relatório release do candidato não indica anúncios; confirmar versão final. P06/P07 etc continuam dependentes de declaração real. B10: bibliotecas nativas transitivas presentes, validar 16 KB; não dispensar teste.


## Lote 03 — 05/12/2026
- Base a810ccee0c4167aa351550c906aa9f4be06dd577. Autorizado continuar ciclo 01, sem merge/publicação.
- [a3c017d](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/a3c017d896173e0c8b802366d860edabd2b0a9f8): CI de emulador 16 KB e tools/audit/android_runtime.py. Instala APK universal de auditoria assinado com chave descartável, exige PAGE_SIZE=16384 e emulador isolado; navegação 9 rotas, diagnóstico, benchmark, copiar, abrir/cancelar chooser, aviso privacidade, backup/restauração/reset com transporte local e preferência sintética. Sem conta real, envio de relatório ou backup cloud/D2D.
- [b0cd06b](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/b0cd06bfc40a425f94ab863860fc34b20751ab62): teste Robolectric de conteúdo do clipboard e chooser; tag semântica lista diagnóstico; scripts test_tls.sh/TlsAudit.kt. Teste realizado localmente em JDK 21.0.12.1/Kotlin JVM 1.9.0, fonte UpdateChecker hash Git 8826eb791a30d0eecc4a2f204179a04de6ebdeb9 igual ao remoto. Cinco grupos PASS: rejeição de certificado não confiável antes de requisição, TLS 1.3 GET query sintética/corpo 0 bytes, sem Authorization/Cookie, cabeçalhos Accept/Connection/Host/User-agent, IP 127.0.0.1 e resposta limitada a 300 caracteres, redirect HTTPS, bloqueio de downgrade HTTP e HTTP direto. Confiança de certificado sintético só no processo de teste; sem alteração TLS de produção. Não prova tráfego Android ou retenção de produção. Scripts reproduzem protocolo; execução do clone exato ainda não comprovada.
- [5be5e83](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/5be5e833123e175a9f07a23e708dd24964f612b0): retirado selo e descrição “Desenvolvedor verificado” sem prova; créditos e contatos preservados. PRIVACY_POLICY_URL por propriedade Gradle/variável de ambiente, vazia por padrão, valida HTTPS/host sem credenciais/fragmento; botão condicional e teste com URL sintética, sem publicar minuta. URL real e aprovação pendentes.
- CI [47550669300](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550669300), [47550779017](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550779017), [47550909948](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550909948). Última corresponde ao HEAD de código 5be5e83; na consulta estavam em execução. Não declarar novos testes aprovados sem resultado. Baseline anterior run 47549128098: 18 testes, lint 0 erros/70 avisos, AAB e 16 KB estático PASS. Não é homologação da revisão atual.
- Fontes oficiais consultadas 05/12/2026: [16 KB](https://developer.android.com/guide/practices/page-sizes), [backup/restore](https://developer.android.com/identity/data/testingbackup), [UI Automator](https://developer.android.com/training/testing/other-components/ui-automator), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469).

Estado corrente: 27 BLOQUEADO; 13 AGUARDANDO HOMOLOGAÇÃO; 6 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. B01 bloqueado por fatos essenciais, não cancelado. A12 em testes no candidato, não release oficial. A02/A11 em testes. Próximo: verificar CI do HEAD, corrigir falhas comprovadas, obter informações do titular, endpoint/logs, direitos, política pública, assinatura e Console. Sem encerrar ciclo 01 ou iniciar 02.

## Ordem objetiva de desbloqueio
1. Confirmar nome oficial do aplicativo, titular responsável e contato público de privacidade/suporte; créditos do código não provam titularidade. Não renomear por suposição.
2. Confirmar se há servidor de atualização próprio. Se não, registrar URL configurável por iniciativa do usuário; se sim, informar operador, dados/logs, finalidade, retenção e exclusão. Não enviar tokens.
3. Comprovar direitos sobre marca, imagens e recursos; se necessário, autorizar substituições específicas.
4. Aprovar política final e URL pública válida; usar PRIVACY_POLICY_URL no build real. Não publicar minuta.
5. Conferir tipo/data da conta, identidade, contatos, pacote/versionCode, público-alvo, comerciante, requisitos de teste e acesso produção. Não enviar senhas/documentos pessoais ao Git.
6. Configurar assinatura de upload em ambiente seguro, gerar/revalidar AAB oficial, preencher formulários após evidências. Sem publicação/merge sem autorização.


### Próximo desbloqueio
Proprietário declarado confirmado nesta sessão. Verificação documental e conta Play ainda pendentes. Confirmar se existe servidor de atualização próprio, com dados/logs e retenção, e direitos sobre recursos importados. Nenhuma declaração enviada. B01/M03/P08/P09/P10 permanecem BLOQUEADO no escopo integral; identificação e contato técnico registrados.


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

Próximos fatos necessários: direitos de recursos importados, procedimento/retenção de e-mails de suporte, aprovação e hospedagem pública da política, conta/assinatura Play e validação final. Não perguntar novamente se existe backend próprio.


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


## Encerramento das dúvidas do questionário — 05/12/2026
Q2: proprietário optou por guardar mensagens de suporte para consultas futuras. Não foi definido prazo fixo nem retenção ilimitada; proposta de política para aprovação: conservar enquanto justificadamente necessárias ao histórico de suporte, investigação de falhas e obrigações aplicáveis, revisar necessidade e excluir quando não houver fundamento para manter. Não inventar prazo, rotina já implementada ou obrigação de exclusão absoluta. Q3: aceita receber pedidos de exclusão pelo e-mail oficial. Q12: confirma desenvolvedor independente, sem parceria oficial com Google. Q24: conferir exigência de testes somente no cadastro Play. Os três links de comunidade ficam para o final; não interromper desenvolvimento para pedi-los. Backup em nuvem continua adiado; configuração Android existente mantida e descrita. Não voltar a perguntar fatos confirmados; agrupar somente decisões essenciais e apresentar política para aprovação expressa. Hospedagem, merge, chave definitiva e AAB oficial ainda não autorizados.
Evidência técnica nova: runs [47560544639](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560544639) (comunidades), [47560697328](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560697328) (relatório de erro) e [47560871971](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560871971) (correção AVD) têm etapas de testes unitários/lint, dependências release, compilação AAB descartável, inventário e verificações estáticas 16 KB concluídas com sucesso. Primeira encerrou com falha no emulador; outras duas ainda em execução na consulta. Não afirmar runtime aprovado nem homologar candidato. Os resultados específicos dos testes e artefatos devem ser inspecionados ao término. S01/S02 mantidos EM TESTES.

Estado corrente: 17 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 6 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 controles originais preservados; S01/S02 suplementares em testes. A11 passa a AGUARDANDO HOMOLOGAÇÃO, sem alegar aprovação de ficha Play. Próximos: apresentar texto consolidado para aprovação; validação Android, identidade visual, configuração/Console e assinatura conforme autorizações, links ao final. Não publicar, ativar hospedagem ou mergear.


## Aprovação do texto e evidências de runtime — 05/12/2026
**Política:** proprietário aprovou o texto da revisão documentada no commit [d861fcca](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/d861fcca5803452700c2da96e06efb75de27e771), com observação expressa de revisar depois de tudo pronto. Aprovação restrita ao texto atual, não à vigência, hospedagem, publicação, envio ao Console ou merge. Preservar texto aprovado e seu histórico; revisão final obrigatória considerando o artefato final e as práticas efetivas, alterações materiais requerem nova aprovação. Não repetir pergunta de aprovação agora. B01 aguarda homologação final; B02/B03 continuam bloqueados. Links de comunidades e decisão sobre nuvem permanecem adiados.
**Evidências:** execução [47560871971](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47560871971), commit 4f92422f40b5b43a864f57be67fca63d6e35e0be, job 145801600440 terminou com falha na etapa runtime, não no build. Artefato 15950034251 baixado; SHA256 do ZIP calculado localmente e idêntico ao digest publicado: 373d83b0e60533277afb2c90f98062fc159efbc7284077a5e0a65ee31c6c563c. Relatório HTML testDebugUnitTest: 23 testes, 0 falhas, 0 ignorados; lint XML: 72 warnings, 0 erros. AAB candidato SHA256 c840a2b4b35d5090f06c5c2c9d1036054cefcf4bbc6c5021a6474d94c762437a; assinatura descartável, não release oficial. Etapas estáticas 16 KB PASS. AVD listado, ADB emulator-5554 conectado, boot 27899 ms e getconf PAGE_SIZE=16384. runtime-results.json: install_launch_16kb PASS; nine_routes PASS; diagnostics_benchmark_share_cancel FAIL (elemento Iniciar Teste de Desempenho não localizado); privacy_dialog FAIL (Informações de privacidade não localizada); local_backup_restore_reset FAIL (Sampling selection not confirmed). XML ui-058 e ui-083 mostram região rolável [0,242][1080,1634]; script iniciava gesto em y1850 fora da região. ui-083 mostra 3.0s com checked=true no ancestral do texto; teste verificava somente o filho. XML comprova seleção do chip, não restauração/backup. Diagnóstico exibiu resultado 100/100; não prova benchmark/exportação. crash-log.txt mostra SIGILL em processo de pesquisa do sistema (pid earchbox:search), não identificado como CL-Cleaner; não afirmar ausência total de crashes. [7b5a82f](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/7b5a82f0172320f778846a4dc8a3573b3d40adff) corrige gesto pelos limites reais da área rolável e busca estado selecionado/checked no ancestral; espera confirmação de seleção/reset; nova execução necessária. Nenhuma redução de critérios nem transformação de falha em sucesso. B10 passa a AGUARDANDO HOMOLOGAÇÃO porque ambiente 16 KB, instalação/abertura e nove rotas comprovados no candidato; revalidar release final. A12/A08/M01 e S01/S02 não homologados.
Estado corrente: 18 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 1 EM ANÁLISE; 5 EM TESTES; 0 HOMOLOGADO. 47 controles originais + 2 suplementares; nenhum merge, hospedagem, chave definitiva, AAB oficial ou publicação autorizado. Ciclo 02 não iniciado.
