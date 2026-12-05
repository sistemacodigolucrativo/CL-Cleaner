package com.example

import android.util.Base64
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.data.model.UpdateCheckResult
import com.example.data.update.UpdateChecker
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayInputStream
import java.security.KeyStore
import java.security.cert.CertificateFactory
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory

/**
 * Instrumentação exclusiva do emulador CI. Não integra o APK do aplicativo.
 * Chama o UpdateChecker da variante release, sem substituir hostname verifier.
 * A confiança temporária vale somente para o certificado sintético no processo
 * de teste; restaura a fábrica padrão ao sair.
 */
@RunWith(AndroidJUnit4::class)
class NetworkAuditTest {
    @Test
    fun controlledHttpsTraffic() = runBlocking {
        val args = InstrumentationRegistry.getArguments()
        val encoded = requireNotNull(args.getString("audit_cert"))
        val cert = CertificateFactory.getInstance("X.509")
            .generateCertificate(ByteArrayInputStream(Base64.decode(encoded, Base64.DEFAULT)))
        val https = "https://127.0.0.1:18443"
        val http = "http://127.0.0.1:18080"
        assertEquals(UpdateCheckResult.NotConfigured, UpdateChecker.check(" "))
        for (url in listOf("$http/never", "https://user:pass@127.0.0.1:18443/never", "$https/never#fragment")) {
            assertEquals(UpdateCheckResult.Error("Informe uma URL HTTPS válida, sem credenciais ou fragmentos."), UpdateChecker.check(url))
        }
        assertEquals(
            UpdateCheckResult.Error("Falha ao contactar o serviço de atualização por HTTPS."),
            UpdateChecker.check("$https/untrusted")
        )
        val store = KeyStore.getInstance(KeyStore.getDefaultType()).apply {
            load(null, null)
            setCertificateEntry("synthetic", cert)
        }
        val factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply {
            init(store)
        }
        val original = HttpsURLConnection.getDefaultSSLSocketFactory()
        try {
            val ssl = SSLContext.getInstance("TLS").apply { init(null, factory.trustManagers, null) }
            HttpsURLConnection.setDefaultSSLSocketFactory(ssl.socketFactory)
            assertEquals(UpdateCheckResult.Available(200, "synthetic-ok"), UpdateChecker.check("$https/ok?audit=synthetic"))
            assertEquals(UpdateCheckResult.Available(200, "synthetic-ok"), UpdateChecker.check("$https/redirect"))
            assertEquals(UpdateCheckResult.Available(200, "x".repeat(300)), UpdateChecker.check("$https/long"))
            assertEquals(UpdateCheckResult.Error("Redirecionamento inseguro ou inválido."), UpdateChecker.check("$https/downgrade"))
            assertEquals(UpdateCheckResult.Error("O servidor respondeu com código HTTP 503."), UpdateChecker.check("$https/failure"))
            assertEquals(UpdateCheckResult.Error("Redirecionamento inválido ou limite excedido."), UpdateChecker.check("$https/loop"))
        } finally {
            HttpsURLConnection.setDefaultSSLSocketFactory(original)
        }
        assertTrue(HttpsURLConnection.getDefaultSSLSocketFactory() === original)
    }
}
