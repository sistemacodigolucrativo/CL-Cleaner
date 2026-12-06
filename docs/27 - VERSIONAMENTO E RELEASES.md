# 27 — VERSIONAMENTO E RELEASES

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (29/29 unitários, 5/5 runtime, rede PASS; FAIL histórico preservado). C02-02 IMPLEMENTADO / EM TESTES na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) iniciado; resultado ainda não comprovado. Sete testes adicionados, 36 unitários esperados. Revisão funcional nova exige evidência própria; reutilizar resultados anteriores apenas quando tecnicamente válidos. Próximo passo: verificar CI e registrar resultados no doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Baseline main preservada 832e183c85e0d44ea134ed48e994c2e14d4fe1cc. Candidato congelado de referência 4e9d51b45b22748d5d69924df104f8019111b4c6 (PR #1 rascunho); comparação árvore atual anterior à consolidação f82d629 com código CI: 86 blobs não Markdown idênticos. applicationId com.sistemacodigolucrativo.clcleaner, versionCode 1 e versionName 1.0.0 FINAL; registro no Console não verificado. Chave oficial ainda não criada, nunca reutilizar descartável. APKs de homologação não são release oficial. Aprovação específica continua necessária para merge/publicação/assinatura.

**Atualização C02-01 (prevalece sobre a abertura do ciclo):** Revisão funcional atual a08112b, ainda em validação. A revisão 4e9d51b permanece referência aprovada do Ciclo 01. Não criar release/tag/merge nem tratar o novo APK como homologado.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS, mesmo APK original verificado. Aprovação automatizada composta; ver evidências no doc 38. Próxima tarefa: selecionar prioridade seguinte de estabilidade, não repetir validação sem motivo.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

C02-02 nova revisão funcional bb1a81d, CI pendente. a08112b permanece referência aprovada de C02-01; sem release/tag/merge.

## Registros anteriores e referências preservadas
> Estados e instruções de etapas anteriores abaixo são histórico. Regras permanentes, critérios, IDs e tabelas atuais permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Versionamento
main na referência 832e183c85e0d44ea134ed48e994c2e14d4fe1cc; versionCode 1, versionName 1.0.0 FINAL. Releases vazios; refs/tags 404, não confirmar ausência absoluta de tags. [Commits](https://github.com/sistemacodigolucrativo/CL-Cleaner/commits/main/) / [Releases](https://github.com/sistemacodigolucrativo/CL-Cleaner/releases). Verificar histórico Console antes de alterar versionCode/pacote. Branch de trabalho por escopo, commit descritivo com ID, verificar head/proteções, sem force push/reescrita. PR para revisão; merge/publicação só aprovação expressa. Release registra AAB, hash, certificado, versão, teste, trilha, aprovação, SHA. Segredos externos. [8 — BUILD E COMPILAÇÃO](08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md), [28 — CI-CD E GITHUB ACTIONS](28%20-%20CI-CD%20E%20GITHUB%20ACTIONS.md), [29 — RECUPERAÇÃO E ROLLBACK](29%20-%20RECUPERA%C3%87%C3%83O%20E%20ROLLBACK.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Lote 02
Candidato AAB com chave descartável (hash e evidências no 34). versionCode 1 permanece. Certificado oficial, histórico e Play App Signing pendentes; gerar AAB final só após confirmação. Sem merge/release. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Decisões do questionário simplificado — 05/12/2026
29 de 33 perguntas respondidas; Q2 (retenção e-mails), Q3 (canal exclusão), Q12 (independência Google) e Q24 (teste fechado) sem resposta. Nenhuma ausência de marcação é consentimento. Ver [35 — Registro de decisões e ficha preliminar](35%20-%20REGISTRO%20DE%20DECIS%C3%95ES%20E%20FICHA%20PRELIMINAR.md). Q1: GitHub Pages selecionado como solução gratuita, sem ativação ou deploy; aprovação do texto e autorização de hospedagem separadas. Q6–9: manter consulta HTTPS manual, backup Android e cópia/compartilhamento; nenhum serviço de análise/falhas contratado. Q10–11: adequar identidade visual e substituir canais antigos pelos oficiais; links/WhatsApp ainda não fornecidos, não inventar. Q13–17: gratuito, anúncios somente no futuro (fora ciclo 01), público 13–15, 16–17 e 18+, distribuição mundial onde permitida; sem adulto, violência, apostas, finanças, saúde humana, chat/UGC, login ou localização declarados. Q18–26: conta pessoal existente, data desconhecida, outros apps publicados, CL-Cleaner nunca cadastrado, identidade/e-mail/telefone/dispositivo e acesso produção declarados verificados; pode tentar providenciar testadores; nunca recebeu solicitação de comerciante. Não inferir dispensa de teste/declaração nem evidência independente. Q27–30: nenhuma chave específica, preferência por chave existente; deseja adequar identificador se possível; possui celular para testes. Q31–33: autorizadas correções, privacidade, conformidade, testes, documentação e preparação de ficha; geração de AAB final NÃO selecionada, não realizar sem autorização; nenhum merge, submissão ou publicação; relatório final e aprovação de integração exigidos.
Implementação na branch: [c1bd8a6](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/c1bd8a673f03ac1fef8a2e1655e8628134737ad1) define applicationId candidato com.sistemacodigolucrativo.clcleaner, conserva namespace com.example, versionCode 1 e versionName atual, atualiza script runtime, teste e nome Gradle; KEY_ALIAS configurável por variável de ambiente (fallback upload). Nenhum segredo, chave real, registro de pacote ou AAB final. Instalações antigas são outro pacote e não são atualizadas/migradas automaticamente. Disponibilidade e registro Google não verificados. O CI automático do candidato descartável não equivale a geração do AAB oficial. Estados históricos mantidos; 47 tarefas: 16 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 7 EM TESTES; 1 EM ANÁLISE; 0 homologadas. Não iniciar Ciclo 02.

Novo ID candidato com.sistemacodigolucrativo.clcleaner substitui com.kernelx.app apenas na branch de desenvolvimento. versionCode 1 permanece condicionado ao primeiro registro. Não registrar nem publicar sem aprovação. Fonte: https://developer.android.com/build/configure-app-module.
