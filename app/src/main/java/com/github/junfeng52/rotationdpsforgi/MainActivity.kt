package com.github.junfeng52.rotationdpsforgi

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.github.junfeng52.rotationdpsforgi.controller.SetupNavController
import com.github.junfeng52.rotationdpsforgi.enumerator.Screen
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.ui.theme.RotationDPSForGITheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {


    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val globalConfig: GlobalViewModel = viewModel()
            Log.d("Personaje", "${globalConfig.character}")
            RotationDPSForGITheme(element = globalConfig.character.element) {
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
                                    Text("Main Menu", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.MainMenu.route)
                                        drawerState.close()
                                    }
                                },
                            )

                            NavigationDrawerItem(
                                label = {
                                    Text("Personaje", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.Character.route)
                                        drawerState.close()
                                    }
                                },
                            )

                            NavigationDrawerItem(
                                label = {
                                    Text("Composiciones", fontWeight = FontWeight.Bold)
                                },
                                selected = false,
                                onClick = {
                                    scope.launch {
                                        globalConfig.navController.navigate(Screen.Character.route)
                                        drawerState.close()
                                    }
                                },
                            )
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            RaidenTopAppBar(scope, drawerState)
                        },
                        contentWindowInsets = WindowInsets.statusBars,
                        content = { innerpadding ->
                            SetupNavController(globalConfig, innerpadding, globalConfig)
//                            DpsScreen(paddingValues = innerpadding)
                        }
                    )
                }
            }
        }
    }
}