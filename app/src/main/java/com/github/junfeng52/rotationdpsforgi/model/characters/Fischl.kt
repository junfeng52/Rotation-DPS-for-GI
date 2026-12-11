package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Fischl : Character(
    name = "Fischl",
    gender = Gender.Female,
    element = ElementType.Electro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.fischl,
    splashArtId = R.drawable.splash_fischl
)
