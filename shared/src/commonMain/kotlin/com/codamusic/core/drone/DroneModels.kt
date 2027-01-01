package com.codamusic.core.drone

import kotlin.math.pow

enum class PitchClass(val semitoneOffsetFromC: Int, val label: String) {
    C(0, "C"),
    C_SHARP(1, "C♯/D♭"),
    D(2, "D"),
    D_SHARP(3, "D♯/E♭"),
    E(4, "E"),
    F(5, "F"),
    F_SHARP(6, "F♯/G♭"),
    G(7, "G"),
    G_SHARP(8, "G♯/A♭"),
    A(9, "A"),
    A_SHARP(10, "A♯/B♭"),
    B(11, "B")
}

enum class DroneWaveform(val label: String) {
    // Blended fundamental + soft 2nd/3rd harmonics (less fatiguing)
    WARM_PAD("Warm"),

    // Pure fundamental
    SINE("Sine"),

    // Subtle hollow tone
    TRIANGLE("Soft")
}

enum class DroneInterval(val label: String, val semitoneOffsets: List<Int>) {
    ROOT_ONLY("Root", listOf(0)),
    ROOT_AND_FIFTH("Root + 5th", listOf(0, 7))
}

data class DroneState(
    val isPlaying: Boolean = false,
    val pitchClass: PitchClass = PitchClass.A,
    // C2...C5 covers most acoustic ranges comfortably
    val octave: Int = 3,
    // Adjustable e.g. 415f...466f
    val referencePitchHz: Float = 440f,
    val waveform: DroneWaveform = DroneWaveform.WARM_PAD,
    val interval: DroneInterval = DroneInterval.ROOT_ONLY,
    // 0f..1f
    val volume: Float = 0.7f
) {
    val rootFrequencyHz: Double
        get() = frequencyFor(
            midiNote = (octave + 1) * 12 + pitchClass.semitoneOffsetFromC,
            referenceA4Hz = referencePitchHz.toDouble()
        )

    val activeFrequenciesHz: List<Double>
        get() = interval.semitoneOffsets.map { offset ->
            val midiNote = (octave + 1) * 12 + pitchClass.semitoneOffsetFromC + offset
            frequencyFor(midiNote, referencePitchHz.toDouble())
        }

    companion object {
        fun frequencyFor(midiNote: Int, referenceA4Hz: Double = 440.0): Double {
            return referenceA4Hz * 2.0.pow((midiNote - 69) / 12.0)
        }
    }
}

sealed interface DroneEvent {
    data object TogglePlay : DroneEvent
    data class SelectPitch(val pitchClass: PitchClass) : DroneEvent
    data class SelectOctave(val octave: Int) : DroneEvent
    data class ChangeReferencePitch(val hz: Float) : DroneEvent
    data class SelectWaveform(val waveform: DroneWaveform) : DroneEvent
    data class SelectInterval(val interval: DroneInterval) : DroneEvent
    data class ChangeVolume(val volume: Float) : DroneEvent
}
