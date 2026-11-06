package com.github.junfeng52.rotationdpsforgi.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.raidendpscalculator.RaidenDpsCalculatorScreen

@Composable
fun MainScreen() {
    RaidenDpsCalculatorScreen()
}
/*
val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet{
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Menu",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 12.dp)
                )
                HorizontalDivider()

                NavigationDrawerItem(
                    label = {
                        Text("Personaje", fontWeight = FontWeight.Bold)
                    },
                    selected = false,
                    onClick = {

                    },
                )

                NavigationDrawerItem(
                    label = {
                        Text("Composiciones", fontWeight = FontWeight.Bold)
                    },
                    selected = false,
                    onClick = {

                    },
                )


            }
        }
    ) {

    }
 */