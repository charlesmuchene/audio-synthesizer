package com.charlesmuchene.synthesizer.domain

import com.charlesmuchene.synthesizer.models.Wavetable

interface WavetableSynthesizer {
    suspend fun play()
    suspend fun stop()
    suspend fun setWavetable(wavetable: Wavetable)
    suspend fun setFrequency(frequency: Float)
    suspend fun setVolume(volume: Float)
}