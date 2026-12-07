package com.example

import com.example.data.collector.*
import com.example.data.model.*
import org.junit.Assert.*
import org.junit.Test

class ThermalConsumerPolicyTest {
    @Test fun officialThrottlingWinsAndUnknownCannotPass() {
        val expected = listOf(DiagnosticStatus.PASS, DiagnosticStatus.WARNING, DiagnosticStatus.WARNING,
            DiagnosticStatus.WARNING, DiagnosticStatus.CRITICAL, DiagnosticStatus.CRITICAL, DiagnosticStatus.CRITICAL)
        assertEquals(expected, (0..6).map { systemThermalAssessment(ThermalSnapshot(
            deviceTempCelsius = 20f, statusCode = it)) })
        assertEquals(DiagnosticStatus.UNAVAILABLE, systemThermalAssessment(ThermalSnapshot(deviceTempCelsius = 25f)))
        assertEquals(DiagnosticStatus.UNAVAILABLE, systemThermalAssessment(ThermalSnapshot(statusCode = 99,
            thermalStatusLabel = "Normal")))
    }

    @Test fun arbitrarySensorTemperatureIsNotAnOfficialStatus() {
        assertEquals(DiagnosticStatus.PASS, systemThermalAssessment(ThermalSnapshot(
            statusCode = 0, deviceTempCelsius = 80f, tempSource = "Sensor soc")))
        assertEquals(DiagnosticStatus.CRITICAL, systemThermalAssessment(ThermalSnapshot(
            statusCode = 6, deviceTempCelsius = 20f)))
    }

    @Test fun batteryHealthIsIndependentAndUnknownIsNotPass() {
        assertEquals(DiagnosticStatus.UNAVAILABLE, batteryAssessment(BatterySnapshot(levelPercent = 70)))
        assertEquals(DiagnosticStatus.CRITICAL, batteryAssessment(BatterySnapshot(healthCode = 5)))
        assertEquals(DiagnosticStatus.WARNING, batteryAssessment(BatterySnapshot(healthCode = 7)))
        assertEquals(DiagnosticStatus.WARNING, batteryAssessment(BatterySnapshot(temperatureCelsius = 42f)))
        assertEquals(DiagnosticStatus.CRITICAL, batteryAssessment(BatterySnapshot(temperatureCelsius = 48f)))
        assertEquals(DiagnosticStatus.PASS, batteryAssessment(BatterySnapshot(
            healthCode = 2, levelPercent = 80, temperatureCelsius = 30f)))
    }

    @Test fun officialCriticalAndBatteryRiskStayDistinctAndExpire() {
        val state = SystemOverviewState(
            battery = BatterySnapshot(levelPercent = 70, temperatureCelsius = 20f, healthCode = 2),
            thermal = ThermalSnapshot(statusCode = 6, thermalStatusLabel = "Corte Térmico"),
            sampleTimes = SampleTimes(started = 1000))
        assertEquals(SystemHealthStatus.CRITICAL, state.currentAt(10999).overallStatus)
        val expired = state.currentAt(11000)
        assertNull(expired.thermal.statusCode)
        assertEquals(SystemHealthStatus.NOT_EVALUATED, expired.overallStatus)
    }

    @Test fun sameTypeZonesHaveIndependentIdentities() {
        val a = ThermalZoneReading("cpu", 30f, "thermal-zone-0")
        val b = ThermalZoneReading("cpu", 40f, "thermal-zone-4")
        assertNotEquals(a.id, b.id)
        val old = TimedThermalZone(a.id!!, a, 100)
        val newer = TimedThermalZone(b.id!!, b, 200)
        val updated = old.copy(value = a.copy(temperatureCelsius = 32f), sampledAtMs = 300)
        val merged = replaceThermalZone(listOf(old, newer), old.key, updated)
        assertEquals(setOf("thermal-zone-0", "thermal-zone-4"), merged.map { it.value.id }.toSet())
        assertEquals(listOf(updated), validThermalZones(merged, 350, 100))
    }
}
