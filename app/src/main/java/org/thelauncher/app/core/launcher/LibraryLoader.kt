package org.thelauncher.app.core.launcher

import android.content.Context
import org.thelauncher.app.core.util.SplitParser
import java.io.File

object LibraryLoader {
    private external fun nativeOnLauncherLoaded(libPath: String)

    private fun loadFMod(mcLibsPath: String) {
        System.load(File(mcLibsPath, "libMediaDecoders_Android.so").absolutePath)
        System.load(File(mcLibsPath, "libfmod.so").absolutePath)
    }

    private fun loadMinecraftPE(mcLibsPath: String) {
        System.load(File(mcLibsPath, "libminecraftpe.so").absolutePath)
    }

    private fun loadCppShared(mcLibsPath: String) {
        System.load(File(mcLibsPath, "libc++_shared.so").absolutePath)
    }

    fun loadGame2Memory(libPath: String) {
        loadCppShared(libPath)
        loadFMod(libPath)
        loadMinecraftPE(libPath)
        nativeOnLauncherLoaded("$libPath/libminecraftpe.so")
    }
}