package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kernelDataStore: DataStore<Preferences> by preferencesDataStore(name = "kernel_x_prefs")

class KernelPreferencesRepository(private val context: Context) {

    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode_enabled")
        val SAMPLING_INTERVAL = longPreferencesKey("sampling_interval_ms")
        val UPDATE_SERVICE_URL = stringPreferencesKey("update_service_url")
    }

    val preferencesFlow: Flow<AppPreferences> = context.kernelDataStore.data.map { prefs ->
        AppPreferences(
            darkModeEnabled = prefs[Keys.DARK_MODE] ?: true,
            samplingIntervalMs = prefs[Keys.SAMPLING_INTERVAL] ?: 1500L,
            updateServiceUrl = prefs[Keys.UPDATE_SERVICE_URL] ?: ""
        )
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.kernelDataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun setSamplingInterval(intervalMs: Long) {
        context.kernelDataStore.edit { it[Keys.SAMPLING_INTERVAL] = intervalMs }
    }

    suspend fun setUpdateServiceUrl(url: String) {
        context.kernelDataStore.edit { it[Keys.UPDATE_SERVICE_URL] = url.trim() }
    }

    /** Validate the complete payload before one atomic DataStore transaction. */
    suspend fun restorePreferences(value: AppPreferences) {
        val safe = PreferenceBackup.validated(value)
        context.kernelDataStore.edit {
            it[Keys.DARK_MODE] = safe.darkModeEnabled
            it[Keys.SAMPLING_INTERVAL] = safe.samplingIntervalMs
            it[Keys.UPDATE_SERVICE_URL] = safe.updateServiceUrl
        }
    }

    suspend fun clearAllPreferences() {
        context.kernelDataStore.edit { it.clear() }
    }
}
