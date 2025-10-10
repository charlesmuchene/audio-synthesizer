package com.charlesmuchene.synthesizer.domain

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

class SynthesizerLifecycleObserver(private val synthesizer: WavetableSynthesizer) : DefaultLifecycleObserver {

    override fun onCreate(owner: LifecycleOwner) {
        super.onCreate(owner)
        synthesizer.create()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        super.onDestroy(owner)
        synthesizer.destroy()
    }
}
