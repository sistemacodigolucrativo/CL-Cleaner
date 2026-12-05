# 23 — DECISÕES ARQUITETURAIS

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
