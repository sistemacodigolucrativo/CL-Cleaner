package com.example.data.collector

import com.example.data.model.CpuCoreInfo
import com.example.data.model.CpuSnapshot
import com.example.data.model.RamSnapshot
import com.example.data.model.StorageSnapshot
import com.example.data.model.ThermalSnapshot
import com.example.data.model.ThermalZoneReading
import com.example.data.model.MetricReading
import com.example.data.model.validUsagePair
import java.util.Locale

/** Age is measured against the original monotonic sample, never its last reuse. */
internal fun cacheIsCurrent(sampledAtMs: Long?, nowMs: Long, ttlMs: Long, forceRefresh: Boolean): Boolean {
    require(ttlMs > 0)
    return !forceRefresh && sampledAtMs != null && nowMs >= sampledAtMs && nowMs - sampledAtMs < ttlMs
}

/** Static frequency limits may be reused; an expired current frequency cannot. */
internal fun currentCoreSnapshot(cores: List<CpuCoreInfo>, sampledAtMs: Long?, nowMs: Long,
                                 ttlMs: Long, forceRefresh: Boolean): List<CpuCoreInfo> =
    if (cacheIsCurrent(sampledAtMs, nowMs, ttlMs, forceRefresh)) cores
    else cores.map { it.copy(currentFreqKhz = null, isOnline = false, onlineKnown = false) }

/** A fallback for the global pair must come from the fresh proc read, never the detail cache. */
internal fun ramSampleValues(frameworkTotal: Long, frameworkAvailable: Long,
                             freshProc: Map<String, Long>, cachedDetails: Map<String, Long>,
                             detailsCurrent: Boolean, freshDetails: Boolean): Pair<Pair<Long, Long>?, Map<String, Long>> {
    val pair = validUsagePair(frameworkTotal, frameworkAvailable)
        ?: validUsagePair(freshProc["MemTotal"], freshProc["MemAvailable"])
    val details = when {
        freshDetails -> freshProc
        detailsCurrent -> cachedDetails
        else -> emptyMap()
    }
    return pair to details
}

/** The key is used only inside the collector; it is never exposed as a device identifier. */
internal data class TimedThermalZone(val key: String, val value: ThermalZoneReading, val sampledAtMs: Long)

internal fun validThermalZones(zones: List<TimedThermalZone>, nowMs: Long, ttlMs: Long): List<TimedThermalZone> =
    zones.filter { cacheIsCurrent(it.sampledAtMs, nowMs, ttlMs, false) }

internal fun replaceThermalZone(zones: List<TimedThermalZone>, key: String,
                                newValue: TimedThermalZone?): List<TimedThermalZone> {
    require(newValue == null || newValue.key == key)
    return zones.filterNot { it.key == key } + listOfNotNull(newValue)
}

internal fun reportStorageIsCurrent(usageAvailable: Boolean, reading: MetricReading<*>?, nowMs: Long): Boolean =
    usageAvailable && reading is MetricReading.Available<*> && reading.currentValueAt(nowMs) != null

internal data class TimedHeadroom(val value: Float, val sampledAtMs: Long)

/** Once refresh is required or attempted, the prior value cannot reappear later. */
internal fun headroomBeforeRefresh(previous: TimedHeadroom?, forceRefresh: Boolean,
                                   headroomAttempted: Boolean): TimedHeadroom? =
    if (forceRefresh || headroomAttempted) null else previous

internal fun headroomAfterCancellation(previous: TimedHeadroom?, previousAttemptMs: Long?,
                                       currentAttemptMs: Long?): TimedHeadroom? =
    if (previousAttemptMs == currentAttemptMs) previous else null

/** Recheck at the end of collection, not only at its start. */
internal fun ramDetailsAtPublication(ram: RamSnapshot, sampledAtMs: Long?, nowMs: Long,
                                     ttlMs: Long): RamSnapshot =
    if (cacheIsCurrent(sampledAtMs, nowMs, ttlMs, false)) ram
    else ram.copy(memInfoDetails = emptyMap(), swapTotalBytes = null, swapFreeBytes = null,
        cachedBytes = null, buffersBytes = null, activeProcesses = emptyList(),
        processVisibilityNote = "Detalhes de memória indisponíveis ou desatualizados.")

internal fun cpuAtPublication(cpu: CpuSnapshot, sampledAtMs: Long?, nowMs: Long, ttlMs: Long): CpuSnapshot {
    fun <T : Any> valid(reading: MetricReading<T>?): MetricReading<T>? =
        if (reading is MetricReading.Available && reading.currentValueAt(nowMs) == null) null else reading
    val typed = valid(cpu.globalUsageReading)
    val process = valid(cpu.processUsageReading)
    val coreCurrent = cacheIsCurrent(sampledAtMs, nowMs, ttlMs, false)
    val globalExpired = cpu.globalUsageReading is MetricReading.Available && typed == null
    val legacyExpired = !coreCurrent && cpu.usageSourceLabel == "Escala de frequência (cpufreq)"
    return cpu.copy(
        cores = currentCoreSnapshot(cpu.cores, sampledAtMs, nowMs, ttlMs, false),
        usagePercent = if (globalExpired || legacyExpired) null else cpu.usagePercent,
        usageSourceLabel = if (globalExpired) "Leitura expirada" else if (legacyExpired) "Não disponível" else cpu.usageSourceLabel,
        globalUsageReading = typed,
        loadAverageOne = valid(cpu.loadAverageOne),
        loadAverageFive = valid(cpu.loadAverageFive),
        loadAverageFifteen = valid(cpu.loadAverageFifteen),
        processUsageReading = process,
        processWindowMs = cpu.processWindowMs.takeIf { process is MetricReading.Available }
    )
}

internal fun storageAtPublication(storage: StorageSnapshot, nowMs: Long): StorageSnapshot {
    val current = reportStorageIsCurrent(storage.usageAvailable, storage.internalReading, nowMs)
    return storage.copy(
        internalTotalBytes = if (current) storage.internalTotalBytes else 0L,
        internalUsedBytes = if (current) storage.internalUsedBytes else 0L,
        internalAvailableBytes = if (current) storage.internalAvailableBytes else 0L,
        internalUsedPercent = if (current) storage.internalUsedPercent else 0f,
        usageAvailable = current,
        internalFreeBytes = storage.internalFreeBytes.takeIf { current },
        internalReservedFreeBytes = storage.internalReservedFreeBytes.takeIf { current },
        volumes = storage.volumes.filter { volume ->
            (!volume.isPrimary || current) && volume.usageReading?.currentValueAt(nowMs) != null
        }
    )
}

/** Time to the next storage expiry; no timer is needed when no reading is current. */
internal fun nextStorageExpiryDelay(storage: StorageSnapshot, nowMs: Long): Long? {
    val readings = listOfNotNull(storage.internalReading as? MetricReading.Available<*>) +
        storage.volumes.mapNotNull { it.usageReading }
    return readings.mapNotNull { reading ->
        if (reading.currentValueAt(nowMs) == null) null
        else reading.validForMs - (nowMs - reading.sampledAt.elapsedRealtimeMs)
    }.minOrNull()
}

internal fun thermalAtPublication(thermal: ThermalSnapshot, zones: List<TimedThermalZone>,
                                  primaryKey: String?, headroom: TimedHeadroom?, batteryTemp: Float?,
                                  batterySampleAtMs: Long, nowMs: Long, ttlMs: Long): ThermalSnapshot {
    val current = validThermalZones(zones, nowMs, ttlMs)
    val primary = current.firstOrNull { it.key == primaryKey }?.value
        ?: current.firstOrNull {
            val type = it.value.type.lowercase(Locale.ROOT)
            type.contains("cpu") || type.contains("soc") || type.contains("tsens") || type.contains("ap")
        }?.value ?: current.firstOrNull()?.value
    val currentBattery = batteryTemp.takeIf { cacheIsCurrent(batterySampleAtMs, nowMs, ttlMs, false) }
    val currentHeadroom = headroom?.takeIf {
        thermal.thermalHeadroom != null && cacheIsCurrent(it.sampledAtMs, nowMs, ttlMs, false)
    }?.value
    return thermal.copy(
        deviceTempCelsius = primary?.temperatureCelsius ?: currentBattery,
        tempSource = when {
            primary != null -> "Sensor ${primary.type}"
            currentBattery != null -> "Sensor da Bateria (sensor CPU indisponível)"
            else -> "Não disponível"
        },
        thermalHeadroom = currentHeadroom,
        zones = current.map { it.value }
    )
}
