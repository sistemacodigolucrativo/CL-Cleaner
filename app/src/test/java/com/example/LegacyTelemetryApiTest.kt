package com.example

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.model.TelemetryScope
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [24, 28])
class LegacyTelemetryApiTest {
    @Test fun legacyAndroidDoesNotInventOfficialThermalStateOrHeadroom() = runTest {
        val repo = SystemTelemetryRepository(ApplicationProvider.getApplicationContext<Application>())
        val first = repo.collectSnapshot(scope = TelemetryScope.BATTERY, includeGpu = false)
        val overview = repo.collectSnapshot(scope = TelemetryScope.OVERVIEW, includeGpu = false)
        val returned = repo.collectSnapshot(scope = TelemetryScope.BATTERY, forceRefresh = true, includeGpu = false)
        for (state in listOf(first, overview, returned)) {
            assertNull(state.thermal.statusCode)
            assertNull(state.thermal.thermalHeadroom)
            assertTrue(state.thermal.thermalStatusLabel.contains("Não disponível"))
            assertFalse(state.cpu.gpu.available)
        }
    }
}
