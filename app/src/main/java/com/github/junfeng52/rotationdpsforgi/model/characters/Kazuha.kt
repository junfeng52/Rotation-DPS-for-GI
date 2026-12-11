package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Kazuha : Character(
    name = "Kazuha",
    gender = Gender.Male,
    element = ElementType.Anemo,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.kazuha,
    splashArtId = R.drawable.splash_kazuha
)
