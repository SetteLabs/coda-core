package com.codamusic.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import com.codamusic.core.database.entities.FolderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FolderDao {
    @Query("SELECT * FROM folders ORDER BY `order` ASC")
    fun getAllFolders(): Flow<List<FolderEntity>>

    @Query("SELECT * FROM folders WHERE id = :id")
    suspend fun getFolderById(id: String): FolderEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFolder(folder: FolderEntity)

    @Update
    suspend fun updateFolder(folder: FolderEntity)

    @Update
    suspend fun updateFolders(folders: List<FolderEntity>)

    @Query("UPDATE folders SET `order` = :order WHERE id = :id")
    suspend fun updateFolderOrder(id: String, order: Int)

    @Transaction
    suspend fun updateFolderOrders(folderOrders: List<Pair<String, Int>>) {
        folderOrders.forEach { (id, order) ->
            updateFolderOrder(id, order)
        }
    }

    @Query("DELETE FROM folders WHERE id = :id")
    suspend fun deleteFolderById(id: String)

    @Query("SELECT * FROM folders")
    suspend fun exportFolders(): List<FolderEntity>

    @Query("DELETE FROM folders")
    suspend fun hardDeleteAll()

    @Upsert
    suspend fun upsertAll(items: List<FolderEntity>)
}
