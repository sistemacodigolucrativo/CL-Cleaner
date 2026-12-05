# 06 — TECNOLOGIAS E DEPENDÊNCIAS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Versões declaradas
| Tecnologia | Versão |
| --- | --- |
| AGP | 9.1.1 |
| Kotlin/Compose plugin | 2.2.10 |
| Gradle | 9.3.1 |
| Java | JDK 21 no CI; source/target 11 |
| SDK | min 24, compile 36 minor 1, target 36 |
| Compose BOM | 2024.09.00 |
| Core KTX | 1.18.0 |
| Activity Compose | 1.10.1 |
| Lifecycle | 2.8.7 |
| Navigation Compose | 2.8.9 |
| DataStore | 1.1.7 |
| Coroutines | 1.10.2 |
| KSP | 2.3.5 |
| Secrets plugin | 2.0.1 |
| Google Services | 4.5.0; WARN |
| JUnit | 4.13.2 / AndroidX JUnit 1.3.0 |
| Robolectric | 4.16.1 |
| Espresso | 3.7.0 |
| AndroidX test core/runner | 1.6.1 / 1.6.2 |

Ativos: Compose UI/graphics/preview, Material3/icons core/extended, Activity/Core, Lifecycle runtime/viewmodel, Navigation, DataStore, coroutines; debug tooling/test manifest; testes Compose UI, AndroidX test, coroutines. Firebase BOM 34.17.0, Auth/AI/Firestore/AppCheck, Room, CameraX, Coil, Retrofit/Moshi/OkHttp, localização e credenciais comentados/catalogados, não ativos comprovados. Verificar releaseRuntimeClasspath e AAB (CL-B11). [`gradle/libs.versions.toml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/gradle/libs.versions.toml), [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Dependências resolvidas no candidato
Compose UI 1.7.2, Material3 1.3.0, graphics-path 1.0.1 transitivo, DataStore 1.1.7, Kotlin stdlib 2.2.10, coroutines 1.10.2. AAB contém libandroidx.graphics.path.so e libdatastore_shared_counter.so em arm64-v8a, armeabi-v7a, x86, x86_64. Sem Firebase/GMS/Billing identificado na árvore releaseRuntimeClasspath examinada. Nenhuma versão alterada. Evidências: [34 — EVIDÊNCIAS DE VALIDAÇÃO DO CICLO 01](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158) success; candidato de auditoria, 18 testes PASS, lint 0 erros/70 avisos. Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098) valida 16 KB, pendente na consulta. Não homologar produção.
