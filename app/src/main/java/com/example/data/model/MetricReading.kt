package com.example.data.model

/**
 * ET-01 foundation. A reading's quantity is independent of its source, quality,
 * availability and age. This contract is deliberately independent of Android APIs
 * so that validation can be deterministic and consumers can migrate incrementally.
 */
enum class MetricUnit { PERCENT, COUNT, BYTES, KILOHERTZ, CELSIUS, MILLISECONDS, MICROAMPERES, RATIO, TEXT }
enum class MetricScope { SYSTEM, PROCESS, VOLUME, SENSOR }
enum class MetricSource {
    PROC_STAT, PROC_LOADAVG, CPU_FREQUENCY_SYSFS, PROCESS_CPU_CLOCK,
    ACTIVITY_MANAGER, PROC_MEMINFO, STAT_FS, BATTERY_MANAGER, BATTERY_BROADCAST,
    THERMAL_SYSFS, POWER_MANAGER, ANDROID_BUILD, SYSTEM_CLOCK, EGL
}
enum class MetricQuality { MEASURED, DERIVED, ESTIMATED }
enum class MetricAvailability { LOADING, AVAILABLE, UNSUPPORTED, RESTRICTED, UNAVAILABLE, ERROR }
enum class MetricFreshness { FRESH, CACHED, STALE, UNKNOWN }
enum class MetricIssue { NOT_COLLECTED, API_UNSUPPORTED, ACCESS_DENIED, SOURCE_MISSING, INVALID_VALUE, COLLECTION_FAILED }

/** Local, stable identities for quantities with multiple simultaneous instances.
 * Adapters must supply opaque keys, not raw filesystem paths or device identifiers.
 */
sealed interface MetricInstance {
    data class CpuCore(val index: Int) : MetricInstance {
        init { require(index >= 0) }
    }
    data class StorageVolume(val key: String) : MetricInstance {
        init { require(key.isNotBlank()) }
    }
    data class ThermalZone(val key: String) : MetricInstance {
        init { require(key.isNotBlank()) }
    }
}

enum class MetricQuantity(
    val unit: MetricUnit,
    val scope: MetricScope,
    private vararg val sources: MetricSource
) {
    CPU_GLOBAL_USAGE(MetricUnit.PERCENT, MetricScope.SYSTEM, MetricSource.PROC_STAT),
    CPU_LOAD_AVERAGE(MetricUnit.COUNT, MetricScope.SYSTEM, MetricSource.PROC_LOADAVG),
    CPU_FREQUENCY(MetricUnit.KILOHERTZ, MetricScope.SENSOR, MetricSource.CPU_FREQUENCY_SYSFS),
    CPU_FREQUENCY_POSITION(MetricUnit.PERCENT, MetricScope.SENSOR, MetricSource.CPU_FREQUENCY_SYSFS),
    CPU_PROCESS_USAGE(MetricUnit.PERCENT, MetricScope.PROCESS, MetricSource.PROCESS_CPU_CLOCK),
    RAM_TOTAL(MetricUnit.BYTES, MetricScope.SYSTEM, MetricSource.ACTIVITY_MANAGER, MetricSource.PROC_MEMINFO),
    RAM_AVAILABLE(MetricUnit.BYTES, MetricScope.SYSTEM, MetricSource.ACTIVITY_MANAGER, MetricSource.PROC_MEMINFO),
    RAM_USAGE(MetricUnit.PERCENT, MetricScope.SYSTEM, MetricSource.ACTIVITY_MANAGER, MetricSource.PROC_MEMINFO),
    STORAGE_TOTAL(MetricUnit.BYTES, MetricScope.VOLUME, MetricSource.STAT_FS),
    STORAGE_AVAILABLE(MetricUnit.BYTES, MetricScope.VOLUME, MetricSource.STAT_FS),
    STORAGE_USAGE(MetricUnit.PERCENT, MetricScope.VOLUME, MetricSource.STAT_FS),
    BATTERY_LEVEL(MetricUnit.PERCENT, MetricScope.SENSOR, MetricSource.BATTERY_MANAGER, MetricSource.BATTERY_BROADCAST),
    BATTERY_TEMPERATURE(MetricUnit.CELSIUS, MetricScope.SENSOR, MetricSource.BATTERY_BROADCAST),
    BATTERY_CURRENT(MetricUnit.MICROAMPERES, MetricScope.SENSOR, MetricSource.BATTERY_MANAGER),
    THERMAL_ZONE_TEMPERATURE(MetricUnit.CELSIUS, MetricScope.SENSOR, MetricSource.THERMAL_SYSFS),
    THERMAL_HEADROOM(MetricUnit.RATIO, MetricScope.SYSTEM, MetricSource.POWER_MANAGER),
    UPTIME(MetricUnit.MILLISECONDS, MetricScope.SYSTEM, MetricSource.SYSTEM_CLOCK),
    GPU_RENDERER(MetricUnit.TEXT, MetricScope.SYSTEM, MetricSource.EGL);

    fun accepts(source: MetricSource): Boolean = source in sources

    internal fun acceptsInstance(instance: MetricInstance?): Boolean = when (this) {
        CPU_FREQUENCY, CPU_FREQUENCY_POSITION -> instance is MetricInstance.CpuCore
        STORAGE_TOTAL, STORAGE_AVAILABLE, STORAGE_USAGE -> instance is MetricInstance.StorageVolume
        THERMAL_ZONE_TEMPERATURE -> instance is MetricInstance.ThermalZone
        else -> instance == null
    }

    internal fun acceptsValue(value: Any): Boolean {
        if (unit == MetricUnit.TEXT) return value is String && value.isNotBlank()
        if (value !is Number) return false
        val number = value.toDouble()
        if (!number.isFinite()) return false
        return when (unit) {
            MetricUnit.PERCENT -> number in 0.0..100.0
            MetricUnit.BYTES, MetricUnit.KILOHERTZ, MetricUnit.MILLISECONDS ->
                (value is Long || value is Int) && number >= 0.0
            MetricUnit.COUNT, MetricUnit.RATIO -> number >= 0.0
            MetricUnit.CELSIUS -> number >= -273.15
            MetricUnit.MICROAMPERES -> true // signed; zero is a legitimate measurement
            MetricUnit.TEXT -> false
        }
    }
}

/** Monotonic time is used for age; wall time is for display/export only. */
data class MetricSampleTime(val elapsedRealtimeMs: Long, val wallTimeMs: Long) {
    init { require(elapsedRealtimeMs >= 0L) }
}

/**
 * An unavailable reading cannot carry a numeric substitute. A cached value keeps
 * its original sample time, never the time at which it was reused.
 * No Throwable, raw file path, device identifier or raw exception message is retained.
 */
sealed interface MetricReading<out T : Any> {
    val quantity: MetricQuantity
    val source: MetricSource?
    val availability: MetricAvailability
    val instance: MetricInstance?

    data class Available<T : Any>(
        override val quantity: MetricQuantity,
        override val source: MetricSource,
        val value: T,
        val quality: MetricQuality,
        val sampledAt: MetricSampleTime,
        val validForMs: Long,
        val fromCache: Boolean = false,
        override val instance: MetricInstance? = null
    ) : MetricReading<T> {
        override val availability = MetricAvailability.AVAILABLE

        init {
            require(quantity.accepts(source)) { "Source does not measure this quantity" }
            require(quantity.acceptsInstance(instance)) { "Invalid or missing metric instance" }
            require(quantity.acceptsValue(value)) { "Invalid value for quantity" }
            require(validForMs > 0L) { "Validity must be positive" }
        }

        fun freshnessAt(nowElapsedRealtimeMs: Long): MetricFreshness {
            if (nowElapsedRealtimeMs < sampledAt.elapsedRealtimeMs) return MetricFreshness.UNKNOWN
            val age = nowElapsedRealtimeMs - sampledAt.elapsedRealtimeMs
            return when {
                age >= validForMs -> MetricFreshness.STALE
                fromCache -> MetricFreshness.CACHED
                else -> MetricFreshness.FRESH
            }
        }

        /** Retains original measurement time, source and quality. */
        fun cached(): Available<T> = copy(fromCache = true)

        /** Only a current reading can be used for live decisions. */
        fun currentValueAt(nowElapsedRealtimeMs: Long): T? =
            when (freshnessAt(nowElapsedRealtimeMs)) {
                MetricFreshness.FRESH, MetricFreshness.CACHED -> value
                MetricFreshness.STALE, MetricFreshness.UNKNOWN -> null
            }
    }

    data class Missing(
        override val quantity: MetricQuantity,
        override val source: MetricSource? = null,
        override val availability: MetricAvailability,
        val issue: MetricIssue,
        val attemptedAt: MetricSampleTime? = null,
        override val instance: MetricInstance? = null
    ) : MetricReading<Nothing> {
        init {
            require(source == null || quantity.accepts(source))
            // Discovery may fail before an instance can be identified.
            require(instance == null || quantity.acceptsInstance(instance))
            require(
                when (availability) {
                    MetricAvailability.LOADING -> issue == MetricIssue.NOT_COLLECTED
                    MetricAvailability.UNSUPPORTED -> issue == MetricIssue.API_UNSUPPORTED
                    MetricAvailability.RESTRICTED -> issue == MetricIssue.ACCESS_DENIED
                    MetricAvailability.UNAVAILABLE -> issue == MetricIssue.SOURCE_MISSING
                    MetricAvailability.ERROR -> issue == MetricIssue.INVALID_VALUE || issue == MetricIssue.COLLECTION_FAILED
                    MetricAvailability.AVAILABLE -> false
                }
            ) { "Inconsistent availability and issue" }
            if (availability != MetricAvailability.LOADING) requireNotNull(attemptedAt)
        }
    }
}
