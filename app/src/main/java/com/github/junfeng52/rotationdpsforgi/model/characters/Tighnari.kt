package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Tighnari : Character(
    name = "Tighnari",
    gender = Gender.Male,
    element = ElementType.Dendro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.tighnari,
    splashArtId = R.drawable.splash_tighnari
)
