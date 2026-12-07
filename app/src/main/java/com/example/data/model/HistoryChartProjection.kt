package com.example.data.model

data class HistoryChartPoint(val elapsedMs: Long, val xFraction: Float, val value: Float)

/** A chart consumes only one explicitly selected identity; gaps and other identities split paths. */
data class HistoryChartProjection(
    val segments: List<List<HistoryChartPoint>>,
    val minimum: Float?,
    val maximum: Float?,
    val lastSample: HistoryChartPoint?,
    val sourceLabel: String? = null
)

/** The x-axis uses elapsed time, not sample index. lastSample is historical, never a freshness claim. */
internal fun projectPercentHistory(
    events: List<HistoryEvent<HistorySeriesKey>>,
    key: HistorySeriesKey
): HistoryChartProjection {
    require(key.quantity.unit == MetricUnit.PERCENT)
    if (events.isEmpty()) return HistoryChartProjection(emptyList(), null, null, null)
    val first = events.first().atMs
    val last = events.last().atMs
    require(first >= 0L && events.zipWithNext().all { (a, b) -> a.atMs <= b.atMs })
    val duration = last - first
    val segments = mutableListOf<List<HistoryChartPoint>>()
    var segment = mutableListOf<HistoryChartPoint>()
    fun close() {
        if (segment.isNotEmpty()) segments.add(segment.toList())
        segment = mutableListOf()
    }
    events.forEach { event ->
        if (event is HistoryEvent.Point && event.key == key && event.value.isFinite() && event.value in 0f..100f) {
            val x = if (duration == 0L) 0.5f else ((event.atMs - first).toDouble() / duration).toFloat()
            segment.add(HistoryChartPoint(event.atMs, x, event.value))
        } else close()
    }
    close()
    val points = segments.flatten()
    return HistoryChartProjection(segments, points.minOfOrNull { it.value },
        points.maxOfOrNull { it.value }, points.lastOrNull())
}
