package com.example

import com.example.data.collector.CollectionOutcome
import com.example.data.collector.collectIsolated
import com.example.data.collector.appendContiguousSample
import com.example.data.collector.rollbackOnCancellation
import com.example.data.model.MetricIssue
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.cancel
import kotlinx.coroutines.currentCoroutineContext
import org.junit.Assert.*
import org.junit.Test
import java.io.IOException

class CollectionOutcomeTest {
    @Test fun preservesLegitimateZeroAndValue() = runTest {
        assertEquals(CollectionOutcome.Success(0), collectIsolated { 0 })
        assertEquals(42, collectIsolated { 42 }.valueOrNull())
    }

    @Test fun mapsFailuresWithoutExposingExceptionMessages() = runTest {
        assertEquals(CollectionOutcome.Failure(MetricIssue.ACCESS_DENIED), collectIsolated { throw SecurityException("private") })
        assertEquals(CollectionOutcome.Failure(MetricIssue.COLLECTION_FAILED), collectIsolated { throw IOException("private") })
    }

    @Test fun recoverableFailureDoesNotCancelSibling() = runTest {
        coroutineScope {
            val failed = async { collectIsolated { throw IOException() } }
            val healthy = async { collectIsolated { 73 } }
            assertNull(failed.await().valueOrNull())
            assertEquals(73, healthy.await().valueOrNull())
        }
    }

    @Test fun cancellationPropagates() = runTest {
        try {
            collectIsolated { throw CancellationException("cancelled") }
            fail("Cancellation must escape")
        } catch (_: CancellationException) {}
    }

    @Test fun fatalErrorPropagates() = runTest {
        val error = AssertionError("fatal")
        try {
            collectIsolated { throw error }
            fail("Fatal error must escape")
        } catch (actual: AssertionError) {
            assertSame(error, actual)
        }
    }

    @Test fun cancelledCollectorCannotPublishValue() = runTest {
        val child = async {
            collectIsolated {
                currentCoroutineContext().cancel()
                42
            }
        }
        try {
            child.await()
            fail("Cancelled result must not be published")
        } catch (_: CancellationException) {}
    }

    @Test fun cancellationRollsBackPartialCacheWithoutPublishing() = runTest {
        val cache = mutableListOf(7)
        val child = async {
            rollbackOnCancellation({ cache.toList() }, { saved -> cache.clear(); cache.addAll(saved) }) {
                cache.add(8)
                currentCoroutineContext().cancel()
                42
            }
        }
        try {
            child.await()
            fail("Cancelled collection must not return a value")
        } catch (_: CancellationException) {}
        assertEquals(listOf(7), cache)
    }

    @Test fun successfulCollectionKeepsItsCache() = runTest {
        val cache = mutableListOf(7)
        val result = rollbackOnCancellation({ cache.toList() }, { saved -> cache.clear(); cache.addAll(saved) }) {
            cache.add(8)
            42
        }
        assertEquals(42, result)
        assertEquals(listOf(7, 8), cache)
    }

    @Test fun unavailableSampleClearsContiguousHistoryAndZeroIsRetained() {
        val buffer = ArrayDeque<Float>()
        appendContiguousSample(buffer, 18f, 2)
        appendContiguousSample(buffer, 0f, 2)
        assertEquals(listOf(18f, 0f), buffer.toList())
        appendContiguousSample(buffer, null, 2)
        assertTrue(buffer.isEmpty())
        appendContiguousSample(buffer, 22f, 2)
        appendContiguousSample(buffer, 31f, 2)
        appendContiguousSample(buffer, 32f, 2)
        assertEquals(listOf(31f, 32f), buffer.toList())
        appendContiguousSample(buffer, Float.NaN, 2)
        assertTrue(buffer.isEmpty())
    }
}
