package com.codamusic.core

import androidx.room.Room
import androidx.room.RoomDatabase
import com.codamusic.core.database.CoreDatabase
import com.codamusic.core.database.buildCoreDatabase
import com.codamusic.core.database.dao.FolderDao
import com.codamusic.core.database.dao.LibraryDao
import com.codamusic.core.database.dao.TagDao
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UnsafeNumber
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class, UnsafeNumber::class)
private fun getDatabaseBuilder(): RoomDatabase.Builder<CoreDatabase> {
    val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = true,
        error = null
    ) ?: error("Failed to locate NSDocumentDirectory for SQLite database")

    val dbFilePath = "${documentDirectory.path}/hydrogen_core.db"
    return Room.databaseBuilder<CoreDatabase>(name = dbFilePath)
}

/**
 * Direct entry point for iOS and watchOS Swift callers.
 */
fun createDatabase(): CoreDatabase {
    return buildCoreDatabase(getDatabaseBuilder())
}

object AppleDatabaseProvider {
    private val database: CoreDatabase by lazy {
        createDatabase()
    }

    val libraryDao: LibraryDao
        get() = database.libraryDao

    val tagDao: TagDao
        get() = database.tagDao

    val folderDao: FolderDao
        get() = database.folderDao

    fun initialize() {
        database.sessionDao
    }
}
