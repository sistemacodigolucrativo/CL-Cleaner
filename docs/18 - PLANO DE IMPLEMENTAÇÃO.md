[Continuação](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md) · [Roadmap](../docs/19%20-%20ROADMAP%20DE%20DESENVOLVIMENTO.md) · [Estado](../docs/20%20-%20PROGRESSO%20DO%20PROJETO.md) · [Fila](../docs/21%20-%20BACKLOG%20DE%20TAREFAS.md) · [Matriz](../docs/31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md) · [Requisitos](../docs/40%20-%20PLANO%20TECNICO%20DE%20CORRECOES.md)

# Plano de ação

Executar a fila 21 pela ordem parcial de 19. Cada lote reúne implementação, testes e registro. Priorizar primeiro bloqueios de segurança e dependências comuns, depois frentes independentes e por fim aceite integrado. Automatizar verificações repetíveis no ambiente autorizado. Serializar integração de arquivos compartilhados e medições sensíveis a interferência.

Fechar um critério somente com sua evidência e dependências satisfeitas. Fechar lote quando todas as linhas associadas passarem e fase quando seus três lotes fecharem. Uma entrega parcial pode liberar trabalho dependente de critérios já comprovados. Reabrir itens afetados por regressão. Manter requisitos de 40 e restrições anteriores.

A organização passa de 8 para 4 fases (50%) e de 44 unidades de planejamento para 12 lotes (72,73%). Nenhuma obrigação eliminada. Consolidar retomadas, atualizações de estado e execuções equivalentes. Medir por entrega tempo ativo, espera por intervenção, duração do caminho crítico, repetições e regressões. Comparar lotes equivalentes incluindo integração e retrabalho. Sem série comparável não há economia de horas ou prazo comprovada.

## PMCE

O Protocolo de Maximização da Capacidade de Execução é obrigatório. Um ciclo começa com a solicitação do usuário e termina com a resposta final correspondente. Atualizações intermediárias pertencem ao mesmo ciclo. Esta seção rege a execução e substitui orientações anteriores de parada automática. Permanecem válidos o escopo autorizado, as dependências, os testes, a homologação e as restrições de segurança e custo.

### Seleção contínua

- Na abertura, conferir estado, evidências, riscos, permissões e recursos realmente disponíveis. Separar trabalho liberado, preparação independente e itens bloqueados com condição de liberação. Reservar capacidade para integração, testes, registro e recuperação segura.
- Maximizar entregas úteis, verificáveis e integradas. Priorizar desbloqueios e correções de risco. Agrupar mudanças e verificações relacionadas. Reaproveitar leituras, builds e resultados somente quando revisão, entradas, ambiente e cobertura forem equivalentes para a decisão. Revalidar o que mudou.
- Paralelizar trabalho independente quando houver suporte e autorização. Evitar conflitos de escrita e interferência nas medições. Durante esperas, acompanhar resultados e adiantar fixtures, testes ou preparação independente. Manter alterações dependentes isoladas até a liberação.
- Após cada resultado ou bloqueio, recalcular a fila e iniciar automaticamente a próxima ação segura. Cruzar critérios, lotes e fases sem cotas ou pedidos de continuação. Commit, teste, relatório, atualização documental ou fechamento de uma unidade são pontos de reavaliação. Solicitar apenas decisões indispensáveis e continuar o restante.

### Verificação antes da resposta final

Fazer esta checagem breve sem formulário adicional.

1. Há trabalho autorizado executável agora?
2. Alguma frente independente pode contornar a espera?
3. O trabalho feito permite concluir algo complementar?
4. Outro lote ou fase já tem dependências satisfeitas?
5. Há correção, teste ou validação que possa ser antecipado?
6. Os recursos disponíveis permitem mais trabalho seguro, preservando a entrega?

Se houver ação viável dentro do escopo, executá-la e reavaliar. Respeitar imediatamente pedido de interrupção. Fora disso, encerrar apenas por escopo integralmente atendido ou quando nenhuma alternativa segura restar por limitação efetiva de contexto, recursos ou ferramentas, impedimento técnico, dependência externa, autorização indispensável ou risco relevante. Explicar a condição observável e o que libera a retomada. Nunca presumir esgotamento nem inventar capacidade ou prazo.

Consolidar um registro no [controle de ciclos](20%20-%20PROGRESSO%20DO%20PROJETO.md#ciclos-pmce) quando a escrita estiver autorizada. Se indisponível ou fora do escopo, informar na entrega o necessário para retomada, sem ampliar permissões. Usar o [handoff](30%20-%20HANDOFF%20DE%20DESENVOLVIMENTO.md) para preservar evidências.

> O documento 18 rege os ciclos. Os documentos 19, 20 e 31 regem dependências, progresso e rastreabilidade. Instruções antigas de parada por etapa e retratos anteriores são históricos. Requisitos técnicos, pendências e restrições de autorização permanecem aplicáveis. [Versão anterior completa](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/baa0c18111cbd82b651d546955b50c4fba1a9c6c/docs/18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md).

[Arquivo da transição](../docs/historico/18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md). Para navegar pelos links originais use a versão anterior acima.
