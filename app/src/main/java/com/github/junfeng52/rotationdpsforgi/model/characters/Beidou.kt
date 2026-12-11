package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Beidou : Character(
    name = "Beidou",
    gender = Gender.Female,
    element = ElementType.Electro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.beidou,
    splashArtId = R.drawable.splash_beidou
)
