package com.github.junfeng52.rotationdpsforgi.ui.controller

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.ui.screens.Characters
import com.github.junfeng52.rotationdpsforgi.ui.screens.MainScreen
import com.github.junfeng52.rotationdpsforgi.ui.screens.Team

@Composable
fun SetupNavController(
    globalViewModel: GlobalViewModel,
    padding: PaddingValues,
    globalConfig: GlobalViewModel
){
    globalViewModel.navController = rememberNavController()
    NavHost(
        navController = globalViewModel.navController,
        startDestination = Screen.General,
        modifier = Modifier.padding(padding),
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable<Screen.General> {
            MainScreen(globalConfig, modifier = Modifier.padding(padding))
        }

        composable<Screen.Stats> {
            Characters()
        }

        composable<Screen.Character> {
            Characters()
        }
        composable<Screen.Team> {
            Team()
        }

        composable<Screen.Artifacts> {

        }

    }
}