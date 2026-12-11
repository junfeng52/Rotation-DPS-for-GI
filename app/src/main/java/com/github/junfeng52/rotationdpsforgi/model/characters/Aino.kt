package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Aino : Character(
    name = "Aino",
    gender = Gender.Female,
    element = ElementType.Hydro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.aino,
    splashArtId = R.drawable.splash_aino
)
