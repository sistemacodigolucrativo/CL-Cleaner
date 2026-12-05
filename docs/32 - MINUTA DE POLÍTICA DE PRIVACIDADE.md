# 32 — MINUTA DE POLÍTICA DE PRIVACIDADE

## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. O responsável confirmou posteriormente a propriedade do projeto (ver atualização mais recente); a declaração não comprova documentalmente a titularidade da conta Google Play nem cessão de direitos autorais de terceiros. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.

**DOCUMENTO INTERNO — RASCUNHO NÃO APROVADO, NÃO PUBLICAR NEM INCLUIR NO APLICATIVO AINDA.** CL-B01. 05/12/2026. Referência de código 832e183c85e0d44ea134ed48e994c2e14d4fe1cc. A identidade declarada do titular e o contato foram fornecidos; logs/retenção de servidor, SDKs finais e práticas de backup devem ser confirmados antes da aprovação. O código de referência contém a identidade KERNEL X e o pacote com.kernelx.app. O nome oficial CL-Cleaner foi confirmado em 05/12/2026; o responsável declarou ser proprietário do projeto; a verificação documental e a revisão da política ainda não ocorreram.

## Texto-base sujeito a confirmação
### Identificação
Esta política descreve como o aplicativo CL-Cleaner (identificador atual: com.kernelx.app) acessa e trata informações para monitoramento e diagnóstico do Android. Proprietário declarado e responsável técnico: Marcelo R. Souza. Contato oficial de privacidade: sistemacodigolucrativo@gmail.com. Responsável pelo tratamento no âmbito do aplicativo: Marcelo R. Souza, conforme declaração de titularidade, sujeito à revisão final das práticas de tratamento. Data de vigência: [DEFINIR NA APROVAÇÃO].

### Informações acessadas e finalidades
O aplicativo utiliza informações do dispositivo e do sistema, como processador, GPU, memória, armazenamento, bateria, temperatura, versão do Android, kernel, fabricante, modelo, arquitetura e informações da compilação. Utiliza informações dos processos acessíveis pelas APIs do Android, dentro das restrições do sistema. Essas informações servem para apresentar métricas e realizar diagnósticos e benchmarks. O código examinado processa esses dados no dispositivo; confirmar dependências e artefato final antes de afirmar ausência de transmissão por SDKs.

### Relatórios e compartilhamento
O usuário pode copiar especificações ou relatórios de diagnóstico para a área de transferência, ou compartilhar relatórios textuais com um aplicativo de sua escolha. Os relatórios podem conter dados do dispositivo, métricas, data e resultados de diagnóstico. A retenção pelo destinatário depende do serviço utilizado. A propriedade Build.FINGERPRINT é exibida na tela de sistema; os dois textos exportáveis examinados não a incluem.

### Configurações, backup e exclusão
O aplicativo armazena localmente preferência de tema, intervalo de monitoramento e endereço opcional de atualização. É possível restaurar as configurações pelo recurso de limpeza de preferências. O Android pode incluir preferências no backup ou transferência, conforme configuração do sistema. [CONFIRMAR COMPORTAMENTO REAL, PRAZOS E PROCEDIMENTO DE EXCLUSÃO DO BACKUP]. O benchmark utiliza arquivo temporário com dados sintéticos e tenta excluí-lo ao final. Não há criação de conta identificada no código atual; confirmar versão distribuída.

### Rede e serviços externos
Ao solicitar a verificação de atualizações com endereço configurado, o aplicativo realiza uma requisição GET por HTTPS. Recusa HTTP, credenciais incorporadas e redirecionamentos inseguros; não inclua tokens ou dados pessoais na URL. O código não acrescenta explicitamente dados de telemetria à requisição. O serviço pode receber endereço IP e informações técnicas da conexão, além do conteúdo da URL configurada. [CONFIRMAR SERVIDORES, OPERADORES, SEGURANÇA, LOGS, PRAZOS DE RETENÇÃO, COMPARTILHAMENTO E EXCLUSÃO]. Links de contato podem abrir aplicativos externos quando o usuário os seleciona.

### Segurança, retenção e direitos
[CONFIRMAR MEDIDAS REAIS DE PROTEÇÃO, POLÍTICA DE RETENÇÃO/EXCLUSÃO PARA CADA CATEGORIA, CONTATO E PROCEDIMENTO PARA SOLICITAÇÕES]. Não afirmar criptografia integral, ausência de coleta, ausência de compartilhamento, ausência de publicidade ou SDKs até a validação final.

### Alterações
[DEFINIR PROCEDIMENTO DE ATUALIZAÇÃO E DATA DE VIGÊNCIA]. 

## Gate de aprovação
- Identidade do titular e contato confirmados; inventário A02–A08/M01/M02 e B12 concluído, SDKs finais B11 verificados.
- Revisão pelo responsável, texto sem placeholders ou promessas não comprovadas.
- URL pública válida, sem login/geobloqueio/edição por visitante e não PDF (B02); texto ou link acessível no app (B03); cadastrar no Console (P01).
- Data Safety coerente (B13). Não publicar esta minuta por GitHub Pages ou como política oficial sem autorização.

Fonte oficial reconsultada 05/12/2026: [User Data](https://support.google.com/googleplay/android-developer/answer/10144311) e [Data safety](https://support.google.com/googleplay/android-developer/answer/10787469). [Inventário de segurança e privacidade](09%20-%20SEGURAN%C3%87A%20E%20PRIVACIDADE.md). [Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md).


Lote 02: aviso informativo de privacidade disponível em Definições; minuta continua não aprovada. Titular, contato, logs, retenção, backup e SDKs finais a confirmar.


## Lote 03 — 05/12/2026
- Base a810ccee0c4167aa351550c906aa9f4be06dd577. Autorizado continuar ciclo 01, sem merge/publicação.
- [a3c017d](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/a3c017d896173e0c8b802366d860edabd2b0a9f8): CI de emulador 16 KB e tools/audit/android_runtime.py. Instala APK universal de auditoria assinado com chave descartável, exige PAGE_SIZE=16384 e emulador isolado; navegação 9 rotas, diagnóstico, benchmark, copiar, abrir/cancelar chooser, aviso privacidade, backup/restauração/reset com transporte local e preferência sintética. Sem conta real, envio de relatório ou backup cloud/D2D.
- [b0cd06b](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/b0cd06bfc40a425f94ab863860fc34b20751ab62): teste Robolectric de conteúdo do clipboard e chooser; tag semântica lista diagnóstico; scripts test_tls.sh/TlsAudit.kt. Teste realizado localmente em JDK 21.0.12.1/Kotlin JVM 1.9.0, fonte UpdateChecker hash Git 8826eb791a30d0eecc4a2f204179a04de6ebdeb9 igual ao remoto. Cinco grupos PASS: rejeição de certificado não confiável antes de requisição, TLS 1.3 GET query sintética/corpo 0 bytes, sem Authorization/Cookie, cabeçalhos Accept/Connection/Host/User-agent, IP 127.0.0.1 e resposta limitada a 300 caracteres, redirect HTTPS, bloqueio de downgrade HTTP e HTTP direto. Confiança de certificado sintético só no processo de teste; sem alteração TLS de produção. Não prova tráfego Android ou retenção de produção. Scripts reproduzem protocolo; execução do clone exato ainda não comprovada.
- [5be5e83](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/5be5e833123e175a9f07a23e708dd24964f612b0): retirado selo e descrição “Desenvolvedor verificado” sem prova; créditos e contatos preservados. PRIVACY_POLICY_URL por propriedade Gradle/variável de ambiente, vazia por padrão, valida HTTPS/host sem credenciais/fragmento; botão condicional e teste com URL sintética, sem publicar minuta. URL real e aprovação pendentes.
- CI [47550669300](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550669300), [47550779017](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550779017), [47550909948](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550909948). Última corresponde ao HEAD de código 5be5e83; na consulta estavam em execução. Não declarar novos testes aprovados sem resultado. Baseline anterior run 47549128098: 18 testes, lint 0 erros/70 avisos, AAB e 16 KB estático PASS. Não é homologação da revisão atual.
- Fontes oficiais consultadas 05/12/2026: [16 KB](https://developer.android.com/guide/practices/page-sizes), [backup/restore](https://developer.android.com/identity/data/testingbackup), [UI Automator](https://developer.android.com/training/testing/other-components/ui-automator), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469).

Estado corrente: 27 BLOQUEADO; 13 AGUARDANDO HOMOLOGAÇÃO; 6 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. B01 bloqueado por fatos essenciais, não cancelado. A12 em testes no candidato, não release oficial. A02/A11 em testes. Próximo: verificar CI do HEAD, corrigir falhas comprovadas, obter informações do titular, endpoint/logs, direitos, política pública, assinatura e Console. Sem encerrar ciclo 01 ou iniciar 02.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.
