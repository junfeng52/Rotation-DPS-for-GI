package com.github.junfeng52.rotationdpsforgi


import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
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

@Composable
fun SetupNavController(
    padding: PaddingValues,
) {
    NavHost(
        navController = globalConfig.navController,
        startDestination = Screen.GeneralScreen,
        modifier = Modifier
            .padding(padding)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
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
            val args: Screen.CharacterScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            globalConfig.screenName = character?.name ?: args.characterName
            CharacterScreen(character ?: Aether )
        }

        composable<Screen.TeamScreen> {
            globalConfig.screenName = "Team"
            Team()
        }

        composable<Screen.CharacterArtifactsScreen> { backStackEntry ->
            globalConfig.screenName = "Artefactos"

            val args: Screen.CharacterArtifactsScreen = backStackEntry.toRoute()
            val character: Character? = globalConfig.getCharacterByName(args.characterName)
            CharacterArtifactsScreen(character ?: Aether)
        }

        composable<Screen.RotationScreen> {
            globalConfig.screenName = "Rotation"
            RotationScreen()
        }

        composable<Screen.ChatScreen> {
            globalConfig.screenName = "Chat IA"
            ChatScreen()
        }

    }
}