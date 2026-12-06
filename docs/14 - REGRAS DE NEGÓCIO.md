# 14 — REGRAS DE NEGÓCIO

## Estado operacional atual
**Estado vigente — 05/12/2026:** Ciclo 00 executado; preparação técnica do Ciclo 01 encerrada; gate de homologação integral/lançamento pendente (24 AGUARDANDO HOMOLOGAÇÃO, 23 BLOQUEADOS, 0 HOMOLOGADOS; 47 controles e 2 suplementares preservados). Ciclo 02 em execução: C02-01 VALIDADO AUTOMATICAMENTE na revisão a08112b por evidência composta dos runs 47584968720 e 47588084448 (FAIL histórico preservado). C02-02 VALIDADO AUTOMATICAMENTE na revisão `bb1a81d616247767733e2291d5e03b9a9b6a7d92`, [run 47591454842](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47591454842) SUCCESS: 36/36 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime em 16 KB e rede instrumentada PASS. ZIP de evidências 15963486357 conferido; detalhes no doc 38. 92 blobs não Markdown idênticos entre a revisão testada e HEAD c9714f90 antes da consolidação documental. Na consolidação anterior, exclusivamente documental, não foi necessário novo teste. C02-03 VALIDADO AUTOMATICAMENTE: DT-05, revisão 03bbbe6, [run 47593918468](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47593918468) SUCCESS, guard do Wrapper 9.3.1 PASS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB e rede PASS; ZIP 15963989277 conferido. 95 blobs não Markdown idênticos entre revisão testada e HEAD bfd3259; sem necessidade de novo CI para esta consolidação documental. C02-04 VALIDADO AUTOMATICAMENTE: revisão 7de7d25, run 47596719041 SUCCESS, 36/36 unitários, lint 0 erros/78 avisos, 5/5 runtime 16 KB, rede PASS; ZIPs 15966160562 e 15965093744 e hashes individuais dos APKs conferidos; ambos APKs contêm os PNGs com SHA-256 idênticos ao patch. Prévia estática de máscaras circular/arredondada/quadrada e legado inspecionada; telefone e raio preservados. Titular respondeu "Aprovado." ao pedido de aceite visual da C02-04 e autorizou prosseguir; aceite visual declarado pelo titular, sem comprovação independente de todas as máscaras/APIs/temas. 97 blobs não Markdown idênticos entre revisão testada e HEAD b4a7406. C02-05 VALIDADO AUTOMATICAMENTE: revisão 85620e5, [run 47599306692](https://github.com/sistemacodigolucrativo/CL-Cleaner/actions/runs/47599306692) SUCCESS; 43/43 unitários (7/7 novos), lint 0 erros/78 avisos, 5/5 grupos runtime 16 KB e rede PASS; ZIP de evidências 15966876177 conferido. 99 blobs não Markdown idênticos entre revisão testada e HEAD 06b0543; não repetir CI para consolidação documental. C02-06 proposta EM ANÁLISE: limitar atualização manual de métricas ao contexto de tela/foreground vigente, evitando publicação ou registro de falha de uma coleta obsoleta; preservar atualização explícita com monitoramento pausado. Escopo e critérios no doc 38; não implementada. Nenhum merge, hospedagem, chave definitiva, AAB oficial, submissão ou publicação autorizado.

Regras preservadas: polling foreground/pausa/escopo, limiares e cálculo descritos abaixo; não prometer limpeza de RAM, antivírus ou atestação. GET manual HTTPS, no máximo 5 redirects/300 caracteres, timeout 6s; sem URL padrão. F11 três canais configuráveis e desativados sem URL, F18 último erro local até 12 KiB excluído do backup, rascunho voluntário e exclusão. DataStore defaults tema escuro/1500ms/URL vazia. Risco atual C02-01: mensagem de sucesso antes de confirmar gravação; não alterar valores/regras.

**Atualização C02-01:** C02-01: confirma URL/reset apenas após DataStore.edit; tema/intervalo mantêm sucesso silencioso, falhas apresentam mensagem sanitizada e registro PREFERENCES. Defaults e regras preservados.

**Resultado consolidado C02-01:** revalidação focal 2/2 PASS no mesmo APK; aprovação automatizada composta, resultado documentado no 38. Não repetir grupos aprovados sem mudança que invalide evidência.

[Relatório 37](37%20-%20RELAT%C3%93RIO%20DE%20FECHAMENTO%20T%C3%89CNICO%20DO%20CICLO%2001.md) · [Ciclo 02](38%20-%20ABERTURA%20DO%20CICLO%2002.md).


**Atualização C02-02:**

Defaults/validação HTTPS preservados. Guardar URL/reset invalida imediatamente consulta antiga inclusive se persistência falhar; erros de gravação seguem feedback C02-01. Mutex compartilhado durante escrita, não durante rede; nova consulta é permitida após invalidação.

## Registros anteriores e referências preservadas
> Estados, datas e ordens de etapas anteriores abaixo são histórico. As regras permanentes, IDs, critérios e tabelas de rastreabilidade vigentes permanecem válidos; prevalece o estado operacional acima.

Referência inicial: `main`, [commit `832e183c85e0d44ea134ed48e994c2e14d4fe1cc`](https://github.com/sistemacodigolucrativo/CL-Cleaner/commit/832e183c85e0d44ea134ed48e994c2e14d4fe1cc), árvore `460aa320c1c684ed838668b84c08e91c599634b6`. Consulta 05/12/2026. Inspeção estática; não homologação. ZIP KERNEL-X e repositório possuem árvore Git idêntica.

## Regras observadas
- Polling foreground, não pausado e não STATIC; intervalo limitado 750–5000 ms, default 1500; amostra imediata, segunda após 350 ms, warm-up GPU após 900 ms. Refresh força amostra.
- Saúde: RAM crítica lowMemory ou >=92%, aviso >=80%; armazenamento crítico >=95%, aviso >=85%; temperatura crítica >=52 °C, aviso >=43 °C; CPU >=90% aviso. Crítico prevalece. Não é diagnóstico clínico.
- Diagnóstico/benchmark com guard Running; benchmark usa 1–16 núcleos, 25.000 operações/thread, buffer 4 MiB, I/O 4 MiB em cache; temporário removido em finally; score interno não padrão externo.
- DataStore: tema escuro true, intervalo 1500, URL vazia, trim, reset. GET manual, vazio NotConfigured, timeout 6s, sucesso 2xx, resposta até 300 caracteres, erro Error. Não instala APK.
- Relatório texto, copiar/compartilhar por ação explícita; links criador fixos. Não alterar sem autorização.

[`app/src/main/java/com/example/ui/KernelXViewModel.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/ui/KernelXViewModel.kt), [`app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/collector/SystemTelemetryRepository.kt), [`app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/preferences/KernelPreferencesRepository.kt), [`app/src/main/java/com/example/data/update/UpdateChecker.kt`](https://github.com/sistemacodigolucrativo/CL-Cleaner/blob/832e183c85e0d44ea134ed48e994c2e14d4fe1cc/app/src/main/java/com/example/data/update/UpdateChecker.kt).

[Prompt mestre](../1%20-%20LEIA-ME%20-%20PROMPT%20DE%20CONTINUA%C3%87%C3%83O.md)


## Regras vigentes após lote 02
Update somente HTTPS (URL sem esquema recebe https://); rejeita HTTP, credenciais, fragmentos e downgrade; limite de 5 redirecionamentos e 300 caracteres; sem mudança de propósito. Erros sanitizados; URL atual editada. Diagnóstico mantém limiares, cálculo e score; descrições informam dados indisponíveis e ausência de atestação. Backup continua habilitado. Aviso de privacidade interno não substitui política aprovada.
