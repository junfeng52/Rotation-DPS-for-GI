package com.github.junfeng52.rotationdpsforgi.chat

import com.github.junfeng52.rotationdpsforgi.globalConfig
import com.github.junfeng52.rotationdpsforgi.model.GameData
import com.github.junfeng52.rotationdpsforgi.model.weapons.WeaponCatalog

/** Convierte los datos reales de la app (personajes, catálogo de armas, equipo actual) en lo que se envía a Gemini. */
object GameSnapshotFactory {
    /** Las armas no cambian en ejecución: se calculan una vez. Se omiten las de 1-2★, que nunca son recomendables. */
    private val weapons: List<WeaponInfo> by lazy {
        WeaponCatalog.all.filter { it.rarity >= 3 }.map { e ->
            WeaponInfo(e.key, e.name, e.type.name, e.rarity, e.create().subStat?.name.orEmpty())
        }
    }

    /** Debe llamarse desde el hilo principal (lee estados de Compose). */
    fun capture(): GameSnapshot {
        val characters = globalConfig.listCharacters.map { c ->
            val data = GameData.character(c.name)
            CharInfo(
                name = c.name,
                element = c.element.name,
                weaponType = c.weaponType.name,
                rarity = data?.rarity ?: 0,
                // El primer talento es el ataque normal; E y Q dan más pistas sobre el kit (útil con personajes nuevos).
                skills = data?.talents?.drop(1)?.map { it.name }?.filter { it.isNotBlank() }.orEmpty()
            )
        }
        val known = characters.map { it.name }.toSet()
        val team = globalConfig.teamMembers().filter { it.name in known }.map { c ->
            val w = c.currentWeapon
            TeamMemberInfo(c.name, w.key, w.name, w.rarity, w.refinement)
        }
        return GameSnapshot(characters, weapons, team)
    }
}
