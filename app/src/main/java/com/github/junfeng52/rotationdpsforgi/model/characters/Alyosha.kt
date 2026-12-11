package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Alyosha : Character(
    name = "Alyosha",
    gender = Gender.Male,
    element = ElementType.Electro,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.alyosha,
    splashArtId = R.drawable.splash_alyosha
)
