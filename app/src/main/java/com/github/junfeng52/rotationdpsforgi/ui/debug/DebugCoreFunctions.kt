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
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.viewmodel.GlobalViewModel


@Composable
fun ChangeElementsBar() {
    Row(
        modifier = Modifier
            .horizontalScroll(state = rememberScrollState())
    ) {
        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Pyro
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Pyro")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Electro
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Electro")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Hydro
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Hydro")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Geo
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Geo")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Anemo
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Anemo")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Cryo
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Cryo")
        }

        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Dendro
                Log.d("", "${globalConfig.currentCharacter.element}")
            }
        ) {
            Text("Dendro")
        }
        Button(
            onClick = {
                globalConfig.currentCharacter.element = ElementType.Elementless
                Log.d("", "${globalConfig.currentCharacter.element}")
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
        for (character in globalConfig.listCharacters) {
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