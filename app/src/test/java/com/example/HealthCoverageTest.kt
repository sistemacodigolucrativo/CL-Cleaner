package com.example

import com.example.data.model.CheckSeverity
import com.example.data.model.HealthAssessment
import com.example.data.model.SystemHealthStatus
import com.example.data.model.SystemOverviewState
import com.example.data.model.assessHealth
import com.example.data.model.validUsagePair
import org.junit.Assert.*
import org.junit.Test

class HealthCoverageTest {
    @Test fun initialStateIsNotEvaluated() {
        val state = SystemOverviewState()
        assertEquals(SystemHealthStatus.NOT_EVALUATED, state.overallStatus)
        assertFalse(state.ram.usageAvailable)
        assertFalse(state.storage.usageAvailable)
    }

    @Test fun absentChecksDoNotImplyOptimal() {
        assertEquals(HealthAssessment(SystemHealthStatus.NOT_EVALUATED, 0, 0), assessHealth(emptyList()))
        assertEquals(HealthAssessment(SystemHealthStatus.NOT_EVALUATED, 0, 2), assessHealth(listOf(null, null)))
        assertEquals(HealthAssessment(SystemHealthStatus.PARTIAL, 1, 2), assessHealth(listOf(CheckSeverity.NORMAL, null)))
    }

    @Test fun normalRequiresCompleteCoverage() {
        assertEquals(HealthAssessment(SystemHealthStatus.OPTIMAL, 2, 2), assessHealth(listOf(CheckSeverity.NORMAL, CheckSeverity.NORMAL)))
    }

    @Test fun knownWarningAndCriticalSurviveMissingChecks() {
        assertEquals(HealthAssessment(SystemHealthStatus.WARNING, 1, 2), assessHealth(listOf(CheckSeverity.WARNING, null)))
        val checks = listOf(CheckSeverity.WARNING, null, CheckSeverity.CRITICAL)
        assertEquals(HealthAssessment(SystemHealthStatus.CRITICAL, 2, 3), assessHealth(checks))
        assertEquals(assessHealth(checks), assessHealth(checks.reversed()))
    }

    @Test fun validZeroAvailableIsNotMissing() {
        assertEquals(1024L to 0L, validUsagePair(1024L, 0L))
        assertEquals(1024L to 1024L, validUsagePair(1024L, 1024L))
        assertEquals(Long.MAX_VALUE to 0L, validUsagePair(Long.MAX_VALUE, 0L))
    }

    @Test fun missingAndInvalidPairsAreRejected() {
        assertNull(validUsagePair(null, 0L))
        assertNull(validUsagePair(1024L, null))
        assertNull(validUsagePair(0L, 0L))
        assertNull(validUsagePair(-1L, 0L))
        assertNull(validUsagePair(1024L, -1L))
        assertNull(validUsagePair(1024L, 1025L))
    }
}
