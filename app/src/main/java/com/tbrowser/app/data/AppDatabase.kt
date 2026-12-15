package com.tbrowser.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Bookmark::class, Folder::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun folderDao(): FolderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tbrowser_database"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            scope.launch(Dispatchers.IO) {
                                prepopulate()
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun prepopulate() {
            val db = INSTANCE ?: return
            val bookmarkDao = db.bookmarkDao()
            val folderDao = db.folderDao()

            if (bookmarkDao.count() > 0) return

            val zenitFolderId = folderDao.insert(Folder(name = "Зенит", colorHex = "#0072CE"))
            val cskaFolderId = folderDao.insert(Folder(name = "ЦСКА", colorHex = "#ED1C24"))
            val realFolderId = folderDao.insert(Folder(name = "Реал Мадрид", colorHex = "#C9A227"))
            val newsFolderId = folderDao.insert(Folder(name = "Новости", colorHex = "#6CABDD"))

            val defaults = listOf(
                Bookmark(title = "Дзен", url = "https://dzen.ru", folderId = newsFolderId, position = 0),
                Bookmark(title = "Яндекс", url = "https://yandex.ru", folderId = newsFolderId, position = 1),
                Bookmark(title = "Google", url = "https://google.com", folderId = newsFolderId, position = 2),
                Bookmark(title = "Зенит", url = "https://fc-zenit.ru", folderId = zenitFolderId, position = 0),
                Bookmark(title = "ЦСКА", url = "https://pfc-cska.com", folderId = cskaFolderId, position = 0),
                Bookmark(title = "Реал Мадрид", url = "https://realmadrid.com", folderId = realFolderId, position = 0),
                Bookmark(title = "YouTube", url = "https://youtube.com", folderId = null, position = 0),
                Bookmark(title = "VK Видео", url = "https://vkvideo.ru", folderId = null, position = 1),
                Bookmark(title = "Telegram", url = "https://web.telegram.org", folderId = null, position = 2),
                Bookmark(title = "GitHub", url = "https://github.com", folderId = null, position = 3),
            )
            defaults.forEach { bookmarkDao.insert(it) }
        }
    }
}
