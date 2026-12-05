# 23 — DECISÕES ARQUITETURAIS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Decisões
| ID/data | Contexto | Alternativas | Decisão/justificativa | Impacto/risco | Aprovação |
| --- | --- | --- | --- | --- | --- |
| ADR-001 / 05/12/2026 | Marca divergente | Renomear ou preservar | Preservar nome/pacote até decisão; evitar regressão | Divergência permanece | Renomeação não autorizada |
| ADR-002 / 05/12/2026 | Conhecimento disperso | README ou índice + docs | Prompt mestre e 30 docs; separar fontes canônicas | Atualização cruzada | Estrutura solicitada |
| ADR-003 / 05/12/2026 | Entrega segura | Main ou branch/PR | Branch exclusiva e draft PR; preservar main | Merge exige aprovação | Escolha operacional; revisão pendente |
| ADR-004 / 05/12/2026 | Auditoria KERNEL X/CL-Cleaner | Descartar ou verificar | Comparar árvore Git, recuperar 47 pontos | Não confundir pendência e violação | Planejamento |
| ADR-005 / 05/12/2026 | Arquitetura existente | Refatorar ou preservar | Preservar Compose/ViewModel/coletores | Mudanças futuras por ID | Preservação autorizada |

Não inventar motivação histórica. Novas ADRs incluem contexto, alternativas, decisão, justificativa, impactos, riscos e aprovação.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


ADR-006 / 05/12/2026 — privacidade: alternativas publicar texto genérico ou redigir minuta condicionada a evidências. Decisão: minuta interna com lacunas explícitas; não declarar titular/retenção nem alterar app antes de confirmar práticas reais. Risco: atraso na homologação, mitigado com rastreabilidade; decisão operacional, aprovação do texto pendente.
