package com.github.junfeng52.rotationdpsforgi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.persistence.Persistence
import com.github.junfeng52.rotationdpsforgi.persistence.PersistenceEffect
import com.github.junfeng52.rotationdpsforgi.persistence.rememberBackupActions
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import kotlinx.coroutines.launch

lateinit var globalConfig: GlobalViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        globalConfig = ViewModelProvider(this)[GlobalViewModel::class.java]
        GameData.load(applicationContext)
        Persistence.loadOnce(applicationContext)

        setContent {
            globalConfig.navController = rememberNavController()
            PersistenceEffect()

            RotationDPSForGITheme(element = globalConfig.currentCharacter.element) {
                val backup = rememberBackupActions()
                val drawerState = rememberDrawerState(DrawerValue.Closed)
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

                            NavigationDrawerItem(
                                label = { Text("General", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.GeneralScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Characters", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.CharactersScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Team", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.TeamScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Rotation", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.RotationScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Artifacts", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.ArtifactsScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Stats", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.StatsScreen) {
                                            popUpTo(globalConfig.navController.graph.findStartDestination().id)
                                            launchSingleTop = true
                                        }
                                        drawerState.close()
                                    }
                                }
                            )

                            HorizontalDivider()
                            NavigationDrawerItem(
                                label = { Text("Exportar datos", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        backup.exportData()
                                    }
                                }
                            )
                            NavigationDrawerItem(
                                label = { Text("Importar datos", fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        backup.importData()
                                    }
                                }
                            )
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
