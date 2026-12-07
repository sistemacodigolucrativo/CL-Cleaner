[Roadmap](docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Estado](docs/20%20-%20PROGRESSO%20DO%20PROJETO.md) · [Fila](docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

## Ciclo PMCE 007 — integração dos lotes restantes da F02 — 07/12/2026

**L04 / ET-02.01–.05 — gate técnico aprovado:** [CI 54](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47886212387), job 146863876645, SHA 1a92a7aeed4e9a1730912b65dfc1c0c79aa09432, SUCCESS; artefato 16092145550 baixado e inspecionado (relatório HTML de unitários: 153 testes, 0 falhas, 0 ignorados; sete grupos runtime PASS); APK candidato 16088578922; logs confirmam lint, builds, ELF/APK 16 KB e 12 requisições de rede sintética PASS. Evidência cpu-source-before-pause.txt: "/proc/stat indisponível ou restrito", comportamento esperado; testes determinísticos cobrem delta e métricas independentes, não confundir com medição numérica física. L04 fechado tecnicamente nessa revisão; reexecutar regressão no candidato posterior.

L05/L06 integrados na correcoes em 1b5bea9c572012b3b011a6d44db99a1677912077; gates Android/físico pendentes. Sem novo run, consultar documento 20 ciclo 007 para evidência e instruções. Progresso 11/44, 4/12, 1/4. F02 não concluída. Requisitos e matriz originais preservados.

## Atualização de execução — ciclo PMCE 006 (07/12/2026)

F01: gate técnico integrado ET-01.01–.06 / L01–L03 aprovado no [CI 52](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47877465026), SHA 062f7c3bec5e378811207276a683a9e59a209956, artefato 16086474097, 141 testes/0 falhas/0 ignorados, 7/7 grupos runtime PASS e 12 requisições de rede PASS. Autoriza iniciar L04/L05/L06. Não equivale a homologação física, distribuição, ou encerramento automático de achados AT. Progresso técnico 6/44, 3/12, 1/4.

F02: L04 integrado em correcoes (4a68a8f, correção de asserção 1a92a7a); CI 53 falhou em uma asserção JUnit sem delta, artefato 16089466342, e CI 54 [47886212387](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47886212387) em validação no emulador na última consulta. L05 e L06 candidatos isolados em wip/f02-l05-integracao @ de4ebd2 e wip/f02-l06-integracao @ 8adf7f8; preservar e reconciliar arquivos compartilhados, sem promover sem revisão/CI e evidência aplicável. Nenhum gate F02 fechado. Requisitos e matriz originais permanecem válidos. Estado e evidências detalhadas no documento 20, ciclo 006.

# Continuação do CL Cleaner

Leia o estado único no documento 20, depois 21, 19 e as linhas aplicáveis de 31. Consulte 39 para achados, 40 para requisitos, 16 e 28 para validação e 23 para decisões. Aplique obrigatoriamente o [PMCE · documento 18](docs/18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md#pmce) desde a abertura até a verificação de encerramento. Use 30 para a transferência. Confira HEAD remoto de correcoes, main, alterações locais e diferença desde a última evidência. Preserve trabalho alheio. Se houver divergência, reconcilie antes de marcar progresso.

Avance automaticamente por todo trabalho autorizado e viável. Registre o ponto exato antes da interrupção. Informe evidências, falhas, pendências e próxima ação. Não prometa execução posterior automática.

Respeite autorizações específicas, custos, privacidade e políticas vigentes. Sem autorização expressa não altere produção, main, integrações externas, gatilhos pagos, assinatura, merge, release ou publicação. Uma revisão documental não inicia implementação.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md).

[Arquivo da transição](docs/historico/1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md). Para navegar pelos links originais use a versão anterior acima.
