package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.attribute.ElementType
import com.github.junfeng52.rotationdpsforgi.attribute.Gender
import com.github.junfeng52.rotationdpsforgi.attribute.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

class Aether: Character(
    name = "Aether",
    gender = Gender.Male,
    element = ElementType.Anemo,
    weaponType = WeaponType.Sword,
    ) {

}