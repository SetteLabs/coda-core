package com.codamusic.core.data

import com.codamusic.core.database.dao.FolderDao
import com.codamusic.core.database.entities.toDomain
import com.codamusic.core.database.entities.toEntity
import com.codamusic.core.domain.FolderRepository
import com.codamusic.core.domain.models.Folder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FolderRepositoryImpl(
    private val folderDao: FolderDao
) : FolderRepository {

    override fun getAllFolders(): Flow<List<Folder>> = folderDao.getAllFolders().map { entities ->
        entities.map { it.toDomain() }
    }

    override suspend fun getFolderById(id: String): Folder? = folderDao.getFolderById(id)?.toDomain()

    override suspend fun createFolder(folder: Folder) {
        folderDao.insertFolder(folder.toEntity())
    }

    override suspend fun updateFolder(folder: Folder) {
        folderDao.updateFolder(folder.toEntity())
    }

    override suspend fun updateFolders(folders: List<Folder>) {
        folderDao.updateFolders(folders.map { it.toEntity() })
    }

    override suspend fun deleteFolder(id: String) {
        folderDao.deleteFolderById(id)
    }

    override suspend fun updateFolderOrders(orders: List<Pair<String, Int>>) {
        folderDao.updateFolderOrders(orders)
    }
}
