package com.charlesmuchene.synthesizer.domain

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

class SynthesizerLifecycleObserver(private val synthesizer: WavetableSynthesizer) :
    DefaultLifecycleObserver {

    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)
        synthesizer.create()
    }

    override fun onStop(owner: LifecycleOwner) {
        super.onStop(owner)
        synthesizer.destroy()
    }
}
