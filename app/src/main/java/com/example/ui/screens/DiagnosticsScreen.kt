package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SdStorage
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DiagnosticStatus
import com.example.data.model.SystemOverviewState
import com.example.ui.BenchmarkUiState
import com.example.ui.DiagnosticUiState
import com.example.ui.components.KernelCard
import com.example.ui.components.LinearMetricBar
import com.example.ui.components.RealtimeLineChart
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatusBadge
import com.example.ui.components.TelemetrySpecRow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DiagnosticsScreen(
    state: SystemOverviewState,
    diagnosticState: DiagnosticUiState,
    benchmarkState: BenchmarkUiState,
    isMonitoringPaused: Boolean,
    onRunDiagnostics: () -> Unit,
    onRunBenchmark: () -> Unit,
    onToggleMonitoring: () -> Unit,
    onNavigateToRam: () -> Unit,
    onNavigateToCpu: () -> Unit,
    onNavigateToStorage: () -> Unit,
    onBuildReport: () -> String,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 920.dp)
                .fillMaxSize()
                .testTag("diagnostics_lazy_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. General Diagnostic Runner
            item {
                KernelCard {
                    SectionHeader(
                        title = "Diagnóstico Geral do Sistema",
                        icon = Icons.Rounded.Build,
                        badgeText = when (diagnosticState) {
                            is DiagnosticUiState.Completed -> "${diagnosticState.report.healthScorePercent}/100"
                            is DiagnosticUiState.Running -> "A ANALISAR"
                            DiagnosticUiState.Idle -> "PRONTO"
                            DiagnosticUiState.Error -> "ERRO"
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Verifica memória RAM, carga de processamento, espaço interno, condições térmicas, bateria, GPU e informações da plataforma. A pontuação é um indicador local baseado nas métricas disponíveis; não verifica malware, root ou a integridade de segurança do Android.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (diagnosticState is DiagnosticUiState.Completed) {
                        Spacer(modifier = Modifier.height(8.dp))
                        TelemetrySpecRow("Último diagnóstico", formatExecutionTime(diagnosticState.report.timestampMillis))
                        Text("Resultado da última execução; não é uma avaliação em tempo real.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (diagnosticState is DiagnosticUiState.Error) Text("Não foi possível concluir. Consulte Definições → Relatório de erro.")
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onRunDiagnostics,
                        enabled = diagnosticState !is DiagnosticUiState.Running,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("btn_run_diagnostics"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.cyanAccent,
                            contentColor = Color(0xFF04070E)
                        )
                    ) {
                        if (diagnosticState is DiagnosticUiState.Running) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = Color(0xFF04070E)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("A executar diagnóstico...", fontWeight = FontWeight.Bold)
                        } else {
                            Icon(Icons.Rounded.Build, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Executar Diagnóstico Geral", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            if (diagnosticState is DiagnosticUiState.Completed) {
                items(diagnosticState.report.checks, key = { it.id }) { check ->
                    val statusColor = when (check.status) {
                        DiagnosticStatus.PASS -> ext.cyberGreen
                        DiagnosticStatus.WARNING -> ext.amberAlert
                        DiagnosticStatus.CRITICAL -> ext.crimsonCrit
                        DiagnosticStatus.UNAVAILABLE -> MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    val statusIcon = when (check.status) {
                        DiagnosticStatus.PASS -> Icons.Rounded.CheckCircle
                        DiagnosticStatus.WARNING -> Icons.Rounded.WarningAmber
                        DiagnosticStatus.CRITICAL -> Icons.Rounded.ErrorOutline
                        DiagnosticStatus.UNAVAILABLE -> Icons.AutoMirrored.Rounded.HelpOutline
                    }
                    KernelCard(borderColor = statusColor.copy(alpha = 0.45f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = statusIcon,
                                    contentDescription = check.status.name,
                                    tint = statusColor,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = check.category.uppercase(Locale.ROOT),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = statusColor
                                    )
                                    Text(
                                        text = check.title,
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                }
                            }
                            Text(
                                text = check.measuredValue,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = statusColor
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = check.detail,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // 2. Real Performance Benchmark
            item {
                KernelCard {
                    SectionHeader(
                        title = "Teste de Desempenho (Benchmark)",
                        icon = Icons.Rounded.Speed,
                        badgeText = when (benchmarkState) {
                            is BenchmarkUiState.Completed -> "${benchmarkState.result.totalScore} PTS"
                            is BenchmarkUiState.Running -> "EM CURSO"
                            BenchmarkUiState.Idle -> "REAL I/O + CPU"
                            BenchmarkUiState.Error -> "ERRO"
                        },
                        badgeColor = ext.electricBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Executa cálculos reais multi-core (SHA-256 + números primos), largura de banda de memória e leitura/escrita sequencial na cache interna.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (benchmarkState is BenchmarkUiState.Error) Text("Não foi possível concluir. Consulte Definições → Relatório de erro.")
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onRunBenchmark,
                        enabled = benchmarkState !is BenchmarkUiState.Running,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("btn_run_benchmark"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ext.electricBlue,
                            contentColor = Color.White
                        )
                    ) {
                        if (benchmarkState is BenchmarkUiState.Running) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("A medir desempenho real...")
                        } else {
                            Icon(Icons.Rounded.Speed, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Iniciar Teste de Desempenho")
                        }
                    }

                    if (benchmarkState is BenchmarkUiState.Completed) {
                        val res = benchmarkState.result
                        Spacer(modifier = Modifier.height(14.dp))
                        TelemetrySpecRow("Último benchmark", formatExecutionTime(res.executedAtMillis))
                        Text("Resultado da última execução; não é uma leitura em tempo real.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        TelemetrySpecRow("Score Global", "${res.totalScore} pts", valueColor = ext.cyanAccent)
                        TelemetrySpecRow("CPU Multi-Core", "${res.cpuScore} pts (${res.cpuDurationMs} ms)")
                        TelemetrySpecRow("Operações CPU", "${res.cpuOpsPerSecond} ops/s")
                        TelemetrySpecRow(
                            "Largura de Banda RAM",
                            String.format(Locale.US, "%.1f MB/s", res.memoryBandwidthMbPerSec)
                        )
                        TelemetrySpecRow(
                            "Escrita Armazenamento",
                            String.format(Locale.US, "%.1f MB/s", res.storageWriteMbPerSec)
                        )
                        TelemetrySpecRow(
                            "Leitura Armazenamento",
                            String.format(Locale.US, "%.1f MB/s", res.storageReadMbPerSec)
                        )
                    }
                }
            }

            // 3. Real-time Monitor & Subsystems Quick Checks
            item {
                KernelCard {
                    SectionHeader(
                        title = "Monitorização em Tempo Real",
                        badgeText = if (isMonitoringPaused) "PAUSADA" else "ATIVA",
                        badgeColor = if (isMonitoringPaused) ext.amberAlert else ext.cyberGreen
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    RealtimeLineChart(
                        values = state.ramHistory,
                        temporal = state.ramSeries,
                        lineColor = ext.cyanAccent,
                        secondaryColor = ext.electricBlue
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onToggleMonitoring,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("btn_toggle_realtime"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = if (isMonitoringPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isMonitoringPaused) "Retomar Monitorização" else "Pausar Monitorização")
                    }
                }
            }

            // 4. Individual Subsystem Audits (RAM, CPU, Storage)
            item {
                KernelCard {
                    SectionHeader(title = "Análises Dedicadas")
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onNavigateToRam,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("diag_btn_ram"),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(Icons.Rounded.Memory, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("RAM", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        OutlinedButton(
                            onClick = onNavigateToCpu,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("diag_btn_cpu"),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(Icons.Rounded.DeveloperBoard, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("CPU", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        OutlinedButton(
                            onClick = onNavigateToStorage,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("diag_btn_storage"),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(Icons.Rounded.SdStorage, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Disco", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }

            // 5. Device Reports (Copy & Share)
            item {
                KernelCard {
                    SectionHeader(title = "Relatórios do Dispositivo")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Exporte um relatório técnico completo com todos os dados reais recolhidos pelo CL-Cleaner.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LinearMetricBar(
                        progressPercent = (diagnosticState as? DiagnosticUiState.Completed)?.report?.healthScorePercent?.toFloat(),
                        heightDp = 6
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                val report = onBuildReport()
                                clipboard.setText(AnnotatedString(report))
                                onShowMessage("Relatório técnico copiado para a área de transferência.")
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_copy_report"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Copiar", maxLines = 1)
                        }
                        Button(
                            onClick = {
                                val report = onBuildReport()
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "Relatório CL-Cleaner")
                                    putExtra(Intent.EXTRA_TEXT, report)
                                }
                                context.startActivity(Intent.createChooser(intent, "Partilhar Relatório CL-Cleaner"))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_share_report"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ext.electricBlue,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Partilhar", maxLines = 1)
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

private fun formatExecutionTime(timeMillis: Long): String =
    if (timeMillis > 0L) SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(Date(timeMillis))
    else "Não disponível"
