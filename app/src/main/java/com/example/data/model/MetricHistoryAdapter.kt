package com.example.data.model

/** A change of quantity, provider, instance or quality must split a series. */
internal data class HistorySeriesKey(
    val quantity: MetricQuantity,
    val source: MetricSource,
    val instance: MetricInstance?,
    val quality: MetricQuality
)

/** Numeric adapters preserve original monotonic time and TTL, never display time. */
internal fun TemporalHistory<HistorySeriesKey>.observeMetric(
    nowMs: Long,
    reading: MetricReading<Number>
) {
    when (reading) {
        is MetricReading.Available -> observe(nowMs, HistorySample(
            key = HistorySeriesKey(reading.quantity, reading.source, reading.instance, reading.quality),
            value = reading.value.toFloat(),
            sampledAtMs = reading.sampledAt.elapsedRealtimeMs,
            validForMs = reading.validForMs,
            fromCache = reading.fromCache
        ))
        is MetricReading.Missing -> observe(nowMs, null)
    }
}
