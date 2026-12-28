package com.codamusic.core.backup

import com.codamusic.core.domain.models.Folder
import com.codamusic.core.domain.models.LibraryItem
import com.codamusic.core.domain.models.LibraryTag
import com.codamusic.core.domain.models.Session
import com.codamusic.core.domain.models.SessionItem

// --- LibraryItem ---
fun LibraryItem.toDto(): LibraryItemDto = LibraryItemDto(
    id = id,
    created = created,
    updated = updated,
    isDeleted = isDeleted,
    lastPlayed = lastPlayed,
    order = order,
    name = name,
    author = author,
    notes = notes,
    tempo = tempo,
    totalTime = totalTime,
    durations = durations.toList(),
    totalPractices = totalPractices,
    duration = duration,
    pinned = pinned,
    tagIds = tagIds,
    folderId = folderId,
    meterConfig = meterConfig,
    beatEmphases = beatEmphases,
    isArchived = isArchived
)

fun LibraryItemDto.toDomain(): LibraryItem {
    val fallbackUpdated = updated.ifBlank { null }
        ?: lastPlayed?.ifBlank { null }
        ?: created
        ?: ""

    return LibraryItem(
        id = id ?: "",
        created = created ?: "",
        updated = fallbackUpdated,
        isDeleted = isDeleted ?: false,
        lastPlayed = lastPlayed ?: "",
        order = order ?: 0,
        name = name ?: "",
        author = author ?: "",
        notes = notes ?: "",
        tempo = tempo ?: 60f,
        totalTime = totalTime ?: 0L,
        durations = durations ?: emptyList(),
        totalPractices = totalPractices ?: 0,
        duration = duration ?: 0L,
        pinned = pinned,
        tagIds = tagIds,
        folderId = folderId,
        meterConfig = meterConfig,
        beatEmphases = beatEmphases,
        isArchived = isArchived ?: false
    )
}

// --- Folder ---
fun Folder.toDto(): FolderDto = FolderDto(
    id = id,
    parentId = parentId,
    name = name,
    pinned = pinned,
    colorKey = colorKey,
    order = order,
    updatedAt = updatedAt,
    isArchived = isArchived
)

fun FolderDto.toDomain(): Folder = Folder(
    id = id ?: "",
    parentId = parentId,
    name = name ?: "",
    pinned = pinned ?: false,
    colorKey = colorKey ?: 0,
    order = order ?: 0,
    updatedAt = updatedAt ?: 0L,
    isArchived = isArchived ?: false
)

// --- Session & SessionItem ---
fun Session.toDto(): SessionDto = SessionDto(
    id = id,
    created = created,
    updated = updated,
    duration = duration,
    sessionItems = sessionItems.map { it.toDto() }
)

fun SessionDto.toDomain(): Session = Session(
    id = id ?: "",
    created = created ?: "",
    updated = updated ?: "",
    duration = duration ?: 0L,
    sessionItems = sessionItems?.map { it.toDomain() } ?: emptyList()
)

fun SessionItem.toDto(): SessionItemDto = SessionItemDto(
    id = id,
    name = name,
    duration = duration,
    notes = notes,
    libraryId = libraryId,
    tempo = tempo,
    author = author,
    updated = updated
)

fun SessionItemDto.toDomain(): SessionItem = SessionItem(
    id = id ?: "",
    name = name ?: "",
    duration = duration ?: 0L,
    notes = notes ?: "",
    libraryId = libraryId ?: "",
    tempo = tempo ?: 60f,
    author = author ?: "",
    updated = updated ?: ""
)

// --- LibraryTag ---
fun LibraryTag.toDto(): LibraryTagDto = LibraryTagDto(
    id = id,
    created = created,
    updated = updated,
    name = name,
    colorKey = colorKey,
    order = order,
    isDeleted = isDeleted,
    isCustom = isCustom,
    isSelected = isSelected
)

fun LibraryTagDto.toDomain(): LibraryTag = LibraryTag(
    id = id ?: "",
    created = created ?: "",
    updated = updated ?: "",
    name = name ?: "",
    colorKey = colorKey ?: 0,
    order = order ?: 0,
    isDeleted = isDeleted ?: false,
    isCustom = isCustom ?: true,
    isSelected = isSelected ?: false
)
