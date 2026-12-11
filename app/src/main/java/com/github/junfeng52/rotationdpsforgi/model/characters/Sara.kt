package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Sara : Character(
    name = "Sara",
    gender = Gender.Female,
    element = ElementType.Electro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.sara,
    splashArtId = R.drawable.splash_sara
)
