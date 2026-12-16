package com.scrappy.app.data

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Metal-price headlines from Scrappy's own gateway (GET /v1/news), which
 * caches a Google News RSS search server-side. No API key in the app.
 */
object NewsService {
    data class Headline(val title: String, val link: String, val source: String, val published: String)

    private const val FALLBACK_NEWS_URL = "https://scrappy-ai-gateway.onrender.com/v1/news"

    /** News lives beside the identify route on the same gateway. */
    fun newsUrl(aiEndpoint: String): String =
        if (aiEndpoint.endsWith("/v1/identify")) aiEndpoint.removeSuffix("/v1/identify") + "/v1/news"
        else FALLBACK_NEWS_URL

    fun headlines(aiEndpoint: String, limit: Int = 5): List<Headline> {
        val connection = URL(newsUrl(aiEndpoint)).openConnection() as HttpURLConnection
        // Render's free tier sleeps when idle; allow time for the wake-up.
        connection.connectTimeout = 15_000; connection.readTimeout = 30_000
        try {
            check(connection.responseCode == 200) { "News service unavailable" }
            val data = connection.inputStream.use {
                JSONObject(String(BoundedResponse.read(it, 262_144), Charsets.UTF_8))
            }
            val items = data.optJSONArray("items") ?: return emptyList()
            return (0 until minOf(items.length(), limit)).mapNotNull { i ->
                val item = items.optJSONObject(i) ?: return@mapNotNull null
                val title = item.optString("title").trim()
                val link = item.optString("link").trim()
                if (title.isBlank() || !link.startsWith("https://")) null
                else Headline(title, link, item.optString("source").trim(), item.optString("published").trim())
            }
        } finally { connection.disconnect() }
    }

    /** "today", "yesterday", "3d ago", "2w ago", or a short date. */
    fun relativeDate(published: String, nowMs: Long = System.currentTimeMillis()): String {
        val parsed = runCatching {
            SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US).parse(published)?.time
        }.getOrNull() ?: return ""
        val days = ((nowMs - parsed) / 86_400_000L).toInt()
        return when {
            days <= 0 -> "today"
            days == 1 -> "yesterday"
            days < 7 -> "${days}d ago"
            days < 35 -> "${days / 7}w ago"
            else -> SimpleDateFormat("MMM d, yyyy", Locale.US).format(java.util.Date(parsed))
        }
    }
}
