package org.thelauncher.app.core

import org.koin.dsl.module
import org.thelauncher.app.LauncherApp
import org.thelauncher.app.core.launcher.GameProvider

val appDepModules = module {
    single { GameProvider(LauncherApp.application) }
}