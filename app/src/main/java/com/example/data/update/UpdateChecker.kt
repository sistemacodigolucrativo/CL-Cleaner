package com.example.data.update

import com.example.data.model.UpdateCheckResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URL
import javax.net.ssl.HttpsURLConnection

object UpdateChecker {
    private const val MAX_REDIRECTS = 5

    // A URL é fornecida pelo usuário. Não aceitar credenciais embutidas ou downgrade.
    internal fun normalizeHttpsUrl(value: String): URL {
        val trimmed = value.trim()
        require(trimmed.isNotEmpty())
        val normalized = if (trimmed.contains("://")) trimmed else "https://$trimmed"
        return validateHttpsUrl(URL(normalized))
    }

    private fun validateHttpsUrl(url: URL): URL {
        require(url.protocol.equals("https", ignoreCase = true) &&
            url.host.isNotBlank() && url.userInfo == null && url.ref == null &&
            url.toURI().rawAuthority != null && url.toURI().host != null)
        return url
    }

    internal fun resolveHttpsRedirect(current: URL, location: String): URL =
        validateHttpsUrl(URL(current, location))

    suspend fun check(serviceUrl: String): UpdateCheckResult = withContext(Dispatchers.IO) {
        if (serviceUrl.isBlank()) return@withContext UpdateCheckResult.NotConfigured
        val url = try {
            normalizeHttpsUrl(serviceUrl)
        } catch (_: Exception) {
            return@withContext UpdateCheckResult.Error("Informe uma URL HTTPS válida, sem credenciais ou fragmentos.")
        }
        try {
            checkHttps(url)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Não reproduzir URL, query ou detalhes de conexão potencialmente sensíveis.
            UpdateCheckResult.Error("Falha ao contactar o serviço de atualização por HTTPS.")
        }
    }

    private fun checkHttps(initialUrl: URL): UpdateCheckResult {
        var currentUrl = initialUrl
        repeat(MAX_REDIRECTS + 1) { attempt ->
            val connection = currentUrl.openConnection() as HttpsURLConnection
            try {
                connection.instanceFollowRedirects = false
                connection.requestMethod = "GET"
                connection.connectTimeout = 6000
                connection.readTimeout = 6000
                connection.setRequestProperty("Accept", "application/json, text/plain")
                val code = connection.responseCode
                if (code in listOf(301, 302, 303, 307, 308)) {
                    val location = connection.getHeaderField("Location")
                    if (location.isNullOrBlank() || attempt == MAX_REDIRECTS) {
                        return UpdateCheckResult.Error("Redirecionamento inválido ou limite excedido.")
                    }
                    currentUrl = try {
                        resolveHttpsRedirect(currentUrl, location)
                    } catch (_: Exception) {
                        return UpdateCheckResult.Error("Redirecionamento inseguro ou inválido.")
                    }
                    return@repeat
                }
                if (code !in 200..299) {
                    return UpdateCheckResult.Error("O servidor respondeu com código HTTP $code.")
                }
                val body = connection.inputStream?.bufferedReader()?.use { reader ->
                    val buffer = CharArray(300)
                    var total = 0
                    while (total < buffer.size) {
                        val read = reader.read(buffer, total, buffer.size - total)
                        if (read <= 0) break
                        total += read
                    }
                    String(buffer, 0, total).trim()
                }.orEmpty()
                return UpdateCheckResult.Available(
                    statusCode = code,
                    message = body.ifEmpty { "Ligação efetuada com sucesso (HTTP $code)." }
                )
            } finally {
                connection.disconnect()
            }
        }
        return UpdateCheckResult.Error("Limite de redirecionamentos excedido.")
    }
}
