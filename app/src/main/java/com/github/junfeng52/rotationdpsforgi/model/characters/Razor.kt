package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

object Razor : Character(
    name = "Razor",
    gender = Gender.Male,
    element = ElementType.Electro,
    weaponType = WeaponType.Claymore,
    imageId = R.drawable.razor,
    splashArtId = R.drawable.splash_razor
)
