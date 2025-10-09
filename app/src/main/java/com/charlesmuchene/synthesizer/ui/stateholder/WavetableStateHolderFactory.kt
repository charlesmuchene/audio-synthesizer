package com.charlesmuchene.synthesizer.ui.stateholder

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.charlesmuchene.synthesizer.domain.WavetableSynthesizer

/**
 * Factory for creating a [WavetableStateHolder] with a default [WavetableSynthesizer].
 */
class WavetableViewModelFactory(private val synthesizer: WavetableSynthesizer) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WavetableStateHolder::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WavetableStateHolder(synthesizer = synthesizer) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
