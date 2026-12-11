package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Zibai : Character(
    name = "Zibai",
    gender = Gender.Female,
    element = ElementType.Geo,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.zibai,
    splashArtId = R.drawable.splash_zibai
)
