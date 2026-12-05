# 24 — PROBLEMAS CONHECIDOS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Problemas conhecidos
| ID | Evidência/limitação | Impacto | Tarefa |
| --- | --- | --- | --- |
| PK-01 | Política interna ausente | Não conformidade comprovada | B01–B03 |
| PK-02 | CI só APK debug, AAB não fornecido | Release não homologado | B04–B11 |
| PK-03 | Update aceita HTTP/HTTPS, servidor desconhecido | Segurança/privacidade a validar | A01–A03 |
| PK-04 | CL-Cleaner vs KERNEL X/com.kernelx.app | Identidade/titularidade | M03/P08 |
| PK-05 | Backup habilitado e XMLs exemplo | Retenção não comprovada | M01 |
| PK-06 | Sem teste release/Console | Estabilidade/desempenho funcional não comprovados | A12/A13/P |
| PK-07 | Wrapper properties sem scripts/JAR | Gradle externo | Avaliação futura |
| PK-08 | Licenças dos ativos não comprovadas | Propriedade intelectual | A09 |
| PK-09 | Metadata Gemini e deps comentadas | Confusão de escopo | M05 |

Riscos não reproduzidos: exceção diagnóstico/benchmark, /proc e /sys restritos, links sem handler. Testar; não chamar de bug comprovado.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Lote 01
PK-01 permanece aberto, minuta 32 não é política aprovada. PK-03 permanece aberto (GET sem telemetria explícita, endpoint/logs desconhecidos). PK-05 regras de backup confirmadas por leitura, restauração não testada. Ambiente atual sem Gradle/ADB; nenhum teste Android executado.
