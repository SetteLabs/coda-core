package com.codamusic.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codamusic.core.database.entities.TagEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TagDao {
    @Query("SELECT * FROM tags WHERE isDeleted = 0 ORDER BY `order` ASC")
    fun getTags(): Flow<List<TagEntity>>

    @Query("SELECT * FROM tags WHERE id = :id AND isDeleted = 0")
    fun getTagWithId(id: String): Flow<TagEntity?>

    @Query("SELECT * FROM tags WHERE id IN (:ids) AND isDeleted = 0")
    fun getTagsWithIds(ids: Collection<String>): Flow<List<TagEntity>>

    @Upsert
    suspend fun upsertTag(tag: TagEntity)

    @Upsert
    suspend fun upsertTags(tags: List<TagEntity>)

    @Query("UPDATE tags SET isDeleted = 1, updated = :timestamp WHERE id = :id")
    suspend fun softDeleteTag(id: String, timestamp: String)

    @Query("DELETE FROM tags WHERE id = :id")
    suspend fun deleteTag(id: String)

    @Query("DELETE FROM tags")
    suspend fun hardDeleteAll()

    @Query("DELETE FROM tags WHERE isCustom = 1")
    suspend fun hardDeleteCustomTags()

    @Query("SELECT * FROM tags")
    suspend fun exportTags(): List<TagEntity>

    @Query("SELECT COUNT(*) FROM tags WHERE isCustom = 0")
    suspend fun countDefaultTags(): Int
}
