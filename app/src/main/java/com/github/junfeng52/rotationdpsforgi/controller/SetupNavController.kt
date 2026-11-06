package com.github.junfeng52.rotationdpsforgi.controller

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.screens.MainScreen

@Composable
fun SetupNavController(
    navController: NavHostController,
    padding: PaddingValues
){
    NavHost(
        navController = navController,
        startDestination = Screen.MainMenu.route,
        modifier = Modifier.padding(padding)
    ) {
        composable(Screen.MainMenu.route) {
            MainScreen()
        }
//        composable<Screen.Stats> {
//
//        }
//        composable<Screen.Team> {
//
//        }
//        composable<Screen.Artifacts> {
//
//        }

    }
}