package com.charlesmuchene.synthesizer.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.charlesmuchene.synthesizer.models.AllWavetables
import com.charlesmuchene.synthesizer.models.Sine
import com.charlesmuchene.synthesizer.models.Wavetable

class WavetableStateHolder : ViewModel() {

    /**
     * The list of all available wavetables.
     * This is a constant list read from the models package.
     */
    val wavetables: List<Wavetable> = AllWavetables

    /**
     * The currently selected wavetable. This is the state that the UI should observe.
     */
    var selectedWavetable by mutableStateOf<Wavetable>(Sine)
        private set

    /**
     * Update the currently selected wavetable.
     */
    fun onWavetableChange(newWavetable: Wavetable) {
        selectedWavetable = newWavetable
    }
}
