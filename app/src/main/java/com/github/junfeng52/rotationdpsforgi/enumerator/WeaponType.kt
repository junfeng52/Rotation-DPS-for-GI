package com.github.junfeng52.rotationdpsforgi.enumerator

import androidx.annotation.DrawableRes
import com.github.junfeng52.rotationdpsforgi.R

enum class WeaponType(id: Int, @DrawableRes val iconId: Int) {
    Sword(0, R.drawable.icon_sword),
    Claymore(1, R.drawable.icon_claymore),
    Polearm(2, R.drawable.icon_polearm),
    Catalyst(3, R.drawable.icon_catalyst),
    Bow(4, R.drawable.icon_bow)
}
