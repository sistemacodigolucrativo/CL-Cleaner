package com.example

import com.example.data.collector.currentAt
import com.example.data.collector.nextExpiry
import com.example.data.model.*
import org.junit.Assert.*
import org.junit.Test

class SnapshotFreshnessTest {
    private val state = SystemOverviewState(
        ram = RamSnapshot(usageAvailable = true, usagePercent = 99f, cachedBytes = 12L),
        cpu = CpuSnapshot(usagePercent = 70f, usageSourceLabel = "Escala de frequência (cpufreq)"),
        battery = BatterySnapshot(levelPercent = 30),
        sampleTimes = SampleTimes(1000L, details = 500L, cores = 800L)
    )

    @Test fun deadlinesDoNotRestartOnReuse() {
        assertEquals(1L, state.nextExpiry(1999L))
        val first = state.currentAt(2000L)
        assertNull(first.cpu.usagePercent)
        assertEquals(12L, first.ram.cachedBytes)
        assertNull(first.currentAt(2500L).ram.cachedBytes)
        assertEquals(SystemHealthStatus.CRITICAL, first.overallStatus)
        assertEquals(30, first.currentAt(10999L).battery.levelPercent)
        val expired = first.currentAt(11000L)
        assertNull(expired.battery.levelPercent)
        assertFalse(expired.ram.usageAvailable)
        assertEquals(SystemHealthStatus.NOT_EVALUATED, expired.overallStatus)
        assertNull(expired.nextExpiry(11000L))
    }

    @Test fun regressionDoesNotMakeGlobalSamplesCurrent() {
        val invalid = state.currentAt(400L)
        assertFalse(invalid.ram.usageAvailable)
        assertNull(invalid.battery.levelPercent)
        assertNull(invalid.cpu.usagePercent)
    }

    @Test fun thermalSourcesExpireIndependentlyAcrossRepeatedProjection() {
        val zones = listOf(ThermalZoneReading("cpu", 41f), ThermalZoneReading("soc", 39f))
        val raw = state.copy(thermal = ThermalSnapshot(zones = zones),
            sampleTimes = SampleTimes(1000L, zones = listOf(500L, 1000L), primary = 1))
        val reduced = raw.currentAt(3500L)
        assertEquals(listOf(zones.last()), reduced.thermal.zones)
        assertEquals(39f, reduced.currentAt(3999L).thermal.deviceTempCelsius)
        assertNull(reduced.currentAt(4000L).thermal.deviceTempCelsius)
    }

    @Test fun batteryThermalFallbackExpiresAtItsOwnDeadlineWithoutNewEmission() {
        val raw = SystemOverviewState(
            battery = BatterySnapshot(levelPercent = 73, temperatureCelsius = 44f),
            sampleTimes = SampleTimes(started = 1000L)
        )
        assertEquals(1L, raw.nextExpiry(3999L))
        assertEquals(44f, raw.currentAt(3999L).thermal.deviceTempCelsius)
        val expired = raw.currentAt(4000L)
        assertNull(expired.thermal.deviceTempCelsius)
        assertEquals(73, expired.battery.levelPercent)
        assertEquals(7000L, expired.nextExpiry(4000L))
    }
}
