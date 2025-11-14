package org.thelauncher.app.ui.activity

import android.content.res.AssetManager
import android.os.Bundle
import android.util.Log
import com.mojang.minecraftpe.MainActivity
import org.koin.android.ext.android.inject
import org.thelauncher.app.core.launcher.GameAssetOverrider
import org.thelauncher.app.core.launcher.GameProvider

class GamePlayActivity : MainActivity() {
    val gameProvider by inject<GameProvider>()
    val gameAssets: AssetManager = gameProvider.assets

    override fun onCreate(bundle: Bundle?) {
        Log.i("Fuck MC", "游戏活动类执行到了 onCreate")
        GameAssetOverrider.addAssetOverride(
            this.assets,
            gameProvider.minecraftPackageContext.packageResourcePath
        )
        super.onCreate(bundle)
    }

    override fun onStop() {
        Log.i("Fuck MC", "游戏活动类执行到了 onStop")
        super.onStop()
        finish()
    }
}