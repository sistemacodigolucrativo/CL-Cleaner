package com.example.ui

import com.example.data.collector.currentAt
import com.example.data.model.*

/** Main-thread history of accepted publications only. Rejected/cancelled requests cannot add points. */
internal class SnapshotHistoryCoordinator {
    private val ram = TemporalHistory<HistorySeriesKey>(48, 10_000L)
    private val cpu = TemporalHistory<HistorySeriesKey>(48, 10_000L)
    private val cpuKey = HistorySeriesKey(MetricQuantity.CPU_GLOBAL_USAGE, MetricSource.PROC_STAT,
        null, MetricQuality.DERIVED)

    fun accept(raw: SystemOverviewState, now: Long): SystemOverviewState {
        val snapshot = raw.currentAt(now)
        val sampled = snapshot.sampleTimes?.started
        val source = snapshot.ram.usageSource
        val ramValue = snapshot.ram.usagePercent
        val cpuValue = snapshot.cpu.usagePercent
        ram.observe(now, if (sampled != null && snapshot.ram.usageAvailable &&
            source != null && MetricQuantity.RAM_USAGE.accepts(source) && ramValue in 0f..100f)
            HistorySample(HistorySeriesKey(MetricQuantity.RAM_USAGE, source, null, MetricQuality.DERIVED),
                ramValue, sampled, 10_000L) else null)
        val typed = snapshot.cpu.globalUsageReading
        if (typed != null) cpu.observeMetric(now, typed)
        else cpu.observe(now, if (sampled != null && cpuValue != null && cpuValue in 0f..100f &&
            snapshot.cpu.usageSourceLabel == "Kernel /proc/stat")
            HistorySample(cpuKey, cpuValue, sampled, 10_000L) else null)
        return project(snapshot)
    }

    fun breakSeries(snapshot: SystemOverviewState, now: Long): SystemOverviewState {
        ram.pause(now)
        cpu.pause(now)
        return project(snapshot)
    }

    private fun project(snapshot: SystemOverviewState): SystemOverviewState {
        val events = ram.snapshot()
        val key = events.filterIsInstance<HistoryEvent.Point<HistorySeriesKey>>().lastOrNull()?.key
        val ramPlot = if (key == null) HistoryChartProjection(emptyList(), null, null, null)
        else projectPercentHistory(events, key).copy(sourceLabel = when (key.source) {
            MetricSource.ACTIVITY_MANAGER -> "ActivityManager"
            MetricSource.PROC_MEMINFO -> "/proc/meminfo"
            else -> key.source.name
        })
        val cpuPlot = projectPercentHistory(cpu.snapshot(), cpuKey).copy(sourceLabel = "/proc/stat")
        return snapshot.copy(
            ramSeries = ramPlot, cpuSeries = cpuPlot,
            ramHistory = ramPlot.segments.flatten().map { it.value },
            cpuHistory = cpuPlot.segments.flatten().map { it.value }
        )
    }
}
