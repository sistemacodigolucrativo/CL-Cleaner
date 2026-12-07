package com.example.data.collector

/** Linux guest/guest_nice are already included in user/nice; never add them again. */
internal data class CpuTickSample(val counters: List<Long>) {
    init { require(counters.size in 4..8 && counters.all { it >= 0 }) }
}
internal enum class CpuDeltaIssue { FIRST_SAMPLE, COUNTER_REGRESSION, NO_ELAPSED_TICKS, FORMAT_CHANGED, OVERFLOW }
internal sealed interface CpuDelta {
    data class Available(val percent: Float) : CpuDelta
    data class Missing(val issue: CpuDeltaIssue) : CpuDelta
}

internal fun parseAggregateCpuTicks(line: String): CpuTickSample? {
    val fields = line.trim().split(Regex("\\s+"))
    if (fields.firstOrNull() != "cpu" || fields.size < 5) return null
    val ticks = fields.drop(1).take(8).map { it.toLongOrNull()?.takeIf { n -> n >= 0 } ?: return null }
    return CpuTickSample(ticks)
}

internal fun globalCpuDelta(previous: CpuTickSample?, current: CpuTickSample): CpuDelta {
    if (previous == null) return CpuDelta.Missing(CpuDeltaIssue.FIRST_SAMPLE)
    if (previous.counters.size != current.counters.size) return CpuDelta.Missing(CpuDeltaIssue.FORMAT_CHANGED)
    // iowait can decrease on Linux. A decreasing field invalidates this interval;
    // never clamp the delta into a plausible-looking percentage.
    if (previous.counters.zip(current.counters).any { (a, b) -> b < a })
        return CpuDelta.Missing(CpuDeltaIssue.COUNTER_REGRESSION)
    val delta = previous.counters.zip(current.counters).map { (a, b) -> b - a }
    var total = 0L
    for (value in delta) {
        if (Long.MAX_VALUE - total < value) return CpuDelta.Missing(CpuDeltaIssue.OVERFLOW)
        total += value
    }
    if (total == 0L) return CpuDelta.Missing(CpuDeltaIssue.NO_ELAPSED_TICKS)
    val idle = delta[3] + delta.getOrElse(4) { 0L }
    return CpuDelta.Available(((total - idle).toDouble() / total * 100.0).toFloat())
}

internal data class CpuLoadAverages(val oneMinute: Double, val fiveMinutes: Double, val fifteenMinutes: Double)
internal fun parseCpuLoadAverages(line: String): CpuLoadAverages? {
    val fields = line.trim().split(Regex("\\s+"))
    if (fields.size < 3) return null
    val values = fields.take(3).map { it.toDoubleOrNull()?.takeIf { n -> n.isFinite() && n >= 0 } ?: return null }
    return CpuLoadAverages(values[0], values[1], values[2])
}

/** Percent of available processor capacity for this process only; no global CPU estimate. */
internal fun processCapacityPercent(previousWallMs: Long, wallMs: Long,
                                    previousCpuMs: Long, cpuMs: Long,
                                    previousProcessors: Int, processors: Int): Float? {
    if (previousWallMs < 0 || previousCpuMs < 0 || wallMs <= previousWallMs ||
        cpuMs < previousCpuMs || processors <= 0 || previousProcessors != processors) return null
    val value = (cpuMs - previousCpuMs).toDouble() /
        ((wallMs - previousWallMs).toDouble() * processors) * 100.0
    return value.takeIf { it.isFinite() && it in 0.0..100.0 }?.toFloat()
}

/** cpulist format (e.g. 0-2,4,7-8). A bound prevents pathological allocations. */
internal fun parseCpuList(raw: String, maximumIndex: Int = 4095): Set<Int>? {
    require(maximumIndex in 0..65535)
    if (raw.isBlank()) return null
    val result = sortedSetOf<Int>()
    for (part in raw.trim().split(',')) {
        val pair = part.trim().split('-')
        if (pair.size !in 1..2 || pair.any { it.isBlank() }) return null
        val first = pair[0].toIntOrNull() ?: return null
        val last = if (pair.size == 2) pair[1].toIntOrNull() ?: return null else first
        if (first !in 0..maximumIndex || last !in first..maximumIndex) return null
        for (cpu in first..last) if (!result.add(cpu)) return null
    }
    return result
}

internal enum class CpuOnlineState { ONLINE, OFFLINE, UNKNOWN }
internal fun cpuOnlineState(index: Int, onlineList: Set<Int>?, perCoreValue: Long?): CpuOnlineState =
    when {
        onlineList != null -> if (index in onlineList) CpuOnlineState.ONLINE else CpuOnlineState.OFFLINE
        perCoreValue == 1L -> CpuOnlineState.ONLINE
        perCoreValue == 0L -> CpuOnlineState.OFFLINE
        else -> CpuOnlineState.UNKNOWN
    }
