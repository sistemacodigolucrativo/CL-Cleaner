# 10 — PERMISSÕES ANDROID

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Manifesto
INTERNET (consulta de rede) e ACCESS_NETWORK_STATE (uso efetivo específico a confirmar). MainActivity exportada para launcher; sem serviço declarado. Sem SMS/call log, acessibilidade, localização, QUERY_ALL_PACKAGES, MANAGE_EXTERNAL_STORAGE, REQUEST_INSTALL_PACKAGES, mídia, foreground service, alarmes exatos, full-screen intent, câmera/microfone. Manifesto mesclado não verificado. B07/B08: inspecionar permissões/componentes finais, justificar cada permissão, não ampliar sem autorização. [`app/src/main/AndroidManifest.xml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/AndroidManifest.xml). Política consultada 05/12/2026: [Google](https://support.google.com/googleplay/android-developer/answer/12579724).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
