# 07 — AMBIENTE DE DESENVOLVIMENTO

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada, homologação integral/lançamento pendentes (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução, C02-01 IMPLEMENTADO / EM TESTES, aguardando somente revalidação de dois grupos runtime. Revisão funcional `a08112b656f526097e7a8a410273cc526426bc81`, [run 47584968720](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47584968720) FAIL global: 29/29 unitários, lint 0 erros/78 avisos, build/16 KB, privacidade, backup e rede PASS; navegação e diagnóstico interrompidos por falha do ambiente Android (system_server SIGSEGV e DeadSystemException). [Revalidação focal 47588084448](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47588084448) em execução, reutiliza APK original, sem recompilar. Referência técnica Ciclo 01: 4e9d51b, run 47581328958 PASS. Não declarar homologação integral nem apagar FAIL original. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

CI Ubuntu, JDK 21 e Gradle 9.3.1; SDK 36 minor 1, min 24/target 36; AVD Android 35 x86_64 ps16k. Wrapper sem scripts/JAR permanece débito. KEY_ALIAS opcional (fallback upload), KEYSTORE_PATH/STORE_PASSWORD/KEY_PASSWORD; chave definitiva ainda não criada segundo titular, não solicitar segredo. CL_UNSIGNED_HOMOLOGATION=true (APK sem assinatura) e CL_NETWORK_AUDIT=true (instrumentação release) são opt-in; build normal não alterado. Usar CI existente.

Ambiente e comandos preservados; C02-01 acrescenta testes sem dependências externas.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).

## Registros anteriores e referências preservadas
> As descrições de baseline, contagens e instruções de etapas passadas abaixo são histórico; em caso de divergência prevalece o estado operacional acima. Regras permanentes, critérios de aceitação, catálogo e referências válidas continuam aplicáveis.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Preparação
Clone oficial e confira commit/status. CI usa Ubuntu latest, Temurin JDK 21, Gradle 9.3.1. Instale SDK compile 36 minor 1 e ferramentas via Android Studio/SDK Manager. Wrapper properties presente sem scripts/JAR; use Gradle instalado ou planeje wrapper autorizado. .env.example é modelo, não publicar segredos; .env local. Plugins Secrets e Google Services WARN. Release usa KEYSTORE_PATH, STORE_PASSWORD, KEY_PASSWORD, alias upload; chave fora do Git. Debug exige debug.keystore. Não reutilizar chave debug em produção. Ambiente local não verificado. [`app/build.gradle.kts`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/build.gradle.kts), [`.github/workflows/build.yml`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/.github/workflows/build.yml). [8 — BUILD E COMPILAÇÃO](08%20-%20BUILD%20E%20COMPILA%C3%87%C3%83O.md).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
