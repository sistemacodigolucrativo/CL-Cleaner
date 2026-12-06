package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.model.DiagnosticStatus
import com.example.data.model.RamSnapshot
import com.example.data.model.SystemOverviewState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CL-Cleaner", appName)
        assertEquals("com.sistemacodigolucrativo.clcleaner", BuildConfig.APPLICATION_ID)
        assertEquals(BuildConfig.APPLICATION_ID, context.packageName)
        assertEquals(R.mipmap.cl_launcher, context.applicationInfo.icon)
        assertTrue(context.getDrawable(R.drawable.clcleaner_logo) != null)
    }

    @Test
    fun `telemetry repository collects snapshot and diagnostics`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repo = SystemTelemetryRepository(context)
        val snapshot = repo.collectSnapshot()
        assertTrue(snapshot.cpu.coreCount >= 1)
        assertTrue(snapshot.systemInfo.apiLevel > 0)

        val report = repo.runFullDiagnostics(snapshot)
        assertTrue(report.checks.isNotEmpty())
        assertTrue(report.healthScorePercent in 0..100)
    }

    @Test
    fun `diagnostics describes unavailable readings and elevated memory accurately`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repo = SystemTelemetryRepository(context)
        val missing = repo.runFullDiagnostics(SystemOverviewState())
        val ram = missing.checks.first { it.id == "ram_check" }
        val storage = missing.checks.first { it.id == "storage_check" }
        assertEquals(DiagnosticStatus.UNAVAILABLE, ram.status)
        assertEquals("Não disponível", ram.measuredValue)
        assertEquals(DiagnosticStatus.UNAVAILABLE, storage.status)
        assertEquals("Não disponível", storage.measuredValue)
        val high = repo.runFullDiagnostics(SystemOverviewState(ram = RamSnapshot(totalBytes = 1000L, availableBytes = 40L, usedBytes = 960L, usagePercent = 96f, usageAvailable = true)))
        val highRam = high.checks.first { it.id == "ram_check" }
        assertEquals(DiagnosticStatus.CRITICAL, highRam.status)
        assertTrue(highRam.detail.contains("elevada"))
        assertTrue(missing.checks.first { it.id == "security_check" }.detail.contains("não é uma atestação"))
    }

    @Test
    fun `format helpers produce readable units`() {
        assertEquals("1.00 GB", SystemTelemetryRepository.formatBytes(1024L * 1024L * 1024L))
        assertEquals("01h 01m 05s", SystemTelemetryRepository.formatUptime(3665_000L))
    }
}
