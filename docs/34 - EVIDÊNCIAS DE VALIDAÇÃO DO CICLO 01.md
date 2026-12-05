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


## Lote 03 — 05/12/2026
- Base a810ccee0c4167aa351550c906aa9f4be06dd577. Autorizado continuar ciclo 01, sem merge/publicação.
- [a3c017d](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/a3c017d896173e0c8b802366d860edabd2b0a9f8): CI de emulador 16 KB e tools/audit/android_runtime.py. Instala APK universal de auditoria assinado com chave descartável, exige PAGE_SIZE=16384 e emulador isolado; navegação 9 rotas, diagnóstico, benchmark, copiar, abrir/cancelar chooser, aviso privacidade, backup/restauração/reset com transporte local e preferência sintética. Sem conta real, envio de relatório ou backup cloud/D2D.
- [b0cd06b](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/b0cd06bfc40a425f94ab863860fc34b20751ab62): teste Robolectric de conteúdo do clipboard e chooser; tag semântica lista diagnóstico; scripts test_tls.sh/TlsAudit.kt. Teste realizado localmente em JDK 21.0.12.1/Kotlin JVM 1.9.0, fonte UpdateChecker hash Git 8826eb791a30d0eecc4a2f204179a04de6ebdeb9 igual ao remoto. Cinco grupos PASS: rejeição de certificado não confiável antes de requisição, TLS 1.3 GET query sintética/corpo 0 bytes, sem Authorization/Cookie, cabeçalhos Accept/Connection/Host/User-agent, IP 127.0.0.1 e resposta limitada a 300 caracteres, redirect HTTPS, bloqueio de downgrade HTTP e HTTP direto. Confiança de certificado sintético só no processo de teste; sem alteração TLS de produção. Não prova tráfego Android ou retenção de produção. Scripts reproduzem protocolo; execução do clone exato ainda não comprovada.
- [5be5e83](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/5be5e833123e175a9f07a23e708dd24964f612b0): retirado selo e descrição “Desenvolvedor verificado” sem prova; créditos e contatos preservados. PRIVACY_POLICY_URL por propriedade Gradle/variável de ambiente, vazia por padrão, valida HTTPS/host sem credenciais/fragmento; botão condicional e teste com URL sintética, sem publicar minuta. URL real e aprovação pendentes.
- CI [47550669300](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550669300), [47550779017](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550779017), [47550909948](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550909948). Última corresponde ao HEAD de código 5be5e83; na consulta estavam em execução. Não declarar novos testes aprovados sem resultado. Baseline anterior run 47549128098: 18 testes, lint 0 erros/70 avisos, AAB e 16 KB estático PASS. Não é homologação da revisão atual.
- Fontes oficiais consultadas 05/12/2026: [16 KB](https://developer.android.com/guide/practices/page-sizes), [backup/restore](https://developer.android.com/identity/data/testingbackup), [UI Automator](https://developer.android.com/training/testing/other-components/ui-automator), [User Data](https://support.google.com/googleplay/android-developer/answer/10144311), [Data Safety](https://support.google.com/googleplay/android-developer/answer/10787469).

Estado corrente: 27 BLOQUEADO; 13 AGUARDANDO HOMOLOGAÇÃO; 6 EM TESTES; 1 EM ANÁLISE; 0 HOMOLOGADO. 47 IDs preservados. B01 bloqueado por fatos essenciais, não cancelado. A12 em testes no candidato, não release oficial. A02/A11 em testes. Próximo: verificar CI do HEAD, corrigir falhas comprovadas, obter informações do titular, endpoint/logs, direitos, política pública, assinatura e Console. Sem encerrar ciclo 01 ou iniciar 02.


## CI lote 03 — falha de infraestrutura e correção
Run [47550669300](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47550669300), código a3c017d896173e0c8b802366d860edabd2b0a9f8: etapas de testes unitários/lint, dependências, AAB, inventário, bundletool/ELF/zipalign concluídas com sucesso. Etapa de emulador falhou com exit 127 e `timeout: failed to execute process: No such file or directory (os error 2)` logo após instalação da imagem `system-images;android-35;google_apis_ps16k;x86_64` e criação do AVD. Artifact 15945113745 examinado: emulator.log vazio, imagem registrada, nenhum resultado de UI/backup. Não houve teste runtime comprovado. Hipótese técnica: adb instalado mas fora do PATH/execução por timeout; workflow corrigido para exportar diretórios do SDK, verificar executáveis, registrar versões e chamar adb pelo caminho absoluto. Reexecução deve confirmar hipótese; não declarar teste emulador aprovado. Sem mudança no código funcional por essa correção. As execuções 47550779017 e 47550909948 anteriores à correção também devem ser consideradas separadamente. Estados 47 IDs mantidos; runtime, política oficial e homologação ainda pendentes.


## CI — segunda falha de infraestrutura e adequação (05/12/2026)
[Run 47551349890](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47551349890), commit 29af2b2b130c701f01f1e374b12fc40c9051ea3c: testes unitários/lint, dependências, AAB, manifesto e validações estáticas 16 KB PASS nas etapas do workflow. Falha em emulador antes da execução do aplicativo: `qemu-system-x86_64: error while loading shared libraries: libpulse.so.0: cannot open shared object file: No such file or directory`, exit 127. Adequação: instalar libpulse0 no runner descartável e verificar bibliotecas dinâmicas do QEMU por ldd antes da inicialização. Não altera APK, não executa produção nem comprova runtime. A confirmação depende de nova execução; manter estados e não declarar homologação. A correção anterior de caminhos permitiu avançar até esse erro observado.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.

Run 47553153232: etapas estáticas e build aprovados; etapa emulador interrompida pelo próprio preflight ldd (libpulse0 passou a ser localizado; dependências do SDK como Qt AndroidEmu não localizadas pelo ldd direto). Isso não prova ausência no launcher real, que configura bibliotecas próprias. Commit da2c577 tornou o diagnóstico ldd informativo, mantendo libpulse0, validação pelo launcher e checagens do runtime. Nova execução necessária; não declarar emulador aprovado.
