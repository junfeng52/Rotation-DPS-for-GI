package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Sigewinne : Character(
    name = "Sigewinne",
    gender = Gender.Female,
    element = ElementType.Hydro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.sigewinne,
    splashArtId = R.drawable.splash_sigewinne
)
