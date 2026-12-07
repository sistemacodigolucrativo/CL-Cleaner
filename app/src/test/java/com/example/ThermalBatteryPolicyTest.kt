package com.example

import com.example.data.collector.*
import org.junit.Assert.*
import org.junit.Test

class ThermalBatteryPolicyTest {
    @Test fun sourceDeterminesUnitsEvenAtSmallMagnitudes() {
        assertEquals(1.0, thermalSysfsCelsius(1000L)!!, 0.0)
        assertEquals(0.5, thermalSysfsCelsius(500L)!!, 0.0)
        assertEquals(-0.5, thermalSysfsCelsius(-500L)!!, 0.0)
        assertEquals(42.5, thermalSysfsCelsius(42500L)!!, 0.0)
        assertEquals(42.5, batteryBroadcastCelsius(425)!!, 0.0)
        assertNull(thermalSysfsCelsius(-274000L))
        assertNull(batteryBroadcastCelsius(Int.MIN_VALUE))
        assertNull(batteryBroadcastCelsius(-2740))
    }
    @Test fun validZeroIsDifferentFromInvalidBatteryLevel() {
        assertEquals(0, batteryLevelPercent(0, 100))
        assertEquals(100, batteryLevelPercent(200, 200))
        assertEquals(33, batteryLevelPercent(1, 3))
        assertNull(batteryLevelPercent(101, 100))
        assertNull(batteryLevelPercent(-1, 100))
        assertNull(batteryLevelPercent(1, 0))
    }
    @Test fun zeroAndSignedCurrentAreValid() {
        assertEquals(0, batteryCurrentMicroamps(0))
        assertEquals(-120000, batteryCurrentMicroamps(-120000))
        assertEquals(120000, batteryCurrentMicroamps(120000))
        assertNull(batteryCurrentMicroamps(Int.MIN_VALUE))
        assertNull(batteryCurrentMicroamps(null))
        assertNull(batteryVoltageMillivolts(0))
    }
    @Test fun officialStatusesAreExhaustiveAndUnknownIsNotNormal() {
        assertEquals(OfficialThermalSeverity.entries.toList(), (0..6).map { officialThermalSeverity(it) })
        assertNull(officialThermalSeverity(-1))
        assertNull(officialThermalSeverity(7))
        assertNull(officialThermalSeverity(null))
    }
    @Test fun headroomCanExceedOneButCannotBeInvalid() {
        assertEquals(1.4f, validThermalHeadroom(1.4f)!!, 0f)
        assertEquals(0f, validThermalHeadroom(0f)!!, 0f)
        assertNull(validThermalHeadroom(Float.NaN))
        assertNull(validThermalHeadroom(Float.POSITIVE_INFINITY))
        assertNull(validThermalHeadroom(-0.1f))
    }
    @Test fun zoneIdentityDoesNotDependOnType() {
        assertEquals("thermal-zone-0", thermalZoneIdentity("thermal_zone0"))
        assertEquals("thermal-zone-12", thermalZoneIdentity("thermal_zone12"))
        assertNotEquals(thermalZoneIdentity("thermal_zone1"), thermalZoneIdentity("thermal_zone2"))
        assertNull(thermalZoneIdentity("../thermal_zone1"))
        assertNull(thermalZoneIdentity("thermal_zone2147483648"))
    }
}
