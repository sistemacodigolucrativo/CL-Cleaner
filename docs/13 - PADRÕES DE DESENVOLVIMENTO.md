# 13 — PADRÕES DE DESENVOLVIMENTO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Governança
1. Ler o prompt mestre.
2. Consultar documentação relacionada.
3. Verificar estado atual do repositório.
4. Identificar alterações locais/remotas não incorporadas.
5. Compreender código antes de modificar.
6. Respeitar escopo autorizado.
7. Preservar funcionalidades.
8. Preservar regras de negócio.
9. Evitar refatoração desnecessária.
10. Não remover funções sem autorização.
11. Não introduzir dependências desnecessárias.
12. Priorizar segurança, desempenho, estabilidade e manutenção.
13. Analisar impactos e regressões.
14. Executar testes aplicáveis.
15. Não declarar teste sem evidência.
16. Não declarar conclusão sem comprovação.
17. Não ocultar erros, falhas ou limitações.
18. Não sobrescrever terceiros.
19. Não expor segredos.
20. Não executar operação destrutiva sem autorização.
21. Não publicar releases/produção sem autorização expressa.
22. Atualizar documentação afetada.
23. Registrar decisões e justificativas.
24. Comunicar inconsistências código/documentação.
25. Não atuar fora do escopo.
26. Não substituir decisão aprovada sem justificativa e autorização.
27. Build bem-sucedido não prova funcionamento.
28. Não inventar informações.

Preservar Kotlin/Compose e separação UI/dados, tratar nulos/erros; alterações pequenas com ID e documentação na mesma unidade de versionamento. Validar testes, riscos, evidências; homologação separada. [16 — TESTES E HOMOLOGAÇÃO](16%20-%20TESTES%20E%20HOMOLOGA%C3%87%C3%83O.md), [23 — DECISÕES ARQUITETURAIS](23%20-%20DECIS%C3%95ES%20ARQUITETURAIS.md), [31 — MATRIZ DE RASTREABILIDADE](31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
