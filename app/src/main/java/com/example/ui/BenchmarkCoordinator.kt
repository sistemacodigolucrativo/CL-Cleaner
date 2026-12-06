package com.example.ui

import com.example.data.model.BenchmarkResult
import com.example.data.model.SystemOverviewState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/** Main-thread coordinator: benchmark success is independent of the follow-up telemetry refresh. */
internal class BenchmarkCoordinator(
    private val scope: CoroutineScope,
    private val run: suspend () -> BenchmarkResult,
    private val collect: suspend () -> SystemOverviewState,
    private val publishSnapshot: (SystemOverviewState) -> Unit,
    private val recordBenchmarkFailure: (Exception) -> Unit,
    private val recordRefreshFailure: (Exception) -> Unit
) {
    private val mutableState = MutableStateFlow<BenchmarkUiState>(BenchmarkUiState.Idle)
    val state = mutableState.asStateFlow()
    private var job: Job? = null

    fun start() {
        if (!scope.isActive || mutableState.value is BenchmarkUiState.Running) return

        // A new benchmark supersedes only the previous completed run's pending refresh.
        job?.cancel()
        mutableState.value = BenchmarkUiState.Running
        val next = scope.launch(start = CoroutineStart.LAZY) {
            val result = try {
                run().also { currentCoroutineContext().ensureActive() }
            } catch (e: CancellationException) {
                mutableState.value = BenchmarkUiState.Idle
                throw e
            } catch (e: Exception) {
                // Some implementations can throw a regular exception during cancellation.
                if (!currentCoroutineContext().isActive) {
                    mutableState.value = BenchmarkUiState.Idle
                    currentCoroutineContext().ensureActive()
                }
                recordBenchmarkFailure(e)
                mutableState.value = BenchmarkUiState.Error
                return@launch
            }

            mutableState.value = BenchmarkUiState.Completed(result)
            try {
                val snapshot = collect()
                currentCoroutineContext().ensureActive()
                publishSnapshot(snapshot)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                currentCoroutineContext().ensureActive()
                recordRefreshFailure(e)
            }
        }
        job = next
        next.start()
    }
}
