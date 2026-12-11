package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Freminet : Character(
    name = "Freminet",
    gender = Gender.Male,
    element = ElementType.Cryo,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.freminet,
    splashArtId = R.drawable.splash_freminet
)
