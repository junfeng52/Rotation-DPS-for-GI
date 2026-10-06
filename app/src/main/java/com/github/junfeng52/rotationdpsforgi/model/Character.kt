package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.ArtifactType
import com.github.junfeng52.rotationdpsforgi.attribute.ElementType
import com.github.junfeng52.rotationdpsforgi.attribute.Gender
import com.github.junfeng52.rotationdpsforgi.attribute.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HojaDesafilada

abstract class Character (
    val name: String,
    val gender: Gender,
    val element: ElementType,
    val weaponType: WeaponType,

) {
    var currentWeapon: Weapon = when(weaponType) {
        WeaponType.Sword -> HojaDesafilada()
        WeaponType.Claymore -> TODO()
        WeaponType.Catalyst -> TODO()
        WeaponType.Bow -> TODO()
        WeaponType.Polearm -> TODO()
    }
    val artifacts: Artifacts = Artifacts()
    var level: Int = 1
    var ascension: Int= 1

}