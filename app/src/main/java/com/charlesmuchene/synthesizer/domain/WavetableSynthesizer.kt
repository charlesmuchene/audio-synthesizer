package com.charlesmuchene.synthesizer.domain

import com.charlesmuchene.synthesizer.models.Wavetable

interface WavetableSynthesizer {
    fun create()
    fun destroy()
    suspend fun play()
    suspend fun stop()
    suspend fun isPlaying(): Boolean
    suspend fun setWavetable(wavetable: Wavetable)
    suspend fun setFrequency(frequencyInHz: Float)
    suspend fun setVolume(volumeInDb: Float)
}
