package com.example.data.collector

import com.example.data.model.CpuCoreInfo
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
