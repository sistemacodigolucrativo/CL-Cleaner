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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.BatteryStd
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.model.SystemOverviewState
import com.example.data.model.DiagnosticStatus
import com.example.data.collector.systemThermalAssessment
import com.example.ui.components.CircularTelemetryGauge
import com.example.ui.components.KernelCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.LocalKernelXColors
import java.util.Locale

@Composable
fun BatteryScreen(
    state: SystemOverviewState,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val batt = state.battery
    val thermal = state.thermal

    val battColor = when {
        batt.levelPercent == null -> MaterialTheme.colorScheme.onSurfaceVariant
        batt.isCharging -> ext.cyberGreen
        batt.levelPercent <= 15 -> ext.crimsonCrit
        batt.levelPercent <= 30 -> ext.amberAlert
        else -> ext.cyanAccent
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
            item {
                KernelCard {
                    SectionHeader(
                        title = "Estado da Bateria",
                        icon = if (batt.isCharging) Icons.Rounded.BatteryChargingFull else Icons.Rounded.BatteryStd,
                        badgeText = batt.statusLabel.uppercase(Locale.ROOT),
                        badgeColor = battColor
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularTelemetryGauge(
                            progress = batt.levelPercent?.toFloat(),
                            title = if (batt.isCharging) "A CARREGAR" else "CARGA",
                            centerValueText = batt.levelPercent?.let { "$it%" } ?: "N/D",
                            subtitleText = batt.chargeSource,
                            size = 142.dp,
                            primaryColor = battColor,
                            secondaryColor = ext.electricBlue
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            TelemetrySpecRow("Percentagem", batt.levelPercent?.let { "$it%" })
                            TelemetrySpecRow("Estado", batt.statusLabel)
                            TelemetrySpecRow("Fonte de Energia", batt.chargeSource)
                            TelemetrySpecRow(
                                "Saúde informada pelo Android",
                                batt.healthLabel,
                                valueColor = if (batt.healthLabel == "Boa") ext.cyberGreen else null
                            )
                        }
                    }
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Parâmetros Eléctricos e Físicos",
                        icon = Icons.Rounded.Bolt
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow(
                        "Temperatura da Bateria",
                        batt.temperatureCelsius?.let { String.format(Locale.US, "%.1f °C", it) }
                    )
                    TelemetrySpecRow(
                        "Tensão (Voltagem)",
                        batt.voltageMv?.let {
                            String.format(Locale.US, "%d mV (%.2f V)", it, it / 1000f)
                        }
                    )
                    TelemetrySpecRow(
                        "Corrente Instantânea",
                        batt.currentNowUa?.let { ua ->
                            val ma = ua / 1000f
                            String.format(Locale.US, "%.0f mA", ma)
                        }
                    )
                    Text("Corrente positiva: entrada de carga; negativa: descarga. Saúde categórica não mede desgaste.",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    TelemetrySpecRow("Tecnologia", batt.technology)
                }
            }

            item {
                KernelCard {
                    SectionHeader(
                        title = "Sensores Térmicos do Dispositivo",
                        icon = Icons.Rounded.Thermostat,
                        badgeText = thermal.thermalStatusLabel.uppercase(Locale.ROOT),
                        badgeColor = when (systemThermalAssessment(thermal)) {
                            DiagnosticStatus.PASS -> ext.cyberGreen
                            DiagnosticStatus.WARNING -> ext.amberAlert
                            DiagnosticStatus.CRITICAL -> ext.crimsonCrit
                            DiagnosticStatus.UNAVAILABLE -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TelemetrySpecRow(
                        "Temperatura Principal",
                        thermal.deviceTempCelsius?.let { String.format(Locale.US, "%.1f °C", it) }
                    )
                    TelemetrySpecRow("Origem do Sensor", thermal.tempSource)
                    TelemetrySpecRow("Estado Térmico (OS)", thermal.thermalStatusLabel)
                    TelemetrySpecRow(
                        "Margem Térmica (Headroom)",
                        thermal.thermalHeadroom?.let { String.format(Locale.US, "%.2f", it) }
                    )
                }
            }

            if (thermal.zones.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Zonas Térmicas (/sys/class/thermal)",
                        badgeText = "${thermal.zones.size} sensores"
                    )
                }
                itemsIndexed(thermal.zones, key = { index, zone -> zone.id ?: "legacy-zone-$index" }) { _, zone ->
                    KernelCard {
                        TelemetrySpecRow(
                            label = zone.id?.let { "${zone.type} ($it)" } ?: zone.type,
                            value = String.format(Locale.US, "%.1f °C", zone.temperatureCelsius),
                            valueColor = ext.cyanAccent
                        )
                    }
                }
            } else {
                item {
                    KernelCard {
                        Text(
                            text = "Não há zonas térmicas atuais disponíveis; a fonte pode estar ausente, restrita ou expirada.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
