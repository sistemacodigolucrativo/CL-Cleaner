# 32 — MINUTA DE POLÍTICA DE PRIVACIDADE

**DOCUMENTO INTERNO — RASCUNHO NÃO APROVADO, NÃO PUBLICAR NEM INCLUIR NO APLICATIVO AINDA.** CL-B01. 05/12/2026. Referência de código 832e183c85e0d44ea134ed48e994c2e14d4fe1cc. A identidade do titular, contato, logs/retenção de servidor, SDKs finais e práticas de backup devem ser confirmados antes de aprovação. O nome KERNEL X e pacote com.kernelx.app são os atualmente encontrados; repositório CL-CLEANER não comprova titularidade.

## Texto-base sujeito a confirmação
### Identificação
Esta política descreve como o aplicativo KERNEL X (com.kernelx.app) acessa e trata informações para monitoramento e diagnóstico do Android. Responsável: [CONFIRMAR NOME/RAZÃO SOCIAL DO TITULAR E CONTATO DE PRIVACIDADE]. Data de vigência: [DEFINIR NA APROVAÇÃO].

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
