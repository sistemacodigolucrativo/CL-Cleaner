package com.example.data.update

// Isolated JVM test of the production UpdateChecker. Test-only certificate trust is
// restored in finally. No Android code changes, no external server or personal data.
import com.example.data.model.UpdateCheckResult
import com.sun.net.httpserver.HttpsServer
import com.sun.net.httpserver.HttpsConfigurator
import com.sun.net.httpserver.HttpsExchange
import kotlinx.coroutines.runBlocking
import java.net.InetSocketAddress
import java.nio.file.Files
import java.nio.file.Path
import java.security.KeyStore
import java.util.concurrent.CopyOnWriteArrayList
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.KeyManagerFactory
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory

data class Observed(val method: String, val path: String, val query: String?, val body: Int,
    val headers: Map<String, List<String>>, val address: String, val protocol: String)

fun main(args: Array<String>) = runBlocking {
    val pass = "audit-only".toCharArray()
    val ks = KeyStore.getInstance("PKCS12").apply { Files.newInputStream(Path.of(args[0])).use { load(it, pass) } }
    val km = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).apply { init(ks, pass) }
    val tm = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply { init(ks) }
    val tls = SSLContext.getInstance("TLS").apply { init(km.keyManagers, tm.trustManagers, null) }
    val client = SSLContext.getInstance("TLS").apply { init(null, tm.trustManagers, null) }
    val records = CopyOnWriteArrayList<Observed>()
    val server = HttpsServer.create(InetSocketAddress("127.0.0.1", 0), 0)
    server.httpsConfigurator = HttpsConfigurator(tls)
    server.createContext("/") { e ->
        try {
            records.add(Observed(e.requestMethod, e.requestURI.path, e.requestURI.rawQuery,
                e.requestBody.use { it.readBytes().size }, e.requestHeaders.entries.associate { it.key to it.value.toList() },
                e.remoteAddress.address.hostAddress, (e as HttpsExchange).sslSession.protocol))
            when (e.requestURI.path) {
                "/redirect" -> { e.responseHeaders.add("Location", "/ok"); e.sendResponseHeaders(302, -1) }
                "/downgrade" -> { e.responseHeaders.add("Location", "http://127.0.0.1:${server.address.port}/ok"); e.sendResponseHeaders(302, -1) }
                else -> { val bytes = "x".repeat(1000).toByteArray(); e.sendResponseHeaders(200, bytes.size.toLong()); e.responseBody.use { it.write(bytes) } }
            }
        } finally { e.close() }
    }
    val original = HttpsURLConnection.getDefaultSSLSocketFactory()
    try {
        server.start()
        val base = "https://localhost:${server.address.port}"
        check(UpdateChecker.check("$base/ok") is UpdateCheckResult.Error)
        check(records.isEmpty())
        println("PASS: certificado nao confiavel rejeitado, sem requisicao HTTP")
        HttpsURLConnection.setDefaultSSLSocketFactory(client.socketFactory)
        val answer = UpdateChecker.check("$base/ok?audit=synthetic") as UpdateCheckResult.Available
        check(answer.statusCode == 200 && answer.message.length == 300)
        val hit = records.single()
        check(hit.method == "GET" && hit.path == "/ok" && hit.query == "audit=synthetic" && hit.body == 0)
        check(hit.headers.keys.none { it.equals("Authorization", true) || it.equals("Cookie", true) })
        check(hit.headers.entries.first { it.key.equals("Accept", true) }.value == listOf("application/json, text/plain"))
        println("PASS: TLS ${hit.protocol}, GET, corpo=${hit.body} bytes, query sintetica, sem Authorization/Cookie; cabecalhos=${hit.headers.keys.sorted()}, IP=${hit.address}; resposta limitada a 300 caracteres")
        check(UpdateChecker.check("$base/redirect") is UpdateCheckResult.Available)
        check(records.takeLast(2).map { it.path } == listOf("/redirect", "/ok"))
        println("PASS: redirecionamento HTTPS real")
        val before = records.size
        check(UpdateChecker.check("$base/downgrade") is UpdateCheckResult.Error)
        check(records.size == before + 1)
        println("PASS: downgrade HTTP rejeitado sem nova requisicao")
        val count = records.size
        check(UpdateChecker.check("http://localhost:${server.address.port}/ok") is UpdateCheckResult.Error)
        check(records.size == count)
        println("PASS: HTTP direto rejeitado")
        println("5 grupos PASS; HTTPS real loopback JVM, certificado sintetico confiado somente no processo de teste; sem trafego externo ou Android")
    } finally {
        HttpsURLConnection.setDefaultSSLSocketFactory(original)
        server.stop(0)
    }
}
