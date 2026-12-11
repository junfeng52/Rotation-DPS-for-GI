package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Jahoda : Character(
    name = "Jahoda",
    gender = Gender.Female,
    element = ElementType.Anemo,
    weaponType = WeaponType.Bow,
    imageId = R.drawable.jahoda,
    splashArtId = R.drawable.splash_jahoda
)
