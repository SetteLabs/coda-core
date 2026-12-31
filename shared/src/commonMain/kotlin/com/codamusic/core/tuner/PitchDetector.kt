package com.codamusic.core.tuner

import kotlin.math.sqrt

class PitchDetector(
    private val sampleRate: Int = 44100,
    // Noise gate threshold
    private val rmsThreshold: Float = 0.015f
) {
    /**
     * Returns detected frequency in Hz, or null if signal is too quiet or non-periodic.
     */
    fun detectPitch(samples: FloatArray): Double? {
        val n = samples.size
        if (n < 512) return null

        // RMS noise gate
        var sumSq = 0.0
        for (s in samples) sumSq += s * s
        val rms = sqrt(sumSq / n).toFloat()
        if (rms < rmsThreshold) return null

        // Define lag bounds for ~55 Hz (A1) to ~1800 Hz
        val minLag = (sampleRate / 1800.0).toInt().coerceAtLeast(16)
        val maxLag = (sampleRate / 55.0).toInt().coerceAtMost(n / 2)

        // Normalized autocorrelation
        val autocorr = DoubleArray(maxLag + 1)
        for (lag in minLag..maxLag) {
            var corr = 0.0
            for (i in 0 until n - lag) {
                corr += samples[i] * samples[i + lag]
            }
            autocorr[lag] = corr
        }

        // Find best peak in lag range
        var bestLag = -1
        var bestCorr = 0.0
        for (lag in minLag + 1 until maxLag) {
            val c = autocorr[lag]
            if (c > bestCorr && c > autocorr[lag - 1] && c >= autocorr[lag + 1]) {
                bestCorr = c
                bestLag = lag
            }
        }

        if (bestLag <= 0 || bestCorr <= 0.0) return null

        // Reject weak/noisy detections
        val normalizedConfidence = bestCorr / (sumSq + 1e-9)
        if (normalizedConfidence < 0.35) return null

        // Parabolic interpolation around peak for smooth cents accuracy
        val y0 = autocorr[bestLag - 1]
        val y1 = autocorr[bestLag]
        val y2 = autocorr[bestLag + 1]
        val denom = 2.0 * (2.0 * y1 - y2 - y0)
        val delta = if (denom != 0.0) (y2 - y0) / denom else 0.0
        val refinedLag = bestLag + delta

        return if (refinedLag > 0.0) sampleRate / refinedLag else null
    }

    fun calculateRms(samples: FloatArray): Float {
        if (samples.isEmpty()) return 0f
        var sumSq = 0.0
        for (s in samples) sumSq += s * s
        return sqrt(sumSq / samples.size).toFloat().coerceIn(0f, 1f)
    }
}
