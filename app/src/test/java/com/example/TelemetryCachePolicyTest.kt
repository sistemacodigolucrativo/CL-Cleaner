package com.example

import com.example.data.collector.cacheIsCurrent
import com.example.data.collector.currentCoreSnapshot
import com.example.data.collector.ramSampleValues
import com.example.data.model.CpuCoreInfo
import org.junit.Assert.*
import org.junit.Test

class TelemetryCachePolicyTest {
    @Test fun cacheNeverRenewsItsOriginalTimeAndExpiresAtBoundary() {
        assertFalse(cacheIsCurrent(null, 100L, 2000L, false))
        assertTrue(cacheIsCurrent(100L, 2099L, 2000L, false))
        assertTrue(cacheIsCurrent(100L, 2000L, 2000L, false))
        assertFalse(cacheIsCurrent(100L, 2100L, 2000L, false))
        assertFalse(cacheIsCurrent(100L, 99L, 2000L, false))
        assertFalse(cacheIsCurrent(100L, 101L, 2000L, true))
        assertTrue(cacheIsCurrent(0L, 0L, 1L, false))
    }

    @Test fun staleCpuFrequenciesCannotFeedDerivedFrequencyPosition() {
        val original = listOf(CpuCoreInfo(0, 1_000L, 500L, 2_000L, true))
        val fresh = currentCoreSnapshot(original, 10L, 1209L, 1200L, false)
        assertEquals(1000L, fresh.single().currentFreqKhz ?: -1L)
        assertNotNull(fresh.single().utilizationRatio)
        for (result in listOf(
            currentCoreSnapshot(original, 10L, 1210L, 1200L, false),
            currentCoreSnapshot(original, 10L, 9L, 1200L, false),
            currentCoreSnapshot(original, 10L, 11L, 1200L, true)
        )) {
            assertNull(result.single().currentFreqKhz)
            assertNull(result.single().utilizationRatio)
            assertEquals(2000L, result.single().maxFreqKhz ?: -1L)
        }
        assertEquals(1000L, original.single().currentFreqKhz ?: -1L)
    }

    @Test fun globalRamFallbackNeverUsesCachedDetails() {
        val cached = mapOf("MemTotal" to 100L, "MemAvailable" to 40L)
        val fresh = mapOf("MemTotal" to 200L, "MemAvailable" to 0L)
        val (pair, details) = ramSampleValues(0L, 0L, fresh, cached, true, false)
        assertEquals(200L to 0L, pair)
        assertEquals(cached, details)
        val (missing, expired) = ramSampleValues(0L, 0L, emptyMap(), cached, false, false)
        assertNull(missing)
        assertTrue(expired.isEmpty())
        val (framework, refreshed) = ramSampleValues(300L, 20L, fresh, cached, false, true)
        assertEquals(300L to 20L, framework)
        assertEquals(fresh, refreshed)
    }
}
