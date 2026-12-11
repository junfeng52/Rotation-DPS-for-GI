package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Linnea : Character(
    name = "Linnea",
    gender = Gender.Female,
    element = ElementType.Geo,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.linnea,
    splashArtId = R.drawable.splash_linnea
)
