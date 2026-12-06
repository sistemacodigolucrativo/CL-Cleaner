package com.example.data.collector

import com.example.data.model.MetricIssue
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext

internal sealed interface CollectionOutcome<out T : Any> {
    data class Success<T : Any>(val value: T) : CollectionOutcome<T>
    data class Failure(val issue: MetricIssue) : CollectionOutcome<Nothing>

    fun valueOrNull(): T? = when (this) {
        is Success -> value
        is Failure -> null
    }
}

/** Contain recoverable exceptions at collector boundaries, not cancellation or fatal errors. */
internal suspend fun <T : Any> collectIsolated(block: suspend () -> T): CollectionOutcome<T> {
    coroutineContext.ensureActive()
    return try {
        val value = block()
        coroutineContext.ensureActive()
        CollectionOutcome.Success(value)
    } catch (cancelled: CancellationException) {
        throw cancelled
    } catch (_: SecurityException) {
        coroutineContext.ensureActive()
        CollectionOutcome.Failure(MetricIssue.ACCESS_DENIED)
    } catch (_: Exception) {
        coroutineContext.ensureActive()
        CollectionOutcome.Failure(MetricIssue.COLLECTION_FAILED)
    }
}

/** Restore in-memory collection state after cancellation; normal failures keep their explicit outcomes. */
internal suspend fun <S, T> rollbackOnCancellation(capture: () -> S, restore: (S) -> Unit,
                                                   block: suspend () -> T): T {
    coroutineContext.ensureActive()
    val before = capture()
    return try {
        val result = block()
        coroutineContext.ensureActive()
        result
    } catch (cancelled: CancellationException) {
        restore(before)
        throw cancelled
    }
}

/** Temporary contiguous history until ET-01.05 can retain timestamped gaps. */
internal fun appendContiguousSample(buffer: ArrayDeque<Float>, sample: Float?, maxSize: Int) {
    require(maxSize > 0)
    if (sample == null || !sample.isFinite() || sample !in 0f..100f) {
        buffer.clear()
        return
    }
    buffer.addLast(sample)
    while (buffer.size > maxSize) buffer.removeFirst()
}
