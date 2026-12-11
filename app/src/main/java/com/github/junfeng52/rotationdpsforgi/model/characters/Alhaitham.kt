package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Alhaitham : Character(
    name = "Alhaitham",
    gender = Gender.Male,
    element = ElementType.Dendro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.alhaitham,
    splashArtId = R.drawable.splash_alhaitham
)
