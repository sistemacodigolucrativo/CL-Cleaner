# 25 — DÉBITOS TÉCNICOS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Débitos e riscos (não autorização de refatorar)
DT-01: CI sem AAB/suíte (B04/M06/A12); DT-02: sem inventário runtime/manifesto mesclado (B07/B08/B11/B12); DT-03: cobertura específica HTTP, benchmark, exportação e backup não comprovada (A01/A08/M01/A12); DT-04: identidade/licenças pendentes (A09/M03); DT-05: wrapper incompleto, depende Gradle externo (revisar após autorização); DT-06: Firebase/Gemini inativos (M05); DT-07: documentação historicamente ausente, proposta atual aguardando revisão. Riscos: regressão, incompatibilidade ou declaração imprecisa; não alterar automaticamente. [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Lote 02 — revisão
DT-01 mitigado parcialmente por CI candidato; DT-02 manifesto/SDKs auditados no candidato, repetir final; DT-03 testes unitários e Robolectric PASS, testes em dispositivo/rede real/backup pendentes; DT-04 OFL incluídos, direitos/titularidade pendentes; DT-05 wrapper permanece incompleto; DT-06 referências inativas mantidas, runtime auditado. Não atualizar dependências por avisos de lint sem requisito. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Lote 03 — 05/12/2026
DT-03: ampliados testes de runtime e exportação; execução de CI ainda não concluída na última consulta. DT-04: retirado selo sem prova; autoria/titularidade/licenças ainda requerem confirmação. Não encerrar débitos só por implementação.
