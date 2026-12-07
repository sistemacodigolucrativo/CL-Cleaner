package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToNode
import com.example.data.model.SystemOverviewState
import com.example.data.model.ThermalSnapshot
import com.example.data.model.ThermalZoneReading
import com.example.ui.screens.BatteryScreen
import com.example.ui.theme.KernelXTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w412dp-h915dp")
class ThermalZonesUiTest {
    @get:Rule val composeRule = createComposeRule()

    @Test fun sensorsWithSameTypeHaveDistinctRowsAndValues() {
        val state = SystemOverviewState(thermal = ThermalSnapshot(zones = listOf(
            ThermalZoneReading("cpu", 31f, "thermal-zone-0"),
            ThermalZoneReading("cpu", 42f, "thermal-zone-4")
        )))
        composeRule.setContent { KernelXTheme(darkTheme = true) { BatteryScreen(state) } }
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("cpu (thermal-zone-0)"))
        composeRule.onNodeWithText("cpu (thermal-zone-0)").assertIsDisplayed()
        composeRule.onNodeWithText("31.0 °C").assertIsDisplayed()
        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("cpu (thermal-zone-4)"))
        composeRule.onNodeWithText("cpu (thermal-zone-4)").assertIsDisplayed()
        composeRule.onNodeWithText("42.0 °C").assertIsDisplayed()
    }
}
