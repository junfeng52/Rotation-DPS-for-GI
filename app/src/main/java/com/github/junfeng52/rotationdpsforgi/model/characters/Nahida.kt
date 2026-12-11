package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Nahida : Character(
    name = "Nahida",
    gender = Gender.Female,
    element = ElementType.Dendro,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.nahida,
    splashArtId = R.drawable.splash_nahida
)
