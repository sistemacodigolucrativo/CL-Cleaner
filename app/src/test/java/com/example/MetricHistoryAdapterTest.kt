package com.example

import com.example.data.model.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MetricHistoryAdapterTest {
    @Test fun identityAndOriginalTimeArePreservedAcrossProvenanceChanges() {
        val h = TemporalHistory<HistorySeriesKey>(20, 100)
        val r = MetricReading.Available(MetricQuantity.RAM_USAGE, MetricSource.ACTIVITY_MANAGER,
            0f, MetricQuality.DERIVED, MetricSampleTime(1, 50), 100)
        h.observeMetric(2, r)
        assertEquals(HistoryEvent.Point(HistorySeriesKey(r.quantity, r.source, null, r.quality),
            0f, 1), h.snapshot().single())
        h.observeMetric(3, r.cached())
        assertEquals(1, h.snapshot().size)
        val second = r.copy(source = MetricSource.PROC_MEMINFO, sampledAt = MetricSampleTime(4, 999))
        h.observeMetric(4, second)
        assertEquals(HistoryEvent.Gap(HistoryGapReason.SOURCE_CHANGED, 4), h.snapshot().takeLast(2).first())
        h.observeMetric(5, second.copy(quality = MetricQuality.ESTIMATED, sampledAt = MetricSampleTime(5, 999)))
        assertEquals(HistoryEvent.Gap(HistoryGapReason.SOURCE_CHANGED, 5), h.snapshot().takeLast(2).first())
        val cpu = MetricReading.Available(MetricQuantity.CPU_GLOBAL_USAGE, MetricSource.PROC_STAT,
            25f, MetricQuality.MEASURED, MetricSampleTime(6, 999), 100)
        h.observeMetric(6, cpu)
        assertEquals(HistoryEvent.Gap(HistoryGapReason.SOURCE_CHANGED, 6), h.snapshot().takeLast(2).first())
        val freq = MetricReading.Available(MetricQuantity.CPU_FREQUENCY_POSITION,
            MetricSource.CPU_FREQUENCY_SYSFS, 50f, MetricQuality.ESTIMATED,
            MetricSampleTime(7, 999), 100, instance = MetricInstance.CpuCore(0))
        h.observeMetric(7, freq)
        h.observeMetric(8, freq.copy(instance = MetricInstance.CpuCore(1), sampledAt = MetricSampleTime(8, 999)))
        assertEquals(HistoryEvent.Gap(HistoryGapReason.SOURCE_CHANGED, 8), h.snapshot().takeLast(2).first())
        h.observeMetric(9, MetricReading.Missing(MetricQuantity.CPU_GLOBAL_USAGE,
            MetricSource.PROC_STAT, MetricAvailability.RESTRICTED, MetricIssue.ACCESS_DENIED,
            MetricSampleTime(9, 999)))
        assertEquals(HistoryEvent.Gap(HistoryGapReason.MISSING, 9), h.snapshot().last())
    }
}
