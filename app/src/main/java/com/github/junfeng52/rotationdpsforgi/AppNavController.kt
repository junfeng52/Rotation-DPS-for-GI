package com.github.junfeng52.rotationdpsforgi


import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.github.junfeng52.rotationdpsforgi.ui.component.DeferredScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterArtifactsScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.ChatScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharactersScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.GeneralScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.RotationScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.Team
import com.github.junfeng52.rotationdpsforgi.ui.screens.TeamStatsScreen

/**
 * Cambia de pestaña sin apilar pantallas: solo hay una copia de cada pestaña y se conserva su estado (desplazamiento,
 * tarjetas…). Antes cada pulsación del menú creaba otra pantalla encima, y la lista crecía y tardaba cada vez más.
 */
fun NavController.openTab(route: Screen) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun SetupNavController(
    padding: PaddingValues,
) {
    NavHost(
        navController = globalConfig.navController,
        startDestination = Screen.GeneralScreen,
        // Sin animaciones entre pestañas: con el fundido por defecto se dibujan dos pantallas a la vez durante 300 ms.
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None },
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        composable<Screen.GeneralScreen> {
            globalConfig.screenName = "General"
            DeferredScreen { GeneralScreen() }
        }

        composable<Screen.StatsScreen> {
            globalConfig.screenName = "Stats"
            DeferredScreen { TeamStatsScreen() }
        }

        composable<Screen.CharactersScreen> {
            globalConfig.screenName = "Characters"
            DeferredScreen { CharactersScreen() }
        }

        composable<Screen.CharacterScreen> { backStackEntry ->
            val args: Screen.CharacterScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            globalConfig.screenName = character?.displayName ?: args.characterName
            DeferredScreen { CharacterScreen(character ?: Aether) }
        }

        composable<Screen.TeamScreen> {
            globalConfig.screenName = "Team"
            DeferredScreen { Team() }
        }

        composable<Screen.CharacterArtifactsScreen> { backStackEntry ->
            globalConfig.screenName = "Artefactos"

            val args: Screen.CharacterArtifactsScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            DeferredScreen { CharacterArtifactsScreen(character ?: Aether) }
        }

        composable<Screen.RotationScreen> {
            globalConfig.screenName = "Rotation"
            DeferredScreen { RotationScreen() }
        }

        composable<Screen.ChatScreen> {
            globalConfig.screenName = "Chat IA"
            DeferredScreen { ChatScreen() }
        }

    }
}