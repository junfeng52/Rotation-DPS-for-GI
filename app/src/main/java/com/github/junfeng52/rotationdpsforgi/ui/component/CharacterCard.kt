package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether

@Preview
@Composable
fun CharacterCardPreview() {
    CharacterCard(Aether())
}

@Composable
fun CharacterCard(character: Character) {
    Card(

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(character.imageId),
                contentDescription = character.name
            )
            Text(
                text = character.name
            )
        }

    }
}