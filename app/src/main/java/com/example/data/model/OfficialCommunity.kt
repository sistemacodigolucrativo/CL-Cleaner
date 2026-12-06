package com.example.data.model

import com.example.BuildConfig
import java.net.URI

enum class OfficialCommunity(val displayName: String, private val host: String) {
    WHATSAPP_CHANNEL("Canal no WhatsApp", "whatsapp.com"),
    TELEGRAM_CHANNEL("Canal no Telegram", "t.me"),
    TELEGRAM_GROUP("Grupo no Telegram", "t.me");

    fun validate(raw: String): String? = runCatching {
        val uri = URI(raw.trim())
        require(uri.scheme.equals("https", true) && uri.host.equals(host, true))
        require(uri.userInfo == null && uri.fragment == null && uri.query == null && uri.port == -1)
        val pathPattern = if (this == WHATSAPP_CHANNEL) {
            Regex("/channel/[A-Za-z0-9_\\-]+/?")
        } else {
            Regex("/(?:joinchat/)?[A-Za-z0-9_+\\-]+/?")
        }
        require(uri.rawPath.matches(pathPattern))
        uri.toASCIIString()
    }.getOrNull()

    companion object {
        fun configuredLinks() = mapOf(
            WHATSAPP_CHANNEL to BuildConfig.WHATSAPP_CHANNEL_URL,
            TELEGRAM_CHANNEL to BuildConfig.TELEGRAM_CHANNEL_URL,
            TELEGRAM_GROUP to BuildConfig.TELEGRAM_GROUP_URL
        )
    }
}
