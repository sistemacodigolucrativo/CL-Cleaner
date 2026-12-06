package com.example

import com.example.data.model.SystemOverviewState
import com.example.data.model.TelemetryScope
import com.example.ui.ManualRefreshCoordinator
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
class ManualRefreshCoordinatorTest {
    private fun snapshot(label: String) = SystemOverviewState(overallSummary = label)

    @Test
    fun explicitRefreshPublishesWithoutDependingOnPolling() = runTest {
        val requested = mutableListOf<TelemetryScope>()
        val published = mutableListOf<SystemOverviewState>()
        val expected = snapshot("manual")
        val c = ManualRefreshCoordinator(this, TelemetryScope.RAM, true,
            { requested += it; expected }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        assertEquals(listOf(TelemetryScope.RAM), requested)
        assertEquals(listOf(expected), published)
    }

    @Test
    fun latestRefreshWinsEvenIfPreviousCollectionIgnoresCancellation() = runTest {
        val releaseOld = CompletableDeferred<Unit>()
        val published = mutableListOf<SystemOverviewState>()
        var calls = 0
        val c = ManualRefreshCoordinator(this, TelemetryScope.CPU, true, {
            if (++calls == 1) withContext(NonCancellable) { releaseOld.await(); snapshot("old") }
            else snapshot("new")
        }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        c.refresh()
        runCurrent()
        releaseOld.complete(Unit)
        runCurrent()
        assertEquals(2, calls)
        assertEquals(listOf(snapshot("new")), published)
    }

    @Test
    fun changingScreenInvalidatesPreviousCollectionAndUsesNewScope() = runTest {
        val releaseOld = CompletableDeferred<Unit>()
        val requested = mutableListOf<TelemetryScope>()
        val published = mutableListOf<SystemOverviewState>()
        val c = ManualRefreshCoordinator(this, TelemetryScope.RAM, true, {
            requested += it
            if (it == TelemetryScope.RAM) withContext(NonCancellable) { releaseOld.await(); snapshot("ram") }
            else snapshot("cpu")
        }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        c.updateContext(TelemetryScope.CPU, true)
        c.refresh()
        runCurrent()
        releaseOld.complete(Unit)
        runCurrent()
        assertEquals(listOf(TelemetryScope.RAM, TelemetryScope.CPU), requested)
        assertEquals(listOf(snapshot("cpu")), published)
    }

    @Test
    fun backgroundInvalidatesAndDoesNotStartRefreshUntilForegroundReturns() = runTest {
        val releaseOld = CompletableDeferred<Unit>()
        val published = mutableListOf<SystemOverviewState>()
        var calls = 0
        val c = ManualRefreshCoordinator(this, TelemetryScope.OVERVIEW, true, {
            if (++calls == 1) withContext(NonCancellable) { releaseOld.await(); snapshot("old") }
            else snapshot("foreground")
        }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        c.updateContext(TelemetryScope.OVERVIEW, false)
        c.refresh()
        runCurrent()
        assertEquals(1, calls)
        releaseOld.complete(Unit)
        runCurrent()
        assertTrue(published.isEmpty())
        c.updateContext(TelemetryScope.OVERVIEW, true)
        c.refresh()
        runCurrent()
        assertEquals(2, calls)
        assertEquals(listOf(snapshot("foreground")), published)
    }

    @Test
    fun staticScreenInvalidatesAndRejectsNewRefresh() = runTest {
        val releaseOld = CompletableDeferred<Unit>()
        val published = mutableListOf<SystemOverviewState>()
        var calls = 0
        val c = ManualRefreshCoordinator(this, TelemetryScope.CPU, true, {
            calls++
            withContext(NonCancellable) { releaseOld.await(); snapshot("old") }
        }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        c.updateContext(TelemetryScope.STATIC, true)
        c.refresh()
        runCurrent()
        releaseOld.complete(Unit)
        runCurrent()
        assertEquals(1, calls)
        assertTrue(published.isEmpty())
    }

    @Test
    fun currentFailureIsRecordedAndNextRefreshCanSucceed() = runTest {
        val failure = IOException("synthetic")
        val failures = mutableListOf<Exception>()
        val published = mutableListOf<SystemOverviewState>()
        var calls = 0
        val c = ManualRefreshCoordinator(this, TelemetryScope.CPU, true, {
            if (++calls == 1) throw failure
            snapshot("retry")
        }, { published += it }, { failures += it })
        c.refresh()
        runCurrent()
        assertEquals(listOf(failure), failures)
        assertTrue(published.isEmpty())
        c.refresh()
        runCurrent()
        assertEquals(listOf(snapshot("retry")), published)
    }

    @Test
    fun lateFailureFromInvalidatedContextIsNotRecorded() = runTest {
        val releaseOld = CompletableDeferred<Unit>()
        val failures = mutableListOf<Exception>()
        val c = ManualRefreshCoordinator(this, TelemetryScope.RAM, true, {
            withContext(NonCancellable) { releaseOld.await(); throw IOException("old") }
        }, { throw AssertionError("unexpected snapshot") }, { failures += it })
        c.refresh()
        runCurrent()
        c.updateContext(TelemetryScope.CPU, true)
        releaseOld.complete(Unit)
        runCurrent()
        assertTrue(failures.isEmpty())
    }

    @Test
    fun cancellationIsNotReportedAsFailure() = runTest {
        val failures = mutableListOf<Exception>()
        val c = ManualRefreshCoordinator(this, TelemetryScope.CPU, true,
            { throw CancellationException("synthetic") },
            { throw AssertionError("unexpected snapshot") }, { failures += it })
        c.refresh()
        runCurrent()
        assertTrue(failures.isEmpty())
    }

    @Test
    fun identicalContextDoesNotCancelActiveRefresh() = runTest {
        val release = CompletableDeferred<Unit>()
        val published = mutableListOf<SystemOverviewState>()
        val expected = snapshot("same")
        val c = ManualRefreshCoordinator(this, TelemetryScope.CPU, true,
            { release.await(); expected }, { published += it }, { throw AssertionError(it) })
        c.refresh()
        runCurrent()
        c.updateContext(TelemetryScope.CPU, true)
        release.complete(Unit)
        runCurrent()
        assertEquals(listOf(expected), published)
    }
}
