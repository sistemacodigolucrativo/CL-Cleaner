package com.example

import com.example.data.model.AppPreferences
import com.example.data.preferences.PreferenceBackup
import java.io.ByteArrayInputStream
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class PreferenceBackupTest {
    private val example = AppPreferences(false, 3000L, "https://example.invalid/update?channel=stable")
    private val encoded get() = PreferenceBackup.encode(example).toString(Charsets.UTF_8)
    private fun reject(text: String) {
        assertTrue(runCatching { PreferenceBackup.decode(text.toByteArray(Charsets.UTF_8)) }.isFailure)
    }

    @Test fun roundTripAllSupportedIntervalsAndThemes() {
        for (interval in listOf(1000L, 1500L, 3000L)) {
            for (dark in listOf(true, false)) {
                for (url in listOf("", "example.invalid/update", example.updateServiceUrl)) {
                    val value = AppPreferences(dark, interval, url)
                    assertEquals(value, PreferenceBackup.decode(PreferenceBackup.encode(value)))
                }
            }
        }
    }

    @Test fun rejectsWrongFormatVersionMissingUnknownAndDuplicateFields() {
        reject(encoded.replace("com.sistemacodigolucrativo.clcleaner.preferences", "another.app"))
        reject(JSONObject(encoded).put("version", 2).toString())
        reject(JSONObject(encoded).apply { remove("darkModeEnabled") }.toString())
        reject(encoded.replaceFirst("{", "{\"extra\":true,"))
        reject(encoded.replaceFirst("{", "{\"darkModeEnabled\":true,"))
    }

    @Test fun rejectsIncorrectTypesIntervalsAndMalformedFiles() {
        reject(encoded.replace("3000", "42"))
        reject(encoded.replace("3000", "3000.0"))
        reject(encoded.replace("3000", "\"3000\""))
        reject(encoded.replace("false", "\"false\""))
        reject(encoded + "{}")
        reject(encoded.dropLast(1))
        reject("")
    }

    @Test fun rejectsInsecureAndCredentialedUrls() {
        for (url in listOf("http://example.invalid", "https://user:pass@example.invalid", "https://example.invalid/#fragment",
            "https://", "https://example.invalid/" + "x".repeat(2048))) {
            assertTrue(runCatching { PreferenceBackup.encode(example.copy(updateServiceUrl = url)) }.isFailure)
        }
        reject(JSONObject(encoded).put("updateServiceUrl", "http://example.invalid").toString())
    }

    @Test fun rejectsOversizedAndMalformedUtf8BeforeDecoding() {
        val huge = ByteArray(PreferenceBackup.MAX_BYTES + 1) { 65 }
        assertTrue(runCatching { PreferenceBackup.readBounded(ByteArrayInputStream(huge)) }.isFailure)
        assertTrue(runCatching { PreferenceBackup.decode(huge) }.isFailure)
        assertTrue(runCatching { PreferenceBackup.decode(byteArrayOf(0xC3.toByte(), 0x28)) }.isFailure)
        val bytes = PreferenceBackup.encode(example)
        assertTrue(bytes.contentEquals(PreferenceBackup.readBounded(ByteArrayInputStream(bytes))))
    }
}
