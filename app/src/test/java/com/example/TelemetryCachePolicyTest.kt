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
import com.example.data.collector.headroomAfterCancellation
import com.example.data.collector.ramDetailsAtPublication
import com.example.data.collector.cpuAtPublication
import com.example.data.collector.storageAtPublication
import com.example.data.collector.nextStorageExpiryDelay
import com.example.data.collector.thermalAtPublication
import com.example.data.model.CpuCoreInfo
import com.example.data.model.CpuSnapshot
import com.example.data.model.RamSnapshot
import com.example.data.model.StorageSnapshot
import com.example.data.model.ThermalSnapshot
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
        assertEquals(old, headroomAfterCancellation(old, 100L, 100L))
        assertNull(headroomAfterCancellation(old, 100L, 110L))
    }

    @Test fun slowCollectionCannotPublishExpiredCachedDetailsOrCpuEstimate() {
        val ram = RamSnapshot(totalBytes = 100L, availableBytes = 40L, usageAvailable = true,
            memInfoDetails = mapOf("Cached" to 12L), cachedBytes = 12L)
        assertEquals(12L, ramDetailsAtPublication(ram, 100L, 2099L, 2000L).cachedBytes ?: -1L)
        val expiredRam = ramDetailsAtPublication(ram, 100L, 2100L, 2000L)
        assertTrue(expiredRam.usageAvailable)
        assertTrue(expiredRam.memInfoDetails.isEmpty())
        assertNull(expiredRam.cachedBytes)
        val cpu = CpuSnapshot(usagePercent = 75f, usageSourceLabel = "Escala de frequência (cpufreq)",
            cores = listOf(CpuCoreInfo(0, 1000L, 500L, 2000L, true)))
        val expiredCpu = cpuAtPublication(cpu, 100L, 1300L, 1200L)
        assertNull(expiredCpu.cores.single().currentFreqKhz)
        assertNull(expiredCpu.usagePercent)
        val measured = cpu.copy(usageSourceLabel = "Kernel /proc/stat")
        assertEquals(75f, cpuAtPublication(measured, 100L, 1300L, 1200L).usagePercent ?: -1f, 0f)
    }

    @Test fun storageIsRecheckedAfterOtherCollectorsFinish() {
        val sample = requireNotNull(StorageCapacitySample.create(100L, 100L,
            MetricInstance.StorageVolume("primary"), MetricSampleTime(100L, 1000L), 1000L))
        val snapshot = StorageSnapshot(internalTotalBytes = 100L, internalAvailableBytes = 100L,
            internalUsedPercent = 0f, usageAvailable = true, internalReading = sample.usage,
            volumes = listOf(sample.toVolume("Data", "/data", true)))
        val before = storageAtPublication(snapshot, 1099L)
        assertTrue(before.usageAvailable)
        assertEquals(0f, before.internalUsedPercent, 0f)
        assertEquals(1, before.volumes.size)
        val expired = storageAtPublication(snapshot, 1100L)
        assertFalse(expired.usageAvailable)
        assertEquals(0L, expired.internalTotalBytes)
        assertTrue(expired.volumes.isEmpty())
        assertNotNull(expired.internalReading)
    }

    @Test fun storageExpiryTimerUsesOriginalTimeAndStopsAfterExpiry() {
        val sample = requireNotNull(StorageCapacitySample.create(100L, 50L,
            MetricInstance.StorageVolume("primary"), MetricSampleTime(100L, 1000L), 1000L))
        val state = StorageSnapshot(internalTotalBytes = 100L, internalAvailableBytes = 50L,
            internalUsedBytes = 50L, internalUsedPercent = 50f, usageAvailable = true,
            internalReading = sample.usage, volumes = listOf(sample.toVolume("Data", "/data", true)))
        assertEquals(1000L, nextStorageExpiryDelay(state, 100L) ?: -1L)
        assertEquals(1L, nextStorageExpiryDelay(state, 1099L) ?: -1L)
        assertNull(nextStorageExpiryDelay(state, 1100L))
        assertNull(nextStorageExpiryDelay(state, 99L))
        assertFalse(storageAtPublication(state, 1100L).usageAvailable)
        assertTrue(storageAtPublication(state, 1100L).volumes.isEmpty())

        val secondary = requireNotNull(StorageCapacitySample.create(200L, 80L,
            MetricInstance.StorageVolume("secondary"), MetricSampleTime(200L, 1100L), 2000L))
        val withSecondary = state.copy(volumes = state.volumes + secondary.toVolume("Other", "/other", false))
        assertEquals(1L, nextStorageExpiryDelay(withSecondary, 1099L) ?: -1L)
        val afterPrimaryExpiry = storageAtPublication(withSecondary, 1100L)
        assertFalse(afterPrimaryExpiry.usageAvailable)
        assertEquals(listOf("Other"), afterPrimaryExpiry.volumes.map { it.name })
        assertEquals(1100L, nextStorageExpiryDelay(withSecondary, 1100L) ?: -1L)
    }

    @Test fun thermalAndHeadroomCannotExpireWhileOtherCollectorsRun() {
        val zone = TimedThermalZone("cpu0", ThermalZoneReading("cpu", 35f), 100L)
        val snapshot = ThermalSnapshot(deviceTempCelsius = 35f, tempSource = "Sensor cpu",
            thermalHeadroom = 0.4f, zones = listOf(zone.value))
        val headroom = TimedHeadroom(0.4f, 50L)
        val before = thermalAtPublication(snapshot, listOf(zone), "cpu0", headroom, 30f, 100L, 1049L, 1000L)
        assertEquals(35f, before.deviceTempCelsius ?: -1f, 0f)
        assertEquals(0.4f, before.thermalHeadroom ?: -1f, 0f)
        val expiredHeadroom = thermalAtPublication(snapshot, listOf(zone), "cpu0", headroom, 30f, 100L, 1050L, 1000L)
        assertNull(expiredHeadroom.thermalHeadroom)
        assertEquals(35f, expiredHeadroom.deviceTempCelsius ?: -1f, 0f)
        val expired = thermalAtPublication(snapshot, listOf(zone), "cpu0", headroom, 30f, 100L, 1100L, 1000L)
        assertTrue(expired.zones.isEmpty())
        assertNull(expired.deviceTempCelsius)
        assertNull(expired.thermalHeadroom)
    }
}
