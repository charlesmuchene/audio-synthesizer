package com.charlesmuchene.synthesizer

import android.app.Application
import com.charlesmuchene.synthesizer.logging.ReleaseTree
import timber.log.Timber

class SynthesizerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(ReleaseTree())
        }
    }
}
