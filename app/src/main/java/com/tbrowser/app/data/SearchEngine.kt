package com.tbrowser.app.data

data class SearchEngine(
    val id: String,
    val name: String,
    val urlTemplate: String,
    val letter: String,
    val colorHex: String
)

object SearchEngines {
    val Zen = SearchEngine(
        id = "zen",
        name = "Дзен",
        urlTemplate = "https://dzen.ru/search?query=%s",
        letter = "Д",
        colorHex = "#FF0000"
    )
    val Yandex = SearchEngine(
        id = "yandex",
        name = "Яндекс",
        urlTemplate = "https://yandex.ru/search/?text=%s",
        letter = "Я",
        colorHex = "#FFCC00"
    )
    val Google = SearchEngine(
        id = "google",
        name = "Google",
        urlTemplate = "https://www.google.com/search?q=%s",
        letter = "G",
        colorHex = "#4285F4"
    )
    val all = listOf(Zen, Yandex, Google)

    fun getById(id: String): SearchEngine = all.find { it.id == id } ?: Zen

    fun buildSearchUrl(engine: SearchEngine, query: String): String {
        val encoded = java.net.URLEncoder.encode(query, "UTF-8")
        return engine.urlTemplate.format(encoded)
    }

    fun isUrl(text: String): Boolean {
        val trimmed = text.trim()
        return trimmed.contains(".") && !trimmed.contains(" ") && (trimmed.startsWith("http") || trimmed.contains("."))
    }

    fun normalizeUrl(text: String): String {
        val trimmed = text.trim()
        return if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) trimmed else "https://$trimmed"
    }
}
