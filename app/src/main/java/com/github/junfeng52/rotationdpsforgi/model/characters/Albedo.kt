package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Albedo : Character(
    name = "Albedo",
    gender = Gender.Male,
    element = ElementType.Geo,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.albedo,
    splashArtId = R.drawable.splash_albedo
)
