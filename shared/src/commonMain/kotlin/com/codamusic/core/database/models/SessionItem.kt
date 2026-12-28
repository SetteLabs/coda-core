package com.codamusic.core.database.models

import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Serializable
data class SessionItem(
    val id: String = Uuid.random().toHexString(),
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
    val duration: Long = 0L,
    val updated: String = Clock.System.now().toString(),
    val sessionId: String = "",
    val libraryId: String = "",
    val tags: List<String> = emptyList(),
    val isActive: Boolean = false,
) {
    companion object {
        fun fromLibraryItem(item: LibraryItem): SessionItem = SessionItem(
            name = item.name,
            author = item.author,
            notes = item.notes,
            tempo = item.tempo,
            beatsPerMeasure = item.beatsPerMeasure,
            beatNoteValue = item.beatNoteValue,
            subdivision = item.subdivision,
            isAccentEnabled = item.isAccentEnabled,
            meterConfig = item.meterConfig,
            beatEmphases = item.beatEmphases,
            duration = 0L,
            libraryId = item.id,
            tags = item.tagIds,
            updated = Clock.System.now().toString(),
        )
    }
}
