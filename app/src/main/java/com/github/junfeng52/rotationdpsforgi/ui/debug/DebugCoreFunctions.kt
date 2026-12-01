package com.github.junfeng52.rotationdpsforgi.ui.debug

import android.util.Log
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.material3.Text
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel


@Composable
fun ChangeElementsBar(currentCharacter: GlobalViewModel) {
    Row(
        modifier = Modifier
            .horizontalScroll(state = rememberScrollState())
    ) {
        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Pyro
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Pyro")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Electro
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Electro")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Hydro
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Hydro")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Geo
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Geo")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Anemo
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Anemo")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Cryo
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Cryo")
        }

        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Dendro
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Dendro")
        }
        Button(
            onClick = {
                currentCharacter.currentCharacter.element = ElementType.Elementless
                Log.d("", "${currentCharacter.currentCharacter.element}")
            }
        ) {
            Text("Elementless")
        }
    }
}

@Composable
fun ChangeCharacterBar(globalViewModel: GlobalViewModel) {
    Row(
        modifier = Modifier.horizontalScroll(state = rememberScrollState())
    )
    {
        for (character in GlobalViewModel.listCharacters) {
            Button(
                onClick = {
                    globalViewModel.currentCharacter = character
                }
            ) {
                Text(character.name)
            }
        }
    }
}