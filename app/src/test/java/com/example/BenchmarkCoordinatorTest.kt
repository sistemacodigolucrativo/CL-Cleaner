package com.example

import com.example.data.model.BenchmarkResult
import com.example.data.model.SystemOverviewState
import com.example.ui.BenchmarkCoordinator
import com.example.ui.BenchmarkUiState
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class BenchmarkCoordinatorTest {
    private fun result(score: Int = 123) = BenchmarkResult(
        cpuDurationMs = 10L, cpuOpsPerSecond = 1000L, cpuScore = 50,
        memoryDurationMs = 20L, memoryBandwidthMbPerSec = 100f,
        storageDurationMs = 30L, storageWriteMbPerSec = 20f,
        storageReadMbPerSec = 30f, totalScore = score, executedAtMillis = 1L
    )

    @Test
    fun successfulBenchmarkPublishesResultAndSnapshot() = runTest {
        val expected = result()
        val snapshot = SystemOverviewState()
        val snapshots = mutableListOf<SystemOverviewState>()
        val c = BenchmarkCoordinator(this, { expected }, { snapshot }, { snapshots += it },
            { throw AssertionError(it) }, { throw AssertionError(it) })
        c.start()
        assertEquals(BenchmarkUiState.Running, c.state.value)
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(expected), c.state.value)
        assertEquals(listOf(snapshot), snapshots)
    }

    @Test
    fun refreshFailurePreservesCompletedResultForReport() = runTest {
        val expected = result()
        val failure = IOException("synthetic refresh failure")
        val refreshErrors = mutableListOf<Exception>()
        val c = BenchmarkCoordinator(this, { expected }, { throw failure },
            { throw AssertionError("unexpected snapshot") }, { throw AssertionError(it) },
            { refreshErrors += it })
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(expected), c.state.value)
        assertEquals(expected, (c.state.value as BenchmarkUiState.Completed).result)
        assertEquals(listOf(failure), refreshErrors)
    }

    @Test
    fun benchmarkFailureSkipsRefreshAndRecordsBenchmarkError() = runTest {
        val failure = IOException("synthetic benchmark failure")
        val errors = mutableListOf<Exception>()
        val c = BenchmarkCoordinator(this, { throw failure },
            { throw AssertionError("refresh must not run") }, { throw AssertionError("unexpected snapshot") },
            { errors += it }, { throw AssertionError(it) })
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Error, c.state.value)
        assertEquals(listOf(failure), errors)
    }

    @Test
    fun cancellationDuringBenchmarkReturnsIdleWithoutError() = runTest {
        val c = BenchmarkCoordinator(this, { throw CancellationException("synthetic") },
            { throw AssertionError("refresh must not run") }, { throw AssertionError("unexpected snapshot") },
            { throw AssertionError(it) }, { throw AssertionError(it) })
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Idle, c.state.value)
    }

    @Test
    fun cancellationDuringRefreshPreservesCompletedWithoutError() = runTest {
        val expected = result()
        val c = BenchmarkCoordinator(this, { expected }, { throw CancellationException("synthetic") },
            { throw AssertionError("unexpected snapshot") }, { throw AssertionError(it) }, { throw AssertionError(it) })
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(expected), c.state.value)
    }

    @Test
    fun duplicateStartWhileRunningDoesNotRepeatBenchmark() = runTest {
        val finish = CompletableDeferred<BenchmarkResult>()
        var runs = 0
        val c = BenchmarkCoordinator(this, { runs++; finish.await() }, { SystemOverviewState() }, {},
            { throw AssertionError(it) }, { throw AssertionError(it) })
        c.start()
        c.start()
        runCurrent()
        c.start()
        assertEquals(1, runs)
        assertEquals(BenchmarkUiState.Running, c.state.value)
        val expected = result()
        finish.complete(expected)
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(expected), c.state.value)
    }

    @Test
    fun oldRefreshCannotPublishOrEraseNewBenchmarkResult() = runTest {
        val oldRefresh = CompletableDeferred<Unit>()
        var runs = 0
        var refreshes = 0
        val snapshots = mutableListOf<SystemOverviewState>()
        val errors = mutableListOf<Exception>()
        val c = BenchmarkCoordinator(this, { result(++runs) }, {
            if (++refreshes == 1) withContext(NonCancellable) { oldRefresh.await() }
            SystemOverviewState()
        }, { snapshots += it }, { throw AssertionError(it) }, { errors += it })
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(result(1)), c.state.value)
        c.start()
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(result(2)), c.state.value)
        oldRefresh.complete(Unit)
        runCurrent()
        assertEquals(BenchmarkUiState.Completed(result(2)), c.state.value)
        assertEquals(1, snapshots.size)
        assertTrue(errors.isEmpty())
    }
}
