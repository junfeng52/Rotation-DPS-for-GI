package com.github.junfeng52.rotationdpsforgi

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.toRoute
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.ui.screens.ArtifactsScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharactersScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.GeneralScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.RotationScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.Team
import com.github.junfeng52.rotationdpsforgi.ui.screens.TeamStatsScreen

@Composable
fun SetupNavController(
    padding: PaddingValues,
) {
    val navController = globalConfig.navController
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    // Actualiza el nombre de pantalla de forma reactiva sin provocar recomposiciones dobles
    LaunchedEffect(navBackStackEntry) {
        val dest = navBackStackEntry?.destination ?: return@LaunchedEffect
        globalConfig.screenName = when {
            dest.hasRoute<Screen.GeneralScreen>() -> "General"
            dest.hasRoute<Screen.StatsScreen>() -> "Stats"
            dest.hasRoute<Screen.CharactersScreen>() || dest.hasRoute<Screen.CharacterScreen>() -> "Characters"
            dest.hasRoute<Screen.TeamScreen>() -> "Team"
            dest.hasRoute<Screen.ArtifactsScreen>() -> "Artifacts"
            dest.hasRoute<Screen.RotationScreen>() -> "Rotation"
            else -> globalConfig.screenName
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.GeneralScreen,
        modifier = Modifier.padding(padding),
        // Elimina el retraso de animación al cambiar entre pestañas
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Screen.GeneralScreen> { GeneralScreen() }
        composable<Screen.StatsScreen> { TeamStatsScreen() }
        composable<Screen.CharactersScreen> { CharactersScreen() }

        composable<Screen.CharacterScreen> { backStackEntry ->
            val args: Screen.CharacterScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            CharacterScreen(character ?: Aether)
        }

        composable<Screen.TeamScreen> { Team() }
        composable<Screen.ArtifactsScreen> { ArtifactsScreen() }
        composable<Screen.RotationScreen> { RotationScreen() }
    }
}