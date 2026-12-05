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
| CL-B03 | Inserir acesso à política dentro do aplicativo | IMPLEMENTADO | Aviso interno implementado (parcial); falta política oficial/link e teste final |
| CL-B04 | Gerar Android App Bundle de release | EM TESTES | Workflow candidato AAB com chave descartável; falta AAB autorizado para upload |
| CL-B05 | Validar assinatura digital do release | BLOQUEADO | Chave CI não é chave de upload; certificado oficial pendente |
| CL-B06 | Configurar e verificar Play App Signing | BLOQUEADO | Requer configuração Play App Signing no Console |
| CL-B07 | Auditar manifesto mesclado de release | EM TESTES | CI extrai manifesto release; conferir resultado |
| CL-B08 | Verificar permissões adicionadas indiretamente pelas dependências | EM TESTES | Confrontar manifesto final com permissões/SDKs |
| CL-B09 | Comprovar compatibilidade com arquiteturas de 64 bits quando aplicável | EM TESTES | CI inventaria bibliotecas nativas; conferir resultado |
| CL-B10 | Comprovar compatibilidade com páginas de memória de 16 KB | EM TESTES | Inventário nativo e teste real 16 KB conforme aplicabilidade |
| CL-B11 | Auditar dependências efetivamente incluídas no AAB | EM TESTES | CI gera releaseRuntimeClasspath e entradas AAB; conferir resultado |
| CL-B12 | Concluir inventário de coleta, tratamento e compartilhamento | EM ANÁLISE | Inventário avançado; servidor, retenção, backup e artefato final pendentes |
| CL-B13 | Preencher e validar formulário Data Safety | BLOQUEADO | Data Safety preliminar no 33; não enviado |
| CL-A01 | Avaliar substituição de HTTP por HTTPS no serviço de atualização | EM TESTES | HTTPS obrigatório; 11 grupos JVM simulados PASS; rede Android real pendente |
| CL-A02 | Verificar informações transmitidas ao servidor de atualização | EM ANÁLISE | GET inspecionado e simulado; tráfego real e endpoint pendentes |
| CL-A03 | Verificar armazenamento e retenção pelo servidor externo | BLOQUEADO | Obter logs/retenção do operador do endpoint |
| CL-A04 | Documentar tratamento de informações de hardware | AGUARDANDO HOMOLOGAÇÃO | Inventário de hardware no 09; revisão |
| CL-A05 | Documentar tratamento de informações de processos Android | AGUARDANDO HOMOLOGAÇÃO | Inventário de processos no 09; revisão |
| CL-A06 | Documentar tratamento de informações de diagnóstico | AGUARDANDO HOMOLOGAÇÃO | Inventário de diagnóstico no 09; revisão |
| CL-A07 | Documentar utilização de Build.FINGERPRINT | AGUARDANDO HOMOLOGAÇÃO | Fingerprint ausente nos textos exportáveis; revisão |
| CL-A08 | Validar compartilhamento e exportação de relatórios | EM TESTES | Fluxo estático identificado; testar clipboard/chooser real |
| CL-A09 | Comprovar direitos de imagens, fontes, ícones e logotipos | BLOQUEADO | OFL/avisos adicionados; autoria imagens/ícones e proveniência TTF pendentes |
| CL-A10 | Verificar alegações enganosas nas funcionalidades e diagnósticos | EM TESTES | Textos diagnósticos corrigidos; novos testes CI pendentes |
| CL-A11 | Verificar interpretações de vínculo oficial com Google ou Android | EM ANÁLISE | Revisão das imagens principais e código; ficha/titularidade pendentes |
| CL-A12 | Executar testes funcionais da versão release | BLOQUEADO | CI testa debug/lint; falta release final em dispositivo |
| CL-A13 | Validar ausência de comportamentos proibidos no artefato final | BLOQUEADO | Depende do AAB final, runtime, rede e testes |
| CL-M01 | Verificar comportamento do backup automático Android | EM TESTES | Backup habilitado; teste restauração real pendente |
| CL-M02 | Documentar armazenamento local DataStore | EM TESTES | DataStore documentado; teste Robolectric em CI |
| CL-M03 | Padronizar informações de identificação do desenvolvedor | BLOQUEADO | Identidade divergente, aguarda titular |
| CL-M04 | Validar histórico de versionamento do aplicativo | BLOQUEADO | VersionCode 1; histórico Play desconhecido |
| CL-M05 | Verificar referências a Firebase e Gemini não utilizados | EM ANÁLISE | Dependências finais em análise no CI |
| CL-M06 | Adequar processo de compilação para AAB release caso mantida automação GitHub Actions | IMPLEMENTADO | Workflow conformidade.yml implementado e acionado; não usa segredos de produção |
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
