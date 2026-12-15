package com.tbrowser.app.data

import kotlinx.coroutines.flow.Flow

class BookmarkRepository(
    private val bookmarkDao: BookmarkDao,
    private val folderDao: FolderDao
) {
    fun getAllBookmarks(): Flow<List<Bookmark>> = bookmarkDao.getAll()
    fun getBookmarksByFolder(folderId: Long): Flow<List<Bookmark>> = bookmarkDao.getByFolder(folderId)
    fun getBookmarksWithoutFolder(): Flow<List<Bookmark>> = bookmarkDao.getWithoutFolder()
    fun searchBookmarks(query: String): Flow<List<Bookmark>> = bookmarkDao.search(query)
    suspend fun findByUrl(url: String): Bookmark? = bookmarkDao.findByUrl(url)

    suspend fun insertBookmark(bookmark: Bookmark): Long = bookmarkDao.insert(bookmark)
    suspend fun updateBookmark(bookmark: Bookmark) = bookmarkDao.update(bookmark)
    suspend fun deleteBookmark(bookmark: Bookmark) = bookmarkDao.delete(bookmark)
    suspend fun deleteBookmarkById(id: Long) = bookmarkDao.deleteById(id)
    suspend fun moveToFolder(bookmarkId: Long, folderId: Long?) = bookmarkDao.moveToFolder(bookmarkId, folderId)

    fun getAllFolders(): Flow<List<Folder>> = folderDao.getAll()
    suspend fun getFolderById(id: Long): Folder? = folderDao.getById(id)
    suspend fun insertFolder(folder: Folder): Long = folderDao.insert(folder)
    suspend fun updateFolder(folder: Folder) = folderDao.update(folder)
    suspend fun deleteFolder(folder: Folder) {
        // Keep the user's bookmarks when their folder is removed.
        bookmarkDao.clearFolder(folder.id)
        folderDao.delete(folder)
    }
}
