package com.github.junfeng52.rotationdpsforgi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.persistence.Persistence
import com.github.junfeng52.rotationdpsforgi.persistence.PersistenceEffect
import com.github.junfeng52.rotationdpsforgi.persistence.rememberBackupActions
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

lateinit var globalConfig: GlobalViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        globalConfig = ViewModelProvider(this)[GlobalViewModel::class.java]
        GameData.load(applicationContext)
        Persistence.loadOnce(applicationContext)
        globalConfig.chat.load(applicationContext)

        setContent {
            globalConfig.navController = rememberNavController()
            PersistenceEffect()

            RotationDPSForGITheme(element = globalConfig.currentCharacter.element) {
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val backup = rememberBackupActions()
                val scope = rememberCoroutineScope()
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(drawerContainerColor = MaterialTheme.colorScheme.background) {
                            Text(
                                text = "Menu",
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 12.dp)
                            )
                            HorizontalDivider()
                            @Composable
                            fun DrawerItem(label: String, destination: () -> Unit) {
                                NavigationDrawerItem(
                                    label = { Text(label, fontWeight = FontWeight.Bold) },
                                    selected = false,
                                    onClick = { scope.launch { drawerState.close(); destination() } }
                                )
                            }
                            DrawerItem("General") { globalConfig.navController.navigate(Screen.GeneralScreen) }
                            DrawerItem("Character") { globalConfig.navController.navigate(Screen.CharactersScreen) }
                            DrawerItem("Team") { globalConfig.navController.navigate(Screen.TeamScreen) }
                            DrawerItem("Rotation") { globalConfig.navController.navigate(Screen.RotationScreen) }
                            DrawerItem("Artifacts") { globalConfig.navController.navigate(Screen.ArtifactsScreen) }
                            DrawerItem("Stats") { globalConfig.navController.navigate(Screen.StatsScreen) }
                            DrawerItem("Chat IA") { globalConfig.navController.navigate(Screen.ChatScreen) }
                            HorizontalDivider()
                            DrawerItem("Exportar datos") { backup.exportData() }
                            DrawerItem("Importar datos") { backup.importData() }
                        }
                    }
                ) {
                    Scaffold(
                        topBar = { RaidenTopAppBar(drawerState = drawerState) },
                        contentWindowInsets = WindowInsets.statusBars,
                        content = { innerpadding -> SetupNavController(innerpadding) }
                    )
                }
            }
        }
    }

    override fun onStop() {
        super.onStop()
        Persistence.write(applicationContext, Persistence.encode())
    }
}
