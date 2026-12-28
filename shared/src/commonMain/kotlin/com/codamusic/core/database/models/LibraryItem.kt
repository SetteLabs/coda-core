package com.codamusic.core.database.models

import kotlin.time.Clock
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
data class LibraryItem(
    val id: String = Uuid.random().toHexString(),
    val order: Int = 0,
    val created: String = Clock.System.now().toString(),
    val updated: String = "",
    val folderId: String? = null,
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
    val duration: Long = 0L,
    val durations: List<Int> = emptyList(),
    val totalPractices: Int = 0,
    val tagIds: List<String> = emptyList(),
    val tagList: List<LibraryTag> = emptyList(),
    val isArchived: Boolean = false,
    val isDeleted: Boolean = false,
    val pinned: Boolean = false,
    val isActive: Boolean = false,
)

fun LibraryItem.toTagPairs(): List<Pair<String, Int>> = tagList.map { tag -> tag.name to tag.colorKey }
