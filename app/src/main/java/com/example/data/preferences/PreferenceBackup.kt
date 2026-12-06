package com.example.data.preferences

import android.content.ContentResolver
import android.net.Uri
import android.util.JsonReader
import android.util.JsonToken
import com.example.data.model.AppPreferences
import com.example.data.update.UpdateChecker
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.StringReader
import java.nio.ByteBuffer
import java.nio.charset.CodingErrorAction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Only the three explicit DataStore preferences; no raw app files or error reports. */
internal object PreferenceBackup {
    const val MAX_BYTES = 16 * 1024
    const val FILE_NAME = "CL-Cleaner-backup.json"
    private const val FORMAT = "com.sistemacodigolucrativo.clcleaner.preferences"
    private val intervals = setOf(1000L, 1500L, 3000L)
    private val fields = setOf("format", "version", "darkModeEnabled", "samplingIntervalMs", "updateServiceUrl")

    internal fun validated(value: AppPreferences): AppPreferences {
        require(value.samplingIntervalMs in intervals) { "Intervalo inválido." }
        val url = value.updateServiceUrl
        require(url.length <= 2048 && url == url.trim() && url.none { it.isISOControl() }) { "Endereço inválido." }
        // Keep the stored representation, including an optional query, but never accept
        // credentials, fragments or non-HTTPS endpoints. User is warned not to put secrets in a URL.
        if (url.isNotEmpty()) UpdateChecker.normalizeHttpsUrl(url)
        return value
    }

    fun encode(value: AppPreferences): ByteArray {
        val prefs = validated(value)
        return JSONObject()
            .put("format", FORMAT)
            .put("version", 1)
            .put("darkModeEnabled", prefs.darkModeEnabled)
            .put("samplingIntervalMs", prefs.samplingIntervalMs)
            .put("updateServiceUrl", prefs.updateServiceUrl)
            .toString(2).toByteArray(Charsets.UTF_8)
            .also { require(it.size <= MAX_BYTES) }
    }

    fun decode(bytes: ByteArray): AppPreferences {
        require(bytes.isNotEmpty() && bytes.size <= MAX_BYTES) { "Tamanho inválido." }
        val text = Charsets.UTF_8.newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
            .decode(ByteBuffer.wrap(bytes)).toString()
        JsonReader(StringReader(text)).use { reader ->
            reader.isLenient = false
            val seen = mutableSetOf<String>()
            var dark: Boolean? = null
            var interval: Long? = null
            var url: String? = null
            fun readString(): String {
                require(reader.peek() == JsonToken.STRING)
                return reader.nextString()
            }
            fun readInteger(): Long {
                require(reader.peek() == JsonToken.NUMBER)
                val raw = reader.nextString()
                require(raw.matches(Regex("[0-9]+")))
                return raw.toLong()
            }
            reader.beginObject()
            while (reader.hasNext()) {
                val name = reader.nextName()
                require(name in fields && seen.add(name)) { "Campo inválido ou duplicado." }
                when (name) {
                    "format" -> require(readString() == FORMAT)
                    "version" -> require(readInteger() == 1L)
                    "darkModeEnabled" -> {
                        require(reader.peek() == JsonToken.BOOLEAN)
                        dark = reader.nextBoolean()
                    }
                    "samplingIntervalMs" -> interval = readInteger()
                    "updateServiceUrl" -> url = readString()
                }
            }
            reader.endObject()
            require(reader.peek() == JsonToken.END_DOCUMENT && seen == fields)
            return validated(AppPreferences(requireNotNull(dark), requireNotNull(interval), requireNotNull(url)))
        }
    }

    internal fun readBounded(input: InputStream): ByteArray {
        val output = ByteArrayOutputStream()
        val buffer = ByteArray(4096)
        while (true) {
            val count = input.read(buffer)
            if (count < 0) break
            require(count > 0 && output.size() + count <= MAX_BYTES) { "Arquivo inválido ou grande demais." }
            output.write(buffer, 0, count)
        }
        return output.toByteArray()
    }

    suspend fun read(resolver: ContentResolver, uri: Uri): AppPreferences = withContext(Dispatchers.IO) {
        require(uri.scheme == ContentResolver.SCHEME_CONTENT)
        val input = requireNotNull(resolver.openInputStream(uri))
        input.use { decode(readBounded(it)) }
    }

    suspend fun write(resolver: ContentResolver, uri: Uri, value: AppPreferences) = withContext(Dispatchers.IO) {
        require(uri.scheme == ContentResolver.SCHEME_CONTENT)
        val bytes = encode(value)
        requireNotNull(resolver.openOutputStream(uri, "wt")).use { stream ->
            stream.write(bytes)
            stream.flush()
        }
    }
}
