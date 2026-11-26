package com.github.junfeng52.rotationdpsforgi.controller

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
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.screens.MainScreen
import com.junfeng52.raidendpscalculator.RaidenDpsCalculatorScreen

@Composable
fun SetupNavController(
    globalViewModel: GlobalViewModel,
    padding: PaddingValues,
    globalConfig: GlobalViewModel
){
    globalViewModel.navController = rememberNavController()
    NavHost(
        navController = globalViewModel.navController,
        startDestination = Screen.MainMenu.route,
        modifier = Modifier.padding(padding),
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {
        composable(Screen.MainMenu.route) {
            MainScreen(globalConfig, modifier = Modifier.padding(padding))
        }

        composable(Screen.Character.route) {
            RaidenDpsCalculatorScreen()
        }
        composable(Screen.Team.route) {

        }

        composable(Screen.Artifacts.route) {

        }

    }
}