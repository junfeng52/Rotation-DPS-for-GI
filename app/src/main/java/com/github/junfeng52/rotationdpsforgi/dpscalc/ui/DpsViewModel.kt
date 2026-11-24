package com.github.junfeng52.rotationdpsforgi.dpscalc.ui

import androidx.lifecycle.ViewModel
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.CharacterProfile
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.CombatStats
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.DpsCalculator
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.DpsResult
import com.github.junfeng52.rotationdpsforgi.dpscalc.data.Characters
import kotlinx.coroutines.flow.*

enum class Field(val suffix: String = "") {
    ATK, CRIT_RATE("%"), CRIT_DMG("%"), ELEM_BONUS("%"), TALENT,
    ENEMY_RES("%"), ENEMY_LEVEL, ENEMY_DEF
}

data class UiState(
    val character: CharacterProfile,
    val level: String = "90",
    val constellation: Int = 2,
    val refinement: Int = 1,
    val fields: Map<Field, String>,
    val rotationIndex: Int = 0,
    val result: DpsResult? = null
) {
    val rotation get() = character.rotations[rotationIndex]
    companion object {
        fun of(c: CharacterProfile) = UiState(character = c, fields = c.defaults.toFields())
    }
}

private fun fmt(d: Double) = if (d % 1.0 == 0.0) d.toLong().toString() else d.toString().replace('.', ',')

fun CombatStats.toFields() = mapOf(
    Field.ATK to fmt(atk), Field.CRIT_RATE to fmt(critRate), Field.CRIT_DMG to fmt(critDmg),
    Field.ELEM_BONUS to fmt(elementBonus), Field.TALENT to talentLevel.toString(),
    Field.ENEMY_RES to fmt(enemyRes), Field.ENEMY_LEVEL to enemyLevel.toString(), Field.ENEMY_DEF to fmt(enemyDef)
)

class DpsViewModel : ViewModel() {
    private val _state = MutableStateFlow(UiState.of(Characters.all.first()))
    val state = _state.asStateFlow()

    fun selectCharacter(c: CharacterProfile) { _state.value = UiState.of(c) }
    fun setLevel(v: String) = _state.update { it.copy(level = v.filter(Char::isDigit).take(2), result = null) }
    fun setConstellation(v: Int) = _state.update { it.copy(constellation = v, result = null) }
    fun setRefinement(v: Int) = _state.update { it.copy(refinement = v, result = null) }
    fun setField(f: Field, v: String) =
        _state.update { it.copy(fields = it.fields + (f to v.filter { ch -> ch.isDigit() || ch == ',' || ch == '.' }), result = null) }
    fun setRotation(i: Int) = _state.update { it.copy(rotationIndex = i, result = null) }

    /** "Importar": carga la build de ejemplo del personaje. */
    fun importStats() = _state.update { it.copy(fields = it.character.defaults.toFields(), result = null) }

    fun calculate() = _state.update { s ->
        fun num(f: Field) = s.fields[f]?.replace(',', '.')?.toDoubleOrNull() ?: 0.0
        val stats = CombatStats(
            num(Field.ATK), num(Field.CRIT_RATE), num(Field.CRIT_DMG), num(Field.ELEM_BONUS),
            num(Field.TALENT).toInt().coerceIn(1, 15), num(Field.ENEMY_RES),
            num(Field.ENEMY_LEVEL).toInt(), num(Field.ENEMY_DEF)
        )
        val lvl = (s.level.toIntOrNull() ?: 90).coerceIn(1, 90)
        s.copy(result = DpsCalculator.calculate(s.character, stats, s.rotation, lvl))
    }
}
