package com.charlesmuchene.synthesizer.models

/**
 * A constant list of all available wavetables.
 */
val AllWavetables: List<Wavetable> = Wavetable::class.sealedSubclasses.mapNotNull { it.objectInstance }

/**
 * A digital blueprint for a sound wave.
 *
 * A lookup table that stores the shape of a single cycle of a specific waveform.
 */
sealed interface Wavetable {
    val name: String
}

/**
 * A pure, smooth, fundamental tone.
 */
data object Sine : Wavetable {
    override val name: String = "Sine"
}

/**
 * A brighter, harsher tone with only odd harmonics
 */
data object Square : Wavetable {
    override val name: String = "Square"
}

/**
 * A very bright, buzzy tone rich in all harmonics
 */
data object Sawtooth : Wavetable {
    override val name: String = "Sawtooth"
}

/**
 * Similar to a sine wave but with a few more odd harmonics, giving it a slightly fuller sound
 */
data object Triangle : Wavetable {
    override val name: String = "Triangle"
}

/**
 * A random waveform, which produces a static-like sound.
 */
data object Noise : Wavetable {
    override val name: String = "Noise"
}