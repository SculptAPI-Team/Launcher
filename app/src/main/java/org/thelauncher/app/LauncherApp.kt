package org.thelauncher.app

import android.app.Application
import android.content.Context
import org.koin.core.context.startKoin
import org.thelauncher.app.core.appDepModules

class LauncherApp : Application() {
    override fun onCreate() {
        super.onCreate()
        application = this
        startKoin {
            modules(appDepModules)
        }
    }

    companion object {
        lateinit var application: Context
    }
}