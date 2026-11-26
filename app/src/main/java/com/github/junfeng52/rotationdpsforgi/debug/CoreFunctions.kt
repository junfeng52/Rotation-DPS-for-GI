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
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.GlobalViewModel
import com.github.junfeng52.rotationdpsforgi.model.characters.*


fun getAllCharactersClass(): List<Character> {
    return listOf(
        Aether(),
        Aino(),
        Albedo(),
        Alhaitham(),
        Aloy(),
        Alyosha(),
        Amber(),
        Arlecchino(),
        Ayaka(),
        Ayato(),
        Baizhu(),
        Barbara(),
        Beidou(),
        Bennett(),
        Candace(),
        Charlotte(),
        Chasca(),
        Chevreuse(),
        Chiori(),
        Chongyun(),
        Citlali(),
        Clorinde(),
        Collei(),
        Columbina(),
        Cyno(),
        Dahlia(),
        Dehya(),
        Diluc(),
        Diona(),
        Dori(),
        Durin(),
        Emilie(),
        Escoffier(),
        Eula(),
        Faruzan(),
        Fischl(),
        Flins(),
        Freminet(),
        Furina(),
        Gaming(),
        Ganyu(),
        Gorou(),
        Hutao(),
        Iansan(),
        Ifa(),
        Illuga(),
        Ineffa(),
        Itto(),
        Jahoda(),
        Jean(),
        Kachina(),
        Kaeya(),
        Kaveh(),
        Kazuha(),
        Keqing(),
        Kinich(),
        Kirara(),
        Klee(),
        Kokomi(),
        Kuki(),
        Lanyan(),
        Lauma(),
        Layla(),
        Linnea(),
        Lisa(),
        Lohen(),
        Lumine(),
        Lynette(),
        Lyney(),
        Mavuika(),
        Mika(),
        Mona(),
        Mualani(),
        Nahida(),
        Navia(),
        Nefer(),
        Neuvillette(),
        Nicole(),
        Nilou(),
        Ningguang(),
        Noelle(),
        Odette(),
        Ororon(),
        Heizou(),
        Prune(),
        Qiqi(),
        Raiden(),
        Razor(),
        Rosaria(),
        Sandrone(),
        Sara(),
        Sayu(),
        Sethos(),
        Shenhe(),
        Sigewinne(),
        Skirk(),
        Sucrose(),
        Tartaglia(),
        Thoma(),
        Tighnari(),
        Varesa(),
        Varka(),
        Venti(),
        Vesna(),
        Vodyanitsa(),
        Wanderer(),
        Wriothesley(),
        Xiangling(),
        Xianyun(),
        Xiao(),
        Xilonen(),
        Xingqiu(),
        Xinyan(),
        Yae(),
        Yanfei(),
        Yaoyao(),
        Yelan(),
        Yoimiya(),
        Yumemizuki(),
        Yunjin(),
        Zhongli(),
        Zibai()
    )
}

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
        modifier = Modifier.horizontalScroll(state = rememberScrollState())
    )
    {
        for (character in getAllCharactersClass()) {
            Button(
                onClick = {
                    globalViewModel.character = character
                }
            ) {
                Text(character.name)
            }
        }
    }
}