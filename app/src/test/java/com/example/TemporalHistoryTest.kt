package com.example

import com.example.data.model.*
import org.junit.Assert.assertEquals
import org.junit.Test

class TemporalHistoryTest {
    private fun sample(t: Long, v: Float = 0f, key: String = "ram/framework",
                       cached: Boolean = false, ttl: Long = 100L) =
        HistorySample(key, v, t, ttl, cached)

    @Test fun zeroIsNotMissingAndCacheCannotBridgePause() {
        val h = TemporalHistory<String>(12, 100)
        h.observe(1, sample(1))
        h.observe(2, null)
        h.observe(3, sample(3, 7f))
        assertEquals(listOf(HistoryEvent.Point("ram/framework", 0f, 1),
            HistoryEvent.Gap(HistoryGapReason.MISSING, 2),
            HistoryEvent.Point("ram/framework", 7f, 3)), h.snapshot())
        h.observe(4, sample(3, 7f, cached = true))
        assertEquals(3, h.snapshot().size)
        h.pause(5)
        h.observe(6, sample(3, 7f, cached = true))
        assertEquals(HistoryEvent.Gap(HistoryGapReason.PAUSED, 5), h.snapshot().last())
    }

    @Test fun sourceChangesAndExpiryAreExplicit() {
        val h = TemporalHistory<String>(12, 100)
        h.observe(7, sample(7, 9f))
        h.observe(8, sample(8, 9f, "ram/proc"))
        assertEquals(listOf(HistoryEvent.Gap(HistoryGapReason.SOURCE_CHANGED, 8),
            HistoryEvent.Point("ram/proc", 9f, 8)), h.snapshot().takeLast(2))
        h.observe(108, sample(8, 9f, "ram/proc", true))
        assertEquals(HistoryEvent.Gap(HistoryGapReason.EXPIRED, 108), h.snapshot().last())
    }

    @Test fun regressedClockStartsAnIndependentEpoch() {
        val h = TemporalHistory<String>(12, 100)
        h.observe(108, sample(108))
        h.observe(1, sample(1))
        assertEquals(listOf(HistoryEvent.Gap(HistoryGapReason.CLOCK_REGRESSION, 1),
            HistoryEvent.Point("ram/framework", 0f, 1)), h.snapshot())
    }

    @Test fun retentionAndWatermarkPreventLateReplay() {
        val h = TemporalHistory<String>(3, 10)
        (1L..6L).forEach { h.observe(it, sample(it)) }
        assertEquals(listOf(4L, 5L, 6L), h.snapshot().map { it.atMs })
        h.observe(7, sample(2))
        assertEquals(listOf(4L, 5L, 6L), h.snapshot().map { it.atMs })
        h.observe(16, sample(16))
        assertEquals(listOf(HistoryEvent.Gap(HistoryGapReason.INTERVAL, 16),
            HistoryEvent.Point("ram/framework", 0f, 16)), h.snapshot().takeLast(2))
    }
}
