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
| CL-B01 | Elaborar política de privacidade | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B02 | Hospedar política de privacidade em URL pública | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-B03 | Inserir acesso à política dentro do aplicativo | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B04 | Gerar Android App Bundle de release | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B05 | Validar assinatura digital do release | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B06 | Configurar e verificar Play App Signing | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-B07 | Auditar manifesto mesclado de release | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B08 | Verificar permissões adicionadas indiretamente pelas dependências | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B09 | Comprovar compatibilidade com arquiteturas de 64 bits quando aplicável | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B10 | Comprovar compatibilidade com páginas de memória de 16 KB | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B11 | Auditar dependências efetivamente incluídas no AAB | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B12 | Concluir inventário de coleta, tratamento e compartilhamento | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-B13 | Preencher e validar formulário Data Safety | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-A01 | Avaliar substituição de HTTP por HTTPS no serviço de atualização | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A02 | Verificar informações transmitidas ao servidor de atualização | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A03 | Verificar armazenamento e retenção pelo servidor externo | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-A04 | Documentar tratamento de informações de hardware | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A05 | Documentar tratamento de informações de processos Android | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A06 | Documentar tratamento de informações de diagnóstico | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A07 | Documentar utilização de Build.FINGERPRINT | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A08 | Validar compartilhamento e exportação de relatórios | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A09 | Comprovar direitos de imagens, fontes, ícones e logotipos | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-A10 | Verificar alegações enganosas nas funcionalidades e diagnósticos | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A11 | Verificar interpretações de vínculo oficial com Google ou Android | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A12 | Executar testes funcionais da versão release | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-A13 | Validar ausência de comportamentos proibidos no artefato final | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M01 | Verificar comportamento do backup automático Android | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M02 | Documentar armazenamento local DataStore | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M03 | Padronizar informações de identificação do desenvolvedor | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M04 | Validar histórico de versionamento do aplicativo | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M05 | Verificar referências a Firebase e Gemini não utilizados | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-M06 | Adequar processo de compilação para AAB release caso mantida automação GitHub Actions | PLANEJADO | Após autorização, cumprir dependências e critério do 18 |
| CL-P01 | Cadastrar URL da política de privacidade | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P02 | Preencher questionário de classificação indicativa IARC | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P03 | Declarar público-alvo e faixas etárias | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P04 | Preencher declaração de anúncios | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P05 | Preencher declaração de funcionalidades financeiras | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P06 | Preencher declaração de funcionalidades de saúde | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P07 | Preencher informações de acesso para revisão | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P08 | Validar metadados da ficha do aplicativo | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P09 | Verificar identidade do desenvolvedor | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P10 | Verificar dados de contato do desenvolvedor | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P11 | Verificar registro do identificador do aplicativo | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P12 | Verificar obrigatoriedade do teste fechado | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P13 | Verificar obrigatoriedade da validação do dispositivo | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P14 | Verificar autorização de acesso à produção | BLOQUEADO | Obter evidência/acesso e cumprir dependências |
| CL-P15 | Verificar aplicabilidade da declaração de comerciante | BLOQUEADO | Obter evidência/acesso e cumprir dependências |

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)
