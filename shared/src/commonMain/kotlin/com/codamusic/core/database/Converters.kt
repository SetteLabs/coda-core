package com.codamusic.core.database

import androidx.room.TypeConverter
import com.codamusic.core.database.models.BeatEmphasis
import com.codamusic.core.database.models.MeterConfig
import com.codamusic.core.database.models.SessionItem
import kotlinx.serialization.json.Json

class Converters {
    private val json =
        Json {
            encodeDefaults = true
            ignoreUnknownKeys = true
        }

    @TypeConverter
    fun intArrayToJson(value: List<Int>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonIntArrayToList(value: String): List<Int> = json.decodeFromString(value)

    @TypeConverter
    fun sessionItemToJson(value: List<SessionItem>): String = json.encodeToString(value)

    @TypeConverter
    fun sessionItemsToList(value: String): List<SessionItem> = json.decodeFromString(value)

    @TypeConverter
    fun listToJson(value: List<String>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToList(value: String): List<String> = json.decodeFromString(value)

    @TypeConverter
    fun meterConfigToJson(value: MeterConfig?): String? = value?.let { json.encodeToString(it) }

    @TypeConverter
    fun jsonToMeterConfig(value: String?): MeterConfig? = value?.let { json.decodeFromString(it) }

    @TypeConverter
    fun beatEmphasesToJson(value: List<BeatEmphasis>): String = json.encodeToString(value)

    @TypeConverter
    fun jsonToBeatEmphases(value: String): List<BeatEmphasis> = if (value.isBlank()) emptyList() else json.decodeFromString(value)
}
