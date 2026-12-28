package com.codamusic.core.data

import com.codamusic.core.database.CoreDatabase
import com.codamusic.core.database.entities.asDomainModel
import com.codamusic.core.database.entities.asEntityModel
import com.codamusic.core.domain.LibraryRepository
import com.codamusic.core.domain.models.LibraryItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn

class LibraryRepositoryImpl(
    private val coreDatabase: CoreDatabase
) : LibraryRepository {
    override suspend fun createLibraryItem(item: LibraryItem) {
        coreDatabase.libraryDao.upsertLibraryItem(item.asEntityModel())
    }

    override suspend fun updateLibraryItem(item: LibraryItem) {
        coreDatabase.libraryDao.upsertLibraryItem(item.asEntityModel())
    }

    override suspend fun deleteLibraryItem(id: String) {
        coreDatabase.libraryDao.deleteLibraryItem(id)
    }

    override suspend fun getLibraryItem(id: String): Flow<LibraryItem?> {
        val itemFlow = coreDatabase.libraryDao.getLibraryItem(id)
        val tagsFlow = coreDatabase.tagDao.getTags()

        return combine(itemFlow, tagsFlow) { itemEntity, tagEntities ->
            itemEntity?.let { entity ->
                val domainItem = entity.asDomainModel()
                val tagDomainMap = tagEntities.associate { it.id to it.asDomainModel() }

                val hydratedTags = domainItem.tagIds.mapNotNull { tagId -> tagDomainMap[tagId] }
                domainItem.copy(tagList = hydratedTags)
            }
        }.flowOn(Dispatchers.Default)
    }

    override fun getLibraryItems(): Flow<List<LibraryItem>> {
        val itemsFlow = coreDatabase.libraryDao.getLibraryItems()
        val tagsFlow = coreDatabase.tagDao.getTags()

        return combine(itemsFlow, tagsFlow) { itemEntities, tagEntities ->
            val tagDomainMap = tagEntities.associate { it.id to it.asDomainModel() }

            itemEntities.map { entity ->
                val domainItem = entity.asDomainModel()

                val hydratedTags = domainItem.tagIds.mapNotNull { tagId -> tagDomainMap[tagId] }
                domainItem.copy(tagList = hydratedTags)
            }
        }.flowOn(Dispatchers.Default)
    }

    override suspend fun updateLibraryItems(items: List<LibraryItem>) {
        val entities = items.map { it.asEntityModel() }
        coreDatabase.libraryDao.upsertAll(entities)
    }

    override suspend fun updateItemOrders(orders: List<Pair<String, Int>>) {
        coreDatabase.libraryDao.updateItemOrders(orders)
    }
}
