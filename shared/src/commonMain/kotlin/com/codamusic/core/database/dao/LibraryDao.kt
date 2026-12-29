package com.codamusic.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.codamusic.core.database.entities.LibraryItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LibraryDao {
    @Query("SELECT * FROM library WHERE isDeleted = 0 ORDER BY `order` ASC")
    fun getLibraryItems(): Flow<List<LibraryItemEntity>>

    @Query("SELECT * FROM library WHERE id = :id AND isDeleted = 0")
    fun getLibraryItem(id: String): Flow<LibraryItemEntity?>

    @Upsert
    suspend fun upsertLibraryItem(libraryItem: LibraryItemEntity)

    @Upsert
    suspend fun upsertAll(items: List<LibraryItemEntity>)

    @Query("UPDATE library SET isDeleted = 1, updated = :timestamp WHERE id = :id")
    suspend fun softDelete(id: String, timestamp: String)

    @Query("UPDATE library SET isDeleted = 1, updated = :timestamp")
    suspend fun softDeleteAll(timestamp: String)

    @Query("DELETE FROM library WHERE id = :id")
    suspend fun deleteLibraryItem(id: String)

    @Query("DELETE FROM library")
    suspend fun hardDeleteAll()

    @Query("SELECT * FROM library")
    suspend fun exportLibraryItems(): List<LibraryItemEntity>

    @Query("SELECT * FROM library WHERE updated > :lastSyncTimestamp")
    suspend fun getDirtyItems(lastSyncTimestamp: String): List<LibraryItemEntity>

    @Query("UPDATE library SET `order` = :order WHERE id = :id")
    suspend fun updateItemOrder(id: String, order: Int)

    @Transaction
    suspend fun updateItemOrders(itemOrders: List<Pair<String, Int>>) {
        itemOrders.forEach { (id, order) ->
            updateItemOrder(id, order)
        }
    }
}
