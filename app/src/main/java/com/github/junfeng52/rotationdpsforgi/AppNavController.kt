package com.github.junfeng52.rotationdpsforgi

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.ui.screens.Characters
import com.github.junfeng52.rotationdpsforgi.ui.screens.GeneralScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.Team

@Composable
fun SetupNavController(
    globalConfig: GlobalViewModel,
    padding: PaddingValues,
){
    NavHost(
        navController = globalConfig.navController,
        startDestination = Screen.General,
        modifier = Modifier.padding(padding),
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Screen.General> {
            globalConfig.screenName = "General"
            GeneralScreen(globalConfig, modifier = Modifier.padding(padding))
        }

        composable<Screen.Stats> {
            globalConfig.screenName = "Stats"
        }

        composable<Screen.Character> {
            globalConfig.screenName = "Character"

            Characters()
        }
        composable<Screen.Team> {
            globalConfig.screenName = "Team"
            Team()
        }

        composable<Screen.Artifacts> {
            globalConfig.screenName = "Artifacts"
        }

    }
}