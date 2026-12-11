package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Candace : Character(
    name = "Candace",
    gender = Gender.Female,
    element = ElementType.Hydro,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.candace,
    splashArtId = R.drawable.splash_candace
)
