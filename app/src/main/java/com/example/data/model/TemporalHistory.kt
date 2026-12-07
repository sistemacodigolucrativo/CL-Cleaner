package com.example.data.model

/** Isolated ET-01.05 preparation; adapters must supply the complete series identity. */
internal enum class HistoryGapReason { MISSING, EXPIRED, PAUSED, CLOCK_REGRESSION, SOURCE_CHANGED, INTERVAL }

internal data class HistorySample<K : Any>(
    val key: K,
    val value: Float,
    val sampledAtMs: Long,
    val validForMs: Long,
    val fromCache: Boolean = false
)

internal sealed interface HistoryEvent<out K> {
    val atMs: Long
    data class Point<K>(val key: K, val value: Float, override val atMs: Long) : HistoryEvent<K>
    data class Gap(val reason: HistoryGapReason, override val atMs: Long) : HistoryEvent<Nothing>
}

/** Single-owner bounded history. A cached observation never adds a new point or bridges a gap. */
internal class TemporalHistory<K : Any>(private val capacity: Int, private val maxGapMs: Long) {
    init { require(capacity >= 2); require(maxGapMs > 0L) }
    private val events = java.util.ArrayDeque<HistoryEvent<K>>()
    private var lastObservedAt: Long? = null
    private var lastSampleAt: Long? = null
    private var lastKey: K? = null

    fun snapshot(): List<HistoryEvent<K>> = events.toList()

    fun observe(nowMs: Long, sample: HistorySample<K>?) {
        advanceClock(nowMs)
        if (sample == null || !sample.value.isFinite() || sample.sampledAtMs < 0L ||
            sample.sampledAtMs > nowMs || sample.validForMs <= 0L) {
            gap(HistoryGapReason.MISSING, nowMs)
            return
        }
        if (nowMs - sample.sampledAtMs >= sample.validForMs) {
            gap(HistoryGapReason.EXPIRED, nowMs)
            return
        }
        val previous = lastSampleAt
        if (sample.fromCache) {
            if (previous != null && nowMs - previous >= maxGapMs) gap(HistoryGapReason.INTERVAL, nowMs)
            return
        }
        // A delayed or repeated acquisition cannot rewrite history, even after eviction.
        if (previous != null && sample.sampledAtMs <= previous) return
        if (events.lastOrNull()?.let { sample.sampledAtMs < it.atMs } == true) return
        if (previous != null) {
            if (lastKey != sample.key) gap(HistoryGapReason.SOURCE_CHANGED, sample.sampledAtMs)
            else if (sample.sampledAtMs - previous >= maxGapMs) gap(HistoryGapReason.INTERVAL, sample.sampledAtMs)
        }
        append(HistoryEvent.Point(sample.key, sample.value, sample.sampledAtMs))
        lastSampleAt = sample.sampledAtMs
        lastKey = sample.key
    }

    fun pause(nowMs: Long) {
        advanceClock(nowMs)
        gap(HistoryGapReason.PAUSED, nowMs)
    }

    private fun advanceClock(nowMs: Long) {
        require(nowMs >= 0L)
        if (lastObservedAt?.let { nowMs < it } == true) {
            // Start a new monotonic epoch rather than mixing incompatible time axes.
            events.clear()
            lastSampleAt = null
            lastKey = null
            gap(HistoryGapReason.CLOCK_REGRESSION, nowMs)
        }
        lastObservedAt = nowMs
    }

    private fun gap(reason: HistoryGapReason, atMs: Long) {
        if (events.lastOrNull() !is HistoryEvent.Gap) append(HistoryEvent.Gap(reason, atMs))
    }

    private fun append(event: HistoryEvent<K>) {
        events.addLast(event)
        while (events.size > capacity) events.removeFirst()
    }
}
