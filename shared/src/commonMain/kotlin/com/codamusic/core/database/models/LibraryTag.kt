package com.codamusic.core.database.models

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class LibraryTag
@OptIn(ExperimentalUuidApi::class)
constructor(
    val id: String = Uuid.random().toHexString(),
    val created: String = "",
    val updated: String = "",
    val name: String = "",
    val colorKey: Int = 0,
    val order: Int = 0,
    val isDeleted: Boolean = false,
    val isCustom: Boolean = true,
    val isSelected: Boolean = false,
)
