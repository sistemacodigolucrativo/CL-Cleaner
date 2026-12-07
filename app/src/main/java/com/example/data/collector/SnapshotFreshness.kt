package com.example.data.collector

import com.example.data.model.*
import java.util.Locale
import kotlin.math.roundToInt

internal const val RAM_DETAILS_CACHE_TTL_MS = 2_000L
internal const val CORE_FREQ_CACHE_TTL_MS = 1_200L
internal const val THERMAL_FULL_SCAN_TTL_MS = 3_000L

internal fun evaluateSystemHealth(
    ram: RamSnapshot,
    cpu: CpuSnapshot,
    storage: StorageSnapshot,
    battery: BatterySnapshot,
    thermal: ThermalSnapshot
): Pair<SystemHealthStatus, String> {
    val criticalReasons = mutableListOf<String>()
    val warningReasons = mutableListOf<String>()
    fun critical(reason: String): CheckSeverity {
        criticalReasons.add(reason)
        return CheckSeverity.CRITICAL
    }
    fun warning(reason: String): CheckSeverity {
        warningReasons.add(reason)
        return CheckSeverity.WARNING
    }

    val ramCheck = when {
        ram.lowMemory -> critical("Android indica pressão crítica de memória")
        !ram.usageAvailable -> null
        ram.usagePercent >= 92f -> critical("RAM em pressão crítica (${ram.usagePercent.roundToInt()}%)")
        ram.usagePercent >= 80f -> warning("Utilização elevada de RAM (${ram.usagePercent.roundToInt()}%)")
        else -> CheckSeverity.NORMAL
    }
    val storageCheck = when {
        !storage.usageAvailable -> null
        storage.internalUsedPercent >= 95f -> critical("Armazenamento quase esgotado (${storage.internalUsedPercent.roundToInt()}%)")
        storage.internalUsedPercent >= 85f -> warning("Pouco espaço disponível em disco")
        else -> CheckSeverity.NORMAL
    }

    // Keep system throttling and battery risk independent. A cool sensor or battery
    // cannot establish an OS thermal status; known critical observations still prevail.
    fun asCheck(status: DiagnosticStatus, label: String): CheckSeverity? = when (status) {
        DiagnosticStatus.PASS -> CheckSeverity.NORMAL
        DiagnosticStatus.WARNING -> warning(label)
        DiagnosticStatus.CRITICAL -> critical(label)
        DiagnosticStatus.UNAVAILABLE -> null
    }
    val thermalCheck = asCheck(systemThermalAssessment(thermal),
        "Estado térmico do Android: ${thermal.thermalStatusLabel}")
    val batteryCheck = asCheck(batteryAssessment(battery),
        "Bateria: estado ${battery.healthLabel}; temperatura ${battery.temperatureCelsius?.let { String.format(Locale.US, "%.1f °C", it) } ?: "N/D"}")
    // The legacy alternatives measure other quantities, not global CPU utilization.
    val globalCpu = cpu.usagePercent?.takeIf {
        cpu.usageSourceLabel == "Kernel /proc/stat" && it.isFinite() && it in 0f..100f
    }
    val cpuCheck = when {
        globalCpu == null -> null
        globalCpu >= 90f -> warning("Carga elevada da CPU (${globalCpu.roundToInt()}%)")
        else -> CheckSeverity.NORMAL
    }
    val assessment = assessHealth(listOf(ramCheck, storageCheck, thermalCheck, batteryCheck, cpuCheck))
    val coverage = "Verificações disponíveis: ${assessment.assessed}/${assessment.expected}."
    val summary = when (assessment.status) {
        SystemHealthStatus.CRITICAL -> criticalReasons.joinToString(" • ") + ". " + coverage
        SystemHealthStatus.WARNING -> warningReasons.joinToString(" • ") + ". " + coverage
        SystemHealthStatus.NOT_EVALUATED -> "Sem medições suficientes para avaliar o sistema. " + coverage
        SystemHealthStatus.PARTIAL -> "Avaliação parcial: existem medições indisponíveis. " + coverage
        SystemHealthStatus.OPTIMAL -> "Sem alertas nas verificações disponíveis. " + coverage
    }
    return assessment.status to summary
}

// Two maximum polling intervals. Use collection start as a conservative lower
// bound for uncached reads, never the time of display, export or resumption.
private const val LIVE_MS = 10_000L

internal fun SystemOverviewState.currentAt(now: Long): SystemOverviewState {
    val t = sampleTimes ?: return copy(storage = storageAtPublication(storage, now))
    val live = cacheIsCurrent(t.started, now, LIVE_MS, false)
    val memory = if (live) ramDetailsAtPublication(ram, t.details, now, RAM_DETAILS_CACHE_TTL_MS)
        else RamSnapshot(processVisibilityNote = "Leitura expirada. Atualize o painel.")
    val processor = cpuAtPublication(cpu, t.cores, now, CORE_FREQ_CACHE_TTL_MS).let {
        if (live) it else it.copy(usagePercent = null, usageSourceLabel = "Leitura expirada",
            globalUsageReading = null, loadAverageOne = null, loadAverageFive = null,
            loadAverageFifteen = null, processUsageReading = null, processWindowMs = null)
    }
    val power = if (live) battery else BatterySnapshot(statusLabel = "Leitura expirada")
    val disk = storageAtPublication(storage, now)
    val zones = thermal.zones.zip(t.zones).mapIndexed { index, (zone, time) ->
        TimedThermalZone(index.toString(), zone, time)
    }
    val remaining = validThermalZones(zones, now, THERMAL_FULL_SCAN_TTL_MS)
    val heat = thermalAtPublication(thermal, zones, t.primary.toString(),
        t.headroom?.let { time -> thermal.thermalHeadroom?.let { TimedHeadroom(it, time) } },
        power.temperatureCelsius, t.started, now, THERMAL_FULL_SCAN_TTL_MS).let {
        if (live) it else it.copy(thermalStatusLabel = "Não disponível", statusCode = null)
    }
    val (status, summary) = evaluateSystemHealth(memory, processor, disk, power, heat)
    return copy(ram = memory, cpu = processor, storage = disk, battery = power, thermal = heat,
        sampleTimes = t.copy(zones = remaining.map { it.sampledAtMs },
            primary = remaining.indexOfFirst { it.key == t.primary.toString() }),
        overallStatus = status, overallSummary = if (live) summary else "Leituras expiradas. $summary")
}

internal fun SystemOverviewState.nextExpiry(now: Long): Long? {
    val delays = mutableListOf<Long>()
    nextStorageExpiryDelay(storage, now)?.let { delays.add(it) }
    fun add(time: Long?, ttl: Long) {
        if (time != null && cacheIsCurrent(time, now, ttl, false)) delays.add(ttl - (now - time))
    }
    sampleTimes?.let {
        add(it.started, LIVE_MS)
        // The thermal battery fallback expires sooner than the battery's own reading.
        if (battery.temperatureCelsius != null) add(it.started, THERMAL_FULL_SCAN_TTL_MS)
        add(it.details, RAM_DETAILS_CACHE_TTL_MS)
        add(it.cores, CORE_FREQ_CACHE_TTL_MS)
        add(it.headroom, THERMAL_FULL_SCAN_TTL_MS)
        it.zones.forEach { time -> add(time, THERMAL_FULL_SCAN_TTL_MS) }
    }
    return delays.minOrNull()
}
