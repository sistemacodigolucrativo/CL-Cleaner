package com.example

import com.example.data.model.UpdateCheckResult
import com.example.data.update.UpdateChecker
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.net.URL

class UpdateCheckerTest {
    @Test fun blankIsNotConfigured() = runBlocking {
        assertEquals(UpdateCheckResult.NotConfigured, UpdateChecker.check("  "))
    }

    @Test fun bareHostAndHttpsRemainSupported() {
        assertEquals("https://example.com/check", UpdateChecker.normalizeHttpsUrl(" example.com/check ").toString())
        assertEquals("https://example.com/check?q=1", UpdateChecker.normalizeHttpsUrl("https://example.com/check?q=1").toString())
    }

    @Test fun cleartextAndEmbeddedCredentialsAreRejectedBeforeNetwork() = runBlocking {
        listOf("http://example.com/check", "ftp://example.com/check", "https://u:p@example.com/check", "https://", "https://example.com/#x").forEach {
            assertTrue(UpdateChecker.check(it) is UpdateCheckResult.Error)
        }
    }

    @Test fun redirectPreservesHttpsAndRejectsDowngrade() {
        val original = URL("https://example.com/check")
        assertEquals("https://example.com/next", UpdateChecker.resolveHttpsRedirect(original, "/next").toString())
        assertEquals("https://other.example/next", UpdateChecker.resolveHttpsRedirect(original, "https://other.example/next").toString())
        for (location in listOf("http://example.com/next", "ftp://example.com/next", "https://u:p@example.com/next")) {
            try {
                UpdateChecker.resolveHttpsRedirect(original, location)
                fail("Redirecionamento indevido aceito")
            } catch (_: IllegalArgumentException) {
                // Esperado.
            }
        }
    }
}
