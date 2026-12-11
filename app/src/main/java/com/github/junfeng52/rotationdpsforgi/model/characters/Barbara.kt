package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Barbara : Character(
    name = "Barbara",
    gender = Gender.Female,
    element = ElementType.Hydro,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.barbara,
    splashArtId = R.drawable.splash_barbara
)
