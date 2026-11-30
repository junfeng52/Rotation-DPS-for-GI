package com.github.junfeng52.rotationdpsforgi.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.Text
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

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth(),
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        ) {
            Surface(
                modifier = Modifier
                    .padding(start = 15.dp, top = 5.dp, end = 15.dp, bottom = 15.dp),
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ){
                    Text(
                        text = "Personaje",
                        fontWeight = FontWeight.Bold
                    )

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
                                painter = painterResource(globalViewModel.character.imageId),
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
                                text = globalViewModel.character.name,
                                fontSize = 40.sp
                            )

                            Text(
                                text = "Nivel: ${globalViewModel.character.level}"
                            )

//                        BotonDesplegable(
//                            opciones = listOf("1/20", "20/20", "20/40", "40/40", "40/50", "50/50", "50/60", "60/60", "60/70", "70/70", "70/80", "80/80", "80/90", "90/90"),
//                        )

                            Text(
                                text = "Ascension ${globalViewModel.character.ascension}"
                            )

                            Text(
                                text = "Constelacion: ${globalViewModel.character.constelacion}"
                            )
                        }
                    }
                }
            }
        }
        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(10.dp))
        ) {
            Column(
                modifier = Modifier.padding(15.dp),
            ) {
                Text("Team")
                Surface(
                    modifier = Modifier
                        .padding(15.dp)
                ) {
                    Text("Hola")
                }
            }
        }
    }
}