package com.example.data.collector

import com.example.data.model.BatterySnapshot
import com.example.data.model.ThermalSnapshot
import com.example.data.model.DiagnosticStatus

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

// The official system state describes throttling, not an arbitrary sensor's temperature.
internal fun systemThermalAssessment(thermal: ThermalSnapshot): DiagnosticStatus {
    val severity = if (thermal.statusCode != null) officialThermalSeverity(thermal.statusCode)
    else when (thermal.thermalStatusLabel) {
        "Normal" -> OfficialThermalSeverity.NONE
        "Moderada" -> OfficialThermalSeverity.LIGHT
        "Elevada" -> OfficialThermalSeverity.MODERATE
        "Severa" -> OfficialThermalSeverity.SEVERE
        "Crítica" -> OfficialThermalSeverity.CRITICAL
        "Emergência" -> OfficialThermalSeverity.EMERGENCY
        "Corte Térmico" -> OfficialThermalSeverity.SHUTDOWN
        else -> null
    }
    return when (severity) {
        OfficialThermalSeverity.NONE -> DiagnosticStatus.PASS
        OfficialThermalSeverity.LIGHT, OfficialThermalSeverity.MODERATE,
        OfficialThermalSeverity.SEVERE -> DiagnosticStatus.WARNING
        OfficialThermalSeverity.CRITICAL, OfficialThermalSeverity.EMERGENCY,
        OfficialThermalSeverity.SHUTDOWN -> DiagnosticStatus.CRITICAL
        null -> DiagnosticStatus.UNAVAILABLE
    }
}

/** Separate battery check; legacy diagnostic thresholds 42/48 C are explicit app
 * heuristics, not OEM shutdown limits or an estimate of battery wear. */
internal fun batteryAssessment(battery: BatterySnapshot): DiagnosticStatus {
    val temp = battery.temperatureCelsius?.takeIf { it.isFinite() }
    val health = battery.healthCode
    val criticalHealth = if (health != null) health in setOf(3, 4, 5, 6)
        else battery.healthLabel in setOf("Sobreaquecimento", "Sobretensão", "Falha não especificada",
            "Falha: bateria reportada como morta", "Degradada / Sem carga")
    val cold = if (health != null) health == 7 else battery.healthLabel == "Fria"
    val good = if (health != null) health == 2 else battery.healthLabel == "Boa"
    return when {
        criticalHealth || (temp != null && temp >= 48f) -> DiagnosticStatus.CRITICAL
        cold || (temp != null && temp >= 42f) -> DiagnosticStatus.WARNING
        battery.levelPercent != null && battery.levelPercent <= 15 &&
            (battery.statusCode == 3 || battery.statusLabel in listOf("Em descarga", "A descarregar")) -> DiagnosticStatus.WARNING
        !good || battery.levelPercent == null || temp == null -> DiagnosticStatus.UNAVAILABLE
        else -> DiagnosticStatus.PASS
    }
}
