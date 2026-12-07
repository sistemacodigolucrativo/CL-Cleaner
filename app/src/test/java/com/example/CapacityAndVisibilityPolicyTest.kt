package com.example

import com.example.data.collector.*
import org.junit.Assert.*
import org.junit.Test

class CapacityAndVisibilityPolicyTest {
    @Test fun memoryUsesOneValidCapacityPair() {
        assertEquals(0L, osMemoryCapacity(1024, 1024)?.usedBytes)
        assertEquals(1024L, osMemoryCapacity(1024, 0)?.usedBytes)
        assertNull(osMemoryCapacity(0, 0))
        assertNull(osMemoryCapacity(1024, 2048))
    }
    @Test fun pssDoesNotTurnRestrictedZeroIntoMeasurement() {
        assertEquals(0, visibleProcessPssKb(34, 100, 100, 0, true))
        assertNull(visibleProcessPssKb(34, 100, 101, 0, true))
        assertNull(visibleProcessPssKb(28, 100, 101, 0, false))
        assertNull(visibleProcessPssKb(34, 100, 100, -1, true))
    }
    @Test fun reservedFreeBlocksAreNotUsedBytes() {
        val capacity = requireNotNull(filesystemCapacity(1000, 400, 300))
        assertEquals(600L, capacity.usedBytes)
        assertEquals(100L, capacity.reservedFreeBytes)
        assertNull(filesystemCapacity(1000, 200, 300))
        assertNull(filesystemCapacity(1000, 1200, 300))
    }
    @Test fun sameSizeDoesNotImplySameVolume() {
        val c = requireNotNull(filesystemCapacity(1000, 400, 300))
        val candidates = listOf(FilesystemCandidate("a", "known-a", c),
            FilesystemCandidate("alias", "known-a", c), FilesystemCandidate("b", "known-b", c),
            FilesystemCandidate("unknown1", null, c), FilesystemCandidate("unknown2", null, c))
        assertEquals(listOf("a", "b", "unknown1", "unknown2"), distinctFilesystems(candidates).map { it.localKey })
    }
    @Test fun contextAndRendererEvidenceDoesNotPromiseHardwareAcceleration() {
        assertEquals(RendererEvidence.UNAVAILABLE, rendererEvidence("Adreno", false))
        assertEquals(RendererEvidence.UNAVAILABLE, rendererEvidence(null, true))
        assertEquals(RendererEvidence.SOFTWARE_INDICATED, rendererEvidence("Google SwiftShader", true))
        assertEquals(RendererEvidence.REPORTED_RENDERER, rendererEvidence("Adreno", true))
    }

    @Test fun unmountAndIdentityChangeInvalidateCachedVolume() {
        assertTrue(reusableFilesystem(true, true, "fs-1", "fs-1", false))
        assertFalse(reusableFilesystem(true, false, "fs-1", "fs-1", false))
        assertFalse(reusableFilesystem(true, true, "fs-1", "fs-2", false))
        assertFalse(reusableFilesystem(true, true, "fs-1", null, false))
        assertFalse(reusableFilesystem(true, true, "fs-1", "fs-1", true))
    }
    @Test fun emulatedAliasRequiresExplicitBackingIdentity() {
        assertTrue(isVerifiedEmulatedAlias(true, "a", "a"))
        assertFalse(isVerifiedEmulatedAlias(true, null, null))
        assertFalse(isVerifiedEmulatedAlias(true, "a", "b"))
        assertFalse(isVerifiedEmulatedAlias(false, "a", "a"))
    }
}
