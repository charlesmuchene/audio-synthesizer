package com.charlesmuchene.synthesizer.logging

import android.util.Log
import timber.log.Timber

class ReleaseTree : Timber.Tree() {
    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        @Suppress("ControlFlowWithEmptyBody")
        if (priority == Log.ERROR || priority == Log.WARN) {
            // Send this to a remote logger like Crashlytics
        }
    }
}
