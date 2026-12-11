package com.github.junfeng52.rotationdpsforgi.model

import androidx.annotation.DrawableRes
import com.github.junfeng52.rotationdpsforgi.R
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType

/**
 * Imagen de cada pieza de artefacto según su conjunto (carpeta res-art-image).
 * Las claves son los nombres de los conjuntos de artifact_sets.json. Los conjuntos «Prayers…» solo tienen tiara.
 */
object ArtifactSetImages {
    private class Pieces(
        @DrawableRes val flower: Int? = null,
        @DrawableRes val plume: Int? = null,
        @DrawableRes val sands: Int? = null,
        @DrawableRes val goblet: Int? = null,
        @DrawableRes val circlet: Int? = null
    ) {
        fun of(slot: ArtifactType): Int? = when (slot) {
            ArtifactType.Flower -> flower
            ArtifactType.Feather -> plume
            ArtifactType.Timepiece -> sands
            ArtifactType.Goblet -> goblet
            ArtifactType.Headgear -> circlet
        }

        /** Imagen representativa del conjunto (la primera pieza que exista). */
        val any: Int? get() = flower ?: plume ?: sands ?: goblet ?: circlet
    }

    private val sets: Map<String, Pieces> = mapOf(
        "Adventurer" to Pieces(
            flower = R.drawable.artifact_adventurer_flower,
            plume = R.drawable.artifact_adventurer_plume,
            sands = R.drawable.artifact_adventurer_sands,
            goblet = R.drawable.artifact_adventurer_goblet,
            circlet = R.drawable.artifact_adventurer_circlet
        ),
        "Lucky Dog" to Pieces(
            flower = R.drawable.artifact_lucky_dog_flower,
            plume = R.drawable.artifact_lucky_dog_plume,
            sands = R.drawable.artifact_lucky_dog_sands,
            goblet = R.drawable.artifact_lucky_dog_goblet,
            circlet = R.drawable.artifact_lucky_dog_circlet
        ),
        "Traveling Doctor" to Pieces(
            flower = R.drawable.artifact_traveling_doctor_flower,
            plume = R.drawable.artifact_traveling_doctor_plume,
            sands = R.drawable.artifact_traveling_doctor_sands,
            goblet = R.drawable.artifact_traveling_doctor_goblet,
            circlet = R.drawable.artifact_traveling_doctor_circlet
        ),
        "Resolution of Sojourner" to Pieces(
            flower = R.drawable.artifact_resolution_of_sojourner_flower,
            plume = R.drawable.artifact_resolution_of_sojourner_plume,
            sands = R.drawable.artifact_resolution_of_sojourner_sands,
            goblet = R.drawable.artifact_resolution_of_sojourner_goblet,
            circlet = R.drawable.artifact_resolution_of_sojourner_circlet
        ),
        "Tiny Miracle" to Pieces(
            flower = R.drawable.artifact_tiny_miracle_flower,
            plume = R.drawable.artifact_tiny_miracle_plume,
            sands = R.drawable.artifact_tiny_miracle_sands,
            goblet = R.drawable.artifact_tiny_miracle_goblet,
            circlet = R.drawable.artifact_tiny_miracle_circlet
        ),
        "Berserker" to Pieces(
            flower = R.drawable.artifact_berserker_flower,
            plume = R.drawable.artifact_berserker_plume,
            sands = R.drawable.artifact_berserker_sands,
            goblet = R.drawable.artifact_berserker_goblet,
            circlet = R.drawable.artifact_berserker_circlet
        ),
        "Instructor" to Pieces(
            flower = R.drawable.artifact_instructor_flower,
            plume = R.drawable.artifact_instructor_plume,
            sands = R.drawable.artifact_instructor_sands,
            goblet = R.drawable.artifact_instructor_goblet,
            circlet = R.drawable.artifact_instructor_circlet
        ),
        "The Exile" to Pieces(
            flower = R.drawable.artifact_the_exile_flower,
            plume = R.drawable.artifact_the_exile_plume,
            sands = R.drawable.artifact_the_exile_sands,
            goblet = R.drawable.artifact_the_exile_goblet,
            circlet = R.drawable.artifact_the_exile_circlet
        ),
        "Defender's Will" to Pieces(
            flower = R.drawable.artifact_defenders_will_flower,
            plume = R.drawable.artifact_defenders_will_plume,
            sands = R.drawable.artifact_defenders_will_sands,
            goblet = R.drawable.artifact_defenders_will_goblet,
            circlet = R.drawable.artifact_defenders_will_circlet
        ),
        "Brave Heart" to Pieces(
            flower = R.drawable.artifact_brave_heart_flower,
            plume = R.drawable.artifact_brave_heart_plume,
            sands = R.drawable.artifact_brave_heart_sands,
            goblet = R.drawable.artifact_brave_heart_goblet,
            circlet = R.drawable.artifact_brave_heart_circlet
        ),
        "Martial Artist" to Pieces(
            flower = R.drawable.artifact_martial_artist_flower,
            plume = R.drawable.artifact_martial_artist_plume,
            sands = R.drawable.artifact_martial_artist_sands,
            goblet = R.drawable.artifact_martial_artist_goblet,
            circlet = R.drawable.artifact_martial_artist_circlet
        ),
        "Gambler" to Pieces(
            flower = R.drawable.artifact_gambler_flower,
            plume = R.drawable.artifact_gambler_plume,
            sands = R.drawable.artifact_gambler_sands,
            goblet = R.drawable.artifact_gambler_goblet,
            circlet = R.drawable.artifact_gambler_circlet
        ),
        "Scholar" to Pieces(
            flower = R.drawable.artifact_scholar_flower,
            plume = R.drawable.artifact_scholar_plume,
            sands = R.drawable.artifact_scholar_sands,
            goblet = R.drawable.artifact_scholar_goblet,
            circlet = R.drawable.artifact_scholar_circlet
        ),
        "Prayers for Illumination" to Pieces(
            circlet = R.drawable.artifact_prayers_for_illumination_circlet
        ),
        "Prayers for Destiny" to Pieces(
            circlet = R.drawable.artifact_prayers_for_destiny_circlet
        ),
        "Prayers for Wisdom" to Pieces(
            circlet = R.drawable.artifact_prayers_for_wisdom_circlet
        ),
        "Prayers to Springtime" to Pieces(
            circlet = R.drawable.artifact_prayers_to_springtime_circlet
        ),
        "Blizzard Strayer" to Pieces(
            flower = R.drawable.artifact_blizzard_strayer_flower,
            plume = R.drawable.artifact_blizzard_strayer_plume,
            sands = R.drawable.artifact_blizzard_strayer_sands,
            goblet = R.drawable.artifact_blizzard_strayer_goblet,
            circlet = R.drawable.artifact_blizzard_strayer_circlet
        ),
        "Thundersoother" to Pieces(
            flower = R.drawable.artifact_thundersoother_flower,
            plume = R.drawable.artifact_thundersoother_plume,
            sands = R.drawable.artifact_thundersoother_sands,
            goblet = R.drawable.artifact_thundersoother_goblet,
            circlet = R.drawable.artifact_thundersoother_circlet
        ),
        "Lavawalker" to Pieces(
            flower = R.drawable.artifact_lavawalker_flower,
            plume = R.drawable.artifact_lavawalker_plume,
            sands = R.drawable.artifact_lavawalker_sands,
            goblet = R.drawable.artifact_lavawalker_goblet,
            circlet = R.drawable.artifact_lavawalker_circlet
        ),
        "Maiden Beloved" to Pieces(
            flower = R.drawable.artifact_maiden_beloved_flower,
            plume = R.drawable.artifact_maiden_beloved_plume,
            sands = R.drawable.artifact_maiden_beloved_sands,
            goblet = R.drawable.artifact_maiden_beloved_goblet,
            circlet = R.drawable.artifact_maiden_beloved_circlet
        ),
        "Gladiator's Finale" to Pieces(
            flower = R.drawable.artifact_gladiators_finale_flower,
            plume = R.drawable.artifact_gladiators_finale_plume,
            sands = R.drawable.artifact_gladiators_finale_sands,
            goblet = R.drawable.artifact_gladiators_finale_goblet,
            circlet = R.drawable.artifact_gladiators_finale_circlet
        ),
        "Viridescent Venerer" to Pieces(
            flower = R.drawable.artifact_viridescent_venerer_flower,
            plume = R.drawable.artifact_viridescent_venerer_plume,
            sands = R.drawable.artifact_viridescent_venerer_sands,
            goblet = R.drawable.artifact_viridescent_venerer_goblet,
            circlet = R.drawable.artifact_viridescent_venerer_circlet
        ),
        "Wanderer's Troupe" to Pieces(
            flower = R.drawable.artifact_wanderers_troupe_flower,
            plume = R.drawable.artifact_wanderers_troupe_plume,
            sands = R.drawable.artifact_wanderers_troupe_sands,
            goblet = R.drawable.artifact_wanderers_troupe_goblet,
            circlet = R.drawable.artifact_wanderers_troupe_circlet
        ),
        "Thundering Fury" to Pieces(
            flower = R.drawable.artifact_thundering_fury_flower,
            plume = R.drawable.artifact_thundering_fury_plume,
            sands = R.drawable.artifact_thundering_fury_sands,
            goblet = R.drawable.artifact_thundering_fury_goblet,
            circlet = R.drawable.artifact_thundering_fury_circlet
        ),
        "Crimson Witch of Flames" to Pieces(
            flower = R.drawable.artifact_crimson_witch_of_flames_flower,
            plume = R.drawable.artifact_crimson_witch_of_flames_plume,
            sands = R.drawable.artifact_crimson_witch_of_flames_sands,
            goblet = R.drawable.artifact_crimson_witch_of_flames_goblet,
            circlet = R.drawable.artifact_crimson_witch_of_flames_circlet
        ),
        "Noblesse Oblige" to Pieces(
            flower = R.drawable.artifact_noblesse_oblige_flower,
            plume = R.drawable.artifact_noblesse_oblige_plume,
            sands = R.drawable.artifact_noblesse_oblige_sands,
            goblet = R.drawable.artifact_noblesse_oblige_goblet,
            circlet = R.drawable.artifact_noblesse_oblige_circlet
        ),
        "Bloodstained Chivalry" to Pieces(
            flower = R.drawable.artifact_bloodstained_chivalry_flower,
            plume = R.drawable.artifact_bloodstained_chivalry_plume,
            sands = R.drawable.artifact_bloodstained_chivalry_sands,
            goblet = R.drawable.artifact_bloodstained_chivalry_goblet,
            circlet = R.drawable.artifact_bloodstained_chivalry_circlet
        ),
        "Archaic Petra" to Pieces(
            flower = R.drawable.artifact_archaic_petra_flower,
            plume = R.drawable.artifact_archaic_petra_plume,
            sands = R.drawable.artifact_archaic_petra_sands,
            goblet = R.drawable.artifact_archaic_petra_goblet,
            circlet = R.drawable.artifact_archaic_petra_circlet
        ),
        "Retracing Bolide" to Pieces(
            flower = R.drawable.artifact_retracing_bolide_flower,
            plume = R.drawable.artifact_retracing_bolide_plume,
            sands = R.drawable.artifact_retracing_bolide_sands,
            goblet = R.drawable.artifact_retracing_bolide_goblet,
            circlet = R.drawable.artifact_retracing_bolide_circlet
        ),
        "Heart of Depth" to Pieces(
            flower = R.drawable.artifact_heart_of_depth_flower,
            plume = R.drawable.artifact_heart_of_depth_plume,
            sands = R.drawable.artifact_heart_of_depth_sands,
            goblet = R.drawable.artifact_heart_of_depth_goblet,
            circlet = R.drawable.artifact_heart_of_depth_circlet
        ),
        "Tenacity of the Millelith" to Pieces(
            flower = R.drawable.artifact_tenacity_of_the_millelith_flower,
            plume = R.drawable.artifact_tenacity_of_the_millelith_plume,
            sands = R.drawable.artifact_tenacity_of_the_millelith_sands,
            goblet = R.drawable.artifact_tenacity_of_the_millelith_goblet,
            circlet = R.drawable.artifact_tenacity_of_the_millelith_circlet
        ),
        "Pale Flame" to Pieces(
            flower = R.drawable.artifact_pale_flame_flower,
            plume = R.drawable.artifact_pale_flame_plume,
            sands = R.drawable.artifact_pale_flame_sands,
            goblet = R.drawable.artifact_pale_flame_goblet,
            circlet = R.drawable.artifact_pale_flame_circlet
        ),
        "Shimenawa's Reminiscence" to Pieces(
            flower = R.drawable.artifact_shimenawas_reminiscence_flower,
            plume = R.drawable.artifact_shimenawas_reminiscence_plume,
            sands = R.drawable.artifact_shimenawas_reminiscence_sands,
            goblet = R.drawable.artifact_shimenawas_reminiscence_goblet,
            circlet = R.drawable.artifact_shimenawas_reminiscence_circlet
        ),
        "Emblem of Severed Fate" to Pieces(
            flower = R.drawable.artifact_emblem_of_severed_fate_flower,
            plume = R.drawable.artifact_emblem_of_severed_fate_plume,
            sands = R.drawable.artifact_emblem_of_severed_fate_sands,
            goblet = R.drawable.artifact_emblem_of_severed_fate_goblet,
            circlet = R.drawable.artifact_emblem_of_severed_fate_circlet
        ),
        "Husk of Opulent Dreams" to Pieces(
            flower = R.drawable.artifact_husk_of_opulent_dreams_flower,
            plume = R.drawable.artifact_husk_of_opulent_dreams_plume,
            sands = R.drawable.artifact_husk_of_opulent_dreams_sands,
            goblet = R.drawable.artifact_husk_of_opulent_dreams_goblet,
            circlet = R.drawable.artifact_husk_of_opulent_dreams_circlet
        ),
        "Ocean-Hued Clam" to Pieces(
            flower = R.drawable.artifact_ocean_hued_clam_flower,
            plume = R.drawable.artifact_ocean_hued_clam_plume,
            sands = R.drawable.artifact_ocean_hued_clam_sands,
            goblet = R.drawable.artifact_ocean_hued_clam_goblet,
            circlet = R.drawable.artifact_ocean_hued_clam_circlet
        ),
        "Vermillion Hereafter" to Pieces(
            flower = R.drawable.artifact_vermillion_hereafter_flower,
            plume = R.drawable.artifact_vermillion_hereafter_plume,
            sands = R.drawable.artifact_vermillion_hereafter_sands,
            goblet = R.drawable.artifact_vermillion_hereafter_goblet,
            circlet = R.drawable.artifact_vermillion_hereafter_circlet
        ),
        "Echoes of an Offering" to Pieces(
            flower = R.drawable.artifact_echoes_of_an_offering_flower,
            plume = R.drawable.artifact_echoes_of_an_offering_plume,
            sands = R.drawable.artifact_echoes_of_an_offering_sands,
            goblet = R.drawable.artifact_echoes_of_an_offering_goblet,
            circlet = R.drawable.artifact_echoes_of_an_offering_circlet
        ),
        "Deepwood Memories" to Pieces(
            flower = R.drawable.artifact_deepwood_memories_flower,
            plume = R.drawable.artifact_deepwood_memories_plume,
            sands = R.drawable.artifact_deepwood_memories_sands,
            goblet = R.drawable.artifact_deepwood_memories_goblet,
            circlet = R.drawable.artifact_deepwood_memories_circlet
        ),
        "Gilded Dreams" to Pieces(
            flower = R.drawable.artifact_gilded_dreams_flower,
            plume = R.drawable.artifact_gilded_dreams_plume,
            sands = R.drawable.artifact_gilded_dreams_sands,
            goblet = R.drawable.artifact_gilded_dreams_goblet,
            circlet = R.drawable.artifact_gilded_dreams_circlet
        ),
        "Desert Pavilion Chronicle" to Pieces(
            flower = R.drawable.artifact_desert_pavilion_chronicle_flower,
            plume = R.drawable.artifact_desert_pavilion_chronicle_plume,
            sands = R.drawable.artifact_desert_pavilion_chronicle_sands,
            goblet = R.drawable.artifact_desert_pavilion_chronicle_goblet,
            circlet = R.drawable.artifact_desert_pavilion_chronicle_circlet
        ),
        "Flower of Paradise Lost" to Pieces(
            flower = R.drawable.artifact_flower_of_paradise_lost_flower,
            plume = R.drawable.artifact_flower_of_paradise_lost_plume,
            sands = R.drawable.artifact_flower_of_paradise_lost_sands,
            goblet = R.drawable.artifact_flower_of_paradise_lost_goblet,
            circlet = R.drawable.artifact_flower_of_paradise_lost_circlet
        ),
        "Nymph's Dream" to Pieces(
            flower = R.drawable.artifact_nymphs_dream_flower,
            plume = R.drawable.artifact_nymphs_dream_plume,
            sands = R.drawable.artifact_nymphs_dream_sands,
            goblet = R.drawable.artifact_nymphs_dream_goblet,
            circlet = R.drawable.artifact_nymphs_dream_circlet
        ),
        "Vourukasha's Glow" to Pieces(
            flower = R.drawable.artifact_vourukashas_glow_flower,
            plume = R.drawable.artifact_vourukashas_glow_plume,
            sands = R.drawable.artifact_vourukashas_glow_sands,
            goblet = R.drawable.artifact_vourukashas_glow_goblet,
            circlet = R.drawable.artifact_vourukashas_glow_circlet
        ),
        "Marechaussee Hunter" to Pieces(
            flower = R.drawable.artifact_marechaussee_hunter_flower,
            plume = R.drawable.artifact_marechaussee_hunter_plume,
            sands = R.drawable.artifact_marechaussee_hunter_sands,
            goblet = R.drawable.artifact_marechaussee_hunter_goblet,
            circlet = R.drawable.artifact_marechaussee_hunter_circlet
        ),
        "Golden Troupe" to Pieces(
            flower = R.drawable.artifact_golden_troupe_flower,
            plume = R.drawable.artifact_golden_troupe_plume,
            sands = R.drawable.artifact_golden_troupe_sands,
            goblet = R.drawable.artifact_golden_troupe_goblet,
            circlet = R.drawable.artifact_golden_troupe_circlet
        ),
        "Song of Days Past" to Pieces(
            flower = R.drawable.artifact_song_of_days_past_flower,
            plume = R.drawable.artifact_song_of_days_past_plume,
            sands = R.drawable.artifact_song_of_days_past_sands,
            goblet = R.drawable.artifact_song_of_days_past_goblet,
            circlet = R.drawable.artifact_song_of_days_past_circlet
        ),
        "Nighttime Whispers in the Echoing Woods" to Pieces(
            flower = R.drawable.artifact_nighttime_whispers_in_the_echoing_woods_flower,
            plume = R.drawable.artifact_nighttime_whispers_in_the_echoing_woods_plume,
            sands = R.drawable.artifact_nighttime_whispers_in_the_echoing_woods_sands,
            goblet = R.drawable.artifact_nighttime_whispers_in_the_echoing_woods_goblet,
            circlet = R.drawable.artifact_nighttime_whispers_in_the_echoing_woods_circlet
        ),
        "Fragment of Harmonic Whimsy" to Pieces(
            flower = R.drawable.artifact_fragment_of_harmonic_whimsy_flower,
            plume = R.drawable.artifact_fragment_of_harmonic_whimsy_plume,
            sands = R.drawable.artifact_fragment_of_harmonic_whimsy_sands,
            goblet = R.drawable.artifact_fragment_of_harmonic_whimsy_goblet,
            circlet = R.drawable.artifact_fragment_of_harmonic_whimsy_circlet
        ),
        "Unfinished Reverie" to Pieces(
            flower = R.drawable.artifact_unfinished_reverie_flower,
            plume = R.drawable.artifact_unfinished_reverie_plume,
            sands = R.drawable.artifact_unfinished_reverie_sands,
            goblet = R.drawable.artifact_unfinished_reverie_goblet,
            circlet = R.drawable.artifact_unfinished_reverie_circlet
        ),
        "Scroll of the Hero of Cinder City" to Pieces(
            flower = R.drawable.artifact_scroll_of_the_hero_of_cinder_city_flower,
            plume = R.drawable.artifact_scroll_of_the_hero_of_cinder_city_plume,
            sands = R.drawable.artifact_scroll_of_the_hero_of_cinder_city_sands,
            goblet = R.drawable.artifact_scroll_of_the_hero_of_cinder_city_goblet,
            circlet = R.drawable.artifact_scroll_of_the_hero_of_cinder_city_circlet
        ),
        "Obsidian Codex" to Pieces(
            flower = R.drawable.artifact_obsidian_codex_flower,
            plume = R.drawable.artifact_obsidian_codex_plume,
            sands = R.drawable.artifact_obsidian_codex_sands,
            goblet = R.drawable.artifact_obsidian_codex_goblet,
            circlet = R.drawable.artifact_obsidian_codex_circlet
        ),
        "Long Night's Oath" to Pieces(
            flower = R.drawable.artifact_long_nights_oath_flower,
            plume = R.drawable.artifact_long_nights_oath_plume,
            sands = R.drawable.artifact_long_nights_oath_sands,
            goblet = R.drawable.artifact_long_nights_oath_goblet,
            circlet = R.drawable.artifact_long_nights_oath_circlet
        ),
        "Finale of the Deep Galleries" to Pieces(
            flower = R.drawable.artifact_finale_of_the_deep_galleries_flower,
            plume = R.drawable.artifact_finale_of_the_deep_galleries_plume,
            sands = R.drawable.artifact_finale_of_the_deep_galleries_sands,
            goblet = R.drawable.artifact_finale_of_the_deep_galleries_goblet,
            circlet = R.drawable.artifact_finale_of_the_deep_galleries_circlet
        ),
        "Night of the Sky's Unveiling" to Pieces(
            flower = R.drawable.artifact_night_of_the_skys_unveiling_flower,
            plume = R.drawable.artifact_night_of_the_skys_unveiling_plume,
            sands = R.drawable.artifact_night_of_the_skys_unveiling_sands,
            goblet = R.drawable.artifact_night_of_the_skys_unveiling_goblet,
            circlet = R.drawable.artifact_night_of_the_skys_unveiling_circlet
        ),
        "Silken Moon's Serenade" to Pieces(
            flower = R.drawable.artifact_silken_moons_serenade_flower,
            plume = R.drawable.artifact_silken_moons_serenade_plume,
            sands = R.drawable.artifact_silken_moons_serenade_sands,
            goblet = R.drawable.artifact_silken_moons_serenade_goblet,
            circlet = R.drawable.artifact_silken_moons_serenade_circlet
        ),
        "Aubade of Morningstar and Moon" to Pieces(
            flower = R.drawable.artifact_aubade_of_morningstar_and_moon_flower,
            plume = R.drawable.artifact_aubade_of_morningstar_and_moon_plume,
            sands = R.drawable.artifact_aubade_of_morningstar_and_moon_sands,
            goblet = R.drawable.artifact_aubade_of_morningstar_and_moon_goblet,
            circlet = R.drawable.artifact_aubade_of_morningstar_and_moon_circlet
        ),
        "A Day Carved From Rising Winds" to Pieces(
            flower = R.drawable.artifact_aday_carved_from_rising_winds_flower,
            plume = R.drawable.artifact_aday_carved_from_rising_winds_plume,
            sands = R.drawable.artifact_aday_carved_from_rising_winds_sands,
            goblet = R.drawable.artifact_aday_carved_from_rising_winds_goblet,
            circlet = R.drawable.artifact_aday_carved_from_rising_winds_circlet
        ),
        "Celestial Gift" to Pieces(
            flower = R.drawable.artifact_celestial_gift_flower,
            plume = R.drawable.artifact_celestial_gift_plume,
            sands = R.drawable.artifact_celestial_gift_sands,
            goblet = R.drawable.artifact_celestial_gift_goblet,
            circlet = R.drawable.artifact_celestial_gift_circlet
        ),
        "Disenchantment in Deep Shadow" to Pieces(
            flower = R.drawable.artifact_disenchantment_in_deep_shadow_flower,
            plume = R.drawable.artifact_disenchantment_in_deep_shadow_plume,
            sands = R.drawable.artifact_disenchantment_in_deep_shadow_sands,
            goblet = R.drawable.artifact_disenchantment_in_deep_shadow_goblet,
            circlet = R.drawable.artifact_disenchantment_in_deep_shadow_circlet
        ),
        "Scarlet Proof" to Pieces(
            flower = R.drawable.artifact_scarlet_proof_flower,
            plume = R.drawable.artifact_scarlet_proof_plume,
            sands = R.drawable.artifact_scarlet_proof_sands,
            goblet = R.drawable.artifact_scarlet_proof_goblet,
            circlet = R.drawable.artifact_scarlet_proof_circlet
        ),
        "Heart of the Furnace" to Pieces(
            flower = R.drawable.artifact_heart_of_the_furnace_flower,
            plume = R.drawable.artifact_heart_of_the_furnace_plume,
            sands = R.drawable.artifact_heart_of_the_furnace_sands,
            goblet = R.drawable.artifact_heart_of_the_furnace_goblet,
            circlet = R.drawable.artifact_heart_of_the_furnace_circlet
        )
    )

    /** Imagen de la pieza [slot] del conjunto [set], o null si el conjunto no tiene esa pieza. */
    @DrawableRes
    fun of(set: String, slot: ArtifactType): Int? = sets[set]?.of(slot)

    /** Imagen representativa del conjunto, o null si no se conoce. */
    @DrawableRes
    fun icon(set: String): Int? = sets[set]?.any
}
