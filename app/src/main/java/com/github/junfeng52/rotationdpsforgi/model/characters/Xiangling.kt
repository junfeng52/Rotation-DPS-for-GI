package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Xiangling : Character(
    name = "Xiangling",
    gender = Gender.Female,
    element = ElementType.Pyro,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.xiangling,
    splashArtId = R.drawable.splash_xiangling
)
