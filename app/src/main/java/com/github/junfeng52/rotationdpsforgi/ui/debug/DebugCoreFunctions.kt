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
                currentCharacter.currentcharacter.element = ElementType.Pyro
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Pyro")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Electro
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Electro")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Hydro
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Hydro")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Geo
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Geo")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Anemo
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Anemo")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Cryo
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Cryo")
        }

        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Dendro
                Log.d("", "${currentCharacter.currentcharacter.element}")
            }
        ) {
            Text("Dendro")
        }
        Button(
            onClick = {
                currentCharacter.currentcharacter.element = ElementType.Elementless
                Log.d("", "${currentCharacter.currentcharacter.element}")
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
                    globalViewModel.currentcharacter = character
                }
            ) {
                Text(character.name)
            }
        }
    }
}