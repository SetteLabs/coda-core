package com.codamusic.core.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.codamusic.core.database.Converters
import com.codamusic.core.domain.models.Session
import com.codamusic.core.domain.models.SessionItem

@TypeConverters(Converters::class)
@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey val id: String,
    val created: String,
    val updated: String,
    val duration: Long,
    val sessionItems: List<SessionItem>,
    val isDeleted: Boolean = false
)

fun Session.asEntityModel(): SessionEntity = SessionEntity(
    id = id,
    created = created,
    updated = updated,
    duration = duration,
    sessionItems = sessionItems,
    isDeleted = false
)

fun List<Session>.asEntityModel(): List<SessionEntity> = map { it.asEntityModel() }

fun SessionEntity.asDomainModel(): Session = Session(
    id = id,
    created = created,
    updated = updated,
    duration = duration,
    sessionItems = sessionItems
)

fun List<SessionEntity>.asDomainModel(): List<Session> = map { entity ->
    Session(
        id = entity.id,
        created = entity.created,
        updated = entity.updated,
        duration = entity.duration,
        sessionItems = ArrayList(entity.sessionItems)
    )
}
