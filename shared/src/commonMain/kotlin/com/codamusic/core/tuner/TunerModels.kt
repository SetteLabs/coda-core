package com.codamusic.core.tuner

import com.codamusic.core.drone.PitchClass
import kotlin.math.abs
import kotlin.math.log2
import kotlin.math.roundToInt

data class DetectedPitch(
    val frequencyHz: Double,
    val pitchClass: PitchClass,
    val octave: Int,
    // -50f .. +50f
    val centsOffset: Float
) {
    val isInTune: Boolean
        get() = abs(centsOffset) <= 5f
}

data class TunerState(
    val isListening: Boolean = false,
    val hasPermission: Boolean = false,
    val referencePitchHz: Float = 440f,
    val detectedPitch: DetectedPitch? = null,
    // 0f...1f RMS meter for mic feedback
    val inputLevel: Float = 0f
)

sealed interface TunerEvent {
    data object ToggleListening : TunerEvent
    data class PermissionResult(val granted: Boolean) : TunerEvent
    data class ChangeReferencePitch(val hz: Float) : TunerEvent
}

object PitchMapper {
    fun fromFrequency(frequencyHz: Double, referenceA4Hz: Double = 440.0): DetectedPitch? {
        if (frequencyHz <= 0.0 || frequencyHz.isNaN()) return null

        val midiFloat = 69.0 + 12.0 * log2(frequencyHz / referenceA4Hz)
        val midiNote = midiFloat.roundToInt()
        if (midiNote !in 12..108) return null // C0..C8

        val centsOffset = ((midiFloat - midiNote) * 100.0).toFloat()
            .coerceIn(-50f, 50f)

        val pitchIndex = ((midiNote % 12) + 12) % 12
        val octave = (midiNote / 12) - 1

        return DetectedPitch(
            frequencyHz = frequencyHz,
            pitchClass = PitchClass.entries[pitchIndex],
            octave = octave,
            centsOffset = centsOffset
        )
    }
}
