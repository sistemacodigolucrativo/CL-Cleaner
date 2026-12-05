package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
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
        assertEquals("KERNEL X", appName)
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
    fun `format helpers produce readable units`() {
        assertEquals("1.00 GB", SystemTelemetryRepository.formatBytes(1024L * 1024L * 1024L))
        assertEquals("01h 01m 05s", SystemTelemetryRepository.formatUptime(3665_000L))
    }
}
