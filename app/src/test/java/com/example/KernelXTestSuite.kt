package com.example

import android.app.Application
import android.content.Intent
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.model.SocialPlatform
import com.example.data.model.TelemetryScope
import com.example.data.preferences.KernelPreferencesRepository
import com.example.ui.KernelXApp
import com.example.ui.KernelXViewModel
import com.example.ui.screens.CreatorDashboardScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.DiagnosticsScreen
import com.example.ui.DiagnosticUiState
import com.example.ui.BenchmarkUiState
import com.example.data.model.SystemOverviewState
import com.example.data.model.AppPreferences
import com.example.data.model.UpdateCheckResult
import com.example.ui.theme.KernelXTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w412dp-h915dp")
class KernelXTestSuite {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `official social platforms contain permanent hardcoded links`() {
        assertEquals(
            listOf(
                SocialPlatform.FACEBOOK,
                SocialPlatform.INSTAGRAM,
                SocialPlatform.YOUTUBE,
                SocialPlatform.GITHUB
            ),
            SocialPlatform.entries
        )
        assertEquals("https://www.facebook.com/SiroGamers", SocialPlatform.FACEBOOK.officialUrl)
        assertEquals(
            "https://www.instagram.com/silvio_pedro_officiall?xtok=MXExNTM1YzJyYTg3cA==",
            SocialPlatform.INSTAGRAM.officialUrl
        )
        assertEquals("https://www.youtube.com/@MisterBot-7", SocialPlatform.YOUTUBE.officialUrl)
        assertEquals("https://github.com/misterbot2024-source", SocialPlatform.GITHUB.officialUrl)
    }

    @Test
    fun `preferences repository persists theme, sampling interval, update url, and clears cleanly`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val repo = KernelPreferencesRepository(context)
        repo.clearAllPreferences()

        val initial = repo.preferencesFlow.first()
        assertTrue(initial.darkModeEnabled)
        assertEquals(1500L, initial.samplingIntervalMs)
        assertEquals("", initial.updateServiceUrl)

        repo.setDarkMode(false)
        repo.setSamplingInterval(3000L)
        repo.setUpdateServiceUrl("  https://example.com/kernelx-updates.json  ")

        val updated = repo.preferencesFlow.first()
        assertFalse(updated.darkModeEnabled)
        assertEquals(3000L, updated.samplingIntervalMs)
        assertEquals("https://example.com/kernelx-updates.json", updated.updateServiceUrl)

        repo.clearAllPreferences()
        val cleared = repo.preferencesFlow.first()
        assertTrue(cleared.darkModeEnabled)
        assertEquals(1500L, cleared.samplingIntervalMs)
        assertEquals("", cleared.updateServiceUrl)
    }

    @Test
    fun `creator dashboard renders fixed official links, whatsapp, email, and has no editing controls`() {
        val app = ApplicationProvider.getApplicationContext<Application>()

        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                CreatorDashboardScreen(onShowMessage = {})
            }
        }
        composeRule.waitForIdle()

        // Verify Telegram, TikTok, and link-editing UI are completely absent
        assertTrue(composeRule.onAllNodesWithText("Telegram", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("TikTok", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("CONFIGURAR LINKS", substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("btn_configure_all_socials").fetchSemanticsNodes().isEmpty())
        SocialPlatform.entries.forEach { platform ->
            assertTrue(
                composeRule.onAllNodesWithTag("edit_social_${platform.name.lowercase()}")
                    .fetchSemanticsNodes()
                    .isEmpty()
            )
        }

        // WhatsApp button launches wa.me
        composeRule.onNodeWithTag("creator_lazy_list")
            .performScrollToNode(hasTestTag("btn_contact_whatsapp"))
        composeRule.onNodeWithTag("btn_contact_whatsapp").performClick()
        composeRule.waitForIdle()
        val whatsappIntent = shadowOf(app).nextStartedActivity
        assertNotNull(whatsappIntent)
        assertEquals(Intent.ACTION_VIEW, whatsappIntent.action)
        assertEquals("https://wa.me/244927323898", whatsappIntent.data.toString())

        // Email button launches mailto
        composeRule.onNodeWithTag("creator_lazy_list")
            .performScrollToNode(hasTestTag("btn_send_email"))
        composeRule.onNodeWithTag("btn_send_email").performClick()
        composeRule.waitForIdle()
        val emailIntent = shadowOf(app).nextStartedActivity
        assertNotNull(emailIntent)
        assertEquals(Intent.ACTION_SENDTO, emailIntent.action)
        assertEquals("mailto:sistemacodigolucrativo@gmail.com", emailIntent.data.toString())

        // Every fixed official social card displays its official URL and opens it directly
        SocialPlatform.entries.forEach { platform ->
            val cardTag = "social_card_${platform.name.lowercase()}"
            composeRule.onNodeWithTag("creator_lazy_list")
                .performScrollToNode(hasTestTag(cardTag))
            composeRule.onNodeWithText(platform.officialUrl).assertIsDisplayed()
            composeRule.onNodeWithTag(cardTag).performClick()
            composeRule.waitForIdle()
            val socialIntent = shadowOf(app).nextStartedActivity
            assertNotNull(socialIntent)
            assertEquals(Intent.ACTION_VIEW, socialIntent.action)
            assertEquals(platform.officialUrl, socialIntent.data.toString())
        }
    }

    @Test
    fun `settings provides privacy information without leaving the application`() {
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                SettingsScreen(
                    preferences = AppPreferences(),
                    updateCheckResult = UpdateCheckResult.Idle,
                    onToggleDarkMode = {},
                    onSelectSamplingInterval = {},
                    onSaveUpdateServiceUrl = {},
                    onCheckUpdates = {},
                    onClearPreferences = {},
                    onNavigateToCreator = {},
                    onShowMessage = {}
                )
            }
        }
        composeRule.onNodeWithTag("settings_lazy_list")
            .performScrollToNode(hasTestTag("btn_privacy_information"))
        composeRule.onNodeWithTag("btn_privacy_information").performClick()
        composeRule.onNodeWithText("Fechar").assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("btn_privacy_information").assertIsDisplayed()
        if (BuildConfig.PRIVACY_POLICY_URL.isBlank()) {
            assertTrue(composeRule.onAllNodesWithTag("btn_privacy_policy").fetchSemanticsNodes().isEmpty())
        }
    }

    @Test
    fun `configured privacy policy opens only the supplied HTTPS address on user action`() {
        var opened: String? = null
        val synthetic = "https://example.invalid/privacy"
        composeRule.setContent {
            CompositionLocalProvider(LocalUriHandler provides object : UriHandler {
                override fun openUri(uri: String) { opened = uri }
            }) {
                KernelXTheme(darkTheme = false) {
                    SettingsScreen(
                        preferences = AppPreferences(),
                        updateCheckResult = UpdateCheckResult.Idle,
                        onToggleDarkMode = {},
                        onSelectSamplingInterval = {},
                        onSaveUpdateServiceUrl = {},
                        onCheckUpdates = {},
                        onClearPreferences = {},
                        onNavigateToCreator = {},
                        onShowMessage = {},
                        privacyPolicyUrl = synthetic
                    )
                }
            }
        }
        composeRule.onNodeWithTag("settings_lazy_list")
            .performScrollToNode(hasTestTag("btn_privacy_policy"))
        assertEquals(null, opened)
        composeRule.onNodeWithTag("btn_privacy_policy").performClick()
        composeRule.waitForIdle()
        assertEquals(synthetic, opened)
    }

    @Test
    fun `report export is user initiated and copies the same text to clipboard and chooser`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val report = "CL-Cleaner — relatório sintético para teste"
        val clipboard = app.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        var builds = 0
        // Discard any unrelated activity from setup.
        while (shadowOf(app).nextStartedActivity != null) {}
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                DiagnosticsScreen(
                    state = SystemOverviewState(),
                    diagnosticState = DiagnosticUiState.Idle,
                    benchmarkState = BenchmarkUiState.Idle,
                    isMonitoringPaused = true,
                    onRunDiagnostics = {},
                    onRunBenchmark = {},
                    onToggleMonitoring = {},
                    onNavigateToRam = {},
                    onNavigateToCpu = {},
                    onNavigateToStorage = {},
                    onBuildReport = { builds++; report },
                    onShowMessage = {}
                )
            }
        }
        composeRule.onNodeWithTag("diagnostics_lazy_list")
            .performScrollToNode(hasTestTag("btn_copy_report"))
        assertEquals(0, builds)
        composeRule.onNodeWithTag("btn_copy_report").performClick()
        composeRule.waitForIdle()
        assertEquals(1, builds)
        assertEquals(report, clipboard.primaryClip?.getItemAt(0)?.text?.toString())
        assertEquals(null, shadowOf(app).nextStartedActivity)
        composeRule.onNodeWithTag("btn_share_report").performClick()
        composeRule.waitForIdle()
        assertEquals(2, builds)
        val chooser = requireNotNull(shadowOf(app).nextStartedActivity)
        assertEquals(Intent.ACTION_CHOOSER, chooser.action)
        @Suppress("DEPRECATION")
        val send = requireNotNull(chooser.getParcelableExtra<Intent>(Intent.EXTRA_INTENT))
        assertEquals(Intent.ACTION_SEND, send.action)
        assertEquals("text/plain", send.type)
        assertEquals(report, send.getStringExtra(Intent.EXTRA_TEXT))
        assertEquals("Relatório CL-Cleaner", send.getStringExtra(Intent.EXTRA_SUBJECT))
    }

    @Test
    fun `navigation menu displays Visao Geral and navigates across screens`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = KernelXViewModel(app)

        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                KernelXApp(viewModel = viewModel)
            }
        }
        composeRule.waitForIdle()

        // Home page starts at Visão Geral
        assertFalse(composeRule.onAllNodesWithText("Visão Geral").fetchSemanticsNodes().isEmpty())

        // Open drawer and check all 9 sections
        composeRule.onNodeWithTag("nav_menu_button").performClick()
        composeRule.waitForIdle()
        listOf(
            "drawer_item_overview",
            "drawer_item_ram",
            "drawer_item_cpu",
            "drawer_item_storage",
            "drawer_item_battery",
            "drawer_item_system",
            "drawer_item_diagnostics",
            "drawer_item_creator",
            "drawer_item_settings"
        ).forEach { tag ->
            composeRule.onNodeWithTag(tag).performScrollTo().assertIsDisplayed()
        }

        // Navigate to Creator Dashboard via drawer
        composeRule.onNodeWithTag("drawer_item_creator").performScrollTo().performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Marcelo R. Souza").assertIsDisplayed()

        // Navigate via bottom bar to Diagnóstico
        composeRule.onNodeWithTag("bottom_tab_diagnostics").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("btn_run_diagnostics").assertIsDisplayed()
    }

    @Test
    @Config(sdk = [34], qualifiers = "w1024dp-h768dp")
    fun `expanded tablet layout displays permanent navigation drawer`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = KernelXViewModel(app)

        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                KernelXApp(viewModel = viewModel)
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("drawer_item_overview").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer_item_creator").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer_item_settings").assertIsDisplayed()
    }

    @Test
    fun `telemetry repository defers gpu init at startup and reuses cached storage metadata`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(context)

        val firstOverview = repo.collectSnapshot(scope = TelemetryScope.OVERVIEW)
        assertFalse(firstOverview.cpu.gpu.available)
        assertTrue(firstOverview.cpu.coreCount >= 1)

        val secondOverview = repo.collectSnapshot(scope = TelemetryScope.OVERVIEW)
        assertTrue(secondOverview.ramHistory.size == 2)
        // Storage volumes list is reused cleanly without rebuilding secondary volume list on background OVERVIEW ticks
        assertEquals(firstOverview.storage.volumes.size, secondOverview.storage.volumes.size)

        // Warm-up completes cleanly without blocking or crashing
        repo.warmUpGpuMetadata()
    }

    @Test
    fun `viewmodel suspends telemetry polling in background and static screens`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = KernelXViewModel(app)

        fun waitForCondition(timeoutMs: Long = 5_000L, predicate: () -> Boolean) {
            val deadline = System.currentTimeMillis() + timeoutMs
            while (!predicate() && System.currentTimeMillis() < deadline) {
                org.robolectric.shadows.ShadowLooper.idleMainLooper()
                Thread.sleep(25L)
            }
            org.robolectric.shadows.ShadowLooper.idleMainLooper()
            assertTrue("Timed out waiting for condition", predicate())
        }

        // Wait for initial foreground snapshot on real Dispatchers.IO + Main Looper
        waitForCondition {
            viewModel.systemState.value.lastUpdatedMillis > 0L
        }
        val initialUpdatedAt = viewModel.systemState.value.lastUpdatedMillis
        assertTrue(initialUpdatedAt > 0L)

        // Switch to STATIC scope (e.g., Creator Dashboard) and wait longer than default 1500ms interval
        viewModel.setActiveTelemetryScope(TelemetryScope.STATIC)
        org.robolectric.shadows.ShadowLooper.idleMainLooper()
        val timestampAtStatic = viewModel.systemState.value.lastUpdatedMillis
        Thread.sleep(1_700L)
        org.robolectric.shadows.ShadowLooper.idleMainLooper()
        assertEquals(timestampAtStatic, viewModel.systemState.value.lastUpdatedMillis)

        // Switch back to RAM -> triggers immediate collection on RAM scope
        viewModel.setActiveTelemetryScope(TelemetryScope.RAM)
        waitForCondition {
            viewModel.systemState.value.lastUpdatedMillis > timestampAtStatic
        }

        // Put app in background -> polling must suspend completely
        viewModel.setAppForeground(false)
        org.robolectric.shadows.ShadowLooper.idleMainLooper()
        val timestampAtBg = viewModel.systemState.value.lastUpdatedMillis
        Thread.sleep(1_700L)
        org.robolectric.shadows.ShadowLooper.idleMainLooper()
        assertEquals(timestampAtBg, viewModel.systemState.value.lastUpdatedMillis)
    }

    @Test
    fun `rapid navigation across all bottom bar tabs stays responsive`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = KernelXViewModel(app)

        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                KernelXApp(viewModel = viewModel)
            }
        }
        composeRule.waitForIdle()

        val routeSequence = listOf(
            "bottom_tab_ram",
            "bottom_tab_cpu",
            "bottom_tab_diagnostics",
            "bottom_tab_creator",
            "bottom_tab_overview"
        )
        routeSequence.forEach { tabTag ->
            composeRule.onNodeWithTag(tabTag).performClick()
            composeRule.waitForIdle()
        }

        assertFalse(composeRule.onAllNodesWithText("ESTADO GERAL DO SISTEMA").fetchSemanticsNodes().isEmpty())
    }
}
