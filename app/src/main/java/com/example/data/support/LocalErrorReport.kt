package com.example.data.support

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.AtomicFile
import com.example.BuildConfig
import java.io.File

/** One bounded, private, non-backup record. No network, logcat or exception messages. */
class LocalErrorReport(context: Context) {
    private val file = AtomicFile(File(context.applicationContext.noBackupFilesDir, "clcleaner_last_error.txt"))

    enum class Operation(val label: String) {
        CRASH("Falha inesperada"), DIAGNOSTICS("Diagnóstico"), BENCHMARK("Teste de desempenho"),
        MONITORING("Monitoramento"), REFRESH("Atualização de métricas"), GPU("Informações da GPU"),
        UPDATE("Consulta de atualização"), PREFERENCES("Preferências")
    }

    fun record(operation: Operation, failure: Throwable? = null): Boolean = synchronized(lock) {
        runCatching {
            val bytes = format(operation, failure).toByteArray(Charsets.UTF_8)
            require(bytes.size <= MAX_BYTES)
            val stream = file.startWrite()
            try {
                stream.write(bytes)
                file.finishWrite(stream)
            } catch (error: Throwable) {
                file.failWrite(stream)
                throw error
            }
        }.isSuccess
    }

    fun read(): String? = synchronized(lock) {
        runCatching {
            file.openRead().use { input ->
                val bytes = ByteArray(MAX_BYTES + 1)
                var count = 0
                while (count < bytes.size) {
                    val n = input.read(bytes, count, bytes.size - count)
                    if (n <= 0) break
                    count += n
                }
                if (count == 0 || count > MAX_BYTES) null else String(bytes, 0, count, Charsets.UTF_8)
            }
        }.getOrNull()
    }

    fun clear(): Boolean = synchronized(lock) {
        runCatching {
            file.delete()
            !file.baseFile.exists()
        }.getOrDefault(false)
    }

    companion object {
        const val MAX_BYTES = 12 * 1024
        const val SUPPORT_EMAIL = "sistemacodigolucrativo@gmail.com"
        const val SUBJECT = "CL-Cleaner — Relatório de erro"
        private val lock = Any()
        private val safeSymbol = Regex("[A-Za-z0-9_.$<>]+")
        private fun symbol(raw: String): String =
            raw.take(160).takeIf { safeSymbol.matches(it) } ?: "[omitido]"

        internal fun format(operation: Operation, failure: Throwable?): String = buildString {
            appendLine("CL-Cleaner — Registro técnico local")
            appendLine("Versão: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            appendLine("Android API: ${Build.VERSION.SDK_INT}")
            appendLine("Instante (UTC, Unix ms): ${System.currentTimeMillis()}")
            appendLine("Operação: ${operation.label}")
            if (failure != null) {
                appendLine("Tipo: ${symbol(failure.javaClass.name)}")
                // Method/class/line only, no raw messages, filenames, arguments, thread names or URLs.
                failure.stackTrace.take(24).forEach { frame ->
                    appendLine("  ${symbol(frame.className)}.${symbol(frame.methodName)}:${frame.lineNumber}")
                }
            } else appendLine("Falha sinalizada pela operação; sem exceção disponível.")
        }

        fun draftBody(record: String?): String = buildString {
            appendLine("Descreva o que aconteceu e como reproduzir o problema:")
            appendLine()
            appendLine()
            appendLine("--- Registro técnico ---")
            appendLine(record ?: "Nenhum erro recente registrado. Versão: ${BuildConfig.VERSION_NAME}; Android API: ${Build.VERSION.SDK_INT}.")
        }

        fun emailIntent(body: String): Intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$SUPPORT_EMAIL?subject=${Uri.encode(SUBJECT)}&body=${Uri.encode(body)}")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, SUBJECT)
            putExtra(Intent.EXTRA_TEXT, body)
        }
    }
}
