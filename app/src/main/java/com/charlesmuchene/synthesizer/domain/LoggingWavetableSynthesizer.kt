package com.charlesmuchene.synthesizer.domain

import com.charlesmuchene.synthesizer.models.Wavetable
import timber.log.Timber

class LoggingWavetableSynthesizer : WavetableSynthesizer {
    override suspend fun play() {
        Timber.d("Synthesizer starting")
    }

    override suspend fun stop() {
        Timber.d("Synthesizer stopping")
    }

    override suspend fun setWavetable(wavetable: Wavetable) {
        Timber.d("Setting wavetable to: %s", wavetable.name)
    }

    override suspend fun setFrequency(frequency: Float) {
        Timber.d("Setting frequency to: %f", frequency)
    }

    override suspend fun setVolume(volume: Float) {
        Timber.d("Setting volume to: %f", volume)
    }
}
