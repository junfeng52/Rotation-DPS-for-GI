package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Lanyan : Character(
    name = "Lanyan",
    gender = Gender.Female,
    element = ElementType.Anemo,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.lanyan,
    splashArtId = R.drawable.splash_lanyan
)
