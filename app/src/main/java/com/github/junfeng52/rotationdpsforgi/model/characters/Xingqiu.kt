package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Xingqiu : Character(
    name = "Xingqiu",
    gender = Gender.Male,
    element = ElementType.Hydro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.xingqiu,
    splashArtId = R.drawable.splash_xingqiu
)
