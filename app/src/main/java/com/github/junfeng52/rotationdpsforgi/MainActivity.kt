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
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import com.github.junfeng52.rotationdpsforgi.ui.component.LoadingScreen
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.ArtifactTables
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.persistence.Persistence
import com.github.junfeng52.rotationdpsforgi.persistence.PersistenceEffect
import com.github.junfeng52.rotationdpsforgi.persistence.rememberBackupActions
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import kotlinx.coroutines.launch

lateinit var globalConfig: GlobalViewModel

/** Carga de los datos del juego y de la partida guardada (una sola vez por proceso, fuera del hilo principal). */
object AppLoader {
    @Volatile
    var ready = false
        private set

    fun load(ctx: android.content.Context) {
        if (ready) return
        GameData.load(ctx)
        ArtifactTables.load(ctx)
        Persistence.loadOnce(ctx)
        ready = true
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        globalConfig = ViewModelProvider(this)[GlobalViewModel::class.java]
        setContent { Root() }
    }

    @Composable
    private fun Root() {
        var ready by remember { mutableStateOf(AppLoader.ready) }
        if (!ready) {
            // Mientras se leen los JSON de personajes, armas y artefactos se ve una pantalla de carga en vez de una app congelada.
            LaunchedEffect(Unit) {
                withContext(Dispatchers.Default) { AppLoader.load(applicationContext) }
                ready = true
            }
            RotationDPSForGITheme(element = ElementType.Elementless) { LoadingScreen("Cargando datos del juego…") }
        } else {
            AppContent()
        }
    }

    @Composable
    private fun AppContent() {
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
                        @Composable
                        fun DrawerItem(label: String, destination: () -> Unit) {
                            NavigationDrawerItem(
                                label = { Text(label, fontWeight = FontWeight.Bold) },
                                selected = false,
                                onClick = { scope.launch { drawerState.close(); destination() } }
                            )
                        }
                        DrawerItem("General") { globalConfig.navController.openTab(Screen.GeneralScreen) }
                        DrawerItem("Character") { globalConfig.navController.openTab(Screen.CharactersScreen) }
                        DrawerItem("Team") { globalConfig.navController.openTab(Screen.TeamScreen) }
                        DrawerItem("Rotation") { globalConfig.navController.openTab(Screen.RotationScreen) }
                        DrawerItem("Stats") { globalConfig.navController.openTab(Screen.StatsScreen) }
                        DrawerItem("Chat IA") { globalConfig.navController.openTab(Screen.ChatScreen) }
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

    override fun onStop() {
        super.onStop()
        // No se guarda nada si la app se cierra antes de terminar de cargar (se pisaría la partida con datos vacíos).
        if (AppLoader.ready) Persistence.write(applicationContext, Persistence.encode())
    }
}
