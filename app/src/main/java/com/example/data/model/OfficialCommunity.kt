package com.example.data.model

import com.example.BuildConfig
import java.net.URI

enum class OfficialCommunity(val displayName: String, private val host: String) {
    WHATSAPP_COMMUNITY("Comunidade no WhatsApp", "chat.whatsapp.com"),
    TELEGRAM_CHANNEL("Canal no Telegram", "t.me"),
    TELEGRAM_GROUP("Grupo no Telegram", "t.me");

    fun validate(raw: String): String? = runCatching {
        val uri = URI(raw.trim())
        require(uri.scheme.equals("https", true) && uri.host.equals(host, true))
        require(uri.userInfo == null && uri.fragment == null && uri.query == null && uri.port == -1)
        require(uri.rawPath.matches(Regex("/(?:joinchat/)?[A-Za-z0-9_+\\-]+/?")))
        uri.toASCIIString()
    }.getOrNull()

    companion object {
        fun configuredLinks() = mapOf(
            WHATSAPP_COMMUNITY to BuildConfig.WHATSAPP_COMMUNITY_URL,
            TELEGRAM_CHANNEL to BuildConfig.TELEGRAM_CHANNEL_URL,
            TELEGRAM_GROUP to BuildConfig.TELEGRAM_GROUP_URL
        )
    }
}
