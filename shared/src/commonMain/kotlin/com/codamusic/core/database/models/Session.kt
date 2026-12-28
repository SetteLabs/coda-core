package com.codamusic.core.database.models

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
@Serializable
data class Session(
    val id: String = Uuid.random().toHexString(),
    val created: String = "",
    val updated: String = "",
    val duration: Long = 0L,
    val sessionItems: List<SessionItem> = emptyList(),
)
