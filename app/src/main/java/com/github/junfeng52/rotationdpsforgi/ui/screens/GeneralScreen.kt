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
import com.github.junfeng52.rotationdpsforgi.model.characters.Aino
import com.github.junfeng52.rotationdpsforgi.model.characters.Durin
import com.github.junfeng52.rotationdpsforgi.model.characters.Lumine
import com.github.junfeng52.rotationdpsforgi.ui.component.CharacterIcon
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel

@Composable
fun GeneralScreen(globalViewModel: GlobalViewModel, modifier: Modifier = Modifier) {
    var showCharacterSelection by remember { mutableStateOf(false) }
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
                        painter = painterResource(globalViewModel.currentcharacter.imageId),
                        contentDescription = "Hola",
                        modifier = Modifier
                            .fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    if (showCharacterSelection) {
                        CharacterSelection(
                            onCloseRequest = { showCharacterSelection = false },
                            globalConfig = globalViewModel
                        )
                    }
                }

                Spacer(Modifier.weight(1f))

                Column(
                    modifier = Modifier
                        .weight(7f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = globalViewModel.currentcharacter.name,
                        fontSize = 40.sp
                    )

                    Text(
                        text = "Nivel: ${globalViewModel.currentcharacter.level}"
                    )

//                        BotonDesplegable(
//                            opciones = listOf("1/20", "20/20", "20/40", "40/40", "40/50", "50/50", "50/60", "60/60", "60/70", "70/70", "70/80", "80/80", "80/90", "90/90"),
//                        )

                    Text(
                        text = "Ascension ${globalViewModel.currentcharacter.ascension}"
                    )

                    Text(
                        text = "Constelacion: ${globalViewModel.currentcharacter.constelacion}"
                    )
                }
            }
        }

        MenuCard("Equipo") {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CharacterIcon(
                    character = globalViewModel.currentcharacter,
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clickable()
                )
                CharacterIcon(
                    character = globalViewModel.currentTeam.elementAtOrNull(1),
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                )
                CharacterIcon(
                    character =  globalViewModel.currentTeam.elementAtOrNull(2),
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                )
                CharacterIcon(
                    character =  globalViewModel.currentTeam.elementAtOrNull(3),
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                )
            }
        }

        MenuCard("Rotation") {

        }

        MenuCard("Rotation DPS") {
            Column() {

                MenuCard(globalViewModel.currentcharacter.name) {
                    Text("50000")
                }

                if(globalViewModel.currentTeam.elementAtOrNull(1) != null) {
                    MenuCard(globalViewModel.currentTeam.elementAt(1)!!.name) {
                        Text("50000")
                    }
                }

                if(globalViewModel.currentTeam.elementAtOrNull(2) != null) {
                    MenuCard(globalViewModel.currentTeam.elementAt(2)!!.name) {
                        Text("50000")
                    }
                }

                if(globalViewModel.currentTeam.elementAtOrNull(3) != null) {
                    MenuCard(globalViewModel.currentTeam.elementAt(3)!!.name) {
                        Text("50000")
                    }
                }

            }
        }
    }
}