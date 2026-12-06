# 23 — DECISÕES ARQUITETURAIS

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 IMPLEMENTADO / EM TESTES (autorizado pelo titular): DT-05, Gradle Wrapper oficial 9.3.1 completo, SHA-256 do JAR conferido, checksum da distribuição fixado e workflows migrados para ./gradlew. Sem mudanças em app, versões ou dependências. Conferir execução de conformidade desta revisão, registrar resultados no doc 38 e corrigir somente falhas comprovadas; não iniciar C02-04 antes disso. A evidência C02-02 permanece válida para seu binário, não para novo build. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

**Atualização C02-03:** DT-05 implementado com Wrapper 9.3.1 oficial, JAR verificado, distribuição com SHA-256, CI migra para `./gradlew`. Nenhuma alteração funcional. Aceite: guard de integridade/versão, compilação e testes de conformidade do novo build; evidência pendente. Ver doc 38.

ADR-020 (05/12/2026): encerrar preparação técnica separadamente do gate de homologação/lançamento; manter 47 controles e 2 suplementares. Alternativa rejeitada: declarar 47 homologados ou manter todo desenvolvimento bloqueado. Continuidade autorizada condicionalmente pelo titular; sem merge/publicação. ADR-021 (decisão operacional de escopo inicial): iniciar Ciclo 02 por análise de estabilidade/débitos, sem novas features; priorizar C02-01 por fluxo de confirmação prematura. Alternativa rejeitada: refatoração ampla/atualização indiscriminada. Nenhuma implementação de C02-01 nesta entrega.

**Atualização C02-01:** ADR-022 — centralizar resultado de persistência em helper suspend e Channel.BUFFERED no ViewModel, consumo único no snackbar raiz; rejeitada confirmação síncrona prematura e refatoração de DataStore. Não introduzir dependências. Cancelamento propagado; mensagem fixa e registro local PREFERENCES. Escopo C02-01 autorizado pelo titular; teste/homologação pendentes.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS no mesmo APK; aprovação automatizada composta, resultado documentado no 38. Não repetir grupos aprovados sem mudança que invalide evidência.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

ADR-023: coordenador confinado ao Main com token/Job e Mutex compartilhado das escritas. Rejeitada refatoração geral ou lock mantido durante rede. Invalidação no pedido de salvar/resetar mesmo se escrita falhar, para impedir exibição de resposta antiga; preserva feedback de falha. Não garante abortar I/O bloqueante já iniciado.

## Registros anteriores e referências preservadas
> Estados, datas e ordens de etapas anteriores abaixo são histórico. As regras permanentes, IDs, critérios e tabelas de rastreabilidade vigentes permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Decisões
| ID/data | Contexto | Alternativas | Decisão/justificativa | Impacto/risco | Aprovação |
| --- | --- | --- | --- | --- | --- |
| ADR-001 / 05/12/2026 | Marca divergente | Renomear ou preservar | Preservar nome/pacote até decisão; evitar regressão | Divergência permanece | Renomeação não autorizada |
| ADR-002 / 05/12/2026 | Conhecimento disperso | README ou índice + docs | Prompt mestre e 30 docs; separar fontes canônicas | Atualização cruzada | Estrutura solicitada |
| ADR-003 / 05/12/2026 | Entrega segura | Main ou branch/PR | Branch exclusiva e draft PR; preservar main | Merge exige aprovação | Escolha operacional; revisão pendente |
| ADR-004 / 05/12/2026 | Auditoria KERNEL X/CL-Cleaner | Descartar ou verificar | Comparar árvore Git, recuperar 47 pontos | Não confundir pendência e violação | Planejamento |
| ADR-005 / 05/12/2026 | Arquitetura existente | Refatorar ou preservar | Preservar Compose/ViewModel/coletores | Mudanças futuras por ID | Preservação autorizada |

Não inventar motivação histórica. Novas ADRs incluem contexto, alternativas, decisão, justificativa, impactos, riscos e aprovação.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


ADR-006 / 05/12/2026 — privacidade: alternativas publicar texto genérico ou redigir minuta condicionada a evidências. Decisão: minuta interna com lacunas explícitas; não declarar titular/retenção nem alterar app antes de confirmar práticas reais. Risco: atraso na homologação, mitigado com rastreabilidade; decisão operacional, aprovação do texto pendente.


## ADR-007–011 — 05/12/2026
ADR-007: restringir consulta a HTTPS, preservar função; HTTP legado deixa de funcionar (mudança deliberada). ADR-008: candidato CI com chave descartável, sem segredos de produção; nunca distribuir. ADR-009: aviso factual de privacidade, não incluir minuta sem aprovação. ADR-010: incluir avisos OFL verificados, sem presumir direitos dos demais assets. ADR-011: auditar 16 KB com bundletool oficial 1.18.3 pinado e verificação ELF/zipalign; evitar atualizar dependências sem falha comprovada. Alternativas: manter comportamento inseguro, publicar minuta, usar chave de produção ou atualizar dependências indiscriminadamente; rejeitadas por riscos. Aprovação de execução pelo ciclo, homologação pendente.


## Lote 03 — 05/12/2026
ADR-012: testar candidato em emulador 16 KB, transporte local e dados sintéticos sem contas reais. ADR-013: TLS loopback JVM com confiança temporária apenas no teste, sem alteração do TLS de produção. ADR-014: retirar selo sem comprovação, manter créditos e permitir configurar URL oficial no build, sem publicar minuta. Alternativas manter selo, publicar minuta, usar conta/chave real ou presumir execução pelo alinhamento foram descartadas. Implementações autorizadas no ciclo, homologação pendente.


## Identificação oficial confirmada em 05/12/2026

- Nome oficial do aplicativo: **CL-Cleaner**.
- Responsável técnico: **Marcelo R. Souza**.
- E-mail oficial de contato e privacidade: **sistemacodigolucrativo@gmail.com**.

Informações declaradas pelo responsável nesta sessão. O responsável confirmou posteriormente a propriedade do projeto (ver atualização mais recente); a declaração não comprova documentalmente a titularidade da conta Google Play nem cessão de direitos autorais de terceiros. Esses itens permanecem pendentes de confirmação. O código importado contém a identidade KERNEL X, o pacote `com.kernelx.app` e créditos de Sílvio Pedro; não alterar créditos, recursos de marca, links pessoais, pacote, versão ou assinatura por suposição. A identidade oficial está definida para a documentação e futura adequação controlada dos elementos de produto. Não publicar a política nem declarar identidade verificada no Console.


ADR-015: adotar CL-Cleaner como nome oficial declarado e registrar Marcelo R. Souza como responsável técnico com o contato fornecido. Preservar créditos históricos, titularidade não presumida e pacote atual; adequação da apresentação requer revisão de recursos, direitos e consistência. Aprovação: identidade técnica confirmada pelo responsável em 05/12/2026; titularidade e homologação pendentes.


## Identificação e titularidade — atualização de 05/12/2026
- Nome oficial: **CL-Cleaner**.
- Proprietário declarado e responsável técnico: **Marcelo R. Souza**.
- Contato oficial de suporte e privacidade: **sistemacodigolucrativo@gmail.com**.
O responsável confirmou expressamente ser proprietário do projeto. A declaração foi registrada como informação fornecida pelo próprio titular, não como verificação documental de titularidade, cessão de direitos de terceiros ou verificação da conta Play Console. Identidade e contato do produto atualizados no código pelo [commit da2c577](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/da2c57796ebcfc2696037b808fc8f41ac7780cb5): nome exibido, metadados, relatórios, perfil do proprietário e e-mail de suporte. Créditos de Sílvio Pedro, recursos visuais, links e WhatsApp históricos preservados; canais antigos identificados como referentes ao projeto original, não suporte oficial atual. Pacote com.kernelx.app, versionCode, assinatura, regras de negócio, permissões, navegação e dependências não modificados. Testes adaptados às novas strings e endereço; execução do CI pendente de comprovação. Identidade legal declarada resolvida para a minuta, permanecem a revisão/aprovação, práticas de servidor/retenção, direitos específicos de terceiros e verificação da conta. Não publicar minuta, realizar merge ou liberar versão sem autorização.

ADR-016: após declaração expressa de propriedade, aplicar identificação CL-Cleaner e proprietário/responsável técnico, contato oficial; preservar créditos, links e recursos do projeto original identificando-os como históricos. Não confundir declaração com verificação de direitos. Manter applicationId e assinatura para evitar ruptura de instalação. Teste pendente.


## Decisões do questionário simplificado — 05/12/2026
29 de 33 perguntas respondidas; Q2 (retenção e-mails), Q3 (canal exclusão), Q12 (independência Google) e Q24 (teste fechado) sem resposta. Nenhuma ausência de marcação é consentimento. Ver [35 — Registro de decisões e ficha preliminar](35%20-%20REGISTRO%20DE%20DECIS%C3%95ES%20E%20FICHA%20PRELIMINAR.md). Q1: GitHub Pages selecionado como solução gratuita, sem ativação ou deploy; aprovação do texto e autorização de hospedagem separadas. Q6–9: manter consulta HTTPS manual, backup Android e cópia/compartilhamento; nenhum serviço de análise/falhas contratado. Q10–11: adequar identidade visual e substituir canais antigos pelos oficiais; links/WhatsApp ainda não fornecidos, não inventar. Q13–17: gratuito, anúncios somente no futuro (fora ciclo 01), público 13–15, 16–17 e 18+, distribuição mundial onde permitida; sem adulto, violência, apostas, finanças, saúde humana, chat/UGC, login ou localização declarados. Q18–26: conta pessoal existente, data desconhecida, outros apps publicados, CL-Cleaner nunca cadastrado, identidade/e-mail/telefone/dispositivo e acesso produção declarados verificados; pode tentar providenciar testadores; nunca recebeu solicitação de comerciante. Não inferir dispensa de teste/declaração nem evidência independente. Q27–30: nenhuma chave específica, preferência por chave existente; deseja adequar identificador se possível; possui celular para testes. Q31–33: autorizadas correções, privacidade, conformidade, testes, documentação e preparação de ficha; geração de AAB final NÃO selecionada, não realizar sem autorização; nenhum merge, submissão ou publicação; relatório final e aprovação de integração exigidos.
Implementação na branch: [c1bd8a6](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/c1bd8a673f03ac1fef8a2e1655e8628134737ad1) define applicationId candidato com.sistemacodigolucrativo.clcleaner, conserva namespace com.example, versionCode 1 e versionName atual, atualiza script runtime, teste e nome Gradle; KEY_ALIAS configurável por variável de ambiente (fallback upload). Nenhum segredo, chave real, registro de pacote ou AAB final. Instalações antigas são outro pacote e não são atualizadas/migradas automaticamente. Disponibilidade e registro Google não verificados. O CI automático do candidato descartável não equivale a geração do AAB oficial. Estados históricos mantidos; 47 tarefas: 16 AGUARDANDO HOMOLOGAÇÃO; 23 BLOQUEADO; 7 EM TESTES; 1 EM ANÁLISE; 0 homologadas. Não iniciar Ciclo 02.


## Atualização de requisitos — 05/12/2026
- O titular definiu exclusivamente comunidade WhatsApp, canal Telegram e grupo Telegram. E-mail oficial mantido para suporte. Número de WhatsApp informado não é link de comunidade, pode mudar e não foi incorporado ao código nem registrado neste repositório público. Site informado: OCodigoLucrativo.site (endereço declarado, não validado; separado de redes sociais). Não inventar links, abrir ou aderir a comunidades por conta do usuário.
- Commit [8844beb](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/8844beb30025a4cade8d619b9d2d292578a80780): substitui contatos e redes herdados na interface por três canais configuráveis via WHATSAPP_COMMUNITY_URL, TELEGRAM_CHANNEL_URL e TELEGRAM_GROUP_URL, inicialmente vazios; botões indisponíveis sem URL válida. Hosts permitidos chat.whatsapp.com/t.me, HTTPS; nenhuma conexão automática. Avisos autorais permanecem. Testes novos, resultados pendentes. Não publicar.
- Commit [fdc52f7](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/fdc52f76947171372982752f7b7702b69c482d85): F18 relatório de erro local por solicitação do titular. CleanerApplication instala handler de exceção não tratada e delega ao handler Android anterior; melhor esforço, não captura toda falha nativa, ANR ou encerramento pelo sistema. Operações diagnostic/benchmark/monitoramento/refresh/GPU/update tratadas, cancelamento não convertido em erro. Último registro único AtomicFile em noBackupFilesDir, máximo 12 KiB, classe/método/linha até 24 frames, operação, versão, API Android e instante; sem mensagens brutas, nomes de arquivos, URLs, logcat geral, IDs pessoais ou métricas de outros apps no relatório. Substituição por erro posterior e exclusão explícita. Configurações → Relatório de erro abre prévia e, após ação do usuário, ACTION_SENDTO com destinatário sistemacodigolucrativo@gmail.com, assunto e conteúdo preenchidos; usuário edita/cancela/envia no cliente externo. Se indisponível, tentativa de cópia local e aviso. Nenhuma transmissão automática, SDK de crash analytics ou backend. Testes novos de persistência, limitação, omissão e Intent, execução ainda a confirmar. A função não garante captura de todos os crashes nem entrega de e-mail.
- Q2/Q3/Q12 continuam sem consentimento; explicar de forma simples e permitir resposta personalizada. Q24: verificar exigência no cadastro Play, sem presumir dispensa. Titular adiou decisão sobre backup em nuvem. Configuração existente de backup Android das preferências permanece (pode usar nuvem conforme configurações do sistema); não alterar nem afirmar que está desativada. O novo registro de erro fica fora do backup. Retenção de e-mails na caixa postal do suporte e canal formal de exclusão ainda não definidos; diferenciar dados locais do app e mensagens que o usuário envia voluntariamente. Não afirmar inexistência de dados na caixa postal. Aplicativo não afirma parceria/verificação Google; confirmação formal Q12 ainda pendente.
- Run 47559016240 (identificador candidato): testes/lint/build e validações estáticas concluídos; emulador falhou (exit 124). Artifact 15949586588 baixado e inspecionado; emulator.log mostra Unknown AVD name kernelx-audit e arquivo .ini ausente no diretório pesquisado. Correção de AVD explícito e diagnóstico de processo no CI: e2a87a8 introduziu duplicação YAML e falhou antes de criar job; [4f92422](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/4f92422f40b5b43a864f57be67fca63d6e35e0be) corrige a duplicação, mantém validação de diretório/lista de AVD, ADB e processo. Resultado do runtime ainda pendente.
- Nenhum AAB oficial, geração de chave definitiva, ativação de Pages, registro no Console, merge ou publicação autorizados. F18 e canais oficiais são incrementos solicitados, rastreados como S01/S02 no documento 36 sem alterar a contagem dos 47 controles originais.

ADR-017: canal de suporte sem backend por ACTION_SENDTO e registro privado noBackupFilesDir, sem mensagens de exceção. ADR-018: três comunidades configuráveis por build e sem links falsos. ADR-019: manter backup de preferências até decisão posterior, excluir registro de erro do backup desde a implementação. Todos aguardam homologação técnica.
