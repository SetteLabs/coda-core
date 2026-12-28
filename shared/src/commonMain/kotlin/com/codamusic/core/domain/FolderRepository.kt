package com.codamusic.core.domain

import com.codamusic.core.domain.models.Folder
import kotlinx.coroutines.flow.Flow

interface FolderRepository {
    fun getAllFolders(): Flow<List<Folder>>
    suspend fun getFolderById(id: String): Folder?
    suspend fun createFolder(folder: Folder)
    suspend fun updateFolder(folder: Folder)
    suspend fun updateFolders(folders: List<Folder>)
    suspend fun deleteFolder(id: String)
    suspend fun updateFolderOrders(orders: List<Pair<String, Int>>)
}
