package com.example

import com.example.data.model.*
import org.junit.Assert.*
import org.junit.Test

class HistoryChartProjectionTest {
    private val key = HistorySeriesKey(MetricQuantity.RAM_USAGE,
        MetricSource.ACTIVITY_MANAGER, null, MetricQuality.DERIVED)

    @Test fun timeAxisAndPathsDoNotJoinGapsOrDifferentIdentities() {
        val other = key.copy(source = MetricSource.PROC_MEMINFO)
        val events = listOf(HistoryEvent.Point(key, 0f, 0), HistoryEvent.Point(key, 10f, 10),
            HistoryEvent.Gap(HistoryGapReason.MISSING, 20), HistoryEvent.Point(other, 90f, 30),
            HistoryEvent.Point(key, 20f, 70), HistoryEvent.Gap(HistoryGapReason.PAUSED, 100))
        val projection = projectPercentHistory(events, key)
        assertEquals(listOf(listOf(0f, 0.1f), listOf(0.7f)),
            projection.segments.map { it.map { p -> p.xFraction } })
        assertEquals(0f, projection.minimum)
        assertEquals(20f, projection.maximum)
        assertEquals(70L, projection.lastSample?.elapsedMs)
    }

    @Test fun missingAndSingletonAreNotSyntheticZeroes() {
        val single = projectPercentHistory(listOf(HistoryEvent.Point(key, 0f, 1)), key)
        assertEquals(0.5f, single.lastSample?.xFraction)
        val missing = projectPercentHistory(listOf(HistoryEvent.Gap(HistoryGapReason.MISSING, 1)), key)
        assertTrue(missing.segments.isEmpty())
        assertNull(missing.minimum)
        assertNull(missing.lastSample)
    }

    @Test fun rejectsIncompatibleTimeAxis() {
        val reversed = listOf(HistoryEvent.Point(key, 20f, 2), HistoryEvent.Point(key, 10f, 1))
        assertTrue(runCatching { projectPercentHistory(reversed, key) }.isFailure)
    }
}
