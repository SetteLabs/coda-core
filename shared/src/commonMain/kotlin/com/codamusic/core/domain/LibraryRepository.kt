package com.codamusic.core.domain

import com.codamusic.core.domain.models.LibraryItem
import kotlinx.coroutines.flow.Flow

interface LibraryRepository {
    suspend fun createLibraryItem(item: LibraryItem)

    suspend fun updateLibraryItem(item: LibraryItem)

    suspend fun deleteLibraryItem(id: String)

    suspend fun getLibraryItem(id: String): Flow<LibraryItem?>

    suspend fun updateLibraryItems(items: List<LibraryItem>)

    fun getLibraryItems(): Flow<List<LibraryItem>>

    suspend fun updateItemOrders(orders: List<Pair<String, Int>>)
}
