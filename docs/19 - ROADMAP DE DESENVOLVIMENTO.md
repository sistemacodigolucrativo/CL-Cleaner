[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Estado](../docs/20%20-%20PROGRESSO%20DO%20PROJETO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

# Roadmap por dependência

A prioridade acompanha os bloqueios indicados. Dentro de cada lote aplicar testes automatizáveis de 31 e protocolo de 16. Paralelizar somente com recursos disponíveis e sem conflito. Cada linha abaixo resume a saída exigida além da matriz.

| Fase e lote | Liberação e execução | Risco e prova exigida |
|---|---|---|
| F01 L01 Fundação | Primeiro, inventário e contrato | Fixtures distinguem indisponibilidade, falha e zero real |
| F01 L02 Validade | Após L01, preparar histórico em paralelo | Relógio controlado e corridas comprovam expiração e ordem |
| F01 L03 Integração | Após L02 | Regressão de consumidores, histórico e ciclo de vida aprovada |
| F02 L04 CPU | Após L03, paralelo a L05/06 | Deltas e topologia por fixtures, alternativas identificadas |
| F02 L05 Temperatura e bateria | Após L03, coletores independentes | Identidade, unidades, sentinelas e severidade verificadas |
| F02 L06 Memória, processos, volumes e GPU | Após L03, separar adaptadores | Testar restrições, PSS, volumes e falhas EGL sem inferências indevidas |
| F03 L07 Benchmarks e eficiência | Medir referência cedo. Após L04/06 validar metodologia. Antes de carga exigir cancelamento e proteção térmica confiável, bloquear se indisponível | Conferir operações, bytes, I/O e pontuação. Liberar ET-05.06 separadamente. Finalizar ET-07.01–03 após L08 com perfis comparáveis |
| F03 L08 Diagnóstico e relatórios | Após L04–06 e ET-05.06, sem esperar fechamento de L07 | Simular cobertura parcial e conferir coerência entre pontuação, gráficos e exportação |
| F03 L09 Ferramentas | Antecipar fixtures. Após L08 validar preferências e restauração. ET-07.04 exige decisão do titular | Testar falhas de atualização e privacidade. Encerrar ET-07.06 só após L07 e demais requisitos |
| F04 L10 Compatibilidade | Preparar matriz cedo, consolidar após fechamentos ET-01–07 | Suíte integrada e matriz Android API 24–36 com lacunas explícitas e resolvidas antes do aceite |
| F04 L11 Dispositivos e regressão | Preparar aparelhos cedo. Após ET-08.01 executar físico em paralelo à compatibilidade. Consolidar após ambos | Evidência física dirigida e comparação de desempenho sem regressões pendentes |
| F04 L12 Encerramento | Após L10/11 | Auditar cobertura, decisões e pendências, reconciliar documentos e registrar aceite formal separadamente. Pendência suspensa exige disposição explícita. Publicação depende de autorização própria |

Aplicar o [PMCE · documento 18](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md#pmce) ao percorrer esta matriz. A liberação ocorre por dependência comprovada, inclusive entre fases. O fechamento formal continua sujeito a todos os critérios.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md).

[Arquivo da transição](../docs/historico/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md). Para navegar pelos links originais use a versão anterior acima.
