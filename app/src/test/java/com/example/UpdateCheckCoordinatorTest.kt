package com.example

import com.example.data.model.UpdateCheckResult
import com.example.ui.UpdateCheckCoordinator
import java.io.IOException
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
class UpdateCheckCoordinatorTest {
    @Test
    fun duplicateCheckIsIgnoredWhileFirstIsRunning() = runTest {
        val persisted = mutableListOf<String>()
        val requests = mutableListOf<String>()
        val response = CompletableDeferred<UpdateCheckResult>()
        val coordinator = UpdateCheckCoordinator(this, { true }, { persisted += it },
            { requests += it; response.await() }, { throw AssertionError(it) }, { throw AssertionError(it) })
        coordinator.start(" https://first.invalid ")
        runCurrent()
        coordinator.start("https://second.invalid")
        runCurrent()
        assertEquals(UpdateCheckResult.Checking, coordinator.result.value)
        assertEquals(listOf("https://first.invalid"), persisted)
        assertEquals(persisted, requests)
        val ok = UpdateCheckResult.Available(200, "synthetic")
        response.complete(ok)
        runCurrent()
        assertEquals(ok, coordinator.result.value)
    }

    @Test
    fun invalidationSuppressesLateResponseEvenIfRequestIgnoresCancellation() = runTest {
        val started = CompletableDeferred<Unit>()
        val finish = CompletableDeferred<Unit>()
        val failures = mutableListOf<Exception?>()
        val coordinator = UpdateCheckCoordinator(this, { true }, {},
            { withContext(NonCancellable) { started.complete(Unit); finish.await(); UpdateCheckResult.Error("old") } },
            { throw AssertionError(it) }, { failures += it })
        coordinator.start("https://old.invalid")
        started.await()
        coordinator.invalidate()
        assertEquals(UpdateCheckResult.Idle, coordinator.result.value)
        finish.complete(Unit)
        runCurrent()
        assertEquals(UpdateCheckResult.Idle, coordinator.result.value)
        assertTrue(failures.isEmpty())
    }

    @Test
    fun lateOldResponseCannotOverwriteNewCheck() = runTest {
        val oldStarted = CompletableDeferred<Unit>()
        val oldFinish = CompletableDeferred<Unit>()
        val newResponse = UpdateCheckResult.Available(200, "new")
        val coordinator = UpdateCheckCoordinator(this, { true }, {}, { url ->
            if (url.contains("old")) withContext(NonCancellable) {
                oldStarted.complete(Unit); oldFinish.await(); UpdateCheckResult.Available(200, "old")
            } else newResponse
        }, { throw AssertionError(it) }, { throw AssertionError(it) })
        coordinator.start("https://old.invalid")
        oldStarted.await()
        coordinator.invalidate()
        coordinator.start("https://new.invalid")
        runCurrent()
        assertEquals(newResponse, coordinator.result.value)
        oldFinish.complete(Unit)
        runCurrent()
        assertEquals(newResponse, coordinator.result.value)
    }

    @Test
    fun invalidationDuringPersistencePreventsObsoleteNetworkRequest() = runTest {
        val started = CompletableDeferred<Unit>()
        val finish = CompletableDeferred<Unit>()
        val requests = mutableListOf<String>()
        val coordinator = UpdateCheckCoordinator(this, { true }, {
            withContext(NonCancellable) { started.complete(Unit); finish.await() }
        }, { requests += it; UpdateCheckResult.NotConfigured },
            { throw AssertionError(it) }, { throw AssertionError(it) })
        coordinator.start("https://old.invalid")
        started.await()
        coordinator.invalidate()
        finish.complete(Unit)
        runCurrent()
        assertTrue(requests.isEmpty())
        assertEquals(UpdateCheckResult.Idle, coordinator.result.value)
    }

    @Test
    fun persistenceFailurePreventsNetworkAndDoesNotLeakExceptionMessage() = runTest {
        val failures = mutableListOf<Exception>()
        val requests = mutableListOf<String>()
        val error = IOException("synthetic-private-token")
        val coordinator = UpdateCheckCoordinator(this, { true }, { throw error },
            { requests += it; UpdateCheckResult.NotConfigured },
            { failures += it }, { throw AssertionError(it) })
        coordinator.start("https://example.invalid")
        runCurrent()
        assertEquals(listOf(error), failures)
        assertTrue(requests.isEmpty())
        assertEquals(UpdateCheckResult.Error("Não foi possível guardar o endereço de atualização."), coordinator.result.value)
    }

    @Test
    fun invalidUrlIsNotPersistedAndErrorIsRecordedAsUpdate() = runTest {
        val persisted = mutableListOf<String>()
        val failures = mutableListOf<Exception?>()
        val response = UpdateCheckResult.Error("invalid HTTPS")
        val coordinator = UpdateCheckCoordinator(this, { false }, { persisted += it },
            { response }, { throw AssertionError(it) }, { failures += it })
        coordinator.start("http://example.invalid")
        runCurrent()
        assertTrue(persisted.isEmpty())
        assertEquals(response, coordinator.result.value)
        assertEquals(listOf<Exception?>(null), failures)
    }

    @Test
    fun unexpectedRequestFailureIsClassifiedAsUpdateNotPersistence() = runTest {
        val error = IOException("synthetic-private-token")
        val failures = mutableListOf<Exception?>()
        val coordinator = UpdateCheckCoordinator(this, { true }, {}, { throw error },
            { throw AssertionError(it) }, { failures += it })
        coordinator.start("https://example.invalid")
        runCurrent()
        assertEquals(listOf(error), failures)
        assertEquals(UpdateCheckResult.Error("Falha ao contactar o serviço de atualização por HTTPS."), coordinator.result.value)
    }
}
