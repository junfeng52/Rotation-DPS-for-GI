
package com.github.junfeng52.rotationdpsforgi.model.characters

import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.Character

class Odette: Character(
    name = "Odette",
    gender = Gender.Male,
    element = ElementType.Pyro,
    weaponType = WeaponType.Sword,
    imageId = R.drawable.odette
) {
}
