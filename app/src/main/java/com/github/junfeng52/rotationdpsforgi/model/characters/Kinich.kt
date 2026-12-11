package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Kinich : Character(
    name = "Kinich",
    gender = Gender.Male,
    element = ElementType.Dendro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.kinich,
    splashArtId = R.drawable.splash_kinich
)
