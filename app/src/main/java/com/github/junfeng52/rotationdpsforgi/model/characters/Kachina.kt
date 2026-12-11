package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Kachina : Character(
    name = "Kachina",
    gender = Gender.Female,
    element = ElementType.Geo,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.kachina,
    splashArtId = R.drawable.splash_kachina
)
