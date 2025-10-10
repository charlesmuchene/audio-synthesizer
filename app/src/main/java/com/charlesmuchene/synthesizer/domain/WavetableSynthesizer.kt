package com.charlesmuchene.synthesizer.domain

import com.charlesmuchene.synthesizer.models.Wavetable
import kotlinx.coroutines.flow.Flow

interface WavetableSynthesizer {
    fun create()
    fun destroy()
    suspend fun play()
    suspend fun stop()
    val isPlaying: Flow<Boolean>
    suspend fun setWavetable(wavetable: Wavetable)
    suspend fun setFrequency(frequencyInHz: Float)
    suspend fun setVolume(volumeInDb: Float)
}
