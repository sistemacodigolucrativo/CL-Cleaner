package com.example.ui

/**
 * Rejects results from superseded telemetry requests or an invalidated context.
 * Calls must be confined to the same thread as the UI state publication.
 */
internal class SnapshotPublicationGate {
    internal class Token internal constructor()

    private var current: Token? = null

    fun begin(): Token = Token().also { current = it }

    // Polling cannot supersede an explicit request already collecting.
    fun beginPeriodic(): Token? = if (current == null) begin() else null

    fun finish(token: Token) {
        if (current === token) current = null
    }

    fun invalidate() {
        current = null
    }

    fun publishIfCurrent(token: Token, publish: () -> Unit): Boolean {
        if (current !== token) return false
        current = null
        publish()
        return true
    }
}
