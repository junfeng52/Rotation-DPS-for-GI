package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Flins : Character(
    name = "Flins",
    gender = Gender.Male,
    element = ElementType.Electro,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.flins,
    splashArtId = R.drawable.splash_flins
)
