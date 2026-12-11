package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Tartaglia : Character(
    name = "Tartaglia",
    gender = Gender.Male,
    element = ElementType.Hydro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.tartaglia,
    splashArtId = R.drawable.splash_tartaglia
)
