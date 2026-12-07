package com.example

import android.app.Application
import android.os.SystemClock
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.model.*
import java.time.Duration
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowSystemClock

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class SnapshotConsumerFreshnessTest {
    private fun fixture() = SystemOverviewState(
        ram = RamSnapshot(totalBytes = 1024L, usedBytes = 921L, availableBytes = 103L,
            usageAvailable = true, usagePercent = 90f),
        cpu = CpuSnapshot(usagePercent = 97f, usageSourceLabel = "Kernel /proc/stat"),
        battery = BatterySnapshot(levelPercent = 73, statusLabel = "A descarregar",
            temperatureCelsius = 47f, voltageMv = 4000),
        thermal = ThermalSnapshot(thermalStatusLabel = "Elevada"),
        sampleTimes = SampleTimes(started = SystemClock.elapsedRealtime())
    )

    @Test fun reportDoesNotExportExpiredMeasurementsAsCurrent() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(app)
        val state = fixture()
        val before = repo.buildDeviceReport(state, null, null)
        assertTrue(before.contains("(90%)"))
        assertTrue(before.contains("97% (Kernel /proc/stat)"))
        assertTrue(before.contains("Nível: 73%"))
        assertTrue(before.contains("Tensão: 4000 mV"))

        ShadowSystemClock.advanceBy(Duration.ofSeconds(10))
        val after = repo.buildDeviceReport(state, null, null)
        assertTrue(after.contains("Leituras expiradas"))
        assertTrue(after.contains("Utilizada: Não disponível"))
        assertTrue(after.contains("Utilização: Não disponível"))
        assertTrue(after.contains("Nível: Não disponível (Leitura expirada)"))
        assertTrue(after.contains("Tensão: Não disponível"))
        assertFalse(after.contains("97% (Kernel /proc/stat)"))
        assertFalse(after.contains("Nível: 73%"))
        assertEquals(73, state.battery.levelPercent)
    }

    @Test fun diagnosticsReassessAgeInsteadOfTreatingExpiredReadingsAsNormal() = runTest {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(app)
        val state = fixture()
        val live = repo.runFullDiagnostics(state).checks.associateBy { it.id }
        assertEquals(DiagnosticStatus.CRITICAL, live.getValue("ram_check").status)
        assertEquals(DiagnosticStatus.WARNING, live.getValue("cpu_check").status)
        assertEquals(DiagnosticStatus.WARNING, live.getValue("battery_check").status)

        ShadowSystemClock.advanceBy(Duration.ofSeconds(10))
        val expired = repo.runFullDiagnostics(state).checks.associateBy { it.id }
        for (id in listOf("ram_check", "cpu_check", "battery_check", "thermal_check")) {
            assertEquals(id, DiagnosticStatus.UNAVAILABLE, expired.getValue(id).status)
        }
        assertEquals("Não disponível", expired.getValue("ram_check").measuredValue)
        assertEquals("Não disponível", expired.getValue("cpu_check").measuredValue)
        assertEquals("N/D", expired.getValue("battery_check").measuredValue)
    }

    @Test fun exportedPastResultsAreLabelledAsHistorical() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(app)
        val diagnostic = DiagnosticReport(timestampMillis = 1_700_000_000_000L,
            checks = emptyList(), healthScorePercent = 88)
        val benchmark = BenchmarkResult(cpuDurationMs = 10, cpuOpsPerSecond = 1000,
            cpuScore = 50, memoryDurationMs = 20, memoryBandwidthMbPerSec = 100f,
            storageDurationMs = 30, storageWriteMbPerSec = 20f, storageReadMbPerSec = 30f,
            totalScore = 123, executedAtMillis = 1_700_000_001_000L)
        val report = repo.buildDeviceReport(fixture(), diagnostic, benchmark)
        assertTrue(report.contains("Diagnóstico executado em: 2023-"))
        assertTrue(report.contains("Benchmark executado em: 2023-"))
        assertTrue(report.contains("Resultado da última execução; não é uma avaliação em tempo real."))
        assertTrue(report.contains("Resultado da última execução; não é uma leitura em tempo real."))
    }
}
