package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.data.support.LocalErrorReport
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.model.AppPreferences
import com.example.data.model.UpdateCheckResult
import com.example.data.update.UpdateChecker
import com.example.data.preferences.PreferenceBackup
import com.example.ui.BackupUiState
import com.example.ui.components.KernelCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.LocalKernelXColors
import java.net.URI

@Composable
fun SettingsScreen(
    preferences: AppPreferences,
    updateCheckResult: UpdateCheckResult,
    onToggleDarkMode: (Boolean) -> Unit,
    onSelectSamplingInterval: (Long) -> Unit,
    onSaveUpdateServiceUrl: (String) -> Unit,
    onCheckUpdates: (String) -> Unit,
    onClearPreferences: () -> Unit,
    onNavigateToCreator: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
    privacyPolicyUrl: String = BuildConfig.PRIVACY_POLICY_URL,
    backupState: BackupUiState = BackupUiState.Idle,
    onExportBackup: (Uri) -> Unit = {},
    onInspectBackup: (Uri) -> Unit = {},
    onConfirmBackup: () -> Unit = {},
    onCancelBackup: () -> Unit = {}
) {
    val ext = LocalKernelXColors.current
    val uriHandler = LocalUriHandler.current
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val errorReport = remember(context) { LocalErrorReport(context) }
    var reportPreview by remember { mutableStateOf<String?>(null) }
    val exportPicker = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) onExportBackup(uri)
    }
    val importPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) onInspectBackup(uri)
    }
    val configuredPolicyUrl = remember(privacyPolicyUrl) {
        runCatching {
            URI(privacyPolicyUrl).takeIf {
                it.scheme.equals("https", ignoreCase = true) && !it.host.isNullOrBlank() &&
                    it.userInfo == null && it.fragment == null
            }?.toASCIIString()
        }.getOrNull()
    }
    var showClearConfirm by remember { mutableStateOf(false) }
    var showPrivacyInfo by remember { mutableStateOf(false) }
    var updateUrlDraft by remember(preferences.updateServiceUrl) {
        mutableStateOf(preferences.updateServiceUrl)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize()
                .testTag("settings_lazy_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Theme Toggle
            item {
                KernelCard {
                    SectionHeader(
                        title = "Aparência",
                        icon = Icons.Rounded.DarkMode
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Tema Escuro (Dark Mode)",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = "Interface futurista preta com detalhes em azul elétrico e ciano.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Switch(
                            checked = preferences.darkModeEnabled,
                            onCheckedChange = onToggleDarkMode,
                            modifier = Modifier.testTag("switch_dark_mode")
                        )
                    }
                }
            }

            // Telemetry Sampling Interval
            item {
                KernelCard {
                    SectionHeader(
                        title = "Frequência de Atualização",
                        icon = Icons.Rounded.Timer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Intervalo de recolha automática dos sensores e contadores do sistema:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(1000L to "1.0s", 1500L to "1.5s", 3000L to "3.0s").forEach { (ms, label) ->
                            FilterChip(
                                selected = preferences.samplingIntervalMs == ms,
                                onClick = { onSelectSamplingInterval(ms) },
                                label = { Text(label) },
                                modifier = Modifier.testTag("chip_interval_${ms}")
                            )
                        }
                    }
                }
            }

            // Update Service Check
            item {
                KernelCard {
                    SectionHeader(
                        title = "Verificar Atualizações",
                        icon = Icons.Rounded.SystemUpdate
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Configure um endereço HTTPS opcional para consultar o serviço de atualização. Não inclua senhas, tokens ou dados pessoais na URL.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = updateUrlDraft,
                        onValueChange = { updateUrlDraft = it },
                        label = { Text("URL do Serviço de Atualização (opcional)") },
                        placeholder = { Text("https://...") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("input_update_url")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                val candidate = updateUrlDraft.trim()
                                if (candidate.isEmpty() || runCatching {
                                        UpdateChecker.normalizeHttpsUrl(candidate)
                                    }.isSuccess) {
                                    onSaveUpdateServiceUrl(candidate)
                                } else {
                                    onShowMessage("Informe uma URL HTTPS válida, sem credenciais ou fragmentos.")
                                }
                            },
                            enabled = updateCheckResult !is UpdateCheckResult.Checking,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_save_update_url"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Guardar URL")
                        }
                        Button(
                            onClick = {
                                onCheckUpdates(updateUrlDraft)
                            },
                            enabled = updateCheckResult !is UpdateCheckResult.Checking,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_check_updates"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ext.electricBlue,
                                contentColor = Color.White
                            )
                        ) {
                            if (updateCheckResult is UpdateCheckResult.Checking) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = Color.White
                                )
                            } else {
                                Text("Verificar")
                            }
                        }
                    }

                    val statusMsg = when (updateCheckResult) {
                        UpdateCheckResult.Idle -> null
                        UpdateCheckResult.Checking -> "A contactar serviço de atualização..."
                        UpdateCheckResult.NotConfigured -> "Nenhum serviço de atualização configurado."
                        is UpdateCheckResult.Available -> "Resposta (HTTP ${updateCheckResult.statusCode}): ${updateCheckResult.message}"
                        is UpdateCheckResult.Error -> "Erro: ${updateCheckResult.reason}"
                    }
                    if (statusMsg != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = statusMsg,
                            style = MaterialTheme.typography.bodySmall,
                            color = when (updateCheckResult) {
                                is UpdateCheckResult.Available -> ext.cyberGreen
                                is UpdateCheckResult.Error -> ext.crimsonCrit
                                UpdateCheckResult.NotConfigured -> ext.amberAlert
                                else -> ext.cyanAccent
                            }
                        )
                    }
                }
            }

            // App & Developer Info
            item {
                KernelCard {
                    SectionHeader(
                        title = "Sobre a Aplicação",
                        icon = Icons.Rounded.Info
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow("Aplicação", "CL-Cleaner — Android System Monitor")
                    TelemetrySpecRow("Versão", BuildConfig.VERSION_NAME, valueColor = ext.cyanAccent)
                    TelemetrySpecRow("Build Code", "${BuildConfig.VERSION_CODE}")
                    TelemetrySpecRow("Pacote", BuildConfig.APPLICATION_ID)
                    TelemetrySpecRow("Responsável técnico", "Marcelo R. Souza")
                    TelemetrySpecRow("Contato oficial", "sistemacodigolucrativo@gmail.com")
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onNavigateToCreator,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("btn_settings_open_creator"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Rounded.Person, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Abrir Creator Dashboard")
                    }
                }
            }

            // Informações de privacidade; não substituem a política oficial aprovada.
            item {
                KernelCard {
                    SectionHeader(title = "Privacidade e dados", icon = Icons.Rounded.Info)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Consulte como os recursos de monitoramento, relatórios e atualização utilizam informações do dispositivo.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = { showPrivacyInfo = true },
                        modifier = Modifier.fillMaxWidth().testTag("btn_privacy_information"),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Informações de privacidade") }
                    if (configuredPolicyUrl != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = {
                                try {
                                    uriHandler.openUri(configuredPolicyUrl)
                                } catch (_: Exception) {
                                    onShowMessage("Não foi possível abrir a política de privacidade.")
                                }
                            },
                            modifier = Modifier.fillMaxWidth().testTag("btn_privacy_policy"),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Política de privacidade") }
                    }
                }
            }

            // Relatório local; o usuário revisa e envia no próprio aplicativo de e-mail.
            item {
                KernelCard {
                    SectionHeader(title = "Relatório de erro", icon = Icons.Rounded.Info)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Consulte o último erro registrado no dispositivo. Nenhum relatório é enviado automaticamente.")
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { reportPreview = LocalErrorReport.draftBody(errorReport.read()) },
                        modifier = Modifier.fillMaxWidth().testTag("btn_error_report")
                    ) { Text("Enviar relatório de erro") }
                    TextButton(
                        onClick = { onShowMessage(if (errorReport.clear()) "Registro local apagado." else "Não foi possível apagar o registro.") },
                        modifier = Modifier.testTag("btn_clear_error_report")
                    ) { Text("Apagar registro local") }
                }
            }

            item {
                KernelCard {
                    SectionHeader(title = "Backup e restauração", icon = Icons.Rounded.Info)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Salve suas preferências em um arquivo escolhido por você. O backup é manual e contém tema, intervalo e URL de atualização; não inclui diagnósticos nem registros de erro.")
                    Text("O arquivo JSON não é criptografado pelo aplicativo. Não inclua senhas, tokens ou dados pessoais na URL. Guarde o arquivo em um local de confiança.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = {
                            try { exportPicker.launch(PreferenceBackup.FILE_NAME) }
                            catch (_: Exception) { onShowMessage("Não foi possível abrir o seletor de arquivos.") }
                        },
                        enabled = backupState == BackupUiState.Idle,
                        modifier = Modifier.fillMaxWidth().testTag("btn_export_backup")
                    ) { Text("Exportar backup") }
                    OutlinedButton(
                        onClick = {
                            try { importPicker.launch(arrayOf("*/*")) }
                            catch (_: Exception) { onShowMessage("Não foi possível abrir o seletor de arquivos.") }
                        },
                        enabled = backupState == BackupUiState.Idle,
                        modifier = Modifier.fillMaxWidth().testTag("btn_import_backup")
                    ) { Text("Importar backup") }
                    if (backupState == BackupUiState.Busy) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                }
            }

            // Clear Local Preferences
            item {
                KernelCard(borderColor = ext.crimsonCrit.copy(alpha = 0.45f)) {
                    SectionHeader(
                        title = "Preferências Locais",
                        icon = Icons.Rounded.DeleteForever,
                        badgeText = "DATASTORE",
                        badgeColor = ext.crimsonCrit
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Repõe o tema, o intervalo de monitorização e o endereço do serviço de atualizações.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = { showClearConfirm = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("btn_clear_preferences"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = ext.crimsonCrit)
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Limpar Preferências Locais")
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }

    reportPreview?.let { body ->
        AlertDialog(
            onDismissRequest = { reportPreview = null },
            title = { Text("Revisar relatório de erro") },
            text = {
                Column(modifier = Modifier.heightIn(max = 320.dp).verticalScroll(rememberScrollState())) {
                    Text("Revise o conteúdo antes de abrir o e-mail. Você poderá editar ou cancelar a mensagem.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(body, style = MaterialTheme.typography.bodySmall)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    try {
                        context.startActivity(LocalErrorReport.emailIntent(body))
                        reportPreview = null
                    } catch (_: Exception) {
                        clipboard.setText(AnnotatedString(body))
                        onShowMessage("Não foi possível abrir o e-mail. Relatório copiado; envie para ${LocalErrorReport.SUPPORT_EMAIL}.")
                        reportPreview = null
                    }
                }, modifier = Modifier.testTag("btn_open_error_email")) { Text("Abrir e-mail") }
            },
            dismissButton = { TextButton(onClick = { reportPreview = null }) { Text("Cancelar") } }
        )
    }

    (backupState as? BackupUiState.Preview)?.let { preview ->
        AlertDialog(
            onDismissRequest = onCancelBackup,
            title = { Text("Restaurar backup?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("As três preferências atuais serão substituídas após sua confirmação.")
                    Text("Tema: " + if (preview.preferences.darkModeEnabled) "Escuro" else "Claro")
                    Text("Intervalo: " + preview.preferences.samplingIntervalMs / 1000.0 + " s")
                    Text("URL de atualização: " + if (preview.preferences.updateServiceUrl.isBlank()) "Não configurada" else "Configurada no arquivo")
                    Text("A importação não consulta a URL nem envia relatórios.")
                }
            },
            confirmButton = {
                TextButton(onClick = onConfirmBackup, modifier = Modifier.testTag("btn_confirm_backup")) { Text("Restaurar") }
            },
            dismissButton = {
                TextButton(onClick = onCancelBackup, modifier = Modifier.testTag("btn_cancel_backup")) { Text("Cancelar") }
            }
        )
    }

    if (showPrivacyInfo) {
        AlertDialog(
            onDismissRequest = { showPrivacyInfo = false },
            title = { Text("Privacidade e dados") },
            text = {
                Text("O monitoramento e os diagnósticos utilizam informações do dispositivo. Você pode copiar ou compartilhar relatórios por sua própria ação. O serviço de atualização opcional consulta a URL HTTPS que você configurar; o servidor pode receber dados técnicos da conexão. Tema, intervalo e URL são armazenados localmente. O backup é manual: você escolhe o destino do arquivo e pode importar suas preferências após confirmação. O arquivo não é criptografado pelo aplicativo. O backup automático do aplicativo está desativado. Você pode apagar as preferências na seção Preferências Locais. O último registro técnico de erro fica apenas no dispositivo, fora do backup, e pode ser apagado ou encaminhado por e-mail por sua ação.")
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyInfo = false }) { Text("Fechar") }
            }
        )
    }

    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = { showClearConfirm = false },
            title = { Text("Limpar preferências locais?") },
            text = {
                Text("Todas as configurações locais (tema, intervalo de monitorização e URL de atualização) serão repostas para os valores iniciais.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        onClearPreferences()
                        showClearConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ext.crimsonCrit,
                        contentColor = Color.White
                    )
                ) {
                    Text("Limpar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirm = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}
