# 07 — AMBIENTE DE DESENVOLVIMENTO

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 IMPLEMENTADO / EM TESTES: integração do patch original do ícone Android (primeira arte do titular) desbloqueada. Dois PNGs (legacy/adaptive) adicionados e três XML de launcher atualizados; cinco hashes Git correspondem exatamente ao patch local conferido. Sem alteração de código Kotlin, manifesto, identidade visual interna, permissões, versões ou dependências. Próxima ação exclusiva: conferir CI da revisão C02-04, evidências e validação visual de máscaras/ícone legado, adaptativo e monocromático quando aplicável; não iniciar C02-05 antes de comprovação. Ver doc 38. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-03 (validada automaticamente):** Wrapper oficial 9.3.1, `gradlew` executável, `gradlew.bat`, JAR e checksum da distribuição. CI passa a usar `./gradlew`; JDK 21 e versões preservados. Critérios e hashes no doc 38. Build aprovado no run 47593918468; não equivale à homologação integral.

CI Ubuntu, JDK 21 e Gradle 9.3.1; SDK 36 minor 1, min 24/target 36; AVD Android 35 x86_64 ps16k. Wrapper completo 9.3.1 validado automaticamente no CI. Use `./gradlew` no Unix e `gradlew.bat` no Windows; JDK 21 e SDK mantidos. KEY_ALIAS opcional (fallback upload), KEYSTORE_PATH/STORE_PASSWORD/KEY_PASSWORD; chave definitiva ainda não criada segundo titular, não solicitar segredo. CL_UNSIGNED_HOMOLOGATION=true (APK sem assinatura) e CL_NETWORK_AUDIT=true (instrumentação release) são opt-in; build normal não alterado. Usar CI existente.

Ambiente e comandos preservados; C02-01 acrescenta testes sem dependências externas.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:** Ambiente, Gradle e comandos mantidos.

## Registros anteriores e referências preservadas
> As descrições de baseline, contagens e instruções de etapas passadas abaixo são histórico; em caso de divergência prevalece o estado operacional acima. Regras permanentes, critérios de aceitação, catálogo e referências válidas continuam aplicáveis.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Preparação
Clone oficial e confira commit/status. CI usa Ubuntu latest, Temurin JDK 21, Gradle 9.3.1. Instale SDK compile 36 minor 1 e ferramentas via Android Studio/SDK Manager. Wrapper properties presente sem scripts/JAR; use Gradle instalado ou planeje wrapper autorizado. .env.example é modelo, não publicar segredos; .env local. Plugins Secrets e Google Services WARN. Release usa KEYSTORE_PATH, STORE_PASSWORD, KEY_PASSWORD, alias upload; chave fora do Git. Debug exige debug.keystore. Não reutilizar chave debug em produção. Ambiente local não verificado. [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts), [`.github/workflows/build.yml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml). [8 — BUILD E COMPILAÇÃO](08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
