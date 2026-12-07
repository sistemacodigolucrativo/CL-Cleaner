package com.example.data.model

import androidx.compose.runtime.Immutable

enum class TelemetrySubsystem { RAM, CPU, STORAGE, BATTERY, THERMAL, SYSTEM }

enum class TelemetryScope {
    OVERVIEW,
    RAM,
    CPU,
    STORAGE,
    BATTERY,
    DIAGNOSTICS,
    STATIC
}

@Immutable
data class ProcessRamInfo(
    val processName: String,
    val pid: Int,
    val totalPssKb: Int?,
    val importanceLabel: String
)

@Immutable
data class RamSnapshot(
    val totalBytes: Long = 0L,
    val availableBytes: Long = 0L,
    val usedBytes: Long = 0L,
    val usagePercent: Float = 0f,
    val lowMemory: Boolean = false,
    val thresholdBytes: Long = 0L,
    val memInfoDetails: Map<String, Long> = emptyMap(),
    val swapTotalBytes: Long? = null,
    val swapFreeBytes: Long? = null,
    val cachedBytes: Long? = null,
    val buffersBytes: Long? = null,
    val activeProcesses: List<ProcessRamInfo> = emptyList(),
    val processVisibilityNote: String = "",
    // Transitional flag: a complete, validated pair from one source was collected.
    val usageAvailable: Boolean = false,
    val usageSource: MetricSource? = null
)

@Immutable
data class CpuCoreInfo(
    val coreIndex: Int,
    val currentFreqKhz: Long?,
    val minFreqKhz: Long?,
    val maxFreqKhz: Long?,
    val isOnline: Boolean,
    val onlineKnown: Boolean = true
) {
    val utilizationRatio: Float?
        get() {
            val cur = currentFreqKhz ?: return null
            val max = maxFreqKhz ?: return null
            val min = minFreqKhz ?: return null
            if (min < 0L || max <= min || cur !in min..max) return null
            return ((cur - min).toDouble() / (max - min).toDouble()).toFloat()
        }
}

@Immutable
data class GpuInfo(
    val vendor: String? = null,
    val renderer: String? = null,
    val version: String? = null,
    val available: Boolean = false,
    val rendererEvidenceLabel: String = "Não disponível"
)

@Immutable
data class CpuSnapshot(
    val modelName: String = "Não disponível",
    val hardware: String = "Não disponível",
    val architecture: String = "Não disponível",
    val supportedAbis: List<String> = emptyList(),
    val coreCount: Int = Runtime.getRuntime().availableProcessors(),
    val usagePercent: Float? = null,
    val usageSourceLabel: String = "A recolher...",
    val cores: List<CpuCoreInfo> = emptyList(),
    val gpu: GpuInfo = GpuInfo(),
    val globalUsageReading: MetricReading<Float>? = null,
    val loadAverageOne: MetricReading<Double>? = null,
    val loadAverageFive: MetricReading<Double>? = null,
    val loadAverageFifteen: MetricReading<Double>? = null,
    val processUsageReading: MetricReading<Float>? = null,
    val processWindowMs: Long? = null,
    val processProcessorCount: Int? = null,
    val topologySourceLabel: String = "Não disponível"
)

@Immutable
data class StorageVolumeInfo(
    val name: String,
    val path: String,
    val totalBytes: Long,
    val usedBytes: Long,
    val availableBytes: Long,
    val usedPercent: Float,
    val isPrimary: Boolean,
    // Original sample time and cache provenance; null only for legacy/test snapshots.
    val usageReading: MetricReading.Available<Float>? = null,
    val freeBytes: Long? = null,
    val reservedFreeBytes: Long? = null,
    // Local filesystem identity only; not an installation/device ID or export value.
    val filesystemKey: String? = null,
    val external: Boolean = false
)

@Immutable
data class StorageSnapshot(
    val internalTotalBytes: Long = 0L,
    val internalUsedBytes: Long = 0L,
    val internalAvailableBytes: Long = 0L,
    val internalUsedPercent: Float = 0f,
    val volumes: List<StorageVolumeInfo> = emptyList(),
    // A failed or invalid StatFs sample must not count as a normal reading.
    val usageAvailable: Boolean = false,
    val internalReading: MetricReading<Float>? = null,
    val internalFreeBytes: Long? = null,
    val internalReservedFreeBytes: Long? = null
)

@Immutable
data class BatterySnapshot(
    val levelPercent: Int? = null,
    val isCharging: Boolean = false,
    val statusLabel: String = "Não disponível",
    val chargeSource: String = "Não disponível",
    val temperatureCelsius: Float? = null,
    val voltageMv: Int? = null,
    val healthLabel: String = "Não disponível",
    val technology: String? = null,
    val currentNowUa: Int? = null,
    val statusCode: Int? = null,
    val healthCode: Int? = null,
    val pluggedCode: Int? = null
)

@Immutable
data class ThermalZoneReading(
    val type: String,
    val temperatureCelsius: Float,
    val id: String? = null
)

@Immutable
data class ThermalSnapshot(
    val deviceTempCelsius: Float? = null,
    val tempSource: String = "Não disponível",
    val thermalStatusLabel: String = "Não disponível",
    val thermalHeadroom: Float? = null,
    val zones: List<ThermalZoneReading> = emptyList(),
    val statusCode: Int? = null
)

@Immutable
data class AndroidSystemInfo(
    val androidVersion: String = "",
    val apiLevel: Int = 0,
    val securityPatch: String? = null,
    val manufacturer: String = "",
    val brand: String = "",
    val model: String = "",
    val device: String = "",
    val board: String = "",
    val hardware: String = "",
    val product: String = "",
    val bootloader: String = "",
    val fingerprint: String = "",
    val socManufacturer: String? = null,
    val socModel: String? = null,
    val kernelVersion: String = "Não disponível",
    val kernelFullString: String? = null,
    val osArch: String = "",
    val uptimeMillis: Long = 0L,
    val javaVmVersion: String = ""
)

/** Monotonic acquisition times. Zone indices avoid exposing collector paths. */
@Immutable
data class SampleTimes(
    val started: Long,
    val details: Long? = null,
    val cores: Long? = null,
    val zones: List<Long> = emptyList(),
    val primary: Int = -1,
    val headroom: Long? = null
)

@Immutable
data class SystemOverviewState(
    val ram: RamSnapshot = RamSnapshot(),
    val cpu: CpuSnapshot = CpuSnapshot(),
    val storage: StorageSnapshot = StorageSnapshot(),
    val battery: BatterySnapshot = BatterySnapshot(),
    val thermal: ThermalSnapshot = ThermalSnapshot(),
    val systemInfo: AndroidSystemInfo = AndroidSystemInfo(),
    val ramHistory: List<Float> = emptyList(),
    val cpuHistory: List<Float> = emptyList(),
    val overallStatus: SystemHealthStatus = SystemHealthStatus.NOT_EVALUATED,
    val overallSummary: String = "A inicializar telemetria...",
    val lastUpdatedMillis: Long = 0L,
    // Failures observed at the collector boundary; missing data alone is not access denial.
    val collectionIssues: Map<TelemetrySubsystem, MetricIssue> = emptyMap(),
    val sampleTimes: SampleTimes? = null,
    val ramSeries: HistoryChartProjection? = null,
    val cpuSeries: HistoryChartProjection? = null
)

enum class DiagnosticStatus {
    PASS,
    WARNING,
    CRITICAL,
    UNAVAILABLE
}

@Immutable
data class DiagnosticCheckItem(
    val id: String,
    val category: String,
    val title: String,
    val detail: String,
    val measuredValue: String,
    val status: DiagnosticStatus
)

@Immutable
data class DiagnosticReport(
    val timestampMillis: Long,
    val checks: List<DiagnosticCheckItem>,
    val healthScorePercent: Int
)

@Immutable
data class BenchmarkResult(
    val cpuDurationMs: Long,
    val cpuOpsPerSecond: Long,
    val cpuScore: Int,
    val memoryDurationMs: Long,
    val memoryBandwidthMbPerSec: Float,
    val storageDurationMs: Long,
    val storageWriteMbPerSec: Float,
    val storageReadMbPerSec: Float,
    val totalScore: Int,
    val executedAtMillis: Long
)

@Immutable
data class AppPreferences(
    val darkModeEnabled: Boolean = true,
    val samplingIntervalMs: Long = 1500L,
    val updateServiceUrl: String = ""
)

sealed interface UpdateCheckResult {
    data object Idle : UpdateCheckResult
    data object Checking : UpdateCheckResult
    data object NotConfigured : UpdateCheckResult
    data class Available(val statusCode: Int, val message: String) : UpdateCheckResult
    data class Error(val reason: String) : UpdateCheckResult
}
