package com.codamusic.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.codamusic.core.database.Converters
import com.codamusic.core.database.models.BeatEmphasis
import com.codamusic.core.database.models.LibraryItem
import com.codamusic.core.database.models.MeterConfig

@TypeConverters(Converters::class)
@Entity(
    tableName = "library",
    foreignKeys = [
        ForeignKey(
            entity = FolderEntity::class,
            parentColumns = ["id"],
            childColumns = ["folderId"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [Index(value = ["folderId"])],
)
data class LibraryItemEntity(
    @PrimaryKey
    val id: String,
    val folderId: String? = null,
    val order: Int = 0,
    val created: String = "",
    val updated: String = "",
    val isDeleted: Boolean = false,
    val lastPlayed: String = "",
    val name: String = "",
    val author: String = "",
    val notes: String = "",
    val tempo: Float = 60f,
    val beatsPerMeasure: Int = 4,
    val beatNoteValue: Int = 4,
    val subdivision: Int = 1,
    val isAccentEnabled: Boolean = false,
    val meterConfig: MeterConfig? = null,
    val beatEmphases: List<BeatEmphasis> = emptyList(),
    val totalTime: Long = 0L,
    val totalPractices: Int = 0,
    val durations: List<Int> = emptyList(),
    val tags: List<String> = emptyList(),
    val pinned: Boolean = false,
    val isArchived: Boolean = false,
)

fun LibraryItem.asEntityModel(): LibraryItemEntity = LibraryItemEntity(
    id = id,
    folderId = folderId,
    order = order,
    created = created,
    updated = updated,
    isDeleted = isDeleted,
    lastPlayed = lastPlayed,
    name = name,
    author = author,
    notes = notes,
    tempo = tempo,
    totalTime = totalTime,
    totalPractices = totalPractices,
    beatsPerMeasure = beatsPerMeasure,
    beatNoteValue = beatNoteValue,
    subdivision = subdivision,
    isAccentEnabled = isAccentEnabled,
    meterConfig = meterConfig,
    beatEmphases = beatEmphases,
    durations = durations.toList(),
    tags = tagIds,
    isArchived = isArchived,
    pinned = pinned,
)

fun LibraryItemEntity.asDomainModel(): LibraryItem = LibraryItem(
    id = id,
    folderId = folderId,
    order = order,
    created = created,
    updated = updated,
    isDeleted = isDeleted,
    lastPlayed = lastPlayed,
    name = name,
    author = author,
    notes = notes,
    tempo = tempo,
    beatsPerMeasure = beatsPerMeasure,
    beatNoteValue = beatNoteValue,
    subdivision = subdivision,
    isAccentEnabled = isAccentEnabled,
    meterConfig = meterConfig,
    beatEmphases = beatEmphases,
    totalTime = totalTime,
    totalPractices = totalPractices,
    duration = 0L,
    durations = durations,
    tagIds = tags,
    isArchived = isArchived,
    pinned = pinned,
    isActive = false,
)

fun List<LibraryItemEntity>.asDomainModel(): List<LibraryItem> = this.map { it.asDomainModel() }
