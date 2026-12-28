package com.codamusic.core.database.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class BeatEmphasis {
    // Solid primary fill — loud/high click
    ACCENT,

    // Soft tonal fill — standard click
    NORMAL,

    // Hollow outline — silent rest
    MUTE,
    ;

    fun next(): BeatEmphasis = when (this) {
        MUTE -> NORMAL // off -> click
        NORMAL -> ACCENT // click -> accent
        ACCENT -> MUTE // accent -> off
    }
}

@Serializable
sealed interface MeterConfig {
    @Serializable
    @SerialName("standard")
    data class Standard(
        val numerator: Int = 4,
        val denominator: Int = 4,
        val subdivision: Int = 1,
    ) : MeterConfig

    @Serializable
    @SerialName("additive")
    data class Additive(
        val groups: List<Int> = listOf(3, 2, 2),
        val denominator: Int = 8,
    ) : MeterConfig

    @Serializable
    @SerialName("irrational")
    data class Irrational(
        val numerator: Float = 4f,
        val denominator: Int = 6,
    ) : MeterConfig
}
