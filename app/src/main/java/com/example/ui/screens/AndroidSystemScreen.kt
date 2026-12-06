package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.data.collector.SystemTelemetryRepository.Companion.formatUptime
import com.example.data.model.SystemOverviewState
import com.example.ui.components.KernelCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors

@Composable
fun AndroidSystemScreen(
    state: SystemOverviewState,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val sys = state.systemInfo
    val clipboard = LocalClipboardManager.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                KernelCard {
                    SectionHeader(
                        title = "Sistema Operativo Android",
                        icon = Icons.Rounded.Android,
                        badgeText = if (sys.apiLevel > 0) "API ${sys.apiLevel}" else "N/D"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TelemetrySpecRow("Versão do Android", sys.androidVersion, valueColor = ext.cyanAccent)
                    TelemetrySpecRow("Nível de API (SDK)", sys.apiLevel.takeIf { it > 0 }?.toString())
                    TelemetrySpecRow("Patch de Segurança", sys.securityPatch)
                    TelemetrySpecRow("Arquitetura do Sistema", sys.osArch)
                    TelemetrySpecRow("Máquina Virtual (Runtime)", sys.javaVmVersion)
                    TelemetrySpecRow("Tempo de Funcionamento", if (sys.apiLevel > 0) formatUptime(sys.uptimeMillis) else null)
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Dispositivo e Hardware",
                        icon = Icons.Rounded.PhoneAndroid
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TelemetrySpecRow("Fabricante", sys.manufacturer)
                    TelemetrySpecRow("Marca", sys.brand)
                    TelemetrySpecRow("Modelo", sys.model, valueColor = ext.cyanAccent)
                    TelemetrySpecRow("Dispositivo (Code)", sys.device)
                    TelemetrySpecRow("Produto", sys.product)
                    TelemetrySpecRow("Placa (Board)", sys.board)
                    TelemetrySpecRow("Hardware", sys.hardware)
                    TelemetrySpecRow("Bootloader", sys.bootloader)
                    if (sys.socManufacturer != null || sys.socModel != null) {
                        TelemetrySpecRow(
                            "SoC",
                            listOfNotNull(sys.socManufacturer, sys.socModel).joinToString(" ")
                        )
                    }
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Kernel Linux & Compilação",
                        icon = Icons.Rounded.Terminal
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TelemetrySpecRow("Versão do Kernel Linux", sys.kernelVersion, valueColor = ext.cyberGreen)
                    if (!sys.kernelFullString.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Assinatura /proc/version:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = sys.kernelFullString,
                            style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFontFamily),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Build Fingerprint:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = sys.fingerprint,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "ABIs Suportadas",
                        icon = Icons.Rounded.Memory
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow(
                        "Conjunto de Instruções",
                        state.cpu.supportedAbis.joinToString(", ").ifBlank { "Não disponível" }
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        val summary = buildString {
                            appendLine("CL-Cleaner — Informações do Sistema")
                            appendLine("Modelo: ${sys.manufacturer} ${sys.model} (${sys.device})")
                            appendLine("Android: ${sys.androidVersion} (API ${sys.apiLevel})")
                            appendLine("Kernel: ${sys.kernelVersion}")
                            appendLine("Arquitetura: ${sys.osArch}")
                            appendLine("Hardware: ${sys.hardware} / Board: ${sys.board}")
                            appendLine("Uptime: ${if (sys.apiLevel > 0) formatUptime(sys.uptimeMillis) else "Não disponível"}")
                        }
                        clipboard.setText(AnnotatedString(summary))
                        onShowMessage("Especificações do sistema copiadas.")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("btn_copy_system_info"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ext.electricBlue,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Copiar Informações do Sistema")
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
