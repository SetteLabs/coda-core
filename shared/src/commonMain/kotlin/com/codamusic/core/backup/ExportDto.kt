package com.codamusic.core.backup

import com.codamusic.core.domain.models.BeatEmphasis
import com.codamusic.core.domain.models.MeterConfig
import kotlinx.serialization.Serializable

const val EXPORT_SCHEMA_VERSION = 2

@Serializable
data class ExportManifest(
    val schemaVersion: Int = EXPORT_SCHEMA_VERSION,
    val appVersionName: String,
    val createdUtcIso: String
)

@Serializable
data class ExportPayloadV2(
    val sessions: List<SessionDto>,
    val libraryItems: List<LibraryItemDto>,
    val tagItems: List<LibraryTagDto> = emptyList(),
    val folders: List<FolderDto> = emptyList()
)

@Serializable
data class SessionItemDto(
    val id: String? = null,
    val updated: String? = null,
    val libraryId: String? = null,
    val name: String? = null,
    val author: String? = null,
    val notes: String? = null,
    val tempo: Float? = null,
    val duration: Long? = null
)

@Serializable
data class SessionDto(
    val id: String? = null,
    val created: String? = null,
    val updated: String? = null,
    val duration: Long? = null,
    val sessionItems: List<SessionItemDto>? = null
)

@Serializable
data class LibraryItemDto(
    val id: String?,
    val order: Int?,
    val created: String?,
    val updated: String = "",
    val lastPlayed: String?,
    val name: String?,
    val author: String?,
    val notes: String?,
    val tempo: Float?,
    val totalTime: Long?,
    val durations: List<Int>?,
    val totalPractices: Int?,
    val duration: Long?,
    val pinned: Boolean = false,
    val isDeleted: Boolean? = false,
    val isArchived: Boolean? = false,
    val tagIds: List<String> = emptyList(),
    val folderId: String? = null,
    val meterConfig: MeterConfig? = null,
    val beatEmphases: List<BeatEmphasis> = emptyList()
)

@Serializable
data class LibraryTagDto(
    val id: String?,
    val created: String?,
    val updated: String?,
    val name: String?,
    val colorKey: Int?,
    val order: Int?,
    val isDeleted: Boolean?,
    val isCustom: Boolean?,
    val isSelected: Boolean?
)

@Serializable
data class FolderDto(
    val id: String?,
    val parentId: String?,
    val name: String?,
    val pinned: Boolean?,
    val isArchived: Boolean? = false,
    val colorKey: Int?,
    val order: Int?,
    val updatedAt: Long?
)
