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
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.collector.SystemTelemetryRepository.Companion.formatBytes
import com.example.data.model.SystemOverviewState
import com.example.ui.components.CircularTelemetryGauge
import com.example.ui.components.KernelCard
import com.example.ui.components.LinearMetricBar
import com.example.ui.components.RealtimeLineChart
import com.example.ui.components.SectionHeader
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import kotlin.math.roundToInt

@Composable
fun RamScreen(
    state: SystemOverviewState,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val ram = state.ram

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
                        title = "Análise da Memória RAM",
                        icon = Icons.Rounded.Memory,
                        badgeText = if (ram.lowMemory) "MEMÓRIA BAIXA" else "ESTÁVEL",
                        badgeColor = if (ram.lowMemory) ext.crimsonCrit else ext.cyberGreen
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularTelemetryGauge(
                            progress = ram.usagePercent,
                            title = "OCUPAÇÃO",
                            centerValueText = "${ram.usagePercent.roundToInt()}%",
                            subtitleText = formatBytes(ram.totalBytes),
                            size = 136.dp
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            TelemetrySpecRow("RAM Total", formatBytes(ram.totalBytes))
                            TelemetrySpecRow("RAM Utilizada", formatBytes(ram.usedBytes), valueColor = ext.cyanAccent)
                            TelemetrySpecRow("RAM Disponível", formatBytes(ram.availableBytes), valueColor = ext.cyberGreen)
                            TelemetrySpecRow("Limiar Crítico", formatBytes(ram.thresholdBytes))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    LinearMetricBar(progressPercent = ram.usagePercent, heightDp = 10)
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Histórico de Consumo",
                        icon = Icons.AutoMirrored.Rounded.ShowChart,
                        badgeText = "${state.ramHistory.size} pts"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    RealtimeLineChart(
                        values = state.ramHistory,
                        lineColor = ext.cyanAccent,
                        secondaryColor = ext.electricBlue
                    )
                }
            }

            item {
                KernelCard {
                    SectionHeader(title = "Detalhes do Kernel (/proc/meminfo)")
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow(
                        "Memória em Cache",
                        ram.cachedBytes?.let { formatBytes(it) } ?: "Não disponível"
                    )
                    TelemetrySpecRow(
                        "Buffers de I/O",
                        ram.buffersBytes?.let { formatBytes(it) } ?: "Não disponível"
                    )
                    TelemetrySpecRow(
                        "Memória Livre Pura",
                        ram.memInfoDetails["MemFree"]?.let { formatBytes(it) } ?: "Não disponível"
                    )
                    TelemetrySpecRow(
                        "Swap / ZRAM Total",
                        ram.swapTotalBytes?.let { formatBytes(it) } ?: "Não disponível"
                    )
                    TelemetrySpecRow(
                        "Swap / ZRAM Livre",
                        ram.swapFreeBytes?.let { formatBytes(it) } ?: "Não disponível"
                    )
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Aplicações / Processos Acessíveis",
                        icon = Icons.Rounded.Apps,
                        badgeText = "${ram.activeProcesses.size}"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = ram.processVisibilityNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (ram.activeProcesses.isNotEmpty()) {
                items(ram.activeProcesses, key = { "${it.pid}_${it.processName}" }) { proc ->
                    KernelCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = proc.processName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "PID ${proc.pid} • ${proc.importanceLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = proc.totalPssKb?.let { formatBytes(it * 1024L) } ?: "N/D",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ext.cyanAccent
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.height(1.dp),
                            color = ext.cardBorder.copy(alpha = 0.25f)
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
