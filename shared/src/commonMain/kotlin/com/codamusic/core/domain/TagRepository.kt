package com.codamusic.core.domain

import com.codamusic.core.domain.models.LibraryTag
import kotlinx.coroutines.flow.Flow

interface TagRepository {
    fun getAllTags(): Flow<List<LibraryTag>>

    suspend fun createTag(tag: LibraryTag)

    suspend fun createTags(tags: List<LibraryTag>)

    suspend fun getTagsWithIds(ids: List<String>): Flow<List<LibraryTag>>

    suspend fun updateTag(tag: LibraryTag)

    suspend fun deleteTag(id: String, timestamp: String)

    suspend fun countDefaultTags(): Int
}
