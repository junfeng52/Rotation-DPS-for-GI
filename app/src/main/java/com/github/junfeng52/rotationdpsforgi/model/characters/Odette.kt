package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Odette : Character(
    name = "Odette",
    gender = Gender.Female,
    element = ElementType.Cryo,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.odette,
    splashArtId = R.drawable.splash_odette
)
