package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Noelle : Character(
    name = "Noelle",
    gender = Gender.Female,
    element = ElementType.Geo,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.noelle,
    splashArtId = R.drawable.splash_noelle
)
