package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun GeneralScreen(globalViewModel: GlobalViewModel, modifier: Modifier = Modifier) {

    var showCharacterSelection by remember { mutableStateOf(false) }
    var selectedSlot: Int by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
//        ChangeElementsBar(globalViewModel)
//        ChangeCharacterBar(globalViewModel)

        MenuCard("Personaje") {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .weight(4f)
                        .height(150.dp)
                        .clickable(onClick = {
                            showCharacterSelection = true
                            selectedSlot = 0
                        })
                        .border(
                            2.dp,
                            MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clip(shape = RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(globalViewModel.currentCharacter.imageId),
                        contentDescription = "Hola",
                        modifier = Modifier
                            .fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(Modifier.weight(1f))

                Column(
                    modifier = Modifier
                        .weight(7f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = globalViewModel.currentCharacter.name,
                        fontSize = 40.sp
                    )

                    Text(
                        text = "Nivel: ${globalViewModel.currentCharacter.level}"
                    )

//                        BotonDesplegable(
//                            opciones = listOf("1/20", "20/20", "20/40", "40/40", "40/50", "50/50", "50/60", "60/60", "60/70", "70/70", "70/80", "80/80", "80/90", "90/90"),
//                        )

                    Text(
                        text = "Ascension ${globalViewModel.currentCharacter.ascension}"
                    )

                    Text(
                        text = "Constelacion: ${globalViewModel.currentCharacter.constelacion}"
                    )
                }
            }
        }

        MenuCard("Equipo") {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CharacterIcon(
                    character = globalViewModel.currentCharacter,
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable(onClick = {
                            selectedSlot = 0
                            showCharacterSelection = true
                        })
                )
                CharacterIcon(
                    character = globalViewModel.currentTeam[1],
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable(onClick = {
                            selectedSlot = 1
                            showCharacterSelection = true
                        })
                )
                CharacterIcon(
                    character =  globalViewModel.currentTeam[2],
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable(onClick = {
                            selectedSlot = 2
                            showCharacterSelection = true
                        })
                )
                CharacterIcon(
                    character =  globalViewModel.currentTeam[3],
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable(onClick = {
                            selectedSlot = 3
                            showCharacterSelection = true
                        })
                )
            }
        }

        MenuCard("Rotation") {

        }

        MenuCard("Rotation DPS") {
            Column() {

                MenuCard(globalViewModel.currentCharacter.name) {
                    Text("50000")
                }

                if(globalViewModel.currentTeam[1] != null) {
                    MenuCard(globalViewModel.currentTeam[1]!!.name) {
                        Text("50000")
                    }
                }

                if(globalViewModel.currentTeam[2] != null) {
                    MenuCard(globalViewModel.currentTeam[2]!!.name) {
                        Text("50000")
                    }
                }

                if(globalViewModel.currentTeam[3] != null) {
                    MenuCard(globalViewModel.currentTeam[3]!!.name) {
                        Text("50000")
                    }
                }

            }
        }
    }
    if (showCharacterSelection) {
        CharacterSelection(
            onCloseRequest = { showCharacterSelection = false },
            onClick = {character ->
                globalViewModel.currentTeam[selectedSlot] = character
            }
        )
    }

}