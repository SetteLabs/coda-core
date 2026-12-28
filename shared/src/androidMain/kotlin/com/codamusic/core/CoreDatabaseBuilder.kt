package com.codamusic.core

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.codamusic.core.database.CoreDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<CoreDatabase> {
    val dbFile = context.getDatabasePath("coda.db")
    return Room.databaseBuilder<CoreDatabase>(
        context = context.applicationContext,
        name = dbFile.absolutePath,
    )
}
