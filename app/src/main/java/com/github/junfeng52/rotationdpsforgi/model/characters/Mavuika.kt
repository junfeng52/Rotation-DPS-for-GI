package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Mavuika : Character(
    name = "Mavuika",
    gender = Gender.Female,
    element = ElementType.Pyro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.mavuika,
    splashArtId = R.drawable.splash_mavuika
)
