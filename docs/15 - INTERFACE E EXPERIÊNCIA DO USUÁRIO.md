# 15 — INTERFACE E EXPERIÊNCIA DO USUÁRIO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Navegação e UI
Nove rotas overview (inicial/fallback), ram, cpu, storage, battery, system, diagnostics, creator, settings. Bottom bar overview/ram/cpu/diagnostics/creator; drawer inclui todos; system/creator/settings STATIC. Layout adaptativo, drawer permanente em tablet (teste declarado). KernelCards, TelemetryCharts, SocialIcons; theme Color/Theme/Type; res/drawable, font, mipmap. UI contém PT-PT/inglês; documentação PT-BR não autoriza tradução do app. Preservar navegação, estados de erro e temas; testar tablet e rotação. [`app/src/main/java/com/example/ui/KernelXApp.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXApp.kt). [4 — MAPEAMENTO DE FUNCIONALIDADES](04%20-%20MAPEAMENTO%20DE%20FUNCIONALIDADES.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Interface no lote 02
Definições: card Privacidade e dados, diálogo informativo, sem rota nova. Consulta update exige HTTPS e explica não inserir tokens. Diagnósticos descrevem métricas/limites, sem prometer integridade de segurança. Preservadas nove rotas e marca. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.


## Lote 03 — 05/12/2026
Perfil do criador sem selo de verificação não comprovado; créditos preservados. Definições: botão Política de privacidade somente quando URL HTTPS válida configurada, com erro de abertura tratado. Aviso factual preservado. Tags de testes não alteram regra de negócio.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.
