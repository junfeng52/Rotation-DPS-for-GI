package com.github.junfeng52.rotationdpsforgi.controller

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.screens.MainScreen

@Composable
fun SetupNavController(
    navController: NavHostController,
    padding: PaddingValues,
    character: GlobalViewModel
){
    NavHost(
        navController = navController,
        startDestination = Screen.MainMenu.route,
        modifier = Modifier.padding(padding)
    ) {
        composable(Screen.MainMenu.route) {
            MainScreen(character, modifier = Modifier.padding(padding))
        }

        composable(Screen.Stats.route) {
            Stats()
        }
        composable(Screen.Team.route) {

        }

        composable(Screen.Artifacts.route) {

        }

    }
}