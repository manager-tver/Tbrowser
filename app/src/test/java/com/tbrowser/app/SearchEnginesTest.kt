package com.tbrowser.app

import com.tbrowser.app.data.SearchEngines
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchEnginesTest {
    @Test
    fun dzenIsTheDefaultEngine() {
        assertEquals("zen", SearchEngines.getById("unknown").id)
    }

    @Test
    fun onlyOffersTheRequestedSearchProviders() {
        assertEquals(listOf("zen", "yandex", "google"), SearchEngines.all.map { it.id })
    }

    @Test
    fun buildsEncodedSearchUrl() {
        val url = SearchEngines.buildSearchUrl(SearchEngines.Zen, "футбол и голы")
        assertTrue(url.startsWith("https://dzen.ru/search?query="))
        assertFalse(url.contains("футбол и голы"))
    }

    @Test
    fun detectsAndNormalizesWebAddresses() {
        assertTrue(SearchEngines.isUrl("example.com"))
        assertTrue(SearchEngines.isUrl("arena.ai"))
        assertFalse(SearchEngines.isUrl("котики и футбол"))
        assertEquals("https://example.com", SearchEngines.normalizeUrl("example.com"))
        assertEquals("https://arena.ai", SearchEngines.normalizeUrl("arena.ai"))
        assertEquals("http://example.com", SearchEngines.normalizeUrl("http://example.com"))
    }
}
