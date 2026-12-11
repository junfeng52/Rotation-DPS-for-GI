package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Gaming : Character(
    name = "Gaming",
    gender = Gender.Male,
    element = ElementType.Pyro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.gaming,
    splashArtId = R.drawable.splash_gaming
)
