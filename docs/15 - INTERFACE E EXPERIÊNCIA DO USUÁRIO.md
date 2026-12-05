# 15 — INTERFACE E EXPERIÊNCIA DO USUÁRIO

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Navegação e UI
Nove rotas overview (inicial/fallback), ram, cpu, storage, battery, system, diagnostics, creator, settings. Bottom bar overview/ram/cpu/diagnostics/creator; drawer inclui todos; system/creator/settings STATIC. Layout adaptativo, drawer permanente em tablet (teste declarado). KernelCards, TelemetryCharts, SocialIcons; theme Color/Theme/Type; res/drawable, font, mipmap. UI contém PT-PT/inglês; documentação PT-BR não autoriza tradução do app. Preservar navegação, estados de erro e temas; testar tablet e rotação. [`app/src/main/java/com/example/ui/KernelXApp.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXApp.kt). [4 — MAPEAMENTO DE FUNCIONALIDADES](04%20-%20MAPEAMENTO%20DE%20FUNCIONALIDADES.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
