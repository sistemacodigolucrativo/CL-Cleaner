package com.example

import com.example.data.model.MetricFreshness
import com.example.data.model.MetricInstance
import com.example.data.model.MetricSampleTime
import com.example.data.model.StorageCapacitySample
import com.example.data.model.reusableStorageVolume
import org.junit.Assert.*
import org.junit.Test

class StorageCapacitySampleTest {
    private val primary = MetricInstance.StorageVolume("internal-data")
    private val secondary = MetricInstance.StorageVolume("system-root")

    private fun sample(time: Long = 1000L, ttl: Long = 4000L, id: MetricInstance.StorageVolume = primary) =
        requireNotNull(StorageCapacitySample.create(100L, 20L, id, MetricSampleTime(time, 1700000000000L), ttl))

    @Test fun coherentSamplePreservesZeroAndIdentity() {
        val full = requireNotNull(StorageCapacitySample.create(100L, 0L, primary, MetricSampleTime(1L, 0L), 4000L))
        assertEquals(0L, full.available.value)
        assertEquals(100f, full.usage.value, 0f)
        assertEquals(full.total.sampledAt, full.usage.sampledAt)
        assertEquals(primary, full.usage.instance)
        val empty = requireNotNull(StorageCapacitySample.create(100L, 100L, primary, MetricSampleTime(1L, 0L), 4000L))
        assertEquals(0f, empty.usage.value, 0f)
    }

    @Test fun invalidPairsDoNotProduceSamples() {
        val time = MetricSampleTime(1L, 0L)
        assertNull(StorageCapacitySample.create(null, 0L, primary, time, 4000L))
        assertNull(StorageCapacitySample.create(100L, null, primary, time, 4000L))
        assertNull(StorageCapacitySample.create(0L, 0L, primary, time, 4000L))
        assertNull(StorageCapacitySample.create(100L, -1L, primary, time, 4000L))
        assertNull(StorageCapacitySample.create(100L, 101L, primary, time, 4000L))
    }

    @Test fun reusePreservesOriginalSampleAndMarksAllMetricsCached() {
        val initial = sample()
        val cached = requireNotNull(initial.reusableAt(4999L, 10000L, false))
        assertEquals(initial.usage.sampledAt, cached.usage.sampledAt)
        assertEquals(MetricFreshness.CACHED, cached.usage.freshnessAt(4999L))
        assertTrue(cached.total.fromCache)
        assertTrue(cached.available.fromCache)
        assertNull(cached.reusableAt(5000L, 10000L, false))
    }

    @Test fun shorterScopeTtlNeverExtendsValidity() {
        val initial = sample(ttl = 10000L)
        val shorter = requireNotNull(initial.reusableAt(4999L, 4000L, false))
        assertEquals(4000L, shorter.usage.validForMs)
        assertNull(shorter.usage.currentValueAt(5000L))
        assertEquals(10000L, initial.usage.validForMs)
        assertNull(initial.reusableAt(5000L, 4000L, false))
        assertNull(sample().reusableAt(5000L, 10000L, false))
    }

    @Test fun clockRegressionAndForcedRefreshRejectReuse() {
        val initial = sample()
        assertNull(initial.reusableAt(999L, 4000L, false))
        assertNull(initial.reusableAt(1001L, 4000L, true))
    }

    @Test fun primaryRefreshCannotRenewSecondaryAge() {
        val oldSecondary = sample(id = secondary).toVolume("System", "/system", false)
        val newPrimary = sample(time = 4900L).toVolume("Data", "/data", true)
        val stillCurrent = requireNotNull(oldSecondary.reusableStorageVolume(4999L))
        assertEquals(1000L, stillCurrent.usageReading?.sampledAt?.elapsedRealtimeMs)
        assertEquals(4900L, newPrimary.usageReading?.sampledAt?.elapsedRealtimeMs)
        assertEquals(secondary, stillCurrent.usageReading?.instance)
        assertNull(oldSecondary.reusableStorageVolume(5000L))
        assertNotNull(newPrimary.reusableStorageVolume(5000L))
    }

    @Test fun equalCapacityDoesNotMakeSamplesInterchangeable() {
        val a = sample(id = primary)
        val b = sample(id = secondary)
        assertEquals(a.usage.value, b.usage.value, 0f)
        assertNotEquals(a.usage, b.usage)
    }

    @Test fun reservedFreeSpaceDoesNotCountAsOccupied() {
        val time = MetricSampleTime(1L, 0L)
        val sample = requireNotNull(StorageCapacitySample.create(1000L, 300L, primary, time, 4000L, 400L))
        val volume = sample.toVolume("Data", "/data", true)
        assertEquals(600L, volume.usedBytes)
        assertEquals(300L, volume.availableBytes)
        assertEquals(400L, volume.freeBytes)
        assertEquals(100L, volume.reservedFreeBytes)
        assertEquals(60f, volume.usedPercent, 0f)
        assertNull(StorageCapacitySample.create(1000L, 300L, primary, time, 4000L, 200L))
    }
}
