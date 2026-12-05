# 33 — Checklist Play Console e evidências externas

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
| P08 | Título atual KERNEL X; descrição fiel: monitor Android, diagnóstico, benchmark; não alegar limpeza de terceiros, root, antivírus ou atestação | Ficha, imagens, direitos e identidade |
| P09 | Identidade não verificada | Estado de conta, sem documento pessoal no Git |
| P10 | Contato do código não comprova titular | Confirmar contato suporte/privacidade |
| P11 | com.kernelx.app, versionCode 1 | Registro e histórico |
| P12 | Teste fechado se aplicável (12 testadores/14 dias contínuos) | Tipo/data da conta, teste ou dispensa |
| P13 | Verificação de dispositivo conforme conta | Estado Console |
| P14 | Acesso produção desconhecido | Evidência de elegibilidade |
| P15 | Comerciante não verificado | Condição e requisitos regionais |
| B13 | Data Safety preliminar: processamento local, compartilhamento voluntário, GET HTTPS opcional, DataStore/backup, SDKs pendentes | Tráfego, logs, retenção, segurança, exclusão, dependências |
| B05/B06 | CI assinatura descartável, nunca usar na Play | Certificado/chave upload por canal seguro, Play App Signing |
| A03 | URL padrão vazia, usuário configura endpoint | Existe servidor próprio? Operador, logs, retenção, exclusão |
| A09 | Três avisos OFL e copyright incluídos; imagens principais sem logo Google visível | Origem/autorização JPG, PNG, marca e proveniência TTF |
| B10/A08/M01/A12/A13 | Testes Android reais não comprovados | Emulador/dispositivo, 16 KB se aplicável, backup, clipboard, release e tráfego |

Fontes oficiais: [App content](https://support.google.com/googleplay/android-developer/answer/9859455), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Teste fechado](https://support.google.com/googleplay/android-developer/answer/14151465), [Play App Signing](https://support.google.com/googleplay/android-developer/answer/9842756), [Registro de pacote](https://support.google.com/googleplay/android-developer/answer/16761053), [Central](https://play.google.com/about/developer-content-policy/), [IP](https://support.google.com/googleplay/android-developer/answer/9888072), [Impersonation](https://support.google.com/googleplay/android-developer/answer/9888374). Consultas principais em 05/12/2026; revalidar condições da conta antes de concluir. Não enviar declarações ou publicar sem autorização. [Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md).


## Atualização após inspeção dos relatórios CI
**Atualização de evidência:** run 47548745158 success, artifact 15945180268 baixado e lido, 18 testes PASS, lint 0 erros/70 avisos, AAB gerado com hash SHA256 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508. Manifesto/SDKs/ABIs/licenças examinados, assinatura de teste não autorizada para Play. Run 47549128098 (bundletool/16 KB) em execução na última consulta, não inferir sucesso. Detalhes versionados no [34](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Evidência de candidato não é homologação final. 
P04: relatório release do candidato não indica anúncios; confirmar versão final. P06/P07 etc continuam dependentes de declaração real. B10: bibliotecas nativas transitivas presentes, validar 16 KB; não dispensar teste.
