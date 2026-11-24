package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.characters.Aether

class CurrentCharacter(): ViewModel() {
    var character: Character by mutableStateOf(Aether())

    val name: String
        get() = character.name

    val gender: Gender
        get() = character.gender
    val imageId: Int
        get() = character.imageId

    val weaponType: WeaponType
        get() = character.weaponType

    var element: ElementType
        get() = character.element
        set(value) {
            character.element = value
        }

    var currentWeapon: Weapon
        get() = character.currentWeapon
        set(value) {
            character.currentWeapon = value
        }

    var level: Int
        get() = character.level
        set(value) {
            character.level = value
        }
    var ascension: Int
        get() = character.ascension
        set(value) {
            character.ascension = value
        }
    var constelacion: Int
        get() = character.constelacion
        set(value) {
            character.constelacion = value
        }
}