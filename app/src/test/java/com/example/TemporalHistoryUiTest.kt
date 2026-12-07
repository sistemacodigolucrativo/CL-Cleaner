package com.example

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.data.collector.currentAt
import com.example.data.model.*
import com.example.ui.components.RealtimeLineChart
import com.example.ui.screens.CpuScreen
import com.example.ui.theme.KernelXTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w412dp-h915dp")
class TemporalHistoryUiTest {
    @get:Rule val composeRule = createComposeRule()

    @Test fun numericCpuReadingBecomesExplicitlyUnavailableAtExpiry() {
        val raw = SystemOverviewState(
            cpu = CpuSnapshot(usagePercent = 67f, usageSourceLabel = "Kernel /proc/stat"),
            sampleTimes = SampleTimes(started = 1000L)
        )
        val projected = mutableStateOf(raw.currentAt(10999L))
        composeRule.setContent {
            KernelXTheme(darkTheme = true) { CpuScreen(state = projected.value) }
        }
        composeRule.onNodeWithText("67%").assertIsDisplayed()
        composeRule.runOnIdle { projected.value = raw.currentAt(11000L) }
        composeRule.onNodeWithText("67%").assertDoesNotExist()
        composeRule.onNodeWithText("Fonte da medição: Leitura expirada").assertIsDisplayed()
    }

    @Test fun historicalChartNeverDescribesItsLastSampleAsCurrent() {
        val projection = HistoryChartProjection(
            segments = listOf(listOf(HistoryChartPoint(1, 0f, 0f)),
                listOf(HistoryChartPoint(10, 1f, 67f))),
            minimum = 0f, maximum = 67f, lastSample = HistoryChartPoint(10, 1f, 67f),
            sourceLabel = "/proc/stat"
        )
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                RealtimeLineChart(values = listOf(0f, 67f), temporal = projection)
            }
        }
        composeRule.onNodeWithText("Histórico • /proc/stat").assertIsDisplayed()
        composeRule.onNodeWithText("Última: 67%").assertIsDisplayed()
        composeRule.onNodeWithText("Atual: 67%").assertDoesNotExist()
    }
}
