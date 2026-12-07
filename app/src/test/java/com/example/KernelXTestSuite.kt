package com.example

import android.app.Application
import android.content.Intent
import android.content.ClipboardManager
import android.content.Context
import android.os.SystemClock
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.foundation.layout.width
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.support.LocalErrorReport
import com.example.data.model.OfficialCommunity
import com.example.data.model.TelemetryScope
import com.example.data.preferences.KernelPreferencesRepository
import com.example.data.preferences.PreferenceBackup
import com.example.ui.BackupUiState
import com.example.ui.KernelXApp
import com.example.ui.KernelXViewModel
import com.example.ui.screens.CreatorDashboardScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.DiagnosticsScreen
import com.example.ui.DiagnosticUiState
import com.example.ui.BenchmarkUiState
import com.example.data.model.SystemOverviewState
import com.example.data.model.RamSnapshot
import com.example.data.model.StorageSnapshot
import com.example.data.model.StorageCapacitySample
import com.example.data.model.MetricInstance
import com.example.data.model.MetricSampleTime
import com.example.ui.screens.RamScreen
import com.example.ui.screens.StorageScreen
import com.example.data.model.AppPreferences
import com.example.data.model.UpdateCheckResult
import com.example.ui.theme.KernelXTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.CancellationException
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
    fun `only requested communities accept official HTTPS hosts`() {
        assertEquals(listOf(OfficialCommunity.WHATSAPP_CHANNEL, OfficialCommunity.TELEGRAM_CHANNEL,
            OfficialCommunity.TELEGRAM_GROUP), OfficialCommunity.entries)
        val whatsapp = OfficialCommunity.WHATSAPP_CHANNEL
        val official = "https://whatsapp.com/channel/0029VbEFN066xCSN7czBUs3q"
        assertEquals(official, BuildConfig.WHATSAPP_CHANNEL_URL)
        assertEquals(official, whatsapp.validate(official))
        assertEquals(null, whatsapp.validate("https://chat.whatsapp.com/SyntheticInvite"))
        assertEquals(null, whatsapp.validate("https://whatsapp.com/SyntheticChannel"))
        assertEquals(null, whatsapp.validate("https://whatsapp.com/channel/Synthetic?x=1"))
        assertEquals(null, whatsapp.validate("https://whatsapp.com.evil.invalid/channel/Synthetic"))
        assertEquals(null, whatsapp.validate("https://user@whatsapp.com/channel/Synthetic"))
        assertEquals(null, whatsapp.validate("http://whatsapp.com/channel/Synthetic"))
        assertEquals(null, whatsapp.validate("https://wa.me/123"))
        assertEquals("https://t.me/SyntheticChannel", OfficialCommunity.TELEGRAM_CHANNEL.validate("https://t.me/SyntheticChannel"))
        assertEquals(null, OfficialCommunity.TELEGRAM_GROUP.validate("https://t.me.evil.invalid/a"))
        assertEquals(null, OfficialCommunity.TELEGRAM_GROUP.validate("https://user@t.me/a"))
        assertEquals(null, OfficialCommunity.TELEGRAM_GROUP.validate("http://t.me/a"))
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
    fun `manual backup restores exactly the saved preferences in one transaction`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val repo = KernelPreferencesRepository(context)
        repo.clearAllPreferences()
        try {
            val original = AppPreferences(false, 3000L, "https://example.invalid/update")
            repo.restorePreferences(original)
            val fileBytes = PreferenceBackup.encode(repo.preferencesFlow.first())
            repo.clearAllPreferences()
            assertEquals(AppPreferences(), repo.preferencesFlow.first())
            repo.restorePreferences(PreferenceBackup.decode(fileBytes))
            assertEquals(original, repo.preferencesFlow.first())
            assertTrue(runCatching { repo.restorePreferences(original.copy(samplingIntervalMs = 42L)) }.isFailure)
            assertEquals(original, repo.preferencesFlow.first())
        } finally {
            repo.clearAllPreferences()
        }
    }

    @Test
    fun `backup preview asks before replacing preferences and can cancel`() {
        var state by androidx.compose.runtime.mutableStateOf<com.example.ui.BackupUiState>(
            BackupUiState.Preview(AppPreferences(false, 3000L, "https://example.invalid/update"))
        )
        var confirmed = 0
        var cancelled = 0
        composeRule.setContent {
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
                    backupState = state,
                    onConfirmBackup = { confirmed++; state = BackupUiState.Idle },
                    onCancelBackup = { cancelled++; state = BackupUiState.Idle }
                )
            }
        }
        composeRule.onNodeWithText("Restaurar backup?").assertIsDisplayed()
        composeRule.onNodeWithTag("btn_cancel_backup").performClick()
        composeRule.runOnIdle {
            assertEquals(0, confirmed)
            assertEquals(1, cancelled)
            state = BackupUiState.Preview(AppPreferences())
        }
        composeRule.onNodeWithTag("btn_confirm_backup").performClick()
        composeRule.runOnIdle {
            assertEquals(1, confirmed)
            assertEquals(1, cancelled)
        }
    }

    @Test
    fun `creator dashboard exposes only official community placeholders and support email`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                CreatorDashboardScreen(onShowMessage = {}, communityLinks = emptyMap())
            }
        }
        composeRule.onNodeWithTag("creator_lazy_list").performScrollToNode(hasTestTag("btn_send_email"))
        composeRule.onNodeWithTag("btn_send_email").performClick()
        composeRule.waitForIdle()
        val emailIntent = shadowOf(app).nextStartedActivity
        assertNotNull(emailIntent)
        assertEquals(Intent.ACTION_SENDTO, emailIntent.action)
        assertEquals("mailto:sistemacodigolucrativo@gmail.com", emailIntent.data.toString())
        OfficialCommunity.entries.forEach { channel ->
            val tag = "community_${channel.name.lowercase()}"
            composeRule.onNodeWithTag("creator_lazy_list").performScrollToNode(hasTestTag(tag))
            composeRule.onNodeWithTag(tag).assertIsNotEnabled()
        }
        assertTrue(composeRule.onAllNodesWithTag("btn_contact_whatsapp").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithTag("social_card_facebook").fetchSemanticsNodes().isEmpty())
    }

    @Test
    fun `configured community opens only on explicit click`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val url = "https://t.me/SyntheticChannel"
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                CreatorDashboardScreen(onShowMessage = {}, communityLinks = mapOf(OfficialCommunity.TELEGRAM_CHANNEL to url))
            }
        }
        composeRule.onNodeWithTag("creator_lazy_list").performScrollToNode(hasTestTag("community_telegram_channel"))
        composeRule.onNodeWithTag("community_telegram_channel").performClick()
        composeRule.waitForIdle()
        val intent = shadowOf(app).nextStartedActivity
        assertNotNull(intent)
        assertEquals(Intent.ACTION_VIEW, intent.action)
        assertEquals(url, intent.data.toString())
    }

    @Test
    fun `official WhatsApp channel opens its exact URL only after click`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                CreatorDashboardScreen(onShowMessage = {})
            }
        }
        composeRule.onNodeWithTag("creator_lazy_list").performScrollToNode(hasTestTag("community_whatsapp_channel"))
        composeRule.onNodeWithTag("community_whatsapp_channel").assertIsDisplayed()
        assertEquals(null, shadowOf(app).nextStartedActivity)
        composeRule.onNodeWithTag("community_whatsapp_channel").performClick()
        composeRule.waitForIdle()
        val intent = shadowOf(app).nextStartedActivity
        assertNotNull(intent)
        assertEquals(Intent.ACTION_VIEW, intent.action)
        assertEquals("https://whatsapp.com/channel/0029VbEFN066xCSN7czBUs3q", intent.data.toString())
    }

    @Test
    fun `settings requests URL save and confirmed reset without premature success`() {
        val requested = mutableListOf<String>()
        val messages = mutableListOf<String>()
        var resets = 0
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                SettingsScreen(
                    preferences = AppPreferences(), updateCheckResult = UpdateCheckResult.Idle,
                    onToggleDarkMode = {}, onSelectSamplingInterval = {},
                    onSaveUpdateServiceUrl = { requested += it }, onCheckUpdates = {},
                    onClearPreferences = { resets++ }, onNavigateToCreator = {},
                    onShowMessage = { messages += it }
                )
            }
        }
        val list = composeRule.onNodeWithTag("settings_lazy_list")
        list.performScrollToNode(hasTestTag("input_update_url"))
        composeRule.onNodeWithTag("input_update_url").performTextReplacement("http://example.invalid")
        list.performScrollToNode(hasTestTag("btn_save_update_url"))
        composeRule.onNodeWithTag("btn_save_update_url").performClick()
        composeRule.waitForIdle()
        assertTrue(requested.isEmpty())
        assertEquals(listOf("Informe uma URL HTTPS válida, sem credenciais ou fragmentos."), messages)
        list.performScrollToNode(hasTestTag("input_update_url"))
        composeRule.onNodeWithTag("input_update_url").performTextReplacement("https://example.invalid")
        list.performScrollToNode(hasTestTag("btn_save_update_url"))
        composeRule.onNodeWithTag("btn_save_update_url").performClick()
        composeRule.waitForIdle()
        assertEquals(listOf("https://example.invalid"), requested)
        assertEquals(1, messages.size)
        list.performScrollToNode(hasTestTag("btn_clear_preferences"))
        composeRule.onNodeWithTag("btn_clear_preferences").performClick()
        composeRule.onNodeWithText("Cancelar").performClick()
        composeRule.waitForIdle()
        assertEquals(0, resets)
        composeRule.onNodeWithTag("btn_clear_preferences").performClick()
        composeRule.onNodeWithText("Limpar").performClick()
        composeRule.waitForIdle()
        assertEquals(1, resets)
        // A callback merely starts persistence; it must not produce a success snackbar.
        assertEquals(1, messages.size)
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

    private fun assertOfficialPrivacyLink(darkTheme: Boolean) {
        val official = "https://sistemacodigolucrativo.github.io/CL-Cleaner/"
        assertEquals(official, BuildConfig.PRIVACY_POLICY_URL)
        val opened = mutableListOf<String>()
        composeRule.setContent {
            CompositionLocalProvider(LocalUriHandler provides object : UriHandler {
                override fun openUri(uri: String) { opened.add(uri) }
            }) {
                KernelXTheme(darkTheme = darkTheme) {
                    SettingsScreen(
                        preferences = AppPreferences(darkModeEnabled = darkTheme),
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
        }
        composeRule.onNodeWithTag("settings_lazy_list")
            .performScrollToNode(hasTestTag("btn_privacy_policy"))
        composeRule.onNodeWithTag("btn_privacy_policy").assertIsDisplayed()
        composeRule.runOnIdle { assertTrue(opened.isEmpty()) }
        composeRule.onNodeWithTag("btn_privacy_policy").performClick()
        composeRule.runOnIdle { assertEquals(listOf(official), opened) }
    }

    @Test
    fun `official privacy link opens the approved URL on action in dark theme`() {
        assertOfficialPrivacyLink(darkTheme = true)
    }

    @Test
    fun `official privacy link opens the approved URL on action in light theme`() {
        assertOfficialPrivacyLink(darkTheme = false)
    }

    @Test
    fun `error preview can cancel and opens an editable draft only after confirmation`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val store = LocalErrorReport(app)
        store.clear()
        try {
            assertTrue(store.record(LocalErrorReport.Operation.UPDATE))
            while (shadowOf(app).nextStartedActivity != null) {}
            composeRule.setContent {
                KernelXTheme(darkTheme = true) {
                    SettingsScreen(
                        preferences = AppPreferences(), updateCheckResult = UpdateCheckResult.Idle,
                        onToggleDarkMode = {}, onSelectSamplingInterval = {}, onSaveUpdateServiceUrl = {},
                        onCheckUpdates = {}, onClearPreferences = {}, onNavigateToCreator = {},
                        onShowMessage = {}
                    )
                }
            }
            composeRule.onNodeWithTag("settings_lazy_list").performScrollToNode(hasTestTag("btn_error_report"))
            composeRule.onNodeWithTag("btn_error_report").performClick()
            composeRule.onNodeWithText("Revisar relatório de erro").assertIsDisplayed()
            assertEquals(null, shadowOf(app).nextStartedActivity)
            composeRule.onNodeWithText("Cancelar").performClick()
            assertEquals(null, shadowOf(app).nextStartedActivity)
            composeRule.onNodeWithTag("btn_error_report").performClick()
            composeRule.onNodeWithTag("btn_open_error_email").performClick()
            composeRule.waitForIdle()
            val draft = requireNotNull(shadowOf(app).nextStartedActivity)
            assertEquals(Intent.ACTION_SENDTO, draft.action)
            assertEquals(LocalErrorReport.SUBJECT, draft.getStringExtra(Intent.EXTRA_SUBJECT))
            assertEquals(LocalErrorReport.SUPPORT_EMAIL, draft.getStringArrayExtra(Intent.EXTRA_EMAIL)?.single())
            assertTrue(draft.getStringExtra(Intent.EXTRA_TEXT).orEmpty().contains("Consulta de atualização"))
            composeRule.onNodeWithTag("settings_lazy_list").performScrollToNode(hasTestTag("btn_clear_error_report"))
            composeRule.onNodeWithTag("btn_clear_error_report").performClick()
            composeRule.waitForIdle()
            assertEquals(null, store.read())
        } finally { store.clear() }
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
    fun `brand logo and footer are present in navigation and creator screen`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = KernelXViewModel(app)
        composeRule.setContent {
            KernelXTheme(darkTheme = true) {
                KernelXApp(viewModel = viewModel)
            }
        }
        composeRule.onNodeWithTag("brand_logo_topbar").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_menu_button").performClick()
        composeRule.onNodeWithTag("brand_logo_drawer").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("drawer_footer").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("drawer_footer_credit").assertIsDisplayed()
        composeRule.onNodeWithTag("drawer_item_creator").performScrollTo().performClick()
        composeRule.onNodeWithTag("brand_logo_creator").assertIsDisplayed()
        composeRule.onNodeWithTag("creator_lazy_list").performScrollToNode(hasTestTag("creator_footer"))
        composeRule.onNodeWithTag("creator_footer_credit").assertIsDisplayed()
        composeRule.onNodeWithTag("creator_footer_version").assertIsDisplayed()
        assertTrue(composeRule.onAllNodesWithText("Sílvio Pedro", substring = true).fetchSemanticsNodes().isEmpty())
    }

    @Test
    @Config(sdk = [34], qualifiers = "w320dp-h640dp")
    fun `shared footer wraps without truncation in narrow light layout with enlarged font`() {
        composeRule.setContent {
            KernelXTheme(darkTheme = false) {
                val density = androidx.compose.ui.platform.LocalDensity.current
                CompositionLocalProvider(androidx.compose.ui.platform.LocalDensity provides
                    androidx.compose.ui.unit.Density(density.density, 1.5f)) {
                    androidx.compose.foundation.layout.Box(
                        modifier = androidx.compose.ui.Modifier.width(200.dp)
                    ) {
                        com.example.ui.components.CleanerFooter(tag = "narrow_footer")
                    }
                }
            }
        }
        composeRule.onNodeWithTag("narrow_footer_credit").assertIsDisplayed()
        composeRule.onNodeWithTag("narrow_footer_version").assertIsDisplayed()
        for (tag in listOf("narrow_footer_credit", "narrow_footer_version")) {
            val results = mutableListOf<androidx.compose.ui.text.TextLayoutResult>()
            composeRule.onNodeWithTag(tag).performSemanticsAction(
                androidx.compose.ui.semantics.SemanticsActions.GetTextLayoutResult
            ) { action -> assertTrue(action(results)) }
            assertTrue(results.isNotEmpty())
            val layout = results.single()
            assertFalse(layout.hasVisualOverflow)
            assertEquals(androidx.compose.ui.text.style.TextAlign.Center, layout.layoutInput.style.textAlign)
        }
    }

    @Test
    fun `missing RAM does not display zero or stable`() {
        composeRule.setContent { KernelXTheme { RamScreen(SystemOverviewState()) } }
        assertTrue(composeRule.onAllNodesWithText("N/D").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithText("0%").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("ESTÁVEL").fetchSemanticsNodes().isEmpty())
    }

    @Test
    fun `missing storage does not display zero`() {
        composeRule.setContent { KernelXTheme { StorageScreen(SystemOverviewState()) } }
        assertTrue(composeRule.onAllNodesWithText("N/D").fetchSemanticsNodes().isNotEmpty())
        assertTrue(composeRule.onAllNodesWithText("0%").fetchSemanticsNodes().isEmpty())
        assertTrue(composeRule.onAllNodesWithText("0.0%").fetchSemanticsNodes().isEmpty())
    }

    @Test
    fun `legitimate zero RAM utilization remains visible`() {
        val ram = RamSnapshot(totalBytes = 1024L, availableBytes = 1024L, usageAvailable = true)
        composeRule.setContent { KernelXTheme { RamScreen(SystemOverviewState(ram = ram)) } }
        assertTrue(composeRule.onAllNodesWithText("0%").fetchSemanticsNodes().isNotEmpty())
        composeRule.onNodeWithText("ESTÁVEL").assertIsDisplayed()
    }

    @Test
    fun `legitimate zero storage utilization remains visible`() {
        val storage = StorageSnapshot(internalTotalBytes = 1024L, internalAvailableBytes = 1024L, usageAvailable = true)
        composeRule.setContent { KernelXTheme { StorageScreen(SystemOverviewState(storage = storage)) } }
        assertTrue(composeRule.onAllNodesWithText("0%").fetchSemanticsNodes().isNotEmpty())
        composeRule.onNodeWithText("0% OCUPADO").assertIsDisplayed()
    }

    @Test
    fun `report distinguishes missing capacity from legitimate zero usage`() {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(context)
        val missing = repo.buildDeviceReport(SystemOverviewState(), null, null)
        assertTrue(missing.contains("Total: Não disponível"))
        assertTrue(missing.contains("Capacidade: Não disponível"))
        assertTrue(missing.contains("Utilizada: Não disponível"))
        assertTrue(missing.contains("Utilizado: Não disponível"))
        val ram = RamSnapshot(totalBytes = 1024L, availableBytes = 1024L, usageAvailable = true)
        val untracked = StorageSnapshot(internalTotalBytes = 1024L, internalAvailableBytes = 1024L, usageAvailable = true)
        val untrackedReport = repo.buildDeviceReport(SystemOverviewState(storage = untracked), null, null)
        assertTrue(untrackedReport.contains("Utilizado: Não disponível ou desatualizado"))
        val sample = requireNotNull(StorageCapacitySample.create(1024L, 1024L,
            MetricInstance.StorageVolume("test-volume"),
            MetricSampleTime(SystemClock.elapsedRealtime(), System.currentTimeMillis()), 60_000L))
        val storage = untracked.copy(internalReading = sample.usage)
        val present = repo.buildDeviceReport(SystemOverviewState(ram = ram, storage = storage), null, null)
        assertTrue(present.contains("Utilizada: 0 B (0%)"))
        assertTrue(present.contains("Utilizado: 0 B (0%)"))
    }

    @Test
    fun `exported device report uses declared project identity without mock credits`() {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val report = SystemTelemetryRepository(context).buildDeviceReport(SystemOverviewState(), null, null)
        assertTrue(report.contains(context.getString(R.string.project_credit)))
        assertFalse(report.contains("Sílvio Pedro", ignoreCase = true))
        assertFalse(report.contains("KERNEL X", ignoreCase = true))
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
    fun `cancelled repository collection restores previously published caches`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val repo = SystemTelemetryRepository(context)
        repo.collectSnapshot(scope = TelemetryScope.OVERVIEW, includeGpu = false)
        val names = listOf("prevCpuTotal", "prevCpuIdle", "prevProcessCpuMs", "prevWallMs",
            "procStatReadable", "procLoadAvgReadable", "cachedStaticSystemInfo", "cachedStaticCpuMetadata",
            "cachedPrimaryThermalZoneFile", "cachedPrimaryThermalZoneType", "cachedThermalZoneEntries",
            "thermalZoneProbeDone", "ramHistoryBuffer", "cpuHistoryBuffer",
            "lastRamDetails", "lastRamDetailsAtMs", "lastCoresSnapshot", "lastCoresAtMs",
            "lastPrimaryStorage", "lastSecondaryStorage", "lastSecondaryStorageAtMs",
            "lastThermalZones", "lastFullThermalScanAtMs", "lastRamHistoryList", "lastCpuHistoryList")
        fun state(): List<Any?> = names.map { name ->
            val value = SystemTelemetryRepository::class.java.getDeclaredField(name)
                .apply { isAccessible = true }.get(repo)
            // Copy mutable buffers: retaining the original object would make a later
            // mutation invisible to the before/after comparison.
            if (value is ArrayDeque<*>) value.toList() else value
        }
        val before = state()
        var hookReached = false
        var stateChangedBeforeCancellation = false
        repo.beforePublicationForTest = {
            hookReached = true
            stateChangedBeforeCancellation = state() != before
            throw CancellationException("test cancellation")
        }
        try {
            repo.collectSnapshot(scope = TelemetryScope.DIAGNOSTICS, forceRefresh = true, includeGpu = false)
            throw AssertionError("A cancelled snapshot must not be returned")
        } catch (_: CancellationException) {
            // Expected: cache and history mutations from this collection must be rolled back.
        } finally {
            repo.beforePublicationForTest = null
        }
        assertTrue(hookReached)
        assertTrue("The test must exercise an actual cache or history mutation", stateChangedBeforeCancellation)
        assertEquals(before, state())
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
