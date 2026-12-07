package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.BatteryStd
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SdStorage
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.collector.SystemTelemetryRepository.Companion.formatBytes
import com.example.data.collector.SystemTelemetryRepository.Companion.formatUptime
import com.example.data.model.SystemHealthStatus
import com.example.data.model.SystemOverviewState
import com.example.data.model.DiagnosticStatus
import com.example.data.collector.systemThermalAssessment
import com.example.data.collector.batteryAssessment
import com.example.ui.components.CircularTelemetryGauge
import com.example.ui.components.KernelCard
import com.example.ui.components.LinearMetricBar
import com.example.ui.components.RealtimeLineChart
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun DashboardScreen(
    state: SystemOverviewState,
    isMonitoringPaused: Boolean,
    onNavigateToRam: () -> Unit,
    onNavigateToCpu: () -> Unit,
    onNavigateToStorage: () -> Unit,
    onNavigateToBattery: () -> Unit,
    onNavigateToSystem: () -> Unit,
    onNavigateToDiagnostics: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val statusColor = when (state.overallStatus) {
        SystemHealthStatus.OPTIMAL -> ext.cyberGreen
        SystemHealthStatus.WARNING -> ext.amberAlert
        SystemHealthStatus.CRITICAL -> ext.crimsonCrit
        SystemHealthStatus.NOT_EVALUATED, SystemHealthStatus.PARTIAL -> MaterialTheme.colorScheme.onSurfaceVariant
    }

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
            // System Health Hero Card
            item {
                KernelCard(
                    borderColor = statusColor.copy(alpha = 0.45f),
                    containerColor = ext.cardBackground
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ESTADO GERAL DO SISTEMA",
                                style = MaterialTheme.typography.labelSmall,
                                color = ext.cyanAccent
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${state.systemInfo.manufacturer} ${state.systemInfo.model}",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Android ${state.systemInfo.androidVersion} (API ${state.systemInfo.apiLevel}) • Kernel ${state.systemInfo.kernelVersion}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        StatusBadge(
                            text = state.overallStatus.label,
                            color = statusColor,
                            showDot = !isMonitoringPaused
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = state.overallSummary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(ext.cardElevated)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = "Tempo de funcionamento",
                                tint = ext.cyanAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Uptime do dispositivo",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = if (state.systemInfo.apiLevel > 0) formatUptime(state.systemInfo.uptimeMillis) else "N/D",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Dual Circular Gauges (RAM & CPU)
            item {
                KernelCard {
                    SectionHeader(
                        title = "Telemetria em Tempo Real",
                        icon = Icons.Rounded.DeveloperBoard,
                        badgeText = if (isMonitoringPaused) "PAUSADO" else "AO VIVO",
                        badgeColor = if (isMonitoringPaused) ext.amberAlert else ext.cyberGreen
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("dashboard_ram_gauge"),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularTelemetryGauge(
                                progress = state.ram.usagePercent.takeIf { state.ram.usageAvailable },
                                title = "MEMÓRIA RAM",
                                centerValueText = state.ram.usagePercent.takeIf { state.ram.usageAvailable }?.let { "${it.roundToInt()}%" } ?: "N/D",
                                subtitleText = if (state.ram.usageAvailable) "${formatBytes(state.ram.usedBytes)} / ${formatBytes(state.ram.totalBytes)}" else "Não disponível",
                                primaryColor = ext.cyanAccent,
                                secondaryColor = ext.electricBlue
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .testTag("dashboard_cpu_gauge"),
                            contentAlignment = Alignment.Center
                        ) {
                            val cpuPct = state.cpu.usagePercent
                            CircularTelemetryGauge(
                                progress = cpuPct,
                                title = "CPU GLOBAL",
                                centerValueText = cpuPct?.let { "${it.roundToInt()}%" } ?: "N/D",
                                subtitleText = state.cpu.modelName,
                                primaryColor = ext.electricBlue,
                                secondaryColor = ext.cyanAccent
                            )
                        }
                    }
                }
            }

            // Quick Subsystem Grid Cards (RAM & CPU)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DashboardMetricTile(
                        title = "Memória RAM",
                        primaryValue = state.ram.usagePercent.takeIf { state.ram.usageAvailable }?.let { "${it.roundToInt()}%" } ?: "N/D",
                        line1 = "Usada: ${if (state.ram.usageAvailable) formatBytes(state.ram.usedBytes) else "N/D"}",
                        line2 = "Disp. ao sistema: ${if (state.ram.usageAvailable) formatBytes(state.ram.availableBytes) else "N/D"}",
                        progressPercent = state.ram.usagePercent.takeIf { state.ram.usageAvailable },
                        icon = Icons.Rounded.Memory,
                        accent = ext.cyanAccent,
                        testTag = "dash_card_ram",
                        onClick = onNavigateToRam,
                        modifier = Modifier.weight(1f)
                    )
                    DashboardMetricTile(
                        title = "Processador",
                        primaryValue = state.cpu.usagePercent?.let { "${it.roundToInt()}%" } ?: "N/D",
                        line1 = "${state.cpu.coreCount} disp. ao app • ${state.cpu.supportedAbis.firstOrNull() ?: "ABI"}",
                        line2 = state.cpu.usageSourceLabel,
                        progressPercent = state.cpu.usagePercent,
                        icon = Icons.Rounded.DeveloperBoard,
                        accent = ext.electricBlue,
                        testTag = "dash_card_cpu",
                        onClick = onNavigateToCpu,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Temperature & Battery Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val tempC = state.thermal.deviceTempCelsius
                    val tempColor = when (systemThermalAssessment(state.thermal)) {
                        DiagnosticStatus.CRITICAL -> ext.crimsonCrit
                        DiagnosticStatus.WARNING -> ext.amberAlert
                        DiagnosticStatus.PASS -> ext.cyberGreen
                        DiagnosticStatus.UNAVAILABLE -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    DashboardMetricTile(
                        title = "Temperatura",
                        primaryValue = tempC?.let { String.format(Locale.US, "%.1f°C", it) } ?: "N/D",
                        line1 = "Estado: ${state.thermal.thermalStatusLabel}",
                        line2 = state.thermal.tempSource,
                        progressPercent = null,
                        icon = Icons.Rounded.Thermostat,
                        accent = tempColor,
                        testTag = "dash_card_thermal",
                        onClick = onNavigateToBattery,
                        modifier = Modifier.weight(1f)
                    )

                    val battPct = state.battery.levelPercent
                    DashboardMetricTile(
                        title = "Bateria",
                        primaryValue = battPct?.let { "$it%" } ?: "N/D",
                        line1 = "${state.battery.statusLabel} • ${state.battery.chargeSource}",
                        line2 = state.battery.temperatureCelsius?.let {
                            "Temp: ${String.format(Locale.US, "%.1f °C", it)}"
                        } ?: "Temp: Não disponível",
                        progressPercent = battPct?.toFloat(),
                        icon = if (state.battery.isCharging) Icons.Rounded.BatteryChargingFull else Icons.Rounded.BatteryStd,
                        accent = when (batteryAssessment(state.battery)) {
                            DiagnosticStatus.CRITICAL -> ext.crimsonCrit
                            DiagnosticStatus.WARNING -> ext.amberAlert
                            DiagnosticStatus.PASS -> ext.cyberGreen
                            DiagnosticStatus.UNAVAILABLE -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        testTag = "dash_card_battery",
                        onClick = onNavigateToBattery,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Storage Card
            item {
                KernelCard(
                    onClick = onNavigateToStorage,
                    modifier = Modifier.testTag("dash_card_storage")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.SdStorage,
                                contentDescription = null,
                                tint = ext.cyanAccent,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Armazenamento Interno",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = state.storage.internalUsedPercent.takeIf { state.storage.usageAvailable }?.let { "${it.roundToInt()}%" } ?: "N/D",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = ext.cyanAccent
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForwardIos,
                                contentDescription = "Ver armazenamento",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearMetricBar(progressPercent = state.storage.internalUsedPercent.takeIf { state.storage.usageAvailable }, heightDp = 10)
                    val reading = state.storage.internalReading as? com.example.data.model.MetricReading.Available<*>
                    if (reading?.fromCache == true && state.storage.usageAvailable) {
                        Text("Leitura em cache", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Utilizado: ${if (state.storage.usageAvailable) formatBytes(state.storage.internalUsedBytes) else "N/D"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Disponível: ${if (state.storage.usageAvailable) formatBytes(state.storage.internalAvailableBytes) else "N/D"}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = JetBrainsMonoFontFamily
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Live RAM History Preview
            item {
                KernelCard(onClick = onNavigateToRam) {
                    SectionHeader(
                        title = "Histórico de Consumo RAM",
                        icon = Icons.Rounded.Memory,
                        badgeText = "${state.ramHistory.size} amostras"
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    RealtimeLineChart(
                        values = state.ramHistory,
                        temporal = state.ramSeries,
                        lineColor = ext.cyanAccent,
                        secondaryColor = ext.electricBlue
                    )
                }
            }

            // Quick Actions: System Info & Diagnostics
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onNavigateToDiagnostics,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("dash_btn_diagnostics"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.electricBlue,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Build,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Diagnóstico", maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }

                    Button(
                        onClick = onNavigateToSystem,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("dash_btn_system"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.cardElevated,
                            contentColor = ext.cyanAccent
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Android,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sistema", maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun DashboardMetricTile(
    title: String,
    primaryValue: String,
    line1: String,
    line2: String,
    progressPercent: Float?,
    icon: ImageVector,
    accent: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconBrush = remember(accent) {
        Brush.linearGradient(
            listOf(accent.copy(alpha = 0.22f), accent.copy(alpha = 0.08f))
        )
    }
    KernelCard(
        onClick = onClick,
        modifier = modifier.testTag(testTag)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconBrush),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = primaryValue,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold
                ),
                color = if (progressPercent == null) MaterialTheme.colorScheme.onSurfaceVariant else accent
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(6.dp))
        LinearMetricBar(progressPercent = progressPercent, heightDp = 6, accentColor = accent)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = line1,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = line2,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
