# 33 — Checklist Play Console e evidências externas

## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. O responsável confirmou posteriormente a propriedade do projeto (ver atualização mais recente); a declaração não comprova documentalmente a titularidade da conta Google Play nem cessão de direitos autorais de terceiros. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.

05/12/2026. Ciclo 1. **Respostas preliminares, não enviadas.** Referência de código becf4ad47b837edb1a60ad7deb6754e400e69aa5. Nenhum acesso autenticado ao Console; todas as tarefas P01–P15/B13 permanecem bloqueadas.

| ID | Preparação | Evidência necessária |
| --- | --- | --- |
| P01 | Minuta 32 ainda não aprovada | URL pública final |
| P02 | Utilitário, sem UGC/jogos de azar/conteúdo restrito identificado | Responder IARC real; não inventar classificação |
| P03 | Público-alvo não definido | Titular define faixas; reavaliar famílias |
| P04 | Sem SDK de anúncios identificado no fonte | Confirmar AAB final/SDKs |
| P05 | Sem funções financeiras identificadas | Confirmar versão final |
| P06 | Sem saúde humana; saúde da bateria é métrica técnica | Confirmar versão final |
| P07 | Sem login/conta; rede opcional para update | Teste release e instruções revisor |
| P08 | Nome oficial CL-Cleaner; identidade KERNEL X ainda no código; descrição fiel: monitor Android, diagnóstico, benchmark; não alegar limpeza de terceiros, root, antivírus ou atestação | Ficha, imagens, direitos e identidade |
| P09 | Responsável técnico identificado; titular legal/conta não verificados | Estado de conta, sem documento pessoal no Git |
| P10 | Contato oficial sistemacodigolucrativo@gmail.com informado; verificação Console pendente | Confirmar contato suporte/privacidade |
| P11 | com.kernelx.app, versionCode 1 | Registro e histórico |
| P12 | Teste fechado se aplicável (12 testadores/14 dias contínuos) | Tipo/data da conta, teste ou dispensa |
| P13 | Verificação de dispositivo conforme conta | Estado Console |
| P14 | Acesso produção desconhecido | Evidência de elegibilidade |
| P15 | Comerciante não verificado | Condição e requisitos regionais |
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
