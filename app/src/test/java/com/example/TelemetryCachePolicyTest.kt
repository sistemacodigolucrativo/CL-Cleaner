package com.example

import com.example.data.collector.cacheIsCurrent
import com.example.data.collector.currentCoreSnapshot
import com.example.data.collector.ramSampleValues
import com.example.data.collector.TimedThermalZone
import com.example.data.collector.replaceThermalZone
import com.example.data.collector.validThermalZones
import com.example.data.collector.reportStorageIsCurrent
import com.example.data.collector.TimedHeadroom
import com.example.data.collector.headroomBeforeRefresh
import com.example.data.model.CpuCoreInfo
import com.example.data.model.ThermalZoneReading
import com.example.data.model.StorageCapacitySample
import com.example.data.model.MetricInstance
import com.example.data.model.MetricSampleTime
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

    @Test fun sensorRefreshChangesOnlyItsOwnSampleAndFailureRemovesIt() {
        val a = TimedThermalZone("a", ThermalZoneReading("cpu", 30f), 100L)
        val b = TimedThermalZone("b", ThermalZoneReading("cpu", 40f), 100L)
        val updated = TimedThermalZone("a", ThermalZoneReading("cpu", 35f), 2999L)
        val merged = replaceThermalZone(listOf(a, b), "a", updated)
        assertEquals(2, merged.size)
        assertEquals(100L, merged.first { it.key == "b" }.sampledAtMs)
        val current = validThermalZones(merged, 3100L, 3000L)
        assertEquals(listOf(updated), current)
        assertTrue(replaceThermalZone(current, "a", null).isEmpty())
        assertTrue(validThermalZones(listOf(updated), 2998L, 3000L).isEmpty())
    }

    @Test fun reportRechecksStorageAgeAtGenerationTime() {
        val reading = requireNotNull(StorageCapacitySample.create(100L, 100L,
            MetricInstance.StorageVolume("primary"), MetricSampleTime(100L, 1000L), 1000L)).usage
        assertTrue(reportStorageIsCurrent(true, reading, 1099L))
        assertFalse(reportStorageIsCurrent(true, reading, 1100L))
        assertFalse(reportStorageIsCurrent(true, reading, 99L))
        assertFalse(reportStorageIsCurrent(false, reading, 101L))
        assertFalse(reportStorageIsCurrent(true, null, 101L))
    }

    @Test fun forcedOrFailedHeadroomRefreshCannotReviveOldSample() {
        val old = TimedHeadroom(0.25f, 100L)
        assertEquals(old, headroomBeforeRefresh(old, false, false))
        val rateLimitedForce = headroomBeforeRefresh(old, true, false)
        assertNull(rateLimitedForce)
        assertNull(headroomBeforeRefresh(rateLimitedForce, false, false))
        val beforeAttempt = headroomBeforeRefresh(old, false, true)
        assertNull(beforeAttempt)
        // If the attempt fails, the cleared value remains absent on the next read.
        assertNull(headroomBeforeRefresh(beforeAttempt, false, false))
    }
}
