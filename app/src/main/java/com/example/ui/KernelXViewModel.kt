package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.collector.SystemTelemetryRepository
import com.example.data.model.AppPreferences
import com.example.data.model.BenchmarkResult
import com.example.data.model.DiagnosticReport
import com.example.data.model.SystemOverviewState
import com.example.data.model.TelemetryScope
import com.example.data.model.UpdateCheckResult
import com.example.data.preferences.KernelPreferencesRepository
import com.example.data.update.UpdateChecker
import com.example.data.support.LocalErrorReport
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

sealed interface DiagnosticUiState {
    data object Idle : DiagnosticUiState
    data object Running : DiagnosticUiState
    data object Error : DiagnosticUiState
    data class Completed(val report: DiagnosticReport) : DiagnosticUiState
}

sealed interface BenchmarkUiState {
    data object Idle : BenchmarkUiState
    data object Running : BenchmarkUiState
    data object Error : BenchmarkUiState
    data class Completed(val result: BenchmarkResult) : BenchmarkUiState
}

class KernelXViewModel(application: Application) : AndroidViewModel(application) {

    private val telemetryRepo = SystemTelemetryRepository(application.applicationContext)
    private val prefsRepo = KernelPreferencesRepository(application.applicationContext)
    private val errorReport = LocalErrorReport(application.applicationContext)

    val preferences: StateFlow<AppPreferences> = prefsRepo.preferencesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = AppPreferences()
        )

    private val _systemState = MutableStateFlow(SystemOverviewState())
    val systemState: StateFlow<SystemOverviewState> = _systemState.asStateFlow()

    private val _isMonitoringPaused = MutableStateFlow(false)
    val isMonitoringPaused: StateFlow<Boolean> = _isMonitoringPaused.asStateFlow()

    private val _activeTelemetryScope = MutableStateFlow(TelemetryScope.OVERVIEW)
    private val _isForeground = MutableStateFlow(true)

    private val _diagnosticState = MutableStateFlow<DiagnosticUiState>(DiagnosticUiState.Idle)
    val diagnosticState: StateFlow<DiagnosticUiState> = _diagnosticState.asStateFlow()

    private val _benchmarkState = MutableStateFlow<BenchmarkUiState>(BenchmarkUiState.Idle)
    val benchmarkState: StateFlow<BenchmarkUiState> = _benchmarkState.asStateFlow()

    private val _updateCheckResult = MutableStateFlow<UpdateCheckResult>(UpdateCheckResult.Idle)
    val updateCheckResult: StateFlow<UpdateCheckResult> = _updateCheckResult.asStateFlow()

    // One-shot feedback for the root snackbar, not replayed on recomposition.
    private val preferenceFeedback = Channel<String>(Channel.BUFFERED)
    val preferenceMessages = preferenceFeedback.receiveAsFlow()

    private var refreshJob: Job? = null
    private var initialBurstDone = false

    private data class MonitoringConfig(
        val isForeground: Boolean,
        val isPaused: Boolean,
        val scope: TelemetryScope,
        val intervalMs: Long
    )

    init {
        startSmartTelemetryLoop()
        scheduleDeferredGpuWarmup()
    }

    private fun scheduleDeferredGpuWarmup() {
        viewModelScope.launch {
            delay(900L)
            try { telemetryRepo.warmUpGpuMetadata() }
            catch (e: CancellationException) { throw e }
            catch (e: Exception) { errorReport.record(LocalErrorReport.Operation.GPU, e) }
        }
    }

    private fun startSmartTelemetryLoop() {
        viewModelScope.launch {
            val intervalFlow = preferences.map { it.samplingIntervalMs.coerceIn(750L, 5000L) }.distinctUntilChanged()
            combine(
                _isForeground,
                _isMonitoringPaused,
                _activeTelemetryScope,
                intervalFlow
            ) { fg, paused, scope, interval ->
                MonitoringConfig(fg, paused, scope, interval)
            }
                .distinctUntilChanged()
                .collectLatest { cfg ->
                    // Completely suspend polling (0 CPU / 0 battery wakeups) when backgrounded, paused, or on static screens
                    if (!cfg.isForeground || cfg.isPaused || cfg.scope == TelemetryScope.STATIC) {
                        return@collectLatest
                    }

                    try {
                    // Immediate sample for the newly active foreground/scope
                    _systemState.value = telemetryRepo.collectSnapshot(scope = cfg.scope)

                    // Second fast delta sample on first startup so CPU % from /proc/stat appears immediately
                    if (!initialBurstDone) {
                        initialBurstDone = true
                        delay(350L)
                        if (currentCoroutineContext().isActive) {
                            _systemState.value = telemetryRepo.collectSnapshot(scope = cfg.scope)
                        }
                    }

                    while (currentCoroutineContext().isActive) {
                        delay(cfg.intervalMs)
                        if (currentCoroutineContext().isActive) {
                            _systemState.value = telemetryRepo.collectSnapshot(scope = cfg.scope)
                        }
                    }
                    } catch (e: CancellationException) { throw e }
                    catch (e: Exception) {
                        errorReport.record(LocalErrorReport.Operation.MONITORING, e)
                        _isMonitoringPaused.value = true
                    }
                }
        }
    }

    fun setActiveTelemetryScope(scope: TelemetryScope) {
        if (_activeTelemetryScope.value == scope) return
        _activeTelemetryScope.value = scope
    }

    fun setAppForeground(inForeground: Boolean) {
        if (_isForeground.value == inForeground) return
        _isForeground.value = inForeground
    }

    fun refreshNow() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            try {
                _systemState.value = telemetryRepo.collectSnapshot(scope = _activeTelemetryScope.value, forceRefresh = true)
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) { errorReport.record(LocalErrorReport.Operation.REFRESH, e) }
        }
    }

    fun toggleMonitoringPaused() {
        _isMonitoringPaused.value = !_isMonitoringPaused.value
    }

    fun runDiagnostics() {
        if (_diagnosticState.value is DiagnosticUiState.Running) return
        viewModelScope.launch {
            _diagnosticState.value = DiagnosticUiState.Running
            try {
            val latest = telemetryRepo.collectSnapshot(
                scope = TelemetryScope.DIAGNOSTICS,
                forceRefresh = true,
                includeGpu = true
            )
            _systemState.value = latest
            val report = telemetryRepo.runFullDiagnostics(latest)
            _diagnosticState.value = DiagnosticUiState.Completed(report)
            } catch (e: CancellationException) { _diagnosticState.value = DiagnosticUiState.Idle; throw e }
            catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.DIAGNOSTICS, e)
                _diagnosticState.value = DiagnosticUiState.Error
            }
        }
    }

    fun runBenchmark() {
        if (_benchmarkState.value is BenchmarkUiState.Running) return
        viewModelScope.launch {
            _benchmarkState.value = BenchmarkUiState.Running
            try {
            val result = telemetryRepo.runFullBenchmark()
            _benchmarkState.value = BenchmarkUiState.Completed(result)
            _systemState.value = telemetryRepo.collectSnapshot(
                scope = _activeTelemetryScope.value,
                forceRefresh = true
            )
            } catch (e: CancellationException) { _benchmarkState.value = BenchmarkUiState.Idle; throw e }
            catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.BENCHMARK, e)
                _benchmarkState.value = BenchmarkUiState.Error
            }
        }
    }

    fun buildDeviceReport(): String {
        val diag = (_diagnosticState.value as? DiagnosticUiState.Completed)?.report
        val bench = (_benchmarkState.value as? BenchmarkUiState.Completed)?.result
        return telemetryRepo.buildDeviceReport(_systemState.value, diag, bench)
    }

    private fun writePreference(
        operation: PreferenceOperation,
        onSaved: () -> Unit = {},
        write: suspend () -> Unit
    ) {
        viewModelScope.launch {
            completePreferenceWrite(
                operation = operation,
                write = write,
                onSaved = onSaved,
                recordFailure = { errorReport.record(LocalErrorReport.Operation.PREFERENCES, it) },
                notify = { preferenceFeedback.send(it) }
            )
        }
    }

    fun setDarkMode(enabled: Boolean) {
        writePreference(PreferenceOperation.THEME) { prefsRepo.setDarkMode(enabled) }
    }

    fun setSamplingInterval(intervalMs: Long) {
        writePreference(PreferenceOperation.INTERVAL) { prefsRepo.setSamplingInterval(intervalMs) }
    }

    fun setUpdateServiceUrl(url: String) {
        writePreference(PreferenceOperation.UPDATE_URL, onSaved = {
            _updateCheckResult.value = UpdateCheckResult.Idle
        }) { prefsRepo.setUpdateServiceUrl(url) }
    }

    fun checkForUpdates(serviceUrl: String) {
        if (_updateCheckResult.value is UpdateCheckResult.Checking) return
        _updateCheckResult.value = UpdateCheckResult.Checking
        viewModelScope.launch {
            val url = serviceUrl.trim()
            try {
                if (url.isEmpty() || runCatching { UpdateChecker.normalizeHttpsUrl(url) }.isSuccess) {
                    prefsRepo.setUpdateServiceUrl(url)
                }
                val result = UpdateChecker.check(url)
                _updateCheckResult.value = result
                if (result is UpdateCheckResult.Error) errorReport.record(LocalErrorReport.Operation.UPDATE)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.PREFERENCES, e)
                _updateCheckResult.value = UpdateCheckResult.Error("Não foi possível guardar o endereço de atualização.")
            }
        }
    }

    fun clearAllPreferences() {
        writePreference(PreferenceOperation.RESET, onSaved = {
            _updateCheckResult.value = UpdateCheckResult.Idle
        }) { prefsRepo.clearAllPreferences() }
    }
}
