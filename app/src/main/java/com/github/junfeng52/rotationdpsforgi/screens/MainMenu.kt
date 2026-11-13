package com.github.junfeng52.rotationdpsforgi.screens

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.model.Character

@Composable
fun MainScreen(character: Character) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.horizontalScroll(state = rememberScrollState()))
        {
            Button(
                onClick = {
                    character.element = ElementType.Pyro
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Pyro")
            }

            Button(
                onClick = {
                    character.element = ElementType.Electro
                    Log.d("", "${character.element}")                }
            ) {
                Text("Electro")
            }

            Button(
                onClick = {
                    character.element = ElementType.Hydro
                    Log.d("", "${character.element}")                }
            ) {
                Text("Hydro")
            }

            Button(
                onClick = {
                    character.element = ElementType.Geo
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Geo")
            }

            Button(
                onClick = {
                    character.element = ElementType.Anemo
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Anemo")
            }

            Button(
                onClick = {
                    character.element = ElementType.Cryo
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Cryo")
            }

            Button(
                onClick = {
                    character.element = ElementType.Dendro
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Dendro")
            }
            Button(
                onClick = {
                    character.element = ElementType.Elementless
                    Log.d("", "${character.element}")
                }
            ) {
                Text("Elementless")
            }
        }

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Row (
                    modifier = Modifier.padding(10.dp).fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(character.imageId),
                        contentDescription = "Hola",
                        modifier = Modifier.weight(1f)
                    )

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Hola")
                    }
                }
            }
        }
    }
}
