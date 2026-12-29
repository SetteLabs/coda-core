package com.codamusic.core.data

import com.codamusic.core.database.CoreDatabase
import com.codamusic.core.database.entities.asDomainModel
import com.codamusic.core.database.entities.asEntityModel
import com.codamusic.core.domain.TagRepository
import com.codamusic.core.domain.models.LibraryTag
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TagRepositoryImpl(
    private val coreDatabase: CoreDatabase
) : TagRepository {
    override fun getAllTags(): Flow<List<LibraryTag>> = coreDatabase.tagDao.getTags().map { entityList ->
        entityList.map { entity -> entity.asDomainModel() }
    }

    override suspend fun getTagsWithIds(ids: List<String>): Flow<List<LibraryTag>> = coreDatabase.tagDao.getTagsWithIds(ids).map { entityList ->
        entityList.map { entity -> entity.asDomainModel() }
    }

    override suspend fun updateTag(tag: LibraryTag) {
        coreDatabase.tagDao.upsertTag(tag.asEntityModel())
    }

    override suspend fun deleteTag(id: String, timestamp: String) {
        coreDatabase.tagDao.deleteTag(id)
    }

    override suspend fun createTag(tag: LibraryTag) {
        coreDatabase.tagDao.upsertTag(tag.asEntityModel())
    }

    override suspend fun createTags(tags: List<LibraryTag>) {
        coreDatabase.tagDao.upsertTags(tags.map { it.asEntityModel() })
    }

    override suspend fun countDefaultTags(): Int = coreDatabase.tagDao.countDefaultTags()
}
