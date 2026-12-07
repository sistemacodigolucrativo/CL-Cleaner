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
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.SdStorage
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.collector.SystemTelemetryRepository.Companion.formatBytes
import com.example.data.model.SystemOverviewState
import com.example.ui.components.KernelCard
import com.example.ui.components.LinearMetricBar
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.components.StorageDonutChart
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import kotlin.math.roundToInt

@Composable
fun StorageScreen(
    state: SystemOverviewState,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val storage = state.storage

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
                        title = "Armazenamento Interno (/data)",
                        icon = Icons.Rounded.SdStorage,
                        badgeText = storage.internalUsedPercent.takeIf { storage.usageAvailable }?.let { "${it.roundToInt()}% OCUPADO" } ?: "N/D"
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StorageDonutChart(
                            usedPercent = storage.internalUsedPercent.takeIf { storage.usageAvailable },
                            centerLabel = "UTILIZADO",
                            size = 148.dp
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            TelemetrySpecRow("Capacidade Total", storage.internalTotalBytes.takeIf { storage.usageAvailable }?.let { formatBytes(it) })
                            TelemetrySpecRow("Espaço Utilizado", storage.internalUsedBytes.takeIf { storage.usageAvailable }?.let { formatBytes(it) }, valueColor = ext.cyanAccent)
                            TelemetrySpecRow("Espaço Disponível ao App", storage.internalAvailableBytes.takeIf { storage.usageAvailable }?.let { formatBytes(it) }, valueColor = ext.cyberGreen)
                            TelemetrySpecRow("Livre total", storage.internalFreeBytes?.let { formatBytes(it) })
                            TelemetrySpecRow("Livre reservado", storage.internalReservedFreeBytes?.let { formatBytes(it) })
                            TelemetrySpecRow("Ocupação", storage.internalUsedPercent.takeIf { storage.usageAvailable }?.let { String.format(java.util.Locale.US, "%.1f%%", it) })
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    LinearMetricBar(progressPercent = storage.internalUsedPercent.takeIf { storage.usageAvailable }, heightDp = 10)
                    val reading = storage.internalReading as? com.example.data.model.MetricReading.Available<*>
                    if (reading?.fromCache == true && storage.usageAvailable) {
                        Text("Leitura em cache", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                SectionHeader(
                    title = "Partições e Volumes Detetados",
                    icon = Icons.Rounded.FolderOpen,
                    badgeText = "${storage.volumes.size}"
                )
            }

            items(storage.volumes, key = { it.path + it.name }) { vol ->
                KernelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = vol.name,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        StatusBadge(
                            text = if (vol.isPrimary) "PRINCIPAL" else "${vol.usedPercent.roundToInt()}%",
                            color = if (vol.usedPercent >= 90f) ext.crimsonCrit else ext.cyanAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (vol.usageReading?.fromCache == true) "${vol.path} • Cache" else vol.path,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearMetricBar(progressPercent = vol.usedPercent, heightDp = 8)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Usado: ${formatBytes(vol.usedBytes)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Disponível ao app: ${formatBytes(vol.availableBytes)}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    TelemetrySpecRow("Total do filesystem", formatBytes(vol.totalBytes))
                    TelemetrySpecRow("Livre total", vol.freeBytes?.let { formatBytes(it) })
                    TelemetrySpecRow("Livre reservado", vol.reservedFreeBytes?.let { formatBytes(it) })
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
