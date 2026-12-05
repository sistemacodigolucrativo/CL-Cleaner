# 34 — Evidências de validação do ciclo 01

05/12/2026. Evidências do candidato de auditoria, não release para Google Play. Run [47548745158](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47548745158), commit `becf4ad47b837edb1a60ad7deb6754e400e69aa5`. Artifact 15945180268 (conformidade-evidencias), ZIP 67.759 bytes, digest SHA256 685833ae8b6ab9ddf0efd74c6ef613b88f1704e0cc4e5dabe23b310c05606cab; expirável. Download e leitura efetivamente realizados nesta sessão. Evidências resumidas a seguir para continuidade após expiração.

| Verificação | Resultado |
| --- | --- |
| Gradle :app:testDebugUnitTest | 18 testes, 0 falhas, 0 ignorados, 21,533 s |
| ExampleRobolectricTest | 4/4; inclui diagnóstico de indisponibilidade |
| ExampleUnitTest | 1/1 |
| KernelXTestSuite | 9/9; inclui DataStore e aviso de privacidade |
| UpdateCheckerTest | 4/4 |
| lintRelease | 0 erros, 70 avisos; não indica aprovação Play |
| bundleRelease | BUILD SUCCESSFUL |
| AAB SHA256 | 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508 |
| jarsigner | jar verified; certificado autofirmado/temporário, cadeia não confiável, sem timestamp e avisos de leitura JarInputStream; não usar para upload |
| Licenças empacotadas | base/assets/licenses/{NOTICE,inter-OFL,jetbrainsmono-OFL,spacegrotesk-OFL}.txt |
| Manifesto | min24, target36, versionCode1, com.kernelx.app, usesCleartextTraffic=false |
| Permissões | INTERNET, ACCESS_NETWORK_STATE e com.kernelx.app.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION (signature) |
| Componentes | Activity launcher exportada, InitializationProvider não exportado, ProfileInstallReceiver exportado protegido por DUMP |
| Dependências | Kotlin 2.2.10, Compose UI 1.7.2, Material3 1.3.0, graphics-path 1.0.1, DataStore 1.1.7, coroutines 1.10.2; sem Firebase/GMS/Billing identificado em releaseRuntimeClasspath |
| Nativos | libandroidx.graphics.path.so e libdatastore_shared_counter.so em arm64-v8a, armeabi-v7a, x86, x86_64 (8 entradas) |
| 64 bits | ABI arm64-v8a e x86_64 comprovadas no candidato |
| 16 KB | Verificação adicional acionada no run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098), commit df902074134813a84858149e109cf340324098a9; concluído; ELF/alinhamento estático PASS; execução real pendente. Não declarar suporte completo |
| Dispositivo/emulador real | Não executado; testes Robolectric não equivalem a instalação e validação de 16 KB |
| Rede simulada | 11 grupos PASS, fonte hash 8826eb791a30d0eecc4a2f204179a04de6ebdeb9, JDK21/Kotlin1.9.0, HttpsURLConnection simulada; não comprova logs/TLS real |

Avisos lint: GradleDependency 23, UnusedResources 21, NewerVersionAvailable 9, IconLauncherShape 6, IconLocation 3, UseKtx 3, AndroidGradlePluginVersion 2, OldTargetApi 1, RedundantLabel 1, ObsoleteSdkInt 1. Nenhum erro. OldTargetApi alerta versão Android mais recente, não comprova descumprimento de target obrigatório; não atualizar por suposição.

Fontes normativas Google consultadas 05/12/2026: [64 bits](https://developer.android.com/google/play/requirements/64-bit), [16 KB](https://developer.android.com/guide/practices/page-sizes), [bundletool](https://developer.android.com/tools/bundletool), [SDKs](https://support.google.com/googleplay/android-developer/answer/13323374), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311). Bundletool 1.18.3 obtido do projeto oficial Google, checksum publicado validável.

Limites: resultado do candidato, não assinatura de produção, nem validação de servidor, backup em dispositivo, tráfego real, Console, identidade, direitos de imagens ou política final. Repetir no artefato final. [Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md).


## Atualização final da auditoria estática do candidato — 05/12/2026

Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098), commit `df902074134813a84858149e109cf340324098a9`, concluído com sucesso. Artifact 15945635113 baixado e inspecionado; SHA-256 do ZIP conferido: `7b3c778f416e8d39fca3dab13a5db24d0c5d1c6cc3168cce2c027b1b75e8ff56`. AAB de auditoria SHA-256 `914d98e2253b23f6c1be13f50e1f0a8630b4f55952b33c8c60cb1601f0838ea7`. `bundletool validate` PASS; configuração `PAGE_ALIGNMENT_16K`; relatório `elf-16kb.txt` termina em `ELF 16 KB static checks: PASS`; APK universal derivado, `zipalign -c -P 16 -v 4`: `Verification successful`. A validação estática do candidato passou; instalação e execução em ambiente Android com páginas de 16 KB não realizadas. CL-B10 permanece EM TESTES. AAB assinado com chave descartável de auditoria, não de publicação.

Situação do ciclo 01: 47 controles avaliados — 13 AGUARDANDO HOMOLOGAÇÃO, 27 BLOQUEADO, 3 EM TESTES, 3 EM ANÁLISE, 1 EM DESENVOLVIMENTO, 0 HOMOLOGADO. Não declarar ciclo encerrado. Pendências externas: titular/nome oficial e contato de privacidade, confirmação do serviço de atualização e tratamento/retenção de dados, titularidade/licenças dos recursos, aprovação e URL pública da política, evidências e declarações do Play Console, configuração segura da assinatura de publicação (não compartilhar chaves/senhas), validação em dispositivo/emulador Android inclusive 16 KB. Sem merge, tag, release ou publicação.
