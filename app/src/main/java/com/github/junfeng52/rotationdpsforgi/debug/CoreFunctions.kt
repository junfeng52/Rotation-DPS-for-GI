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
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.model.characters.Durin

@Composable
fun ChangeElementsBar(currentCharacter: GlobalViewModel) {
    Row(
        modifier = Modifier
            .horizontalScroll(state = rememberScrollState())
    ) {
        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Pyro
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Pyro")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Electro
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Electro")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Hydro
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Hydro")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Geo
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Geo")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Anemo
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Anemo")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Cryo
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Cryo")
        }

        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Dendro
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Dendro")
        }
        Button(
            onClick = {
                currentCharacter.character.element = ElementType.Elementless
                Log.d("", "${currentCharacter.character.element}")
            }
        ) {
            Text("Elementless")
        }
    }
}

@Composable
fun ChangeCharacterBar(globalViewModel: GlobalViewModel) {
    Row(
        modifier = Modifier.horizontalScroll(state = rememberScrollState()))
    {
        Button(
            onClick = {
                globalViewModel.character = Aether()
                Log.d("Character", "$globalViewModel.name")
            }
        ) {
            Text("Aether")
        }
        Button(
            onClick = {
                globalViewModel.character = Durin()
                Log.d("Character", "$globalViewModel.name")
            }
        ) {
            Text("Durin")
        }
    }
}