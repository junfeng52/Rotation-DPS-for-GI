package com.github.junfeng52.rotationdpsforgi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val globalConfig: GlobalViewModel = viewModel()
            globalConfig.navController = rememberNavController()

            RotationDPSForGITheme(element = globalConfig.currentcharacter.element) {
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(
                            drawerContainerColor = MaterialTheme.colorScheme.background,
                        ) {
                            Text(
                                text = "Menu",
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 12.dp)
                            )
                            HorizontalDivider()

                            NavigationDrawerItem(
                                label = {
                                    Text("General", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        globalConfig.navController.navigate(Screen.General)
                                    }
                                },
                            )

                            NavigationDrawerItem(
                                label = {
                                    Text("Character", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        globalConfig.navController.navigate(Screen.Character)
                                    }
                                },
                            )

                            NavigationDrawerItem(
                                label = {
                                    Text("Team", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        drawerState.close()
                                        globalConfig.navController.navigate(Screen.Character)
                                    }
                                },
                            )
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            RaidenTopAppBar(
                                drawerState = drawerState,
                                globalConfig = globalConfig
                            )
                        },
                        contentWindowInsets = WindowInsets.statusBars,
                        content = { innerpadding ->
                            SetupNavController(globalConfig, innerpadding)
                        }
                    )
                }
            }
        }
    }
}