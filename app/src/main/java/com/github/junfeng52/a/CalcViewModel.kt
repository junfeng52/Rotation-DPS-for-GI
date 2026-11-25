package com.example.genshincalc

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.genshincalc.StatType.*

data class UiState(
    val character: Character = GameData.characters.first(),
    val charLevel: Int = 90,
    val weapon: Weapon = GameData.weapons[1],
    val artifacts: Map<StatType, Double> = GameData.defaultArtifacts,
    val activeBuffs: Set<Buff> = emptySet(),
    val enemyLevel: Int = 90,
    val enemyRes: Double = 10.0,
    val ability: Ability = GameData.characters.first().abilities.first(),
    val multiplier: Double = GameData.characters.first().abilities.first().multiplierPct,
    val secondMultiplier: Double = GameData.characters.first().abilities.first().secondMultiplierPct,
    val flatAdd: Double = 0.0,
    val reaction: Reaction = Reaction.NONE,
    val optimizerRolls: Int = 20
)

class CalcViewModel : ViewModel() {

    var state by mutableStateOf(UiState())
        private set

    fun selectCharacter(c: Character) = selectAbility(c.abilities.first(), c)

    fun selectAbility(a: Ability, c: Character = state.character) {
        state = state.copy(
            character = c, ability = a,
            multiplier = a.multiplierPct, secondMultiplier = a.secondMultiplierPct
        )
    }

    fun update(block: UiState.() -> UiState) { state = state.block() }

    fun setArtifact(stat: StatType, value: Double) {
        state = state.copy(artifacts = state.artifacts + (stat to value))
    }

    fun toggleBuff(b: Buff) {
        state = state.copy(
            activeBuffs = if (b in state.activeBuffs) state.activeBuffs - b else state.activeBuffs + b
        )
    }

    /** Suma de todas las fuentes de stats (base 5/50/100, ascensión, arma, artefactos, buffs, extras). */
    private fun sheet(s: UiState, extra: Map<StatType, Double>): Map<StatType, Double> {
        val m = mutableMapOf(CR to 5.0, CD to 50.0, ER to 100.0)
        fun add(t: StatType, v: Double) { m[t] = (m[t] ?: 0.0) + v }
        add(s.character.ascension.first, s.character.ascension.second)
        add(s.weapon.sub.first, s.weapon.sub.second)
        s.weapon.passive.forEach { add(it.first, it.second) }
        s.artifacts.forEach { add(it.key, it.value) }
        s.activeBuffs.forEach { b -> b.effects.forEach { add(it.first, it.second) } }
        extra.forEach { add(it.key, it.value) }
        return m
    }

    fun compute(extra: Map<StatType, Double> = emptyMap()): DamageResult {
        val s = state
        val base = BaseValues(
            hp = s.character.baseHp,
            atk = s.character.baseAtk + s.weapon.baseAtk,
            def = s.character.baseDef
        )
        val stats = DamageCalculator.resolve(base, sheet(s, extra))
        return DamageCalculator.calculate(
            DamageInput(
                stats, s.ability, s.multiplier, s.secondMultiplier, s.flatAdd,
                s.reaction, s.charLevel, s.enemyLevel, s.enemyRes
            )
        )
    }

    fun optimize(): SubstatOptimizer.Plan =
        SubstatOptimizer.optimize(state.optimizerRolls) { compute(it).average }
}
