package com.example

import com.example.data.model.*
import com.example.ui.SnapshotHistoryCoordinator
import org.junit.Assert.*
import org.junit.Test

class SnapshotHistoryCoordinatorTest {
    private fun reading(t: Long, source: MetricSource = MetricSource.ACTIVITY_MANAGER,
                        ram: Float = 0f, cpuSource: String = "Kernel /proc/stat") =
        SystemOverviewState(
            ram = RamSnapshot(usageAvailable = true, usagePercent = ram, usageSource = source),
            cpu = CpuSnapshot(usagePercent = 25f, usageSourceLabel = cpuSource),
            sampleTimes = SampleTimes(started = t)
        )

    @Test fun acceptedPublicationsPreserveZeroAndSplitPauseAndMissingSamples() {
        val h = SnapshotHistoryCoordinator()
        val first = h.accept(reading(1000), 1001)
        assertEquals(0f, first.ramSeries?.lastSample?.value)
        h.breakSeries(first, 1100)
        val resumed = h.accept(reading(1200, ram = 10f), 1201)
        assertEquals(listOf(1, 1), resumed.ramSeries?.segments?.map { it.size })
        h.accept(SystemOverviewState(sampleTimes = SampleTimes(1300)), 1301)
        val next = h.accept(reading(1400, ram = 20f), 1401)
        assertEquals(listOf(1, 1, 1), next.ramSeries?.segments?.map { it.size })
    }

    @Test fun changedRamProviderAndAlternativeCpuNeverMixQuantities() {
        val h = SnapshotHistoryCoordinator()
        h.accept(reading(1000), 1001)
        val alt = h.accept(reading(1500, MetricSource.PROC_MEMINFO, 40f,
            "Load average (/proc/loadavg)"), 1501)
        assertEquals("/proc/meminfo", alt.ramSeries?.sourceLabel)
        assertEquals(listOf(40f), alt.ramHistory)
        assertEquals(listOf(25f), alt.cpuHistory)
        val returned = h.accept(reading(2000, MetricSource.PROC_MEMINFO, 41f), 2001)
        assertEquals(listOf(1, 1), returned.cpuSeries?.segments?.map { it.size })
    }

    @Test fun expiredAcquisitionCannotEnterHistory() {
        val h = SnapshotHistoryCoordinator()
        val state = h.accept(reading(1000), 11000)
        assertTrue(state.ramHistory.isEmpty())
        assertTrue(state.cpuHistory.isEmpty())
    }
}
