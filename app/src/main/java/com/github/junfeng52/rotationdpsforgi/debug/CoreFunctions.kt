package com.github.junfeng52.rotationdpsforgi.debug

import android.util.Log
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.model.CurrentCharacter
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.model.characters.Durin

@Composable
fun ChangeElementsBar(currentCharacter: CurrentCharacter) {
    Row(
        modifier = Modifier
            .horizontalScroll(state = rememberScrollState())
    ) {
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
}

@Composable
fun ChangeCharacterBar(currentCharacter: CurrentCharacter) {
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
}