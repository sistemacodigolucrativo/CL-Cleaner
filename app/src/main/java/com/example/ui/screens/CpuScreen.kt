package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ShowChart
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.SystemOverviewState
import com.example.ui.components.CircularTelemetryGauge
import com.example.ui.components.KernelCard
import com.example.ui.components.LinearMetricBar
import com.example.ui.components.RealtimeLineChart
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import kotlin.math.roundToInt

@Composable
fun CpuScreen(
    state: SystemOverviewState,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val cpu = state.cpu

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
                        title = "Processador (CPU)",
                        icon = Icons.Rounded.DeveloperBoard,
                        badgeText = "${cpu.coreCount} NÚCLEOS"
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularTelemetryGauge(
                            progress = cpu.usagePercent,
                            title = "CARGA CPU",
                            centerValueText = cpu.usagePercent?.let { "${it.roundToInt()}%" } ?: "N/D",
                            subtitleText = cpu.architecture,
                            size = 136.dp,
                            primaryColor = ext.electricBlue,
                            secondaryColor = ext.cyanAccent
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            TelemetrySpecRow("Modelo", cpu.modelName)
                            TelemetrySpecRow("Hardware", cpu.hardware)
                            TelemetrySpecRow("Arquitetura", cpu.architecture)
                            TelemetrySpecRow("ABIs Suportadas", cpu.supportedAbis.joinToString(", ").ifBlank { "Não disponível" })
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Fonte da medição: ${cpu.usageSourceLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Histórico de utilização global da CPU",
                        icon = Icons.AutoMirrored.Rounded.ShowChart
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    RealtimeLineChart(
                        values = state.cpuHistory,
                        temporal = state.cpuSeries,
                        lineColor = ext.electricBlue,
                        secondaryColor = ext.cyanAccent,
                        emptyMessage = if (cpu.usageSourceLabel != "Kernel /proc/stat" || cpu.usagePercent == null) {
                            "Leitura de utilização global indisponível."
                        } else {
                            "A recolher amostras de utilização global..."
                        }
                    )
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Unidade Gráfica (GPU)",
                        icon = Icons.Rounded.Layers,
                        badgeText = if (cpu.gpu.available) "OPENGL ES" else "N/D",
                        badgeColor = if (cpu.gpu.available) ext.cyberGreen else ext.amberAlert
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow("Fabricante GPU", cpu.gpu.vendor)
                    TelemetrySpecRow("Renderizador GPU", cpu.gpu.renderer)
                    TelemetrySpecRow("Versão OpenGL", cpu.gpu.version)
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Frequência por Núcleo",
                        icon = Icons.Rounded.Speed
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    val anyFreqAvailable = cpu.cores.any { it.currentFreqKhz != null || it.maxFreqKhz != null }
                    if (!anyFreqAvailable) {
                        Text(
                            text = "As frequências em /sys/devices/system/cpu/ estão protegidas pelas políticas SELinux deste dispositivo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            items(cpu.cores, key = { it.coreIndex }) { core ->
                KernelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Núcleo #${core.coreIndex}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            StatusBadge(
                                text = if (core.isOnline) "ONLINE" else "OFFLINE",
                                color = if (core.isOnline) ext.cyberGreen else ext.amberAlert
                            )
                        }
                        Text(
                            text = core.currentFreqKhz?.let { "${it / 1000} MHz" } ?: "Não disponível",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = if (core.currentFreqKhz != null) ext.cyanAccent else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    val ratioPct = (core.utilizationRatio ?: 0f) * 100f
                    if (core.currentFreqKhz != null && core.maxFreqKhz != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearMetricBar(progressPercent = ratioPct, heightDp = 7)
                    }

                    if (core.minFreqKhz != null || core.maxFreqKhz != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Mín: ${core.minFreqKhz?.let { "${it / 1000} MHz" } ?: "N/D"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Máx: ${core.maxFreqKhz?.let { "${it / 1000} MHz" } ?: "N/D"}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
