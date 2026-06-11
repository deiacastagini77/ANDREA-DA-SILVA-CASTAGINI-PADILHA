package com.example.data.local

import androidx.room.*
import com.example.data.model.Bookmark
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY lastUpdated DESC")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Query("SELECT * FROM bookmarks WHERE recommendationId = :id LIMIT 1")
    suspend fun getBookmarkById(id: String): Bookmark?

    @Query("SELECT * FROM bookmarks WHERE recommendationId = :id LIMIT 1")
    fun getBookmarkFlowById(id: String): Flow<Bookmark?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE recommendationId = :id")
    suspend fun deleteBookmarkById(id: String)
}
