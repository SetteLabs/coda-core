package com.codamusic.core.database.models

import kotlin.time.Clock
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
data class Folder(
    val id: String = Uuid.random().toHexString(),
    val parentId: String? = null,
    val name: String = "",
    val pinned: Boolean = false,
    val colorKey: Int = 0,
    val order: Int = 0,
    val updatedAt: Long = Clock.System.now().toEpochMilliseconds(),
    val isArchived: Boolean = false,
)
