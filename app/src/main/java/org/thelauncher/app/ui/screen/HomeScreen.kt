package org.thelauncher.app.ui.screen

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.compose.koinInject
import org.thelauncher.app.core.launcher.GameProvider
import org.thelauncher.app.core.launcher.LibraryLoader
import org.thelauncher.app.core.util.SplitParser
import org.thelauncher.app.ui.activity.GamePlayActivity
import org.thelauncher.app.ui.component.GameCard

class HomeScreen : Screen {
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content() {
        val gameProvider = koinInject<GameProvider>()
        val snackbar = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()
        val context = LocalContext.current

        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("雕刻启动器") }
                )
            },
            snackbarHost = { SnackbarHost(snackbar) },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            snackbar.showSnackbar("正在启动…")
                            val jobLauncher = launch(Dispatchers.IO) {
                                SplitParser.parse(context)
                                LibraryLoader.loadGame2Memory(
                                    gameProvider.minecraftPackageNativeLibraryDir
                                )
                            }
                            jobLauncher.join()
                            withContext(Dispatchers.Main) {
                                val intent = Intent(context, GamePlayActivity::class.java)
                                context.startActivity(intent)
                            }
                        }
                    }
                ) {
                    Icon(Icons.Default.PowerSettingsNew, null)
                }
            }
        ) { pd ->
            Column(
                modifier = Modifier.fillMaxSize().padding(pd)
                    .padding(horizontal = 16.dp)
            ) {
                GameCard(gameProvider.minecraftVersionName)
                if (gameProvider.minecraftVersionName != "1.21.94.1") {
                    Spacer(Modifier.height(16.dp))
                    Card {
                        ListItem(
                            headlineContent = { Text("你的版本处于支持受限状态") },
                            leadingContent = {
                                Icon(Icons.Default.WarningAmber, null)
                            },
                            colors = ListItemDefaults.colors(
                                containerColor = Color.Red.copy(alpha = 0.5f)
                            )
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("更多资源", style = MaterialTheme.typography.labelMedium)
                Card {
                    ListItem(
                        headlineContent = { Text("获取更多本地模组") },
                        supportingContent = {
                            Text("访问我们正在发展的模组社区")
                        },
                        leadingContent = {
                            Icon(Icons.Default.Extension, null)
                        },
                        trailingContent = {
                            Icon(Icons.AutoMirrored.Default.ArrowForward, null)
                        },
                        colors = ListItemDefaults.colors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        modifier = Modifier.clickable {
                            scope.launch {
                                snackbar.showSnackbar("开发中…")
                            }
                        }
                    )
                }
            }
        }
    }
}