package com.example.data.model

/** A coherent StatFs sample. No refresh of another volume can change its age. */
internal data class StorageCapacitySample private constructor(
    val total: MetricReading.Available<Long>,
    val available: MetricReading.Available<Long>,
    val usage: MetricReading.Available<Float>
) {
    fun reusableAt(nowMs: Long, requestedTtlMs: Long, forceRefresh: Boolean): StorageCapacitySample? {
        require(requestedTtlMs > 0)
        if (forceRefresh || usage.currentValueAt(nowMs) == null ||
            nowMs - usage.sampledAt.elapsedRealtimeMs >= requestedTtlMs
        ) return null
        // A stricter consumer may shorten validity, never extend the original validity.
        val ttl = minOf(usage.validForMs, requestedTtlMs)
        return copy(
            total = total.copy(validForMs = ttl).cached(),
            available = available.copy(validForMs = ttl).cached(),
            usage = usage.copy(validForMs = ttl).cached()
        )
    }

    fun toVolume(name: String, path: String, isPrimary: Boolean): StorageVolumeInfo =
        StorageVolumeInfo(
            name = name, path = path, totalBytes = total.value,
            usedBytes = total.value - available.value, availableBytes = available.value,
            usedPercent = usage.value, isPrimary = isPrimary, usageReading = usage
        )

    companion object {
        fun create(total: Long?, available: Long?, instance: MetricInstance.StorageVolume,
                   sampledAt: MetricSampleTime, ttlMs: Long): StorageCapacitySample? {
            val (capacity, free) = validUsagePair(total, available) ?: return null
            val percent = ((capacity - free).toDouble() / capacity.toDouble() * 100.0).toFloat()
            return StorageCapacitySample(
                MetricReading.Available(MetricQuantity.STORAGE_TOTAL, MetricSource.STAT_FS,
                    capacity, MetricQuality.MEASURED, sampledAt, ttlMs, instance = instance),
                MetricReading.Available(MetricQuantity.STORAGE_AVAILABLE, MetricSource.STAT_FS,
                    free, MetricQuality.MEASURED, sampledAt, ttlMs, instance = instance),
                MetricReading.Available(MetricQuantity.STORAGE_USAGE, MetricSource.STAT_FS,
                    percent, MetricQuality.DERIVED, sampledAt, ttlMs, instance = instance)
            )
        }
    }
}

internal fun StorageVolumeInfo.reusableStorageVolume(nowMs: Long): StorageVolumeInfo? {
    val reading = usageReading ?: return null
    if (reading.currentValueAt(nowMs) == null) return null
    return copy(usageReading = reading.cached())
}
