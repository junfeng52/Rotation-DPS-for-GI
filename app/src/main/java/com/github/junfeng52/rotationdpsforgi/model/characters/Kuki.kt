package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Kuki : Character(
    name = "Kuki",
    gender = Gender.Female,
    element = ElementType.Electro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.kuki,
    splashArtId = R.drawable.splash_kuki
)
