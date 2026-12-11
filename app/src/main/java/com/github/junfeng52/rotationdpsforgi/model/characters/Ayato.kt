package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Ayato : Character(
    name = "Ayato",
    gender = Gender.Male,
    element = ElementType.Hydro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.ayato,
    splashArtId = R.drawable.splash_ayato
)
