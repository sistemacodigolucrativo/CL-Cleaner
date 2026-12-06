package com.example

import android.app.Application
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import com.example.data.support.LocalErrorReport
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class LocalErrorReportTest {
    @Test
    fun `record is bounded private and omits exception message`() {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val store = LocalErrorReport(context)
        store.clear()
        try {
            val failure = IllegalStateException("secret@example.invalid https://example.invalid/?token=secret")
            failure.stackTrace = Array(100) { StackTraceElement("com.example.Test", "run", "/private/path", it) }
            assertTrue(store.record(LocalErrorReport.Operation.DIAGNOSTICS, failure))
            val report = requireNotNull(store.read())
            assertTrue(report.contains("Diagnóstico"))
            assertTrue(report.contains("IllegalStateException"))
            assertTrue(report.contains("com.example.Test.run:0"))
            assertFalse(report.contains("secret"))
            assertFalse(report.contains("/private/path"))
            assertFalse(report.contains("run:24"))
            assertTrue(report.toByteArray().size <= LocalErrorReport.MAX_BYTES)
            assertTrue(java.io.File(context.noBackupFilesDir, "clcleaner_last_error.txt").isFile)
            assertTrue(store.record(LocalErrorReport.Operation.UPDATE))
            assertFalse(requireNotNull(store.read()).contains("Diagnóstico"))
        } finally { assertTrue(store.clear()) }
        assertNull(store.read())
    }

    @Test
    fun `email is an editable draft not direct transmission`() {
        val body = LocalErrorReport.draftBody("registro sintético")
        val intent = LocalErrorReport.emailIntent(body)
        assertEquals(Intent.ACTION_SENDTO, intent.action)
        assertEquals("mailto", intent.data?.scheme)
        assertTrue(intent.data.toString().startsWith("mailto:${LocalErrorReport.SUPPORT_EMAIL}?"))
        assertEquals(LocalErrorReport.SUPPORT_EMAIL, intent.getStringArrayExtra(Intent.EXTRA_EMAIL)?.single())
        assertEquals(LocalErrorReport.SUBJECT, intent.getStringExtra(Intent.EXTRA_SUBJECT))
        assertEquals(body, intent.getStringExtra(Intent.EXTRA_TEXT))
    }
}
