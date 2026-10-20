package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

class Aether: Character(
    name = "Aether",
    gender = Gender.Male,
    element = ElementType.Anemo,
    weaponType = WeaponType.Sword,
    ) {

}