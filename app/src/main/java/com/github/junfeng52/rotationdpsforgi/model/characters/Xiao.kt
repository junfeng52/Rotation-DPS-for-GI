package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Xiao : Character(
    name = "Xiao",
    gender = Gender.Male,
    element = ElementType.Anemo,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.xiao,
    splashArtId = R.drawable.splash_xiao
)
