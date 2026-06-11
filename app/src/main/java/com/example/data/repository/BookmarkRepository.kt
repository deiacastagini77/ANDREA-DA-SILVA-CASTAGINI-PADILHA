package com.example.data.repository

import com.example.data.local.BookmarkDao
import com.example.data.model.Bookmark
import kotlinx.coroutines.flow.Flow

class BookmarkRepository(private val bookmarkDao: BookmarkDao) {
    val allBookmarks: Flow<List<Bookmark>> = bookmarkDao.getAllBookmarks()

    fun getBookmarkFlow(id: String): Flow<Bookmark?> = bookmarkDao.getBookmarkFlowById(id)

    suspend fun toggleBookmark(id: String) {
        val existing = bookmarkDao.getBookmarkById(id)
        if (existing != null) {
            bookmarkDao.deleteBookmarkById(id)
        } else {
            bookmarkDao.saveBookmark(Bookmark(recommendationId = id, isBookmarked = true))
        }
    }

    suspend fun saveNote(id: String, noteText: String) {
        val existing = bookmarkDao.getBookmarkById(id)
        val lastUpdated = System.currentTimeMillis()
        val bookmark = existing?.copy(userNote = noteText, lastUpdated = lastUpdated)
            ?: Bookmark(recommendationId = id, isBookmarked = false, userNote = noteText, lastUpdated = lastUpdated)
        bookmarkDao.saveBookmark(bookmark)
    }

    suspend fun deleteBookmark(id: String) {
        bookmarkDao.deleteBookmarkById(id)
    }
}
