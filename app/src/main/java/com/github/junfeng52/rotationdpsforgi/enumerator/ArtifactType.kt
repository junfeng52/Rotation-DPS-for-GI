package com.github.junfeng52.rotationdpsforgi.enumerator

import androidx.annotation.DrawableRes
import com.github.junfeng52.rotationdpsforgi.R

enum class ArtifactType(type: Int, @DrawableRes val iconId: Int) {
    Flower(0, R.drawable.icon_slot_flower),
    Feather(1, R.drawable.icon_slot_plume),
    Timepiece(2, R.drawable.icon_slot_sands),
    Goblet(3, R.drawable.icon_slot_goblet),
    Headgear(4, R.drawable.icon_slot_circlet)
}
