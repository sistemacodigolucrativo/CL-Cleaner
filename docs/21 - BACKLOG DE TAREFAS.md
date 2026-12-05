# 21 — BACKLOG DE TAREFAS

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Estados padronizados
- **NÃO INICIADO** — registrada sem execução.
- **EM ANÁLISE** — levantamento técnico.
- **PLANEJADO** — escopo e critérios definidos.
- **EM DESENVOLVIMENTO** — implementação iniciada.
- **IMPLEMENTADO** — código desenvolvido, validação pendente.
- **EM TESTES** — em validação.
- **AGUARDANDO HOMOLOGAÇÃO** — testado, aguardando aprovação.
- **HOMOLOGADO** — validado e aprovado.
- **BLOQUEADO** — dependência impeditiva.
- **REPROVADO** — critérios não atendidos.
- **CANCELADO** — descartado com justificativa.

Critérios, prioridade, dependências, componentes e riscos por ID no [18 — PLANO DE IMPLEMENTAÇÃO](18%20-%20PLANO%20DE%20IMPLEMENTA%C3%87%C3%83O.md); evidências/commits no [31 — MATRIZ DE RASTREABILIDADE](31%20-%20MATRIZ%20DE%20RASTREABILIDADE.md). Nenhum código alterado nem teste de correção executado.

| ID | Descrição | Estado | Próxima ação |
| --- | --- | --- | --- |
| CL-B01 | Elaborar política de privacidade | EM DESENVOLVIMENTO | Minuta atualizada; titular, contato, retenção e revisão pendentes |
| CL-B02 | Hospedar política de privacidade em URL pública | BLOQUEADO | Aguardando política final e hospedagem pública |
| CL-B03 | Inserir acesso à política dentro do aplicativo | BLOQUEADO | Aviso interno testado; falta política oficial aprovada/link (B01/B02) |
| CL-B04 | Gerar Android App Bundle de release | BLOQUEADO | Candidato AAB gerado; AAB oficial bloqueado por titularidade/chave/versão |
| CL-B05 | Validar assinatura digital do release | BLOQUEADO | Chave CI não é chave de upload; certificado oficial pendente |
| CL-B06 | Configurar e verificar Play App Signing | BLOQUEADO | Requer configuração Play App Signing no Console |
| CL-B07 | Auditar manifesto mesclado de release | AGUARDANDO HOMOLOGAÇÃO | Manifestos do candidato auditados; revalidar artefato final |
| CL-B08 | Verificar permissões adicionadas indiretamente pelas dependências | AGUARDANDO HOMOLOGAÇÃO | Permissão transitiva signature identificada e justificada; revalidar final |
| CL-B09 | Comprovar compatibilidade com arquiteturas de 64 bits quando aplicável | AGUARDANDO HOMOLOGAÇÃO | arm64-v8a/x86_64 presentes, 32 bits correspondentes; revalidar final |
| CL-B10 | Comprovar compatibilidade com páginas de memória de 16 KB | EM TESTES | ELF, PAGE_ALIGNMENT_16K e zipalign PASS (run 47549128098); execução real pendente |
| CL-B11 | Auditar dependências efetivamente incluídas no AAB | AGUARDANDO HOMOLOGAÇÃO | Relatório releaseRuntimeClasspath e entradas AAB analisados; revalidar final |
| CL-B12 | Concluir inventário de coleta, tratamento e compartilhamento | EM ANÁLISE | Inventário avançado; servidor, retenção, backup e artefato final pendentes |
| CL-B13 | Preencher e validar formulário Data Safety | BLOQUEADO | Data Safety preliminar no 33; não enviado |
| CL-A01 | Avaliar substituição de HTTP por HTTPS no serviço de atualização | AGUARDANDO HOMOLOGAÇÃO | Código HTTPS e testes JVM/Robolectric aprovados; rede real pendente |
| CL-A02 | Verificar informações transmitidas ao servidor de atualização | EM ANÁLISE | GET inspecionado e simulado; tráfego real e endpoint pendentes |
| CL-A03 | Verificar armazenamento e retenção pelo servidor externo | BLOQUEADO | Obter logs/retenção do operador do endpoint |
| CL-A04 | Documentar tratamento de informações de hardware | AGUARDANDO HOMOLOGAÇÃO | Inventário de hardware no 09; revisão |
| CL-A05 | Documentar tratamento de informações de processos Android | AGUARDANDO HOMOLOGAÇÃO | Inventário de processos no 09; revisão |
| CL-A06 | Documentar tratamento de informações de diagnóstico | AGUARDANDO HOMOLOGAÇÃO | Inventário de diagnóstico no 09; revisão |
| CL-A07 | Documentar utilização de Build.FINGERPRINT | AGUARDANDO HOMOLOGAÇÃO | Fingerprint ausente nos textos exportáveis; revisão |
| CL-A08 | Validar compartilhamento e exportação de relatórios | EM TESTES | Fluxo estático identificado; testar clipboard/chooser real |
| CL-A09 | Comprovar direitos de imagens, fontes, ícones e logotipos | BLOQUEADO | OFL/avisos adicionados; autoria imagens/ícones e proveniência TTF pendentes |
| CL-A10 | Verificar alegações enganosas nas funcionalidades e diagnósticos | AGUARDANDO HOMOLOGAÇÃO | Rótulos corrigidos, teste de ausência/pressão aprovado; revisão funcional |
| CL-A11 | Verificar interpretações de vínculo oficial com Google ou Android | EM ANÁLISE | Revisão das imagens principais e código; ficha/titularidade pendentes |
| CL-A12 | Executar testes funcionais da versão release | BLOQUEADO | CI testa debug/lint; falta release final em dispositivo |
| CL-A13 | Validar ausência de comportamentos proibidos no artefato final | BLOQUEADO | Depende do AAB final, runtime, rede e testes |
| CL-M01 | Verificar comportamento do backup automático Android | EM TESTES | Backup habilitado; teste restauração real pendente |
| CL-M02 | Documentar armazenamento local DataStore | AGUARDANDO HOMOLOGAÇÃO | Persistência/reset DataStore Robolectric aprovado; homologação |
| CL-M03 | Padronizar informações de identificação do desenvolvedor | BLOQUEADO | Identidade divergente, aguarda titular |
| CL-M04 | Validar histórico de versionamento do aplicativo | BLOQUEADO | VersionCode 1; histórico Play desconhecido |
| CL-M05 | Verificar referências a Firebase e Gemini não utilizados | AGUARDANDO HOMOLOGAÇÃO | Sem Firebase/GMS/Billing na árvore release examinada; repetir final |
| CL-M06 | Adequar processo de compilação para AAB release caso mantida automação GitHub Actions | AGUARDANDO HOMOLOGAÇÃO | CI de candidato com testes/lint/AAB/relatórios executado; assinatura oficial separada |
| CL-P01 | Cadastrar URL da política de privacidade | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P02 | Preencher questionário de classificação indicativa IARC | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P03 | Declarar público-alvo e faixas etárias | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P04 | Preencher declaração de anúncios | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P05 | Preencher declaração de funcionalidades financeiras | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P06 | Preencher declaração de funcionalidades de saúde | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P07 | Preencher informações de acesso para revisão | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P08 | Validar metadados da ficha do aplicativo | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P09 | Verificar identidade do desenvolvedor | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P10 | Verificar dados de contato do desenvolvedor | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P11 | Verificar registro do identificador do aplicativo | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P12 | Verificar obrigatoriedade do teste fechado | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P13 | Verificar obrigatoriedade da validação do dispositivo | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P14 | Verificar autorização de acesso à produção | BLOQUEADO | Preparação no 33; executar na conta do titular |
| CL-P15 | Verificar aplicabilidade da declaração de comerciante | BLOQUEADO | Preparação no 33; executar na conta do titular |

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Atualização — início do ciclo 1
Autorizado iniciar desenvolvimento, sem merge/release. Lote 01: inventário e minuta. Estados atualizados na tabela; evidências no 09 e 32. Nenhuma alteração no app. Testes reais pendentes por ambiente/serviços externos.


## Atualização lote 02
Estados acima são correntes. B03 é implementação parcial (aviso informativo); B04/M06 candidato de auditoria não distribuível. Não confundir com conclusão da política/assinatura/Console. Evidências e pendências em 09,16,33.


## Atualização após inspeção dos relatórios CI
**Atualização de evidência:** run 47548745158 success, artifact 15945180268 baixado e lido, 18 testes PASS, lint 0 erros/70 avisos, AAB gerado com hash SHA256 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508. Manifesto/SDKs/ABIs/licenças examinados, assinatura de teste não autorizada para Play. Run 47549128098 (bundletool/16 KB) em execução na última consulta, não inferir sucesso. Detalhes versionados no [34](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Evidência de candidato não é homologação final. 


## Atualização final da auditoria estática do candidato — 05/12/2026

Run [47549128098](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47549128098), commit `df902074134813a84858149e109cf340324098a9`, concluído com sucesso. Artifact 15945635113 baixado e inspecionado; SHA-256 do ZIP conferido: `7b3c778f416e8d39fca3dab13a5db24d0c5d1c6cc3168cce2c027b1b75e8ff56`. AAB de auditoria SHA-256 `914d98e2253b23f6c1be13f50e1f0a8630b4f55952b33c8c60cb1601f0838ea7`. `bundletool validate` PASS; configuração `PAGE_ALIGNMENT_16K`; relatório `elf-16kb.txt` termina em `ELF 16 KB static checks: PASS`; APK universal derivado, `zipalign -c -P 16 -v 4`: `Verification successful`. A validação estática do candidato passou; instalação e execução em ambiente Android com páginas de 16 KB não realizadas. CL-B10 permanece EM TESTES. AAB assinado com chave descartável de auditoria, não de publicação.

Situação do ciclo 01: 47 controles avaliados — 13 AGUARDANDO HOMOLOGAÇÃO, 27 BLOQUEADO, 3 EM TESTES, 3 EM ANÁLISE, 1 EM DESENVOLVIMENTO, 0 HOMOLOGADO. Não declarar ciclo encerrado. Pendências externas: titular/nome oficial e contato de privacidade, confirmação do serviço de atualização e tratamento/retenção de dados, titularidade/licenças dos recursos, aprovação e URL pública da política, evidências e declarações do Play Console, configuração segura da assinatura de publicação (não compartilhar chaves/senhas), validação em dispositivo/emulador Android inclusive 16 KB. Sem merge, tag, release ou publicação.
