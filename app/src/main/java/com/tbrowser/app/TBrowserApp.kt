package com.tbrowser.app

import android.app.Application
import com.tbrowser.app.data.AppDatabase
import com.tbrowser.app.data.BookmarkRepository
import com.tbrowser.app.data.PreferencesManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class TBrowserApp : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob())
    val database by lazy { AppDatabase.getInstance(this, applicationScope) }
    val repository by lazy { BookmarkRepository(database.bookmarkDao(), database.folderDao()) }
    val preferences by lazy { PreferencesManager(this) }
}
