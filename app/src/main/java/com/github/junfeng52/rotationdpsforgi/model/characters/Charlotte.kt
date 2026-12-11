package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Charlotte : Character(
    name = "Charlotte",
    gender = Gender.Female,
    element = ElementType.Cryo,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.charlotte,
    splashArtId = R.drawable.splash_charlotte
)
