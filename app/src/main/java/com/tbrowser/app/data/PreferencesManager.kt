package com.tbrowser.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "tbrowser_prefs")

class PreferencesManager(private val context: Context) {
    companion object {
        val THEME_ID = stringPreferencesKey("theme_id")
        val SEARCH_ENGINE_ID = stringPreferencesKey("search_engine_id")
        val CUSTOM_BACKGROUND_URI = stringPreferencesKey("custom_background_uri")
        val CUSTOM_LOGO_URI = stringPreferencesKey("custom_logo_uri")
        val CUSTOM_APP_NAME = stringPreferencesKey("custom_app_name")
    }

    val themeId: Flow<String> = context.dataStore.data.map { it[THEME_ID] ?: "zenit" }
    val searchEngineId: Flow<String> = context.dataStore.data.map { it[SEARCH_ENGINE_ID] ?: "zen" }
    val customBackgroundUri: Flow<String?> = context.dataStore.data.map { it[CUSTOM_BACKGROUND_URI] }
    val customLogoUri: Flow<String?> = context.dataStore.data.map { it[CUSTOM_LOGO_URI] }
    val customAppName: Flow<String> = context.dataStore.data.map { it[CUSTOM_APP_NAME] ?: "TBrowser" }

    suspend fun setThemeId(id: String) {
        context.dataStore.edit { it[THEME_ID] = id }
    }

    suspend fun setSearchEngineId(id: String) {
        context.dataStore.edit { it[SEARCH_ENGINE_ID] = id }
    }

    suspend fun setCustomBackgroundUri(uri: String?) {
        context.dataStore.edit {
            if (uri == null) it.remove(CUSTOM_BACKGROUND_URI) else it[CUSTOM_BACKGROUND_URI] = uri
        }
    }

    suspend fun setCustomLogoUri(uri: String?) {
        context.dataStore.edit {
            if (uri == null) it.remove(CUSTOM_LOGO_URI) else it[CUSTOM_LOGO_URI] = uri
        }
    }

    suspend fun setCustomAppName(name: String) {
        context.dataStore.edit { it[CUSTOM_APP_NAME] = name.ifBlank { "TBrowser" } }
    }
}
