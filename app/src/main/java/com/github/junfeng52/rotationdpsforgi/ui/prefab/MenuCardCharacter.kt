package com.github.junfeng52.rotationdpsforgi.ui.prefab

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.characters.NullCharacter
import com.github.junfeng52.rotationdpsforgi.ui.component.MenuCard
import com.github.junfeng52.rotationdpsforgi.ui.screens.CharacterSelection

@Composable
fun MenuCardCharacter(slot: Int) {
    val character = globalConfig.getCharacterTeam(slot)
    var showCharacterSelection by remember { mutableStateOf(false) }
    MenuCard("Personaje") {
        Row(
            modifier = Modifier.fillMaxWidth(),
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
                    painter = painterResource(character?.imageId ?: NullCharacter.imageId),
                    contentDescription = character?.name ?: NullCharacter.name,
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
                    text = character?.name ?: NullCharacter.name,
                    fontSize = 40.sp
                )

                Text(
                    text = "Nivel: ${character?.level ?: NullCharacter.level}"
                )

//                        BotonDesplegable(
//                            opciones = listOf("1/20", "20/20", "20/40", "40/40", "40/50", "50/50", "50/60", "60/60", "60/70", "70/70", "70/80", "80/80", "80/90", "90/90"),
//                        )

                Text(
                    text = "Ascension ${character?.ascension ?: NullCharacter.ascension}"
                )

                Text(
                    text = "Constelacion: ${character?.constelacion ?: NullCharacter.constelacion}"
                )
            }
        }
    }
    if (showCharacterSelection) {
        CharacterSelection(
            onCloseRequest = { showCharacterSelection = false },
            onClick = { character ->
                globalConfig.setCharacterTeam(slot, character)
            }
        )
    }
}