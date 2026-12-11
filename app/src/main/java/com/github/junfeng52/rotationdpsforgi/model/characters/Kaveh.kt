package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Kaveh : Character(
    name = "Kaveh",
    gender = Gender.Male,
    element = ElementType.Dendro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.kaveh,
    splashArtId = R.drawable.splash_kaveh
)
