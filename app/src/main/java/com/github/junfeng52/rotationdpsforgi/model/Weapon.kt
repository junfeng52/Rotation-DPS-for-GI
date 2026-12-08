package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.github.junfeng52.rotationdpsforgi.enumerator.StatType

/** Arma editable: ATQ base y una estadística secundaria opcional. */
open class Weapon(val defaultName: String = "Arma") {
    var name by mutableStateOf(defaultName)
    var baseAtk by mutableFloatStateOf(0f)
    var secondaryType by mutableStateOf<StatType?>(null)
    var secondaryValue by mutableFloatStateOf(0f)

    /** Si no es null, se usan los datos de weapons.json. */
    var catalogName by mutableStateOf<String?>(null)
    var level by mutableStateOf(1)
    var ascension by mutableStateOf(0)
    var refinement by mutableStateOf(1)
}
