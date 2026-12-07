package com.example

import com.example.ui.SnapshotPublicationGate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SnapshotPublicationGateTest {
    @Test fun laterRequestPreventsEarlierResultFromPublishing() {
        val gate = SnapshotPublicationGate()
        val old = gate.begin()
        val latest = gate.begin()
        val published = mutableListOf<String>()

        assertFalse(gate.publishIfCurrent(old) { published += "old" })
        assertTrue(gate.publishIfCurrent(latest) { published += "latest" })
        assertEquals(listOf("latest"), published)
    }

    @Test fun contextChangeInvalidatesInFlightRequest() {
        val gate = SnapshotPublicationGate()
        val token = gate.begin()
        gate.invalidate()
        assertFalse(gate.publishIfCurrent(token) { error("invalidated result published") })
    }

    @Test fun oneTokenCannotPublishTwiceOrReappearAfterInvalidation() {
        val gate = SnapshotPublicationGate()
        val token = gate.begin()
        var count = 0
        assertTrue(gate.publishIfCurrent(token) { count++ })
        assertFalse(gate.publishIfCurrent(token) { count++ })
        gate.invalidate()
        gate.begin()
        assertFalse(gate.publishIfCurrent(token) { count++ })
        assertEquals(1, count)
    }
}
