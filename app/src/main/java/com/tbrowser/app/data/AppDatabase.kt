package com.tbrowser.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Bookmark::class, Folder::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun folderDao(): FolderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Remove the old starter shortcuts but keep any other saved sites.
                db.execSQL("DELETE FROM bookmarks WHERE url IN ('https://web.telegram.org', 'https://realmadrid.com')")
                db.execSQL("UPDATE bookmarks SET folderId = NULL WHERE folderId IN (SELECT id FROM folders WHERE name = 'Реал Мадрид')")
                db.execSQL("DELETE FROM folders WHERE name = 'Реал Мадрид'")
                insertIfMissing(db, "MAX", "https://web.max.ru", 2)
                insertIfMissing(db, "WhatsApp", "https://web.whatsapp.com", 3)
                insertIfMissing(db, "Футбол на Куличках", "https://football.kulichki.net/", 4)
            }
        }

        private fun insertIfMissing(db: SupportSQLiteDatabase, title: String, url: String, position: Int) {
            db.execSQL(
                "INSERT INTO bookmarks(title, url, folderId, createdAt, position) " +
                    "SELECT ?, ?, NULL, ?, ? WHERE NOT EXISTS (SELECT 1 FROM bookmarks WHERE url = ?)",
                arrayOf<Any?>(title, url, System.currentTimeMillis(), position, url)
            )
        }

        fun getInstance(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tbrowser_database"
                )
                    .addMigrations(MIGRATION_1_2)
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

            val zenitFolderId = folderDao.insert(Folder(name = "Зенит", colorHex = "#0073CE"))
            val cskaFolderId = folderDao.insert(Folder(name = "ЦСКА", colorHex = "#E21D2B"))
            val newsFolderId = folderDao.insert(Folder(name = "Новости", colorHex = "#6CABDD"))

            val defaults = listOf(
                Bookmark(title = "Дзен", url = "https://dzen.ru", folderId = newsFolderId, position = 0),
                Bookmark(title = "Яндекс", url = "https://yandex.ru", folderId = newsFolderId, position = 1),
                Bookmark(title = "Google", url = "https://google.com", folderId = newsFolderId, position = 2),
                Bookmark(title = "Зенит", url = "https://fc-zenit.ru", folderId = zenitFolderId, position = 0),
                Bookmark(title = "ЦСКА", url = "https://pfc-cska.com", folderId = cskaFolderId, position = 0),
                Bookmark(title = "YouTube", url = "https://youtube.com", folderId = null, position = 0),
                Bookmark(title = "VK Видео", url = "https://vkvideo.ru", folderId = null, position = 1),
                Bookmark(title = "MAX", url = "https://web.max.ru", folderId = null, position = 2),
                Bookmark(title = "WhatsApp", url = "https://web.whatsapp.com", folderId = null, position = 3),
                Bookmark(title = "Футбол на Куличках", url = "https://football.kulichki.net/", folderId = null, position = 4),
                Bookmark(title = "GitHub", url = "https://github.com", folderId = null, position = 5),
            )
            defaults.forEach { bookmarkDao.insert(it) }
        }
    }
}
