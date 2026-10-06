package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.StatType

class Stats {
    val stats: MutableMap<StatType, Float> = mutableMapOf()
    var hp = 0.0F
    var hpPer: Float = 0.0F

    var atk: Float = 0.0F
    var atqPer: Float = 0.0F

    var def: Float = 0.0F
    var defPer: Float = 0.0F

    var critRate: Float = 0.0F
    var critDMG: Float = 0.0F

    var
}