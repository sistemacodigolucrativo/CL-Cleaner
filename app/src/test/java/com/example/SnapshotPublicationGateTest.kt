package com.example

import com.example.ui.SnapshotPublicationGate
import com.example.ui.ManualRefreshCoordinator
import com.example.ui.BenchmarkCoordinator
import com.example.ui.BenchmarkUiState
import com.example.data.model.BenchmarkResult
import com.example.data.model.SystemOverviewState
import com.example.data.model.TelemetryScope
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SnapshotPublicationGateTest {
    @Test fun laterRequestPreventsEarlierResultFromPublishing() {
        val gate = SnapshotPublicationGate()
        val old = gate.begin()
        val latest = gate.begin()
        val published = mutableListOf<String>()

        assertFalse(gate.publishIfCurrent(old) { published += "old" })
        assertTrue(gate.publishIfCurrent(latest) { published += "latest" })
        assertEquals(listOf("latest"), published)
    }

    @Test fun contextChangeInvalidatesInFlightRequest() {
        val gate = SnapshotPublicationGate()
        val token = gate.begin()
        gate.invalidate()
        assertFalse(gate.publishIfCurrent(token) { error("invalidated result published") })
    }

    @Test fun oneTokenCannotPublishTwiceOrReappearAfterInvalidation() {
        val gate = SnapshotPublicationGate()
        val token = gate.begin()
        var count = 0
        assertTrue(gate.publishIfCurrent(token) { count++ })
        assertFalse(gate.publishIfCurrent(token) { count++ })
        gate.invalidate()
        gate.begin()
        assertFalse(gate.publishIfCurrent(token) { count++ })
        assertEquals(1, count)
    }

    private fun benchmarkResult() = BenchmarkResult(
        cpuDurationMs = 10L, cpuOpsPerSecond = 1000L, cpuScore = 50,
        memoryDurationMs = 20L, memoryBandwidthMbPerSec = 100f,
        storageDurationMs = 30L, storageWriteMbPerSec = 20f,
        storageReadMbPerSec = 30f, totalScore = 123, executedAtMillis = 1L
    )

    @Test fun sharedGateRejectsLateManualAndBenchmarkWhileRetainingBenchmarkResult() = runTest {
        val gate = SnapshotPublicationGate()
        val published = mutableListOf<String>()
        val manualRelease = CompletableDeferred<Unit>()
        val benchmarkRelease = CompletableDeferred<Unit>()
        val expected = benchmarkResult()
        val manual = ManualRefreshCoordinator(this, TelemetryScope.CPU, true,
            { manualRelease.await(); SystemOverviewState(overallSummary = "manual") },
            { published += it.overallSummary }, { throw AssertionError(it) }, gate)
        val benchmark = BenchmarkCoordinator(this, { expected },
            { benchmarkRelease.await(); SystemOverviewState(overallSummary = "benchmark") },
            { published += it.overallSummary }, { throw AssertionError(it) },
            { throw AssertionError(it) }, gate)

        val periodic = gate.begin()
        manual.refresh()
        runCurrent()
        benchmark.start()
        runCurrent()
        val diagnostic = gate.begin()
        assertTrue(gate.publishIfCurrent(diagnostic) { published += "diagnostic" })
        benchmarkRelease.complete(Unit)
        manualRelease.complete(Unit)
        runCurrent()
        assertFalse(gate.publishIfCurrent(periodic) { published += "periodic" })
        assertEquals(listOf("diagnostic"), published)
        assertEquals(BenchmarkUiState.Completed(expected), benchmark.state.value)
    }

    @Test fun backgroundDoesNotCollectAfterBenchmarkButKeepsResult() = runTest {
        val expected = benchmarkResult()
        val gate = SnapshotPublicationGate()
        val benchmark = BenchmarkCoordinator(this, { expected },
            { error("background collection started") }, { error("background snapshot published") },
            { throw AssertionError(it) }, { throw AssertionError(it) }, gate, { false })
        benchmark.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(expected), benchmark.state.value)
    }

    @Test fun periodicCannotStarveExplicitAndCancellationReleasesItsOwnToken() {
        val gate = SnapshotPublicationGate()
        val periodic = requireNotNull(gate.beginPeriodic())
        val explicit = gate.begin()
        assertEquals(null, gate.beginPeriodic())
        gate.finish(periodic)
        assertEquals(null, gate.beginPeriodic())
        gate.finish(explicit)
        val next = requireNotNull(gate.beginPeriodic())
        assertTrue(gate.publishIfCurrent(next) {})
    }

    @Test fun cancelledManualCannotReleaseNewerGeneration() = runTest {
        val gate = SnapshotPublicationGate()
        val release = CompletableDeferred<Unit>()
        val published = mutableListOf<String>()
        val manual = ManualRefreshCoordinator(this, TelemetryScope.RAM, true,
            { withContext(NonCancellable) { release.await(); SystemOverviewState(overallSummary = "old") } },
            { published += it.overallSummary }, { throw AssertionError(it) }, gate)
        manual.refresh()
        runCurrent()
        gate.invalidate()
        manual.updateContext(TelemetryScope.STATIC, false)
        val newer = gate.begin()
        release.complete(Unit)
        runCurrent()
        assertTrue(gate.publishIfCurrent(newer) { published += "new" })
        assertEquals(listOf("new"), published)
    }

    @Test fun supersededManualFailureDoesNotConsumeNewerGeneration() = runTest {
        val gate = SnapshotPublicationGate()
        val release = CompletableDeferred<Unit>()
        val failures = mutableListOf<Exception>()
        val manual = ManualRefreshCoordinator(this, TelemetryScope.RAM, true,
            { release.await(); throw IllegalStateException("old") },
            { error("unexpected snapshot") }, { failures += it }, gate)
        manual.refresh()
        runCurrent()
        val newer = gate.begin()
        release.complete(Unit)
        runCurrent()
        assertTrue(failures.isEmpty())
        assertTrue(gate.publishIfCurrent(newer) {})
    }

    @Test fun supersededBenchmarkRefreshFailureDoesNotConsumeNewerGeneration() = runTest {
        val gate = SnapshotPublicationGate()
        val release = CompletableDeferred<Unit>()
        val failures = mutableListOf<Exception>()
        val expected = benchmarkResult()
        val benchmark = BenchmarkCoordinator(this, { expected },
            { release.await(); throw IllegalStateException("old") },
            { error("unexpected snapshot") }, { throw AssertionError(it) }, { failures += it }, gate)
        benchmark.start()
        runCurrent()
        val newer = gate.begin()
        release.complete(Unit)
        runCurrent()
        assertTrue(failures.isEmpty())
        assertEquals(BenchmarkUiState.Completed(expected), benchmark.state.value)
        assertTrue(gate.publishIfCurrent(newer) {})
    }
}
