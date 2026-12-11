package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Emilie : Character(
    name = "Emilie",
    gender = Gender.Female,
    element = ElementType.Dendro,
    weaponType = WeaponType.Polearm,
    imageId = R.drawable.emilie,
    splashArtId = R.drawable.splash_emilie
)
