package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Vesna : Character(
    name = "Vesna",
    gender = Gender.Female,
    element = ElementType.Anemo,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.vesna,
    splashArtId = R.drawable.splash_vesna
)
