package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Varka : Character(
    name = "Varka",
    gender = Gender.Male,
    element = ElementType.Anemo,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.varka,
    splashArtId = R.drawable.splash_varka
)
