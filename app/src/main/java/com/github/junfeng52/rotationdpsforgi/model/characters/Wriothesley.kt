package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Wriothesley : Character(
    name = "Wriothesley",
    gender = Gender.Male,
    element = ElementType.Cryo,
    weaponType = WeaponType.Catalyst,
    imageId = R.drawable.wriothesley,
    splashArtId = R.drawable.splash_wriothesley
)
