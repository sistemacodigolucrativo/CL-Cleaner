package com.example.ui

import android.os.SystemClock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.example.data.collector.nextStorageExpiryDelay
import com.example.data.collector.storageAtPublication
import com.example.data.model.StorageSnapshot
import kotlinx.coroutines.delay

/** Expire displayed storage readings even when no new snapshot arrives. */
@Composable
internal fun rememberCurrentStorage(storage: StorageSnapshot): StorageSnapshot {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var current by remember(storage, lifecycle) {
        mutableStateOf(storageAtPublication(storage, SystemClock.elapsedRealtime()))
    }
    LaunchedEffect(storage, lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                val now = SystemClock.elapsedRealtime()
                current = storageAtPublication(storage, now)
                val wait = nextStorageExpiryDelay(storage, now) ?: break
                delay(wait.coerceAtLeast(1L))
            }
        }
    }
    return current
}
