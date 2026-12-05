# 11 — CONFORMIDADE GOOGLE PLAY

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Conformidade — consulta oficial em 05/12/2026
| Tema | Estado/natureza | Evidência/tarefa | Fonte oficial |
| --- | --- | --- | --- |
| Target API | Obrigatório; conforme no fonte | API 36 exigida novos apps convencionais; target 36 | [Google](https://support.google.com/googleplay/android-developer/answer/11926878) |
| AAB/assinatura | Obrigatório novo app; pendente | B04–B06 | [Google](https://support.google.com/googleplay/android-developer/answer/9859348) / [Google](https://developer.android.com/studio/publish/app-signing) |
| 64 bits | Condicional ao código nativo; validar | B09 | [Google](https://developer.android.com/google/play/requirements/64-bit) |
| 16 KB | Obrigatório target aplicável; validar | B10 | [Google](https://developer.android.com/guide/practices/page-sizes) |
| Privacidade | Obrigatório; interna ausente | B01–B03/P01 | [Google](https://support.google.com/googleplay/android-developer/answer/10144311) |
| Data Safety | Obrigatório na publicação; pendente | B12/B13 | [Google](https://support.google.com/googleplay/android-developer/answer/10787469) |
| Permissões | Restrições condicionais | B07/B08 | [Google](https://support.google.com/googleplay/android-developer/answer/12579724) |
| SDKs | Responsabilidade obrigatória; pendente | B11/M05 | [Google](https://support.google.com/googleplay/android-developer/answer/13323374) |
| Abuso/malware | Proibição; sem evidência direta no fonte | A13 | [Google](https://support.google.com/googleplay/android-developer/answer/16559646) |
| Funcionalidade/spam | Obrigatório; validar | A12 | [Google](https://support.google.com/googleplay/android-developer/answer/9898783) / [Google](https://play.google.com/about/developer-content-policy/) |
| Direitos/identidade | Obrigatório; evidência pendente | A09/A11/M03 | [Google](https://support.google.com/googleplay/android-developer/answer/9888072) / [Google](https://support.google.com/googleplay/android-developer/answer/9888374) |
| Engano/metadados | Obrigatório; validar | A10/P08 | [Google](https://support.google.com/googleplay/android-developer/answer/17006354) / [Google](https://support.google.com/googleplay/android-developer/answer/9898842) |
| IARC, público, anúncios, finanças, saúde, acesso | Declarações pendentes | P02–P07 | [Google](https://support.google.com/googleplay/android-developer/answer/9859455) |
| Conta/teste fechado | Condicional; 12 testadores, 14 dias contínuos para conta pessoal após 13/11/2023 | P09–P15 | [Google](https://support.google.com/googleplay/android-developer/answer/14151465) / [Google](https://play.google.com/about/developer-content-policy/) |
| Conteúdo restrito, UGC/IA, famílias, pagamentos, anúncios, programas específicos | Sem UGC, IA ativa, anúncios, compras ou programas específicos identificados; público indefinido | Revalidar aplicabilidade | [Google](https://play.google.com/about/developer-content-policy/) |

Fontes específicas de registro de pacote, dispositivo e comerciante recuperadas do relatório anterior, ainda não reconfirmadas individualmente nesta sessão: https://support.google.com/googleplay/android-developer/answer/16984799 ; https://support.google.com/googleplay/android-developer/answer/14316361 ; https://support.google.com/googleplay/android-developer/answer/17594752 . Consultar antes de concluir P11/P13/P15. Nenhum Console acessado; não declarar conformidade integral.

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Ciclo 1 — situação atual
Política interna continua ausente; B01 em desenvolvimento com [Minuta interna — não publicar](32%20-%20MINUTA%20DE%20POL%C3%8DTICA%20DE%20PRIVACIDADE.md). Data Safety não preenchido; inventário estático no 09, SDKs e tráfego pendentes. User Data/Data Safety reconsultados em 05/12/2026. Nenhuma alegação de conformidade integral.


Lote 02: A01 proteção HTTPS, A10 rótulos precisos, B03 aviso interno parcial, A09 avisos OFL e M06 workflow candidato. Política oficial, direitos de imagens, AAB final e Console pendentes. Ver 33.


## Atualização após inspeção dos relatórios CI
**Atualização de evidência:** run 47548745158 success, artifact 15945180268 baixado e lido, 18 testes PASS, lint 0 erros/70 avisos, AAB gerado com hash SHA256 78d8d6e1448361a2903d50c46fedbb3b125155b28b9e1bc2ae04c48e4ed6e508. Manifesto/SDKs/ABIs/licenças examinados, assinatura de teste não autorizada para Play. Run 47549128098 (bundletool/16 KB) em execução na última consulta, não inferir sucesso. Detalhes versionados no [34](34%20-%20EVID%C3%8ANCIAS%20DE%20VALIDA%C3%87%C3%83O%20DO%20CICLO%2001.md). Evidência de candidato não é homologação final. 
B07/B08/B09/B11/M05: verificados no candidato, aguardando homologação e revalidação do artefato final. B03 bloqueado por política aprovada; B04/B05/B06 bloqueados para produção. B10 em testes, resultado 16 KB pendente.
