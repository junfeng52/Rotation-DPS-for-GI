package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Furina : Character(
    name = "Furina",
    gender = Gender.Female,
    element = ElementType.Hydro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.furina,
    splashArtId = R.drawable.splash_furina
)
