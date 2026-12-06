package com.example.ui

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

/** User-visible feedback is emitted only after the suspending store operation completes. */
internal enum class PreferenceOperation(val success: String?, val failure: String) {
    THEME(null, "Não foi possível guardar o tema."),
    INTERVAL(null, "Não foi possível guardar o intervalo de monitorização."),
    UPDATE_URL("Endereço de atualização guardado.", "Não foi possível guardar o endereço de atualização."),
    RESET("Preferências locais limpas com sucesso.", "Não foi possível limpar as preferências locais.")
}

internal suspend fun completePreferenceWrite(
    operation: PreferenceOperation,
    write: suspend () -> Unit,
    onSaved: () -> Unit = {},
    recordFailure: (Exception) -> Unit,
    notify: suspend (String) -> Unit
) {
    try {
        currentCoroutineContext().ensureActive()
        write()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        currentCoroutineContext().ensureActive()
        recordFailure(e)
        notify(operation.failure)
        return
    }
    // The store may have completed just as this scope was cancelled.
    // Never report success (or failure) for a cancelled operation.
    currentCoroutineContext().ensureActive()
    onSaved()
    operation.success?.let { notify(it) }
}
