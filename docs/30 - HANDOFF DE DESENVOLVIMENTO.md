[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Roadmap](../docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Estado](../docs/20%20-%20PROGRESSO%20DO%20PROJETO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

## Ciclo PMCE 003 — F01 / L02-L03 — 07/12/2026

Conferir tentativa 2 do CI 47871774357 (mesmo SHA), artefatos e cobertura. Após gate .04, rever diff e transferir os blobs do candidato `8882bb9978e9a06960d27f977abd32bc711c0c4f` sobre o HEAD atual de correcoes, preservando documentação e demais alterações; nunca mover ref para trás nem usar merge indiscriminado. CI da revisão integrada obrigatório; conferir cenários de concorrência, cancelamento, lacunas e UI (inclusive CPU numérica), diagnóstico/relatório, regressão das nove rotas, relatório unitário, lint, runtime e artefatos. Fechar .04/.05/.06 e L02/L03/F01 somente com evidência suficiente. ET-02/03/04 não liberadas.

Evidências e limitações no [documento 20](20%20-%20PROGRESSO%20DO%20PROJETO.md). Candidato preservado em wip/f01-candidato; sem aceite da F01.

# Transferência entre sessões

Começar pelo prompt da raiz e pelo estado de 20. Identificar todos os itens liberados pela matriz 31 e priorizar os que desbloqueiam a fila. Verificar permissões, diff e resultados existentes antes de repetir trabalho. Dividir mudanças por risco e manter reversão independente. Evitar edições concorrentes nos mesmos coletores ou contratos.

Ao entregar, atualizar 20 uma vez por conjunto validado e também antes de qualquer pausa. Registrar branch e SHA técnico, diferenças locais, ET/AT afetados, testes executados e omitidos, ambiente, execução/tentativa, artefatos, falhas, decisões pendentes e próximo comando ou cenário. Ajustar fila 21, provas 16, histórico 22, mudanças 26 e matriz 31 quando afetados. Registrar decisões em 23. Manter o prompt estável apontando para 20. Conferir links, contagens, diff e HEAD publicado. Se CI estiver pendente, registrar identificador e retomar sua consulta. Não atribuir o resultado de outro SHA sem conferir diferenças.

Aplicar o [PMCE · documento 18](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md#pmce) antes da resposta final. Consolidar o motivo de encerramento e a próxima ação na mesma linha do [registro de ciclos](20%20-%20PROGRESSO%20DO%20PROJETO.md#ciclos-pmce). Um checkpoint intermediário preserva o progresso dentro do ciclo atual.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/30%20-%20HANDOFF%20DE%20DESENVOLVIMENTO.md).

[Arquivo da transição](../docs/historico/30%20-%20HANDOFF%20DE%20DESENVOLVIMENTO.md). Para navegar pelos links originais use a versão anterior acima.
