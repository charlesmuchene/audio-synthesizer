package com.charlesmuchene.synthesizer.ui.stateholder

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.charlesmuchene.synthesizer.domain.WavetableSynthesizer
import com.charlesmuchene.synthesizer.models.Sine
import com.charlesmuchene.synthesizer.models.Wavetable
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.ln
import kotlin.math.pow

internal const val MIN_FREQ = 40f
internal const val MAX_FREQ = 3000f
internal const val MIN_VOLUME_DB = -80f
internal const val MAX_VOLUME_DB = 0f

class WavetableStateHolder(
    private val synthesizer: WavetableSynthesizer,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main
) : ViewModel() {

    var frequency by mutableFloatStateOf(0.5f)
        private set

    var isPlaying by mutableStateOf(false)
        private set

    var volume by mutableFloatStateOf(.8f)
        private set

    var selectedWavetable by mutableStateOf<Wavetable>(Sine)
        private set

    init {
        viewModelScope.launch(dispatcher) {
            synthesizer.isPlaying.collect {
                isPlaying = it
            }
        }

        onVolumeChange(volume)
        onFrequencyChange(frequency)
        onWavetableChange(selectedWavetable)
    }

    fun onWavetableChange(newWavetable: Wavetable) {
        selectedWavetable = newWavetable
        viewModelScope.launch(dispatcher) {
            synthesizer.setWavetable(newWavetable)
        }
    }

    fun onVolumeChange(newVolume: Float) {
        volume = newVolume
        viewModelScope.launch(dispatcher) {
            synthesizer.setVolume(linearToDecibels(newVolume))
        }
    }

    fun onFrequencyChange(newFrequency: Float) {
        frequency = newFrequency
        viewModelScope.launch(dispatcher) {
            synthesizer.setFrequency(linearToExponential(newFrequency))
        }
    }

    fun togglePlay() {
        viewModelScope.launch(dispatcher) {
            if (isPlaying) {
                synthesizer.stop()
            } else {
                synthesizer.play()
            }
        }
    }

    companion object {
        private val LOG_FREQ_RATIO = ln(MAX_FREQ / MIN_FREQ)

        /**
         * Converts a linear value (0.0 to 1.0) to an exponential frequency value.
         * This is necessary because human perception of pitch is logarithmic, not linear.
         * An exponential scale makes a frequency slider feel more natural to a user.
         *
         * @param value The linear value, typically from a slider.
         * @return The calculated exponential frequency.
         */
        fun linearToExponential(value: Float): Float {
            val normalizedValue = value.coerceIn(0f, 1f)
            return MIN_FREQ * (MAX_FREQ / MIN_FREQ).pow(normalizedValue)
        }

        /**
         * Converts an exponential frequency value back to its linear (0.0 to 1.0) representation.
         *
         * @param frequency The exponential frequency value.
         * @return The linear value (0.0 to 1.0), typically for a slider.
         */
        fun exponentialToLinear(frequency: Float): Float {
            val coercedFrequency = frequency.coerceIn(MIN_FREQ, MAX_FREQ)
            return ln(coercedFrequency / MIN_FREQ) / LOG_FREQ_RATIO
        }

        /**
         * Converts a linear value (0.0 to 1.0) to decibels.
         *
         * @param value The linear value, typically from a slider.
         * @return The value in decibels.
         */
        fun linearToDecibels(value: Float): Float {
            val normalizedValue = value.coerceIn(0f, 1f)
            return MIN_VOLUME_DB + (MAX_VOLUME_DB - MIN_VOLUME_DB) * normalizedValue
        }

        /**
         * Converts a decibel value to its linear (0.0 to 1.0) representation.
         *
         * @param decibels The value in decibels.
         * @return The linear value (0.0 to 1.0), typically for a slider.
         */
        fun decibelsToLinear(decibels: Float): Float {
            val coercedDb = decibels.coerceIn(MIN_VOLUME_DB, MAX_VOLUME_DB)
            return (coercedDb - MIN_VOLUME_DB) / (MAX_VOLUME_DB - MIN_VOLUME_DB)
        }
    }
}
