package com.example.trial.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("trial-offline-visits", "engine ready=$ok ($message)") }
    }
}
