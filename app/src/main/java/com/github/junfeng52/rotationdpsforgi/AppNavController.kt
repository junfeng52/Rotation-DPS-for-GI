package com.github.junfeng52.rotationdpsforgi

import com.github.junfeng52.rotationdpsforgi.ui.screens.InventoryScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.OptimizerScreen

import com.github.junfeng52.rotationdpsforgi.ui.screens.TeamStatsScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.ArtifactsScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.RotationScreen

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharactersScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.GeneralScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.Team

@Composable
fun SetupNavController(
    padding: PaddingValues,
) {
    NavHost(
        navController = globalConfig.navController,
        startDestination = Screen.GeneralScreen,
        modifier = Modifier.padding(padding),
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Screen.GeneralScreen> {
            globalConfig.screenName = "General"
            GeneralScreen()
        }

        composable<Screen.StatsScreen> {
            globalConfig.screenName = "Stats"
            TeamStatsScreen()
        }

        composable<Screen.CharactersScreen> {
            globalConfig.screenName = "Characters"
            CharactersScreen()
        }

        composable<Screen.CharacterScreen> { backStackEntry ->
            globalConfig.screenName = "Characters"

            val args: Screen.CharacterScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            CharacterScreen(character ?: Aether )
        }

        composable<Screen.TeamScreen> {
            globalConfig.screenName = "Team"
            Team()
        }

        composable<Screen.ArtifactsScreen> {
            globalConfig.screenName = "Artifacts"
            ArtifactsScreen()
        }

        composable<Screen.RotationScreen> {
            globalConfig.screenName = "Rotation"
            RotationScreen()
        }

        composable<Screen.InventoryScreen> {
            globalConfig.screenName = "Inventory"
            InventoryScreen()
        }

        composable<Screen.OptimizerScreen> {
            globalConfig.screenName = "Optimizer"
            OptimizerScreen()
        }

    }
}