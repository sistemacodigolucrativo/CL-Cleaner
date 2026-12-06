package com.example

import com.example.data.model.MetricAvailability
import com.example.data.model.MetricFreshness
import com.example.data.model.MetricInstance
import com.example.data.model.MetricIssue
import com.example.data.model.MetricQuality
import com.example.data.model.MetricQuantity
import com.example.data.model.MetricReading
import com.example.data.model.MetricSampleTime
import com.example.data.model.MetricSource
import org.junit.Assert.*
import org.junit.Test

class MetricReadingTest {
    private val time = MetricSampleTime(100L, 1_000L)

    private fun cpu(value: Double = 0.0) = MetricReading.Available(
        MetricQuantity.CPU_GLOBAL_USAGE, MetricSource.PROC_STAT, value,
        MetricQuality.DERIVED, time, 500L
    )

    @Test fun realZeroAndMissingAreDistinct() {
        val zero = cpu()
        val missing: MetricReading<Double> = MetricReading.Missing(
            MetricQuantity.CPU_GLOBAL_USAGE, MetricSource.PROC_STAT,
            MetricAvailability.RESTRICTED, MetricIssue.ACCESS_DENIED, time
        )
        assertEquals(MetricAvailability.AVAILABLE, zero.availability)
        assertEquals(0.0, zero.currentValueAt(100L)!!, 0.0)
        assertTrue(missing is MetricReading.Missing)
        assertEquals(MetricAvailability.RESTRICTED, missing.availability)
    }

    @Test fun incompatibleCpuSourcesCannotMasqueradeAsGlobalUsage() {
        for (source in listOf(MetricSource.PROC_LOADAVG, MetricSource.CPU_FREQUENCY_SYSFS, MetricSource.PROCESS_CPU_CLOCK)) {
            assertTrue(runCatching { cpu(75.0).copy(source = source) }.isFailure)
        }
        val frequency = MetricReading.Available(
            MetricQuantity.CPU_FREQUENCY_POSITION, MetricSource.CPU_FREQUENCY_SYSFS,
            75.0, MetricQuality.DERIVED, time, 500L,
            instance = MetricInstance.CpuCore(0)
        )
        assertEquals(MetricQuantity.CPU_FREQUENCY_POSITION, frequency.quantity)
    }

    @Test fun cachePreservesOriginalSampleTimeAndExpiresAtBoundary() {
        val reading = cpu(42.0)
        val cached = reading.cached()
        assertEquals(time, cached.sampledAt)
        assertEquals(MetricFreshness.FRESH, reading.freshnessAt(599L))
        assertEquals(MetricFreshness.CACHED, cached.freshnessAt(599L))
        assertEquals(42.0, cached.currentValueAt(599L)!!, 0.0)
        assertEquals(MetricFreshness.STALE, cached.freshnessAt(600L))
        assertNull(cached.currentValueAt(600L))
        assertEquals(MetricFreshness.UNKNOWN, cached.freshnessAt(99L))
        assertNull(cached.currentValueAt(99L))
    }

    @Test fun invalidNumericValuesAndValidityAreRejected() {
        for (value in listOf(Double.NaN, Double.POSITIVE_INFINITY, -1.0, 101.0)) {
            assertTrue(runCatching { cpu(value) }.isFailure)
        }
        assertTrue(runCatching { cpu().copy(validForMs = 0L) }.isFailure)
        assertTrue(runCatching {
            MetricReading.Available(MetricQuantity.RAM_TOTAL, MetricSource.ACTIVITY_MANAGER,
                -1L, MetricQuality.MEASURED, time, 500L)
        }.isFailure)
        val bytes = MetricReading.Available(MetricQuantity.RAM_TOTAL, MetricSource.ACTIVITY_MANAGER,
            8_589_934_592L, MetricQuality.MEASURED, time, 500L)
        assertEquals(8_589_934_592L, bytes.value)
    }

    @Test fun batteryCurrentCanBeZeroOrSignedAndThermalSourceIsDistinct() {
        for (value in listOf(-1200, 0, 1200)) {
            val current = MetricReading.Available(MetricQuantity.BATTERY_CURRENT,
                MetricSource.BATTERY_MANAGER, value, MetricQuality.MEASURED, time, 500L)
            assertEquals(value, current.value)
        }
        assertTrue(runCatching {
            MetricReading.Available(MetricQuantity.THERMAL_ZONE_TEMPERATURE,
                MetricSource.BATTERY_BROADCAST, 32.0, MetricQuality.MEASURED, time, 500L,
                instance = MetricInstance.ThermalZone("zone-0"))
        }.isFailure)
    }

    @Test fun inconsistentFailureStatesAreRejected() {
        assertTrue(runCatching {
            MetricReading.Missing(MetricQuantity.RAM_USAGE, MetricSource.ACTIVITY_MANAGER,
                MetricAvailability.RESTRICTED, MetricIssue.COLLECTION_FAILED, time)
        }.isFailure)
        assertTrue(runCatching {
            MetricReading.Missing(MetricQuantity.RAM_USAGE, MetricSource.ACTIVITY_MANAGER,
                MetricAvailability.ERROR, MetricIssue.COLLECTION_FAILED)
        }.isFailure)
        assertTrue(runCatching {
            MetricReading.Missing(MetricQuantity.RAM_USAGE, MetricSource.ACTIVITY_MANAGER,
                MetricAvailability.AVAILABLE, MetricIssue.NOT_COLLECTED, time)
        }.isFailure)
        val loading = MetricReading.Missing(MetricQuantity.RAM_USAGE,
            availability = MetricAvailability.LOADING, issue = MetricIssue.NOT_COLLECTED)
        assertEquals(MetricAvailability.LOADING, loading.availability)
    }

    @Test fun multiInstanceReadingsRequireCompatibleIdentity() {
        val core = MetricReading.Available(
            MetricQuantity.CPU_FREQUENCY, MetricSource.CPU_FREQUENCY_SYSFS,
            1200000L, MetricQuality.MEASURED, time, 500L,
            instance = MetricInstance.CpuCore(2)
        )
        assertEquals(MetricInstance.CpuCore(2), core.instance)
        assertTrue(runCatching { core.copy(instance = null) }.isFailure)
        assertTrue(runCatching { core.copy(instance = MetricInstance.StorageVolume("primary")) }.isFailure)
        assertTrue(runCatching { cpu().copy(instance = MetricInstance.CpuCore(0)) }.isFailure)
        assertTrue(runCatching { MetricInstance.CpuCore(-1) }.isFailure)
        assertTrue(runCatching { MetricInstance.StorageVolume(" ") }.isFailure)
        assertTrue(runCatching { MetricInstance.ThermalZone("") }.isFailure)
    }

    @Test fun equalValuesFromDistinctVolumesAndZonesRemainDistinct() {
        val first = MetricReading.Available(
            MetricQuantity.STORAGE_TOTAL, MetricSource.STAT_FS, 1024L,
            MetricQuality.MEASURED, time, 500L,
            instance = MetricInstance.StorageVolume("primary")
        )
        val second = first.copy(instance = MetricInstance.StorageVolume("secondary"))
        assertNotEquals(first, second)
        assertEquals(first.instance, first.cached().instance)
        val zone = MetricReading.Available(
            MetricQuantity.THERMAL_ZONE_TEMPERATURE, MetricSource.THERMAL_SYSFS,
            35.0, MetricQuality.MEASURED, time, 500L,
            instance = MetricInstance.ThermalZone("zone-0")
        )
        assertNotEquals(zone, zone.copy(instance = MetricInstance.ThermalZone("zone-1")))
        assertTrue(runCatching { zone.copy(instance = null) }.isFailure)
        assertTrue(runCatching { first.copy(instance = null) }.isFailure)
    }

    @Test fun missingReadingsPermitUnknownIdentityButRejectWrongIdentity() {
        val missing = MetricReading.Missing(
            MetricQuantity.THERMAL_ZONE_TEMPERATURE, MetricSource.THERMAL_SYSFS,
            MetricAvailability.UNAVAILABLE, MetricIssue.SOURCE_MISSING, time
        )
        assertNull(missing.instance)
        val knownZone = missing.copy(instance = MetricInstance.ThermalZone("zone-0"))
        assertEquals(MetricInstance.ThermalZone("zone-0"), knownZone.instance)
        assertTrue(runCatching { missing.copy(instance = MetricInstance.CpuCore(0)) }.isFailure)
    }
}
