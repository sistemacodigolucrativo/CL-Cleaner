package com.example.data.collector

/** Conversion depends on the documented provider, never the magnitude of its value. */
internal fun thermalSysfsCelsius(rawMilliCelsius: Long?): Double? =
    rawMilliCelsius?.let { it / 1000.0 }?.takeIf { it >= -273.15 }

internal fun batteryBroadcastCelsius(rawTenths: Int?): Double? =
    rawTenths?.takeUnless { it == Int.MIN_VALUE }?.let { it / 10.0 }?.takeIf { it >= -273.15 }

internal fun batteryLevelPercent(level: Int?, scale: Int?): Int? {
    if (level == null || scale == null || scale <= 0 || level !in 0..scale) return null
    return ((level.toLong() * 100L + scale / 2L) / scale).toInt()
}

/** With target API >= 28, BatteryManager.getIntProperty uses MIN_VALUE for unsupported. */
internal fun batteryCurrentMicroamps(raw: Int?): Int? =
    raw?.takeUnless { it == Int.MIN_VALUE }

internal fun batteryVoltageMillivolts(raw: Int?): Int? = raw?.takeIf { it > 0 }

internal enum class OfficialThermalSeverity {
    NONE, LIGHT, MODERATE, SEVERE, CRITICAL, EMERGENCY, SHUTDOWN
}

internal fun officialThermalSeverity(raw: Int?): OfficialThermalSeverity? =
    raw?.let { OfficialThermalSeverity.entries.getOrNull(it) }

/** Headroom is a ratio, not degrees or a percentage clamped to 100. */
internal fun validThermalHeadroom(raw: Float?): Float? =
    raw?.takeIf { it.isFinite() && it >= 0f }

/** Identity is the zone's index, not its human-readable sensor type. */
internal fun thermalZoneIdentity(directoryName: String): String? {
    val match = Regex("thermal_zone([0-9]+)").matchEntire(directoryName) ?: return null
    val index = match.groupValues[1].toIntOrNull() ?: return null
    return "thermal-zone-$index"
}
