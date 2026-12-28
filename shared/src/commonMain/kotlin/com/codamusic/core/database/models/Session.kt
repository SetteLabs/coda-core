package com.codamusic.core.database.models

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid
import kotlinx.serialization.Serializable

@OptIn(ExperimentalUuidApi::class)
@Serializable
data class Session(
    val id: String = Uuid.random().toHexString(),
    val created: String = "",
    val updated: String = "",
    val duration: Long = 0L,
    val sessionItems: List<SessionItem> = emptyList()
)
