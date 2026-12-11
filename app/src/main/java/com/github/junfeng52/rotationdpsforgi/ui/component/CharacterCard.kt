package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aino

@Preview
@Composable
fun CharacterCardPreview() {
    CharacterCard(Aino)
}

@Composable
fun CharacterCard(character: Character, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardColors(
            character.element.backgroundColor,
            Color.White,
            character.element.backgroundColor,
            Color.White
        ),
        border = BorderStroke(2.dp, character.element.primaryColor),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(character.imageId),
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .aspectRatio((7.0/9.0).toFloat())
                    .fillMaxWidth()
            )
            Text(
                text = character.name
            )
        }

    }
}