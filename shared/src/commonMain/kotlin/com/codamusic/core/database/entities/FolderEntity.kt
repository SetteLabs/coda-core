package com.codamusic.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.codamusic.core.database.models.Folder

@Entity(
    tableName = "folders",
    foreignKeys = [
        ForeignKey(
            entity = FolderEntity::class,
            parentColumns = ["id"],
            childColumns = ["parentId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["parentId"])],
)
data class FolderEntity(
    @PrimaryKey val id: String,
    val parentId: String?,
    val name: String,
    val colorKey: Int = 0,
    val pinned: Boolean,
    val order: Int,
    val updatedAt: Long,
    val isArchived: Boolean = false,
)

fun FolderEntity.toDomain(): Folder = Folder(
    id = id,
    parentId = parentId,
    name = name,
    colorKey = colorKey,
    pinned = pinned,
    order = order,
    updatedAt = updatedAt,
    isArchived = isArchived,
)

fun Folder.toEntity(): FolderEntity = FolderEntity(
    id = id,
    parentId = parentId,
    name = name,
    colorKey = colorKey,
    pinned = pinned,
    order = order,
    updatedAt = updatedAt,
    isArchived = isArchived,
)

fun List<FolderEntity>.asDomainModel(): List<Folder> = this.map { it.toDomain() }
