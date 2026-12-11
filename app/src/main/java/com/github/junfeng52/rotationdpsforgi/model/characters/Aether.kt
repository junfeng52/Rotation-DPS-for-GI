package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Aether : Character(
    name = "Aether",
    gender = Gender.Male,
    element = ElementType.Elementless,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.aether,
    splashArtId = R.drawable.splash_aether
)
