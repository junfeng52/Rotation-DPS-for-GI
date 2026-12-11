package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Lohen : Character(
    name = "Lohen",
    gender = Gender.Male,
    element = ElementType.Cryo,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.lohen,
    splashArtId = R.drawable.splash_lohen
)
