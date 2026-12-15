package com.tbrowser.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tbrowser.app.data.Bookmark
import com.tbrowser.app.data.BookmarkRepository
import com.tbrowser.app.data.Folder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class BookmarkViewModel(
    private val repository: BookmarkRepository
) : ViewModel() {

    private val _bookmarks = MutableStateFlow<List<Bookmark>>(emptyList())
    val bookmarks: StateFlow<List<Bookmark>> = _bookmarks.asStateFlow()

    private val _folders = MutableStateFlow<List<Folder>>(emptyList())
    val folders: StateFlow<List<Folder>> = _folders.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedFolderId = MutableStateFlow<Long?>(null)
    val selectedFolderId: StateFlow<Long?> = _selectedFolderId.asStateFlow()

    init {
        viewModelScope.launch {
            combine(repository.getAllBookmarks(), repository.getAllFolders(), _searchQuery) { allBookmarks, allFolders, query ->
                _folders.value = allFolders
                if (query.isBlank()) allBookmarks else allBookmarks.filter {
                    it.title.contains(query, ignoreCase = true) || it.url.contains(query, ignoreCase = true)
                }
            }.collect { _bookmarks.value = it }
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedFolder(folderId: Long?) {
        _selectedFolderId.value = folderId
    }

    fun addBookmark(title: String, url: String, folderId: Long? = null) {
        viewModelScope.launch {
            val normalized = if (url.startsWith("http")) url else "https://$url"
            repository.insertBookmark(
                Bookmark(title = title.ifBlank { normalized }, url = normalized, folderId = folderId)
            )
        }
    }

    fun updateBookmark(bookmark: Bookmark) {
        viewModelScope.launch {
            val normalized = if (bookmark.url.startsWith("http")) bookmark.url else "https://${bookmark.url}"
            repository.updateBookmark(bookmark.copy(url = normalized))
        }
    }

    fun deleteBookmark(bookmark: Bookmark) {
        viewModelScope.launch { repository.deleteBookmark(bookmark) }
    }

    fun moveBookmark(bookmarkId: Long, folderId: Long?) {
        viewModelScope.launch { repository.moveToFolder(bookmarkId, folderId) }
    }

    fun createFolder(name: String, colorHex: String = "#0072CE") {
        viewModelScope.launch {
            repository.insertFolder(Folder(name = name, colorHex = colorHex))
        }
    }

    fun renameFolder(folder: Folder, name: String) {
        val trimmed = name.trim()
        if (trimmed.isBlank() || trimmed == folder.name) return
        viewModelScope.launch { repository.updateFolder(folder.copy(name = trimmed)) }
    }

    fun updateFolder(folder: Folder) {
        viewModelScope.launch { repository.updateFolder(folder) }
    }

    fun deleteFolder(folder: Folder) {
        viewModelScope.launch { repository.deleteFolder(folder) }
    }

    fun getBookmarksForFolder(folderId: Long?): List<Bookmark> {
        return if (folderId == null) _bookmarks.value.filter { it.folderId == null }
        else _bookmarks.value.filter { it.folderId == folderId }
    }
}
