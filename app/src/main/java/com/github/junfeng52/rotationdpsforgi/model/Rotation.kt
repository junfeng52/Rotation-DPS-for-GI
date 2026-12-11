package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.github.junfeng52.rotationdpsforgi.enumerator.ElementType

enum class ScalingStat(val label: String) { Atk("ATQ"), Hp("PV"), Def("DEF"), EM("Maestría") }

enum class HitKind(val label: String) {
    All("Todos"), Normal("Normal"), Charged("Cargado"), Plunge("Descendente"),
    Skill("Habilidad"), Burst("Definitiva"), Other("Otro")
}

/** Grupo de nivel de talento al que pertenece cada tipo de golpe. */
val HitKind.talentGroup: HitKind
    get() = when (this) {
        HitKind.Skill -> HitKind.Skill
        HitKind.Burst -> HitKind.Burst
        else -> HitKind.Normal
    }

enum class Reaction(val label: String, val multiplier: Float) {
    None("Sin reacción", 1f),
    Amplify15("Amplificada ×1,5", 1.5f),
    Amplify2("Amplificada ×2", 2f)
}

/** Un golpe de la rotación. [multiplier] está en %, [count] son las repeticiones. */
class RotationHit(
    name: String = "Nuevo golpe",
    multiplier: Float = 100f,
    scaling: ScalingStat = ScalingStat.Atk,
    element: ElementType = ElementType.Elementless,
    reaction: Reaction = Reaction.None,
    count: Float = 1f,
    flat: Float = 0f,
    kind: HitKind = HitKind.Other,
    ref: String? = null,
    owner: String = ""
) {
    var name by mutableStateOf(name)
    var multiplier by mutableFloatStateOf(multiplier)
    var scaling by mutableStateOf(scaling)
    var element by mutableStateOf(element)
    var reaction by mutableStateOf(reaction)
    var count by mutableFloatStateOf(count)
    var flat by mutableFloatStateOf(flat)
    var kind by mutableStateOf(kind)

    /** "Talento||Golpe": si no es null, el multiplicador sale de los datos del talento. */
    var ref by mutableStateOf(ref)

    /** Personaje que realiza el golpe (vacío = el principal). */
    var owner by mutableStateOf(owner)
}

/** Mejoras que el equipo aporta a un personaje (todo en % salvo [atkFlat]). */
class Buffs {
    var atkPct by mutableFloatStateOf(0f)
    var atkFlat by mutableFloatStateOf(0f)
    var dmgBonus by mutableFloatStateOf(0f)
    var critRate by mutableFloatStateOf(0f)
    var critDmg by mutableFloatStateOf(0f)
    var reactionBonus by mutableFloatStateOf(0f)
    var defReduction by mutableFloatStateOf(0f)
    var resShred by mutableFloatStateOf(0f)

    fun isDefault() = atkPct == 0f && atkFlat == 0f && dmgBonus == 0f && critRate == 0f &&
        critDmg == 0f && reactionBonus == 0f && defReduction == 0f && resShred == 0f
}

/** Copia inmutable de un golpe, para guardar rotaciones. */
data class HitSnapshot(
    val name: String, val multiplier: Float, val scaling: ScalingStat, val element: ElementType,
    val reaction: Reaction, val count: Float, val flat: Float, val kind: HitKind, val ref: String?,
    val owner: String = ""
)

data class SavedRotation(val name: String, val seconds: Float, val hits: List<HitSnapshot>)

fun RotationHit.snapshot() = HitSnapshot(name, multiplier, scaling, element, reaction, count, flat, kind, ref, owner)
fun HitSnapshot.toHit() = RotationHit(name, multiplier, scaling, element, reaction, count, flat, kind, ref, owner)

object EnemyConfig {
    var level by mutableFloatStateOf(90f)
    var res by mutableFloatStateOf(10f)
}
