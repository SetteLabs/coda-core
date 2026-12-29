package com.codamusic.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.room.TypeConverters
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.codamusic.core.database.dao.FolderDao
import com.codamusic.core.database.dao.LibraryDao
import com.codamusic.core.database.dao.SessionDao
import com.codamusic.core.database.dao.TagDao
import com.codamusic.core.database.entities.FolderEntity
import com.codamusic.core.database.entities.LibraryItemEntity
import com.codamusic.core.database.entities.SessionEntity
import com.codamusic.core.database.entities.TagEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

@Database(
    entities = [LibraryItemEntity::class, SessionEntity::class, TagEntity::class, FolderEntity::class],
    version = 2,
    exportSchema = true
)
@TypeConverters(Converters::class)
@ConstructedBy(CoreDatabaseConstructor::class)
abstract class CoreDatabase : RoomDatabase() {
    abstract val libraryDao: LibraryDao
    abstract val sessionDao: SessionDao
    abstract val tagDao: TagDao
    abstract val folderDao: FolderDao
}

// Room KMP generates the actual implementations per platform
@Suppress("KotlinNoActualForExpect")
expect object CoreDatabaseConstructor : RoomDatabaseConstructor<CoreDatabase> {
    override fun initialize(): CoreDatabase
}

/**
 * Shared configuration applied to builders from any platform.
 */
fun buildCoreDatabase(builder: RoomDatabase.Builder<CoreDatabase>): CoreDatabase {
    return builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}
