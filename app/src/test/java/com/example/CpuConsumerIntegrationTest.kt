package com.example

import android.app.Application
import android.os.SystemClock
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.collector.currentAt
import com.example.data.model.*
import com.example.ui.SnapshotHistoryCoordinator
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class CpuConsumerIntegrationTest {
    private fun cpu(now: Long): CpuSnapshot {
        val time = MetricSampleTime(now, 1000)
        return CpuSnapshot(
            globalUsageReading = MetricReading.Missing(MetricQuantity.CPU_GLOBAL_USAGE,
                MetricSource.PROC_STAT, MetricAvailability.RESTRICTED, MetricIssue.ACCESS_DENIED, time),
            usageSourceLabel = "Acesso restrito a /proc/stat",
            loadAverageOne = MetricReading.Available(MetricQuantity.CPU_LOAD_AVERAGE,
                MetricSource.PROC_LOADAVG, 12.5, MetricQuality.MEASURED, time, 10_000),
            processUsageReading = MetricReading.Available(MetricQuantity.CPU_PROCESS_USAGE,
                MetricSource.PROCESS_CPU_CLOCK, 25f, MetricQuality.DERIVED, time, 10_000),
            processWindowMs = 1000, processProcessorCount = 4,
            cores = listOf(CpuCoreInfo(0, 1000, 500, 2000, false, false),
                CpuCoreInfo(4, null, 500, 2000, false, true)),
            topologySourceLabel = "sysfs present")
    }

    @Test fun restrictedGlobalCpuNeverUsesIndependentMetricsInHealthOrHistory() {
        val state = SystemOverviewState(cpu = cpu(1000), sampleTimes = SampleTimes(1000, cores = 1000))
        val accepted = SnapshotHistoryCoordinator().accept(state, 1001)
        assertNull(accepted.cpu.usagePercent)
        assertEquals(SystemHealthStatus.NOT_EVALUATED, accepted.overallStatus)
        assertTrue(accepted.cpuHistory.isEmpty())
        assertEquals(12.5, (accepted.cpu.loadAverageOne as MetricReading.Available).value, 0.0)
        assertEquals(25f, (accepted.cpu.processUsageReading as MetricReading.Available).value, 0f)
        assertEquals(listOf(0, 4), accepted.cpu.cores.map { it.coreIndex })
        assertFalse(accepted.cpu.cores.first().onlineKnown)
    }

    @Test fun typedCpuHistoryUsesOriginalSourceTimeNotPublicationTime() {
        val time = MetricSampleTime(1025, 1000)
        val reading = MetricReading.Available(MetricQuantity.CPU_GLOBAL_USAGE, MetricSource.PROC_STAT,
            0f, MetricQuality.DERIVED, time, 10000)
        val snapshot = SystemOverviewState(cpu = CpuSnapshot(usagePercent = 0f,
            usageSourceLabel = "Kernel /proc/stat", globalUsageReading = reading),
            sampleTimes = SampleTimes(1000))
        val accepted = SnapshotHistoryCoordinator().accept(snapshot, 1100)
        assertEquals(1025L, accepted.cpuSeries?.lastSample?.elapsedMs)
        assertEquals(0f, accepted.cpuSeries?.lastSample?.value)
    }

    @Test fun sourceExpiryRemovesAlternativeValuesAndCoreStateWithoutNewEmission() {
        val state = SystemOverviewState(cpu = cpu(1000), sampleTimes = SampleTimes(1000, cores = 1000))
        val staleCores = state.currentAt(2200)
        assertFalse(staleCores.cpu.cores.last().onlineKnown)
        assertNull(staleCores.cpu.cores.first().currentFreqKhz)
        val expired = state.currentAt(11000)
        assertNull(expired.cpu.loadAverageOne)
        assertNull(expired.cpu.processUsageReading)
        assertNull(expired.cpu.processWindowMs)
        assertNull(expired.cpu.usagePercent)
    }

    @Test fun diagnosticAndReportCannotPromoteAlternativeMetricsToGlobalCpu() = runTest {
        val now = SystemClock.elapsedRealtime()
        val state = SystemOverviewState(cpu = cpu(now), sampleTimes = SampleTimes(now, cores = now))
        val repo = SystemTelemetryRepository(ApplicationProvider.getApplicationContext<Application>())
        val cpuCheck = repo.runFullDiagnostics(state).checks.first { it.id == "cpu_check" }
        assertEquals(DiagnosticStatus.UNAVAILABLE, cpuCheck.status)
        val report = repo.buildDeviceReport(state, null, null)
        assertTrue(report.contains("Utilização: Não disponível"))
        assertTrue(report.contains("1 min 12.50"))
        assertTrue(report.contains("CPU do próprio processo: 25.0%"))
        assertTrue(report.contains("denominador: 4 processadores disponíveis ao app"))
    }
}
