package com.github.junfeng52.rotationdpsforgi.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController
import com.github.junfeng52.rotationdpsforgi.chat.ChatController
import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether
import com.github.junfeng52.rotationdpsforgi.model.characters.Aino
import com.github.junfeng52.rotationdpsforgi.model.characters.Albedo
import com.github.junfeng52.rotationdpsforgi.model.characters.Alhaitham
import com.github.junfeng52.rotationdpsforgi.model.characters.Aloy
import com.github.junfeng52.rotationdpsforgi.model.characters.Alyosha
import com.github.junfeng52.rotationdpsforgi.model.characters.Amber
import com.github.junfeng52.rotationdpsforgi.model.characters.Arlecchino
import com.github.junfeng52.rotationdpsforgi.model.characters.Ayaka
import com.github.junfeng52.rotationdpsforgi.model.characters.Ayato
import com.github.junfeng52.rotationdpsforgi.model.characters.Baizhu
import com.github.junfeng52.rotationdpsforgi.model.characters.Barbara
import com.github.junfeng52.rotationdpsforgi.model.characters.Beidou
import com.github.junfeng52.rotationdpsforgi.model.characters.Bennett
import com.github.junfeng52.rotationdpsforgi.model.characters.Candace
import com.github.junfeng52.rotationdpsforgi.model.characters.Charlotte
import com.github.junfeng52.rotationdpsforgi.model.characters.Chasca
import com.github.junfeng52.rotationdpsforgi.model.characters.Chevreuse
import com.github.junfeng52.rotationdpsforgi.model.characters.Chiori
import com.github.junfeng52.rotationdpsforgi.model.characters.Chongyun
import com.github.junfeng52.rotationdpsforgi.model.characters.Citlali
import com.github.junfeng52.rotationdpsforgi.model.characters.Clorinde
import com.github.junfeng52.rotationdpsforgi.model.characters.Collei
import com.github.junfeng52.rotationdpsforgi.model.characters.Columbina
import com.github.junfeng52.rotationdpsforgi.model.characters.Cyno
import com.github.junfeng52.rotationdpsforgi.model.characters.Dahlia
import com.github.junfeng52.rotationdpsforgi.model.characters.Dehya
import com.github.junfeng52.rotationdpsforgi.model.characters.Diluc
import com.github.junfeng52.rotationdpsforgi.model.characters.Diona
import com.github.junfeng52.rotationdpsforgi.model.characters.Dori
import com.github.junfeng52.rotationdpsforgi.model.characters.Durin
import com.github.junfeng52.rotationdpsforgi.model.characters.Emilie
import com.github.junfeng52.rotationdpsforgi.model.characters.Escoffier
import com.github.junfeng52.rotationdpsforgi.model.characters.Eula
import com.github.junfeng52.rotationdpsforgi.model.characters.Faruzan
import com.github.junfeng52.rotationdpsforgi.model.characters.Fischl
import com.github.junfeng52.rotationdpsforgi.model.characters.Flins
import com.github.junfeng52.rotationdpsforgi.model.characters.Freminet
import com.github.junfeng52.rotationdpsforgi.model.characters.Furina
import com.github.junfeng52.rotationdpsforgi.model.characters.Gaming
import com.github.junfeng52.rotationdpsforgi.model.characters.Ganyu
import com.github.junfeng52.rotationdpsforgi.model.characters.Gorou
import com.github.junfeng52.rotationdpsforgi.model.characters.Heizou
import com.github.junfeng52.rotationdpsforgi.model.characters.Hutao
import com.github.junfeng52.rotationdpsforgi.model.characters.Iansan
import com.github.junfeng52.rotationdpsforgi.model.characters.Ifa
import com.github.junfeng52.rotationdpsforgi.model.characters.Illuga
import com.github.junfeng52.rotationdpsforgi.model.characters.Ineffa
import com.github.junfeng52.rotationdpsforgi.model.characters.Itto
import com.github.junfeng52.rotationdpsforgi.model.characters.Jahoda
import com.github.junfeng52.rotationdpsforgi.model.characters.Jean
import com.github.junfeng52.rotationdpsforgi.model.characters.Kachina
import com.github.junfeng52.rotationdpsforgi.model.characters.Kaeya
import com.github.junfeng52.rotationdpsforgi.model.characters.Kaveh
import com.github.junfeng52.rotationdpsforgi.model.characters.Kazuha
import com.github.junfeng52.rotationdpsforgi.model.characters.Keqing
import com.github.junfeng52.rotationdpsforgi.model.characters.Kinich
import com.github.junfeng52.rotationdpsforgi.model.characters.Kirara
import com.github.junfeng52.rotationdpsforgi.model.characters.Klee
import com.github.junfeng52.rotationdpsforgi.model.characters.Kokomi
import com.github.junfeng52.rotationdpsforgi.model.characters.Kuki
import com.github.junfeng52.rotationdpsforgi.model.characters.Lanyan
import com.github.junfeng52.rotationdpsforgi.model.characters.Lauma
import com.github.junfeng52.rotationdpsforgi.model.characters.Layla
import com.github.junfeng52.rotationdpsforgi.model.characters.Linnea
import com.github.junfeng52.rotationdpsforgi.model.characters.Lisa
import com.github.junfeng52.rotationdpsforgi.model.characters.Lohen
import com.github.junfeng52.rotationdpsforgi.model.characters.Lumine
import com.github.junfeng52.rotationdpsforgi.model.characters.Lynette
import com.github.junfeng52.rotationdpsforgi.model.characters.Lyney
import com.github.junfeng52.rotationdpsforgi.model.characters.Mavuika
import com.github.junfeng52.rotationdpsforgi.model.characters.Mika
import com.github.junfeng52.rotationdpsforgi.model.characters.Mona
import com.github.junfeng52.rotationdpsforgi.model.characters.Mualani
import com.github.junfeng52.rotationdpsforgi.model.characters.Nahida
import com.github.junfeng52.rotationdpsforgi.model.characters.Navia
import com.github.junfeng52.rotationdpsforgi.model.characters.Nefer
import com.github.junfeng52.rotationdpsforgi.model.characters.Neuvillette
import com.github.junfeng52.rotationdpsforgi.model.characters.Nicole
import com.github.junfeng52.rotationdpsforgi.model.characters.Nilou
import com.github.junfeng52.rotationdpsforgi.model.characters.Ningguang
import com.github.junfeng52.rotationdpsforgi.model.characters.Noelle
import com.github.junfeng52.rotationdpsforgi.model.characters.Odette
import com.github.junfeng52.rotationdpsforgi.model.characters.Ororon
import com.github.junfeng52.rotationdpsforgi.model.characters.Prune
import com.github.junfeng52.rotationdpsforgi.model.characters.Qiqi
import com.github.junfeng52.rotationdpsforgi.model.characters.Raiden
import com.github.junfeng52.rotationdpsforgi.model.characters.Razor
import com.github.junfeng52.rotationdpsforgi.model.characters.Rosaria
import com.github.junfeng52.rotationdpsforgi.model.characters.Sandrone
import com.github.junfeng52.rotationdpsforgi.model.characters.Sara
import com.github.junfeng52.rotationdpsforgi.model.characters.Sayu
import com.github.junfeng52.rotationdpsforgi.model.characters.Sethos
import com.github.junfeng52.rotationdpsforgi.model.characters.Shenhe
import com.github.junfeng52.rotationdpsforgi.model.characters.Sigewinne
import com.github.junfeng52.rotationdpsforgi.model.characters.Skirk
import com.github.junfeng52.rotationdpsforgi.model.characters.Sucrose
import com.github.junfeng52.rotationdpsforgi.model.characters.Tartaglia
import com.github.junfeng52.rotationdpsforgi.model.characters.Thoma
import com.github.junfeng52.rotationdpsforgi.model.characters.Tighnari
import com.github.junfeng52.rotationdpsforgi.model.characters.Varesa
import com.github.junfeng52.rotationdpsforgi.model.characters.Varka
import com.github.junfeng52.rotationdpsforgi.model.characters.Venti
import com.github.junfeng52.rotationdpsforgi.model.characters.Vesna
import com.github.junfeng52.rotationdpsforgi.model.characters.Vodyanitsa
import com.github.junfeng52.rotationdpsforgi.model.characters.Wanderer
import com.github.junfeng52.rotationdpsforgi.model.characters.Wriothesley
import com.github.junfeng52.rotationdpsforgi.model.characters.Xiangling
import com.github.junfeng52.rotationdpsforgi.model.characters.Xianyun
import com.github.junfeng52.rotationdpsforgi.model.characters.Xiao
import com.github.junfeng52.rotationdpsforgi.model.characters.Xilonen
import com.github.junfeng52.rotationdpsforgi.model.characters.Xingqiu
import com.github.junfeng52.rotationdpsforgi.model.characters.Xinyan
import com.github.junfeng52.rotationdpsforgi.model.characters.Yae
import com.github.junfeng52.rotationdpsforgi.model.characters.Yanfei
import com.github.junfeng52.rotationdpsforgi.model.characters.Yaoyao
import com.github.junfeng52.rotationdpsforgi.model.characters.Yelan
import com.github.junfeng52.rotationdpsforgi.model.characters.Yoimiya
import com.github.junfeng52.rotationdpsforgi.model.characters.Yumemizuki
import com.github.junfeng52.rotationdpsforgi.model.characters.Yunjin
import com.github.junfeng52.rotationdpsforgi.model.characters.Zhongli
import com.github.junfeng52.rotationdpsforgi.model.characters.Zibai


class GlobalViewModel : ViewModel() {
    /** Estado del chatbot de Gemini (lore y generación de equipos). */
    val chat = ChatController()

    override fun onCleared() {
        chat.close()
        super.onCleared()
    }

    val listCharacters = listOf(
//        Aether,
        Aino,
        Albedo,
        Alhaitham,
        Aloy,
        Alyosha,
        Amber,
        Arlecchino,
        Ayaka,
        Ayato,
        Baizhu,
        Barbara,
        Beidou,
        Bennett,
        Candace,
        Charlotte,
        Chasca,
        Chevreuse,
        Chiori,
        Chongyun,
        Citlali,
        Clorinde,
        Collei,
        Columbina,
        Cyno,
        Dahlia,
        Dehya,
        Diluc,
        Diona,
        Dori,
        Durin,
        Emilie,
        Escoffier,
        Eula,
        Faruzan,
        Fischl,
        Flins,
        Freminet,
        Furina,
        Gaming,
        Ganyu,
        Gorou,
        Hutao,
        Iansan,
        Ifa,
        Illuga,
        Ineffa,
        Itto,
        Jahoda,
        Jean,
        Kachina,
        Kaeya,
        Kaveh,
        Kazuha,
        Keqing,
        Kinich,
        Kirara,
        Klee,
        Kokomi,
        Kuki,
        Lanyan,
        Lauma,
        Layla,
        Linnea,
        Lisa,
        Lohen,
//        Lumine,
        Lynette,
        Lyney,
        Mavuika,
        Mika,
        Mona,
        Mualani,
        Nahida,
        Navia,
        Nefer,
        Neuvillette,
        Nicole,
        Nilou,
        Ningguang,
        Noelle,
        Odette,
        Ororon,
        Heizou,
        Prune,
        Qiqi,
        Raiden,
        Razor,
        Rosaria,
        Sandrone,
        Sara,
        Sayu,
        Sethos,
        Shenhe,
        Sigewinne,
        Skirk,
        Sucrose,
        Tartaglia,
        Thoma,
        Tighnari,
        Varesa,
        Varka,
        Venti,
        Vesna,
        Vodyanitsa,
        Wanderer,
        Wriothesley,
        Xiangling,
        Xianyun,
        Xiao,
        Xilonen,
        Xingqiu,
        Xinyan,
        Yae,
        Yanfei,
        Yaoyao,
        Yelan,
        Yoimiya,
        Yumemizuki,
        Yunjin,
        Zhongli,
        Zibai
    )

    fun getCharacterByName(characterName: String): Character? {
        return listCharacters.filter { character -> character.name == characterName }.getOrNull(0)
    }

    var screenName: String by mutableStateOf("")

    var currentCharacter: Character by mutableStateOf(Aether)
    lateinit var navController: NavHostController

    val currentTeam = androidx.compose.runtime.mutableStateListOf<Character?>(null, null, null, null)

    private fun putSlot(slot: Int, character: Character?) {
        if (slot == 0) {
            if (character != null) currentCharacter = character
        } else {
            currentTeam[slot] = character
        }
    }
    fun setCharacterTeam(slot: Int, character: Character?) {
        if (character != null) {
            val other = (0..3).firstOrNull { it != slot && getCharacterTeam(it) == character }
            if (other != null) {
                val previous = getCharacterTeam(slot)
                if (other == 0 && previous == null) return
                putSlot(other, previous)
            }
        } else if (slot == 0) return
        putSlot(slot, character)
    }
    fun teamMembers(): List<Character> = (0..3).mapNotNull { getCharacterTeam(it) }.distinct()

    fun getCharacterTeam(slot: Int): Character? {
        if (slot == 0) {
            return globalConfig.currentCharacter
        } else {
            return globalConfig.currentTeam[slot]
        }
    }
}