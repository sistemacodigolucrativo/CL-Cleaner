package com.example.ui

import com.example.data.model.UpdateCheckResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Coordinates the manual update request. Calls and state transitions are confined
 * to the ViewModel's main thread/scope. A saved URL or reset invalidates the old
 * request immediately, even if blocking network I/O takes time to return.
 */
internal class UpdateCheckCoordinator(
    private val scope: CoroutineScope,
    private val canPersist: (String) -> Boolean,
    private val persist: suspend (String) -> Unit,
    private val request: suspend (String) -> UpdateCheckResult,
    private val recordPreferenceFailure: (Exception) -> Unit,
    private val recordUpdateFailure: (Exception?) -> Unit
) {
    private val state = MutableStateFlow<UpdateCheckResult>(UpdateCheckResult.Idle)
    val result = state.asStateFlow()
    private var activeToken: Any? = null
    private var job: Job? = null

    fun invalidate() {
        activeToken = null
        job?.cancel()
        job = null
        state.value = UpdateCheckResult.Idle
    }

    fun start(serviceUrl: String) {
        if (state.value is UpdateCheckResult.Checking) return
        val token = Any()
        activeToken = token
        state.value = UpdateCheckResult.Checking
        val url = serviceUrl.trim()
        val next = scope.launch(start = CoroutineStart.LAZY) {
            try {
                try {
                    if (canPersist(url)) persist(url)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    currentCoroutineContext().ensureActive()
                    if (activeToken === token) {
                        recordPreferenceFailure(e)
                        state.value = UpdateCheckResult.Error("Não foi possível guardar o endereço de atualização.")
                    }
                    return@launch
                }
                currentCoroutineContext().ensureActive()
                if (activeToken !== token) return@launch
                val response = try {
                    request(url)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    currentCoroutineContext().ensureActive()
                    if (activeToken === token) {
                        recordUpdateFailure(e)
                        state.value = UpdateCheckResult.Error("Falha ao contactar o serviço de atualização por HTTPS.")
                    }
                    return@launch
                }
                currentCoroutineContext().ensureActive()
                if (activeToken === token) {
                    if (response is UpdateCheckResult.Error) recordUpdateFailure(null)
                    state.value = response
                }
            } finally {
                if (activeToken === token) {
                    activeToken = null
                    job = null
                    if (state.value is UpdateCheckResult.Checking) state.value = UpdateCheckResult.Idle
                }
            }
        }
        job = next
        next.start()
    }
}
