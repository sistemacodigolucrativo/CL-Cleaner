package com.example

import com.example.ui.PreferenceOperation
import com.example.ui.completePreferenceWrite
import java.io.IOException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class PreferenceWriteFeedbackTest {
    @Test
    fun delayedSuccessIsReportedOnlyAfterCompletionAndOnlyOnce() = runTest {
        val started = CompletableDeferred<Unit>()
        val finish = CompletableDeferred<Unit>()
        val messages = mutableListOf<String>()
        val failures = mutableListOf<Exception>()
        var saved = 0
        val job = launch {
            completePreferenceWrite(PreferenceOperation.UPDATE_URL,
                write = { started.complete(Unit); finish.await() },
                onSaved = { saved++ },
                recordFailure = { failures += it },
                notify = { messages += it })
        }
        started.await()
        assertTrue(messages.isEmpty())
        assertEquals(0, saved)
        finish.complete(Unit)
        job.join()
        assertEquals(1, saved)
        assertEquals(listOf("Endereço de atualização guardado."), messages)
        assertTrue(failures.isEmpty())
    }

    @Test
    fun everyWriteFailureIsRecordedAndOnlySanitizedFeedbackIsShown() = runTest {
        for (operation in PreferenceOperation.entries) {
            val error = IOException("synthetic-private-path-or-token")
            val messages = mutableListOf<String>()
            val failures = mutableListOf<Exception>()
            var saved = false
            completePreferenceWrite(operation, write = { throw error },
                onSaved = { saved = true }, recordFailure = { failures += it },
                notify = { messages += it })
            assertFalse(saved)
            assertEquals(1, failures.size)
            assertSame(error, failures.single())
            assertEquals(listOf(operation.failure), messages)
            assertFalse(messages.single().contains("synthetic-private"))
        }
    }

    @Test
    fun cancellationIsPropagatedWithoutSuccessOrErrorFeedback() = runTest {
        val started = CompletableDeferred<Unit>()
        val unfinished = CompletableDeferred<Unit>()
        val messages = mutableListOf<String>()
        val failures = mutableListOf<Exception>()
        var saved = false
        val job = launch {
            completePreferenceWrite(PreferenceOperation.RESET,
                write = { started.complete(Unit); unfinished.await() },
                onSaved = { saved = true }, recordFailure = { failures += it },
                notify = { messages += it })
        }
        started.await()
        job.cancelAndJoin()
        assertTrue(job.isCancelled)
        assertFalse(saved)
        assertTrue(messages.isEmpty())
        assertTrue(failures.isEmpty())
    }

    @Test
    fun resetConfirmsOnceAndThemeAndIntervalRetainSilentSuccess() = runTest {
        val messages = mutableListOf<String>()
        var saved = 0
        for (operation in listOf(PreferenceOperation.THEME, PreferenceOperation.INTERVAL, PreferenceOperation.RESET)) {
            completePreferenceWrite(operation, write = {}, onSaved = { saved++ },
                recordFailure = { throw AssertionError(it) }, notify = { messages += it })
        }
        assertEquals(3, saved)
        assertEquals(listOf("Preferências locais limpas com sucesso."), messages)
    }
}
