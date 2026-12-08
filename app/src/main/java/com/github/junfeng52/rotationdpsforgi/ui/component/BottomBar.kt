package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.globalConfig

private class NavItem(val label: String, val icon: ImageVector, val route: Screen)

/** Barra inferior con las pantallas principales. */
@Composable
fun AppBottomBar() {
    val nav = globalConfig.navController
    val entry by nav.currentBackStackEntryAsState()
    val destination = entry?.destination
    val items = listOf(
        NavItem("General", Icons.Default.Home, Screen.GeneralScreen),
        NavItem("Rotation", Icons.Default.PlayArrow, Screen.RotationScreen),
        NavItem("Team", Icons.Default.Person, Screen.TeamScreen),
        NavItem("Artifacts", Icons.Default.Star, Screen.ArtifactsScreen),
        NavItem("Stats", Icons.Default.Info, Screen.StatsScreen)
    )
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        items.forEach { item ->
            NavigationBarItem(
                selected = destination?.hasRoute(item.route::class) == true,
                onClick = {
                    nav.navigate(item.route) {
                        popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label, fontSize = 11.sp) }
            )
        }
    }
}
