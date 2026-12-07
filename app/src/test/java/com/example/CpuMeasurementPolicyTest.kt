package com.example

import com.example.data.collector.*
import org.junit.Assert.*
import org.junit.Test

class CpuMeasurementPolicyTest {
    private fun ticks(line: String) = requireNotNull(parseAggregateCpuTicks(line))

    @Test fun guestCountersAreNotCountedTwice() {
        val first = ticks("cpu 100 20 30 400 10 5 5 0 20 3")
        val next = ticks("cpu 120 20 40 460 10 5 5 0 35 3")
        assertEquals(100f / 3f, (globalCpuDelta(first, next) as CpuDelta.Available).percent, 0.001f)
    }

    @Test fun zeroAndFullLoadAreValidMeasurements() {
        val baseline = ticks("cpu 100 0 0 100")
        assertEquals(CpuDelta.Available(0f), globalCpuDelta(baseline, ticks("cpu 100 0 0 200")))
        assertEquals(CpuDelta.Available(100f), globalCpuDelta(baseline, ticks("cpu 200 0 0 100")))
    }

    @Test fun firstSampleResetAndNoDeltaAreNotZero() {
        val baseline = ticks("cpu 100 0 0 100 50")
        assertEquals(CpuDelta.Missing(CpuDeltaIssue.FIRST_SAMPLE), globalCpuDelta(null, baseline))
        assertEquals(CpuDelta.Missing(CpuDeltaIssue.NO_ELAPSED_TICKS), globalCpuDelta(baseline, baseline))
        assertEquals(CpuDelta.Missing(CpuDeltaIssue.COUNTER_REGRESSION),
            globalCpuDelta(baseline, ticks("cpu 120 0 0 120 49")))
        assertEquals(CpuDelta.Missing(CpuDeltaIssue.FORMAT_CHANGED),
            globalCpuDelta(baseline, ticks("cpu 120 0 0 120")))
    }

    @Test fun malformedCountersCannotShiftColumns() {
        assertNull(parseAggregateCpuTicks("cpu 100 invalid 20 100 10"))
        assertNull(parseAggregateCpuTicks("cpu0 100 0 20 100"))
        assertNull(parseAggregateCpuTicks("cpu -1 0 20 100"))
        assertNull(parseAggregateCpuTicks("cpu 100 0"))
    }

    @Test fun overflowIsExplicit() {
        assertEquals(CpuDelta.Missing(CpuDeltaIssue.OVERFLOW),
            globalCpuDelta(ticks("cpu 0 0 0 0"), ticks("cpu ${Long.MAX_VALUE} 1 0 0")))
    }

    @Test fun loadAverageIsNotAPercentage() {
        assertEquals(CpuLoadAverages(12.5, 3.25, 0.0), parseCpuLoadAverages("12.50 3.25 0.00 1/300 1"))
        assertNull(parseCpuLoadAverages("NaN 1 2"))
        assertNull(parseCpuLoadAverages("-1 1 2"))
    }

    @Test fun processCapacityUsesDeclaredDenominator() {
        assertEquals(25f, processCapacityPercent(1000, 2000, 100, 1100, 4, 4))
        assertEquals(0f, processCapacityPercent(1000, 2000, 100, 100, 4, 4))
        assertNull(processCapacityPercent(1000, 2000, 100, 1100, 4, 8))
        assertNull(processCapacityPercent(1000, 2000, 100, 99, 4, 4))
        assertNull(processCapacityPercent(1000, 2000, 0, 5000, 4, 4))
    }

    @Test fun nonContiguousTopologyAndUnknownOnlineState() {
        assertEquals(setOf(0, 1, 2, 4, 7, 8), parseCpuList("0-2,4,7-8"))
        assertNull(parseCpuList("0-2,2"))
        assertNull(parseCpuList("8-3"))
        assertNull(parseCpuList("0-99999999"))
        assertEquals(CpuOnlineState.ONLINE, cpuOnlineState(4, setOf(0, 4), null))
        assertEquals(CpuOnlineState.OFFLINE, cpuOnlineState(2, setOf(0, 4), null))
        assertEquals(CpuOnlineState.UNKNOWN, cpuOnlineState(0, null, null))
    }
}
