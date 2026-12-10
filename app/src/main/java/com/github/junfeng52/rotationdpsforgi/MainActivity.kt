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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.persistence.Persistence
import com.github.junfeng52.rotationdpsforgi.persistence.PersistenceEffect
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

lateinit var globalConfig: GlobalViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. Instalar SplashScreen antes de super.onCreate()
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        globalConfig = ViewModelProvider(this)[GlobalViewModel::class.java]
        var isAppReady by mutableStateOf(false)

        // Mantiene la pantalla de transición visible hasta que GameData y Persistence terminen de cargar
        splashScreen.setKeepOnScreenCondition { !isAppReady }

        setContent {
            // 2. Cargar datos en segundo plano sin congelar la UI
            LaunchedEffect(Unit) {
                withContext(Dispatchers.IO) {
                    GameData.load(applicationContext)
                    Persistence.loadOnce(applicationContext)
                }
                isAppReady = true
            }

            if (isAppReady) {
                val navController = rememberNavController()
                globalConfig.navController = navController
                PersistenceEffect()

                // Función auxiliar para navegar entre secciones guardando su estado y sin duplicar pantallas
                fun navigateToTab(destination: Screen) {
                    navController.navigate(destination) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                RotationDPSForGITheme(element = globalConfig.currentCharacter.element) {
                    val drawerState = rememberDrawerState(DrawerValue.Closed)
                    val scope = rememberCoroutineScope()

                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        drawerContent = {
                            ModalDrawerSheet(
                                drawerContainerColor = MaterialTheme.colorScheme.background
                            ) {
                                Text(
                                    text = "Menu",
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.padding(
                                        horizontal = 16.dp,
                                        vertical = 12.dp
                                    )
                                )
                                HorizontalDivider()

                                @Composable
                                fun DrawerItem(label: String, screen: Screen) {
                                    NavigationDrawerItem(
                                        label = { Text(label, fontWeight = FontWeight.Bold) },
                                        selected = false,
                                        onClick = {
                                            // Cierra el menú primero y navega justo al terminar la animación
                                            scope.launch {
                                                drawerState.close()
                                                navigateToTab(screen)
                                            }
                                        }
                                    )
                                }

                                DrawerItem("General", Screen.GeneralScreen)
                                DrawerItem("Character", Screen.CharactersScreen)
                                DrawerItem("Team", Screen.TeamScreen)
                                DrawerItem("Rotation", Screen.RotationScreen)
                                DrawerItem("Artifacts", Screen.ArtifactsScreen)
                                DrawerItem("Stats", Screen.StatsScreen)
                            }
                        }
                    ) {
                        Scaffold(
                            topBar = { RaidenTopAppBar(drawerState = drawerState) },
                            contentWindowInsets = WindowInsets.statusBars,
                            content = { innerPadding -> SetupNavController(innerPadding) }
                        )
                    }
                }
            }
        }
    }

    override fun onStop() {
        super.onStop()
        Persistence.write(applicationContext, Persistence.encode())
    }
}