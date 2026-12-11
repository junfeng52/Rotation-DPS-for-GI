package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Lumine : Character(
    name = "Lumine",
    gender = Gender.Female,
    element = ElementType.Elementless,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.lumine,
    splashArtId = R.drawable.splash_lumine
)
