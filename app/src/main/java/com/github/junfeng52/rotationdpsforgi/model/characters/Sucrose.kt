package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Sucrose : Character(
    name = "Sucrose",
    gender = Gender.Female,
    element = ElementType.Anemo,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.sucrose,
    splashArtId = R.drawable.splash_sucrose
)
