# 27 — VERSIONAMENTO E RELEASES

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Versionamento
main na referência 832e183c85e0d44ea134ed48e994c2e14d4fe1cc; versionCode 1, versionName 1.0.0 FINAL. Releases vazios; refs/tags 404, não confirmar ausência absoluta de tags. [Commits](https://github.com/sistemacodigolucrativo/CL-Cleaner/commits/main/) / [Releases](https://github.com/sistemacodigolucrativo/CL-Cleaner/releases). Verificar histórico Console antes de alterar versionCode/pacote. Branch de trabalho por escopo, commit descritivo com ID, verificar head/proteções, sem force push/reescrita. PR para revisão; merge/publicação só aprovação expressa. Release registra AAB, hash, certificado, versão, teste, trilha, aprovação, SHA. Segredos externos. [8 — BUILD E COMPILAÇÃO](08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md), [28 — CI-CD E GITHUB ACTIONS](28%20-%20CI-CD%20E%20GITHUB%20ACTIONS.md), [29 — RECUPERAÇÃO E ROLLBACK](29%20-%20RECUPERA%C3%87%C3%83O%20E%20ROLLBACK.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Lote 02
Candidato AAB com chave descartável (hash e evidências no 34). versionCode 1 permanece. Certificado oficial, histórico e Play App Signing pendentes; gerar AAB final só após confirmação. Sem merge/release. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.
