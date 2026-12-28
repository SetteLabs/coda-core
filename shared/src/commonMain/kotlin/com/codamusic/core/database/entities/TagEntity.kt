package com.codamusic.core.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.codamusic.core.database.models.LibraryTag
import kotlin.Boolean

@Entity(tableName = "tags")
data class TagEntity(
    @PrimaryKey
    val id: String,
    val created: String,
    val updated: String,
    val name: String = "",
    val colorKey: Int = 0,
    val order: Int = 0,
    val isDeleted: Boolean = false,
    val isCustom: Boolean = true,
)

fun LibraryTag.asEntityModel(): TagEntity = TagEntity(
    id = id,
    created = created,
    updated = updated,
    name = name,
    colorKey = colorKey,
    order = order,
    isDeleted = isDeleted,
    isCustom = isCustom,
)

fun TagEntity.asDomainModel(): LibraryTag = LibraryTag(
    id = id,
    created = created,
    updated = updated,
    name = name,
    colorKey = colorKey,
    order = order,
    isDeleted = isDeleted,
    isCustom = isCustom,
)

fun List<TagEntity>.asDomainModel(): List<LibraryTag> = this.map { it.asDomainModel() }
