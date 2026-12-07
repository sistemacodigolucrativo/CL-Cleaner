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
import com.example.data.collector.nextExpiry
import com.example.data.collector.currentAt
import com.example.data.model.SystemOverviewState
import kotlinx.coroutines.delay

/** Expire displayed snapshot readings even when no new snapshot arrives. */
@Composable
internal fun rememberCurrentSnapshot(snapshot: SystemOverviewState): SystemOverviewState {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var current by remember(snapshot, lifecycle) {
        mutableStateOf(snapshot.currentAt(SystemClock.elapsedRealtime()))
    }
    LaunchedEffect(snapshot, lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                val now = SystemClock.elapsedRealtime()
                current = snapshot.currentAt(now)
                val wait = snapshot.nextExpiry(now) ?: break
                delay(wait.coerceAtLeast(1L))
            }
        }
    }
    return current
}
