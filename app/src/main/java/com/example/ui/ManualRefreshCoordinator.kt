package com.example.ui

import com.example.data.model.SystemOverviewState
import com.example.data.model.TelemetryScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Main-thread coordinator for explicit refreshes only. Polling pause is intentionally
 * not a gate: a user can request a sample while automatic monitoring is paused.
 */
internal class ManualRefreshCoordinator(
    private val scope: CoroutineScope,
    initialScope: TelemetryScope,
    initialForeground: Boolean,
    private val collect: suspend (TelemetryScope) -> SystemOverviewState,
    private val publish: (SystemOverviewState) -> Unit,
    private val recordFailure: (Exception) -> Unit,
    private val publicationGate: SnapshotPublicationGate? = null
) {
    private var telemetryScope = initialScope
    private var foreground = initialForeground
    private var activeToken: Any? = null
    private var job: Job? = null

    fun updateContext(newScope: TelemetryScope, inForeground: Boolean) {
        if (telemetryScope == newScope && foreground == inForeground) return
        telemetryScope = newScope
        foreground = inForeground
        invalidate()
    }

    private fun invalidate() {
        activeToken = null
        job?.cancel()
        job = null
    }

    fun refresh() {
        if (!scope.isActive || !foreground || telemetryScope == TelemetryScope.STATIC) return

        invalidate()
        val token = Any()
        activeToken = token
        val requestedScope = telemetryScope
        val next = scope.launch(start = CoroutineStart.LAZY) {
            val publicationToken = publicationGate?.begin()
            try {
                val snapshot = collect(requestedScope)
                currentCoroutineContext().ensureActive()
                if (activeToken === token) {
                    if (publicationToken == null) publish(snapshot)
                    else publicationGate?.publishIfCurrent(publicationToken) { publish(snapshot) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                currentCoroutineContext().ensureActive()
                if (activeToken === token) {
                    if (publicationToken == null) recordFailure(e)
                    else publicationGate?.publishIfCurrent(publicationToken) { recordFailure(e) }
                }
            } finally {
                if (publicationToken != null) publicationGate?.finish(publicationToken)
                if (activeToken === token) {
                    activeToken = null
                    job = null
                }
            }
        }
        job = next
        next.start()
    }
}
