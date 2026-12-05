package com.example.data.update

import com.example.data.model.UpdateCheckResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

object UpdateChecker {
    suspend fun check(serviceUrl: String): UpdateCheckResult = withContext(Dispatchers.IO) {
        val trimmed = serviceUrl.trim()
        if (trimmed.isEmpty()) {
            return@withContext UpdateCheckResult.NotConfigured
        }
        val normalized = if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
            trimmed
        } else {
            "https://$trimmed"
        }
        var connection: HttpURLConnection? = null
        try {
            val url = URL(normalized)
            connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 6000
                readTimeout = 6000
                setRequestProperty("Accept", "application/json, text/plain")
            }
            val code = connection.responseCode
            val stream = if (code in 200..299) connection.inputStream else connection.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }?.take(300)?.trim().orEmpty()
            if (code in 200..299) {
                UpdateCheckResult.Available(
                    statusCode = code,
                    message = if (body.isNotEmpty()) body else "Ligação efetuada com sucesso (HTTP $code)."
                )
            } else {
                UpdateCheckResult.Error("O servidor respondeu com código HTTP $code.")
            }
        } catch (e: Exception) {
            UpdateCheckResult.Error(e.localizedMessage ?: "Falha ao contactar serviço de atualização.")
        } finally {
            connection?.disconnect()
        }
    }
}
