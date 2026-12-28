package com.codamusic.core.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.codamusic.core.database.Converters
import com.codamusic.core.database.models.SessionItem

@TypeConverters(Converters::class)
@Entity
data class SessionItemEntity(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val name: String,
    val author: String,
    val notes: String,
    var duration: Long,
    val updated: String,
    val sessionId: String,
    val libraryId: String,
    val tags: List<String>,
)

fun SessionItem.toEntity(): SessionItemEntity = SessionItemEntity(
    id = id,
    name = name,
    author = author,
    notes = notes,
    duration = duration,
    updated = updated,
    sessionId = sessionId,
    libraryId = libraryId,
    tags = tags,
)

fun List<SessionItem>.toEntities(): List<SessionItemEntity> = this.map { it.toEntity() }
