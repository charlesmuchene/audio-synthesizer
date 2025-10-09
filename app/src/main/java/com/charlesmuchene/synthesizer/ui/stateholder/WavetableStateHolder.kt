package com.charlesmuchene.synthesizer.ui.stateholder

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.charlesmuchene.synthesizer.models.Sine
import com.charlesmuchene.synthesizer.models.Wavetable
import com.charlesmuchene.synthesizer.domain.WavetableSynthesizer
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.ln
import kotlin.math.pow

internal const val MIN_FREQ = 40f
internal const val MAX_FREQ = 3000f
internal val PITCH_RANGE = MIN_FREQ..MAX_FREQ

class WavetableStateHolder(
    private val synthesizer: WavetableSynthesizer,
    dispatcher: CoroutineDispatcher = Dispatchers.Default
) : ViewModel() {

    private val scope = CoroutineScope(viewModelScope.coroutineContext + dispatcher)

    var frequency by mutableFloatStateOf((MAX_FREQ - MIN_FREQ) / 3)
        private set

    var isPlaying by mutableStateOf(false)
        private set

    var volume by mutableFloatStateOf(.3f)
        private set

    var selectedWavetable by mutableStateOf<Wavetable>(Sine)
        private set

    fun onWavetableChange(newWavetable: Wavetable) {
        selectedWavetable = newWavetable
        scope.launch {
            synthesizer.setWavetable(newWavetable)
        }
    }

    fun onVolumeChange(newVolume: Float) {
        volume = newVolume
        scope.launch {
            synthesizer.setVolume(newVolume)
        }
    }

    fun onFrequencyChange(newFrequency: Float) {
        frequency = newFrequency
        scope.launch {
            synthesizer.setFrequency(linearToExponential(newFrequency))
        }
    }


    fun togglePlay() {
        if (isPlaying) {
            pause()
        } else {
            play()
        }
    }

    private fun play() {
        isPlaying = true
        scope.launch {
            synthesizer.play()
        }
    }

    private fun pause() {
        isPlaying = false
        scope.launch {
            synthesizer.stop()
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
    }
}
