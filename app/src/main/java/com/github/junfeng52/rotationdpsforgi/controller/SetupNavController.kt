package com.github.junfeng52.rotationdpsforgi.controller

import android.sax.Element
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.CurrentCharacter
import com.github.junfeng52.rotationdpsforgi.model.Stats
import com.github.junfeng52.rotationdpsforgi.screens.MainScreen

@Composable
fun SetupNavController(
    navController: NavHostController,
    padding: PaddingValues,
    character: CurrentCharacter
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