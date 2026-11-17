package com.github.junfeng52.rotationdpsforgi.screens

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.CurrentCharacter
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.model.characters.Durin
import java.nio.file.WatchEvent

@Composable
fun MainScreen(currentCharacter: CurrentCharacter, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.horizontalScroll(state = rememberScrollState()))
        {
            Button(
                onClick = {
                    currentCharacter.element = ElementType.Pyro
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Pyro")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Electro
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Electro")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Hydro
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Hydro")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Geo
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Geo")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Anemo
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Anemo")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Cryo
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Cryo")
            }

            Button(
                onClick = {
                    currentCharacter.element = ElementType.Dendro
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Dendro")
            }
            Button(
                onClick = {
                    currentCharacter.element = ElementType.Elementless
                    Log.d("", "${currentCharacter.element}")
                }
            ) {
                Text("Elementless")
            }
        }
        Row(
            modifier = Modifier.horizontalScroll(state = rememberScrollState()))
        {
            Button(
                onClick = {
                    currentCharacter.character = Aether()
                    Log.d("Character", "$currentCharacter.name")
                }
            ) {
                Text("Aether")
            }
            Button(
                onClick = {
                    currentCharacter.character = Durin()
                    Log.d("Character", "$currentCharacter.name")
                }
            ) {
                Text("Durin")
            }
        }

        OutlinedCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
        ) {
            Box(
                modifier = Modifier
                    .padding(25.dp)
            ) {
                Row (
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f),
                        contentAlignment = Alignment.Center,
                    ){
                        Image(
                            painter = painterResource(currentCharacter.imageId),
                            contentDescription = "Hola",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(shape = RoundedCornerShape(10.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column(
                        modifier = Modifier.weight(2f)
                    ) {
                        Text(
                            text = currentCharacter.name
                        )

                        Text(
                            text = currentCharacter.level.toString()
                        )

                        Text(
                            text = currentCharacter.ascension.toString()
                        )
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun a() {
    val currentCharacter: Character = Durin()
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
    ) {
        Box(
            modifier = Modifier.background(Color.Blue)
                .padding(10.dp)
        ) {
            Row (
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f),
                    contentAlignment = Alignment.Center,
                ){
                    Image(
                        painter = painterResource(currentCharacter.imageId),
                        contentDescription = "Hola",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(shape = RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.FillWidth
                    )
                }

                Column(
                    modifier = Modifier.weight(2f)
                ) {
                    Text(
                        text = currentCharacter.name
                    )

                    Text(
                        text = currentCharacter.level.toString()
                    )

                    Text(
                        text = currentCharacter.ascension.toString()
                    )
                }
            }
        }
    }
}