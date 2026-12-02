package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardCharacter
import com.github.junfeng52.rotationdpsforgi.ui.prefab.MenuCardEquipo

@Composable
fun GeneralScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
//        ChangeElementsBar(globalViewModel)
//        ChangeCharacterBar(globalViewModel)

        MenuCardCharacter(0)
        MenuCardEquipo()

        MenuCard("Rotation") {

        }

        MenuCard("Rotation DPS") {
            Column {

                MenuCard(globalConfig.currentCharacter.name) {
                    Text("50000")
                }

                if (globalConfig.currentTeam[1] != null) {
                    MenuCard(globalConfig.currentTeam[1]!!.name) {
                        Text("50000")
                    }
                }

                if (globalConfig.currentTeam[2] != null) {
                    MenuCard(globalConfig.currentTeam[2]!!.name) {
                        Text("50000")
                    }
                }

                if (globalConfig.currentTeam[3] != null) {
                    MenuCard(globalConfig.currentTeam[3]!!.name) {
                        Text("50000")
                    }
                }
            }
        }
    }
}