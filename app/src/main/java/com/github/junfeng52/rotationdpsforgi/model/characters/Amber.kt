package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Amber : Character(
    name = "Amber",
    gender = Gender.Female,
    element = ElementType.Pyro,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.amber,
    splashArtId = R.drawable.splash_amber
)
