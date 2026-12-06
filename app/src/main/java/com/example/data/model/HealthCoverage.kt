package com.example.data.model

enum class SystemHealthStatus(val label: String) {
    OPTIMAL("ÓTIMO"),
    WARNING("ATENÇÃO"),
    CRITICAL("CRÍTICO"),
    NOT_EVALUATED("NÃO AVALIADO"),
    PARTIAL("PARCIAL")
}

/** Absence of a check is independent of the severity of observed checks. */
internal enum class CheckSeverity { NORMAL, WARNING, CRITICAL }
internal data class HealthAssessment(
    val status: SystemHealthStatus,
    val assessed: Int,
    val expected: Int
)

internal fun assessHealth(checks: List<CheckSeverity?>): HealthAssessment {
    val assessed = checks.count { it != null }
    val status = when {
        CheckSeverity.CRITICAL in checks -> SystemHealthStatus.CRITICAL
        CheckSeverity.WARNING in checks -> SystemHealthStatus.WARNING
        assessed == 0 -> SystemHealthStatus.NOT_EVALUATED
        assessed < checks.size -> SystemHealthStatus.PARTIAL
        else -> SystemHealthStatus.OPTIMAL
    }
    return HealthAssessment(status, assessed, checks.size)
}

/** A capacity and its available amount must come from a single successful source. */
internal fun validUsagePair(total: Long?, available: Long?): Pair<Long, Long>? {
    if (total == null || available == null || total <= 0L || available < 0L || available > total) return null
    return total to available
}
