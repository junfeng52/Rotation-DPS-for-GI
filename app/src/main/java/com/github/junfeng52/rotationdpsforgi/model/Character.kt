package com.github.junfeng52.rotationdpsforgi.model

import android.media.Image
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType
import com.github.junfeng52.rotationdpsforgi.enumerator.Gender
import com.github.junfeng52.rotationdpsforgi.enumerator.WeaponType
import com.github.junfeng52.rotationdpsforgi.model.weapons.sword.HojaDesafilada

abstract class Character (
    val name: String,
    val gender: Gender,
    element: ElementType,
    val weaponType: WeaponType,
    val imageId: Int
) {
    var element by mutableStateOf(element)
    var currentWeapon: Weapon by mutableStateOf(
        when(weaponType) {
            WeaponType.Sword -> HojaDesafilada()
            WeaponType.Claymore -> HojaDesafilada()
            WeaponType.Catalyst -> HojaDesafilada()
            WeaponType.Bow -> HojaDesafilada()
            WeaponType.Polearm -> HojaDesafilada()
        }
    )
    val artifacts: Artifacts = Artifacts()

    var level by mutableStateOf(1)
    var ascension by mutableStateOf(1)
    var constelacion by mutableStateOf(0)
}