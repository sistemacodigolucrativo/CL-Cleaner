package com.example.data.collector

import com.example.data.model.CpuCoreInfo
import com.example.data.model.ThermalZoneReading
import com.example.data.model.MetricReading
import com.example.data.model.validUsagePair

/** Age is measured against the original monotonic sample, never its last reuse. */
internal fun cacheIsCurrent(sampledAtMs: Long?, nowMs: Long, ttlMs: Long, forceRefresh: Boolean): Boolean {
    require(ttlMs > 0)
    return !forceRefresh && sampledAtMs != null && nowMs >= sampledAtMs && nowMs - sampledAtMs < ttlMs
}

/** Static frequency limits may be reused; an expired current frequency cannot. */
internal fun currentCoreSnapshot(cores: List<CpuCoreInfo>, sampledAtMs: Long?, nowMs: Long,
                                 ttlMs: Long, forceRefresh: Boolean): List<CpuCoreInfo> =
    if (cacheIsCurrent(sampledAtMs, nowMs, ttlMs, forceRefresh)) cores
    else cores.map { it.copy(currentFreqKhz = null) }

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
