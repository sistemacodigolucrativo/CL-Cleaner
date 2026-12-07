package com.example.ui

import android.app.Application
import android.net.Uri
import android.os.SystemClock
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
import com.example.data.preferences.PreferenceBackup
import com.example.data.update.UpdateChecker
import com.example.data.support.LocalErrorReport
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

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

sealed interface BackupUiState {
    data object Idle : BackupUiState
    data object Busy : BackupUiState
    data class Preview(val preferences: AppPreferences) : BackupUiState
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
    // All producers publish on the ViewModel main context, through one shared gate.
    private val publicationGate = SnapshotPublicationGate()
    private val history = SnapshotHistoryCoordinator()

    private fun publishSnapshot(snapshot: SystemOverviewState) {
        val now = SystemClock.elapsedRealtime()
        val accepted = history.accept(snapshot, now)
        _systemState.value = if (_isMonitoringPaused.value) history.breakSeries(accepted, now) else accepted
    }

    private fun breakHistory() {
        _systemState.value = history.breakSeries(_systemState.value, SystemClock.elapsedRealtime())
    }

    private val _diagnosticState = MutableStateFlow<DiagnosticUiState>(DiagnosticUiState.Idle)
    val diagnosticState: StateFlow<DiagnosticUiState> = _diagnosticState.asStateFlow()

    private val benchmarks = BenchmarkCoordinator(
        scope = viewModelScope,
        run = telemetryRepo::runFullBenchmark,
        collect = { telemetryRepo.collectSnapshot(scope = _activeTelemetryScope.value, forceRefresh = true) },
        publishSnapshot = ::publishSnapshot,
        recordBenchmarkFailure = { errorReport.record(LocalErrorReport.Operation.BENCHMARK, it) },
        recordRefreshFailure = { errorReport.record(LocalErrorReport.Operation.REFRESH, it) },
        publicationGate = publicationGate,
        canRefresh = { _isForeground.value && _activeTelemetryScope.value != TelemetryScope.STATIC }
    )
    val benchmarkState: StateFlow<BenchmarkUiState> = benchmarks.state

    private val preferenceWrites = Mutex()
    private val _backupState = MutableStateFlow<BackupUiState>(BackupUiState.Idle)
    val backupState: StateFlow<BackupUiState> = _backupState.asStateFlow()
    private val updateChecks = UpdateCheckCoordinator(
        scope = viewModelScope,
        canPersist = { it.isEmpty() || runCatching { UpdateChecker.normalizeHttpsUrl(it) }.isSuccess },
        persist = { url -> preferenceWrites.withLock { prefsRepo.setUpdateServiceUrl(url) } },
        request = UpdateChecker::check,
        recordPreferenceFailure = { errorReport.record(LocalErrorReport.Operation.PREFERENCES, it) },
        recordUpdateFailure = { errorReport.record(LocalErrorReport.Operation.UPDATE, it) }
    )
    val updateCheckResult: StateFlow<UpdateCheckResult> = updateChecks.result

    // One-shot feedback for the root snackbar, not replayed on recomposition.
    private val preferenceFeedback = Channel<String>(Channel.BUFFERED)
    val preferenceMessages = preferenceFeedback.receiveAsFlow()

    private val manualRefresh = ManualRefreshCoordinator(
        scope = viewModelScope,
        initialScope = _activeTelemetryScope.value,
        initialForeground = _isForeground.value,
        collect = { telemetryScope -> telemetryRepo.collectSnapshot(scope = telemetryScope, forceRefresh = true) },
        publish = ::publishSnapshot,
        recordFailure = { errorReport.record(LocalErrorReport.Operation.REFRESH, it) },
        publicationGate = publicationGate
    )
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

    private fun pollingAllowed(scope: TelemetryScope): Boolean =
        _isForeground.value && !_isMonitoringPaused.value &&
            _activeTelemetryScope.value == scope && scope != TelemetryScope.STATIC

    private suspend fun collectPeriodic(scope: TelemetryScope) {
        if (!pollingAllowed(scope)) return
        val token = publicationGate.beginPeriodic() ?: return
        try {
            val snapshot = telemetryRepo.collectSnapshot(scope = scope)
            currentCoroutineContext().ensureActive()
            if (pollingAllowed(scope)) publicationGate.publishIfCurrent(token) {
                publishSnapshot(snapshot)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            // Only the current polling request can pause monitoring on failure.
            // A superseded request must not invalidate an explicit operation.
            if (pollingAllowed(scope)) publicationGate.publishIfCurrent(token) {
                errorReport.record(LocalErrorReport.Operation.MONITORING, e)
                breakHistory()
                _isMonitoringPaused.value = true
            }
        } finally {
            publicationGate.finish(token)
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

                    // Immediate sample for the newly active foreground/scope
                    collectPeriodic(cfg.scope)

                    // Second fast delta sample on first startup so CPU % from /proc/stat appears immediately
                    if (!initialBurstDone) {
                        initialBurstDone = true
                        delay(350L)
                        if (currentCoroutineContext().isActive) {
                            collectPeriodic(cfg.scope)
                        }
                    }

                    while (currentCoroutineContext().isActive) {
                        delay(cfg.intervalMs)
                        if (currentCoroutineContext().isActive) {
                            collectPeriodic(cfg.scope)
                        }
                    }
                }
        }
    }

    fun setActiveTelemetryScope(scope: TelemetryScope) {
        if (_activeTelemetryScope.value == scope) return
        publicationGate.invalidate()
        breakHistory()
        manualRefresh.updateContext(scope, _isForeground.value)
        _activeTelemetryScope.value = scope
    }

    fun setAppForeground(inForeground: Boolean) {
        if (_isForeground.value == inForeground) return
        publicationGate.invalidate()
        breakHistory()
        manualRefresh.updateContext(_activeTelemetryScope.value, inForeground)
        _isForeground.value = inForeground
    }

    fun refreshNow() {
        manualRefresh.refresh()
    }

    fun toggleMonitoringPaused() {
        publicationGate.invalidate()
        breakHistory()
        _isMonitoringPaused.value = !_isMonitoringPaused.value
    }

    fun runDiagnostics() {
        if (_diagnosticState.value is DiagnosticUiState.Running) return
        viewModelScope.launch {
            _diagnosticState.value = DiagnosticUiState.Running
            val token = publicationGate.begin()
            try {
            val latest = telemetryRepo.collectSnapshot(
                scope = TelemetryScope.DIAGNOSTICS,
                forceRefresh = true,
                includeGpu = true
            )
            currentCoroutineContext().ensureActive()
            publicationGate.publishIfCurrent(token) { publishSnapshot(latest) }
            val report = telemetryRepo.runFullDiagnostics(latest)
            currentCoroutineContext().ensureActive()
            _diagnosticState.value = DiagnosticUiState.Completed(report)
            } catch (e: CancellationException) { _diagnosticState.value = DiagnosticUiState.Idle; throw e }
            catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.DIAGNOSTICS, e)
                _diagnosticState.value = DiagnosticUiState.Error
            } finally {
                publicationGate.finish(token)
            }
        }
    }

    fun runBenchmark() {
        benchmarks.start()
    }

    fun buildDeviceReport(): String {
        val diag = (_diagnosticState.value as? DiagnosticUiState.Completed)?.report
        val bench = (benchmarkState.value as? BenchmarkUiState.Completed)?.result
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
                write = { preferenceWrites.withLock { write() } },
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
        updateChecks.invalidate()
        writePreference(PreferenceOperation.UPDATE_URL) { prefsRepo.setUpdateServiceUrl(url) }
    }

    fun checkForUpdates(serviceUrl: String) {
        updateChecks.start(serviceUrl)
    }

    fun exportBackup(uri: Uri) {
        if (_backupState.value != BackupUiState.Idle) return
        _backupState.value = BackupUiState.Busy
        viewModelScope.launch {
            try {
                val snapshot = preferenceWrites.withLock { prefsRepo.preferencesFlow.first() }
                PreferenceBackup.write(getApplication<Application>().contentResolver, uri, snapshot)
                preferenceFeedback.send("Backup exportado com sucesso.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.PREFERENCES, e)
                preferenceFeedback.send("Não foi possível salvar o backup. O arquivo pode estar incompleto.")
            } finally {
                _backupState.value = BackupUiState.Idle
            }
        }
    }

    fun inspectBackup(uri: Uri) {
        if (_backupState.value != BackupUiState.Idle) return
        _backupState.value = BackupUiState.Busy
        viewModelScope.launch {
            try {
                val safe = PreferenceBackup.read(getApplication<Application>().contentResolver, uri)
                _backupState.value = BackupUiState.Preview(safe)
            } catch (e: CancellationException) {
                _backupState.value = BackupUiState.Idle
                throw e
            } catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.PREFERENCES, e)
                _backupState.value = BackupUiState.Idle
                preferenceFeedback.send("Backup inválido ou inacessível. Nenhuma preferência alterada.")
            }
        }
    }

    fun cancelBackupImport() {
        if (_backupState.value is BackupUiState.Preview) _backupState.value = BackupUiState.Idle
    }

    fun confirmBackupImport() {
        val preview = _backupState.value as? BackupUiState.Preview ?: return
        _backupState.value = BackupUiState.Busy
        updateChecks.invalidate()
        viewModelScope.launch {
            try {
                preferenceWrites.withLock { prefsRepo.restorePreferences(preview.preferences) }
                preferenceFeedback.send("Backup importado com sucesso.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                errorReport.record(LocalErrorReport.Operation.PREFERENCES, e)
                preferenceFeedback.send("Não foi possível restaurar as preferências.")
            } finally {
                _backupState.value = BackupUiState.Idle
            }
        }
    }

    fun clearAllPreferences() {
        updateChecks.invalidate()
        writePreference(PreferenceOperation.RESET) { prefsRepo.clearAllPreferences() }
    }
}
