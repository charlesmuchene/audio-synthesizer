package com.charlesmuchene.synthesizer.domain

import com.charlesmuchene.synthesizer.models.Wavetable
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext

class NativeWavetableSynthesizer(
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : WavetableSynthesizer {

    private var handle: Long = 0L
    private val mutex = Any()

    private val _isPlaying = MutableStateFlow(false)
    override val isPlaying: Flow<Boolean> = _isPlaying

    private external fun nativeCreate(): Long
    private external fun nativeDestroy(handle: Long)
    private external fun nativePlay(handle: Long)
    private external fun nativeStop(handle: Long)
    private external fun nativeIsPlaying(handle: Long): Boolean
    private external fun nativeSetWavetable(handle: Long, wavetable: Int)
    private external fun nativeSetFrequency(handle: Long, frequencyInHz: Float)
    private external fun nativeSetVolume(handle: Long, volumeIndB: Float)

    override fun create() {
        handle = nativeCreate()
    }

    override fun destroy() {
        nativeDestroy(handle)
    }

    override suspend fun play() = withContext(dispatcher) {
        synchronized(mutex) {
            nativePlay(handle)
            _isPlaying.value = nativeIsPlaying(handle)
        }
    }

    override suspend fun stop() = withContext(dispatcher) {
        synchronized(mutex) {
            nativeStop(handle)
            _isPlaying.value = nativeIsPlaying(handle)
        }
    }

    override suspend fun setWavetable(wavetable: Wavetable) = withContext(dispatcher) {
        synchronized(mutex) {
            nativeSetWavetable(handle, wavetable.id)
        }
    }

    override suspend fun setFrequency(frequencyInHz: Float) = withContext(dispatcher) {
        synchronized(mutex) {
            nativeSetFrequency(handle, frequencyInHz)
        }
    }

    override suspend fun setVolume(volumeIndB: Float) = withContext(dispatcher) {
        synchronized(mutex) {
            nativeSetVolume(handle, volumeIndB)
        }
    }

    companion object {
        init {
            System.loadLibrary("synthesizer")
        }
    }
}
