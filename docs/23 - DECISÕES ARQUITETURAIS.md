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


## ADR-007–011 — 05/12/2026
ADR-007: restringir consulta a HTTPS, preservar função; HTTP legado deixa de funcionar (mudança deliberada). ADR-008: candidato CI com chave descartável, sem segredos de produção; nunca distribuir. ADR-009: aviso factual de privacidade, não incluir minuta sem aprovação. ADR-010: incluir avisos OFL verificados, sem presumir direitos dos demais assets. ADR-011: auditar 16 KB com bundletool oficial 1.18.3 pinado e verificação ELF/zipalign; evitar atualizar dependências sem falha comprovada. Alternativas: manter comportamento inseguro, publicar minuta, usar chave de produção ou atualizar dependências indiscriminadamente; rejeitadas por riscos. Aprovação de execução pelo ciclo, homologação pendente.


## Lote 03 — 05/12/2026
ADR-012: testar candidato em emulador 16 KB, transporte local e dados sintéticos sem contas reais. ADR-013: TLS loopback JVM com confiança temporária apenas no teste, sem alteração do TLS de produção. ADR-014: retirar selo sem comprovação, manter créditos e permitir configurar URL oficial no build, sem publicar minuta. Alternativas manter selo, publicar minuta, usar conta/chave real ou presumir execução pelo alinhamento foram descartadas. Implementações autorizadas no ciclo, homologação pendente.


## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. Responsabilidade técnica não comprova titularidade legal, titularidade da conta Google Play, controle de dados ou cessão de direitos autorais. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.


ADR-015: adotar CL-Cleaner como nome oficial declarado e registrar Marcelo R. Souza como responsável técnico com o contato fornecido. Preservar créditos históricos, titularidade não presumida e pacote atual; adequação da apresentação requer revisão de recursos, direitos e consistência. Aprovação: identidade técnica confirmada pelo responsável em 05/12/2026; titularidade e homologação pendentes.
