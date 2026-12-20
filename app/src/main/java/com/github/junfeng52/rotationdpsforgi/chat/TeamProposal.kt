package com.github.junfeng52.rotationdpsforgi.chat

import org.json.JSONObject

/** Artefactos propuestos: conjunto(s), atributos principales de reloj/cáliz/tiara y subestadísticas totales. */
class ProposedArtifacts(
    val set: String,
    val secondSet: String,
    val sands: String,
    val goblet: String,
    val circlet: String,
    val subs: List<Pair<String, Float>>
)

/** Un miembro tal como lo propone Gemini (sin validar contra el catálogo de la app). Los niveles a 0 = no indicados. */
class ProposedMember(
    val character: String,
    val weaponKey: String,
    val refinement: Int,
    val role: String,
    val reason: String,
    val normalLevel: Int = 0,
    val skillLevel: Int = 0,
    val burstLevel: Int = 0,
    val weaponLevel: Int = 0,
    val artifacts: ProposedArtifacts? = null
)

/** Un paso de la rotación propuesta: qué personaje usa qué golpe de talento, cuántas veces y con qué reacción. */
class ProposedStep(
    val character: String,
    val kind: String,
    val hit: String,
    val count: Float,
    val reaction: String
)

class TeamProposal(
    val title: String,
    val summary: String,
    val members: List<ProposedMember>,
    val steps: List<ProposedStep> = emptyList(),
    val seconds: Float = 0f
) {
    companion object {
        private fun JSONObject.int(key: String): Int = optString(key).trim().toDoubleOrNull()?.toInt() ?: 0

        /** Lee los argumentos de la función propose_team. Tolera tipos laxos (números como texto, campos ausentes). */
        fun fromArgs(args: JSONObject): TeamProposal {
            val arr = args.optJSONArray("members")
            val members = ArrayList<ProposedMember>()
            if (arr != null) for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val name = o.optString("character").trim()
                if (name.isEmpty()) continue
                members += ProposedMember(
                    character = name,
                    weaponKey = o.optString("weapon_key").trim(),
                    refinement = o.int("refinement"),
                    role = o.optString("role").trim(),
                    reason = o.optString("reason").trim(),
                    normalLevel = o.int("normal_level"),
                    skillLevel = o.int("skill_level"),
                    burstLevel = o.int("burst_level"),
                    weaponLevel = o.int("weapon_level"),
                    artifacts = o.optJSONObject("artifacts")?.let { a ->
                        val subs = ArrayList<Pair<String, Float>>()
                        a.optJSONArray("substats")?.let { arr ->
                            for (j in 0 until arr.length()) {
                                val so = arr.optJSONObject(j) ?: continue
                                val v = so.optString("value").trim().replace(',', '.').toFloatOrNull() ?: continue
                                subs += so.optString("stat").trim() to v
                            }
                        }
                        ProposedArtifacts(
                            set = a.optString("set").trim(), secondSet = a.optString("second_set").trim(),
                            sands = a.optString("sands_main").trim(), goblet = a.optString("goblet_main").trim(),
                            circlet = a.optString("circlet_main").trim(), subs = subs
                        )
                    }
                )
            }
            val rot = args.optJSONArray("rotation")
            val steps = ArrayList<ProposedStep>()
            if (rot != null) for (i in 0 until rot.length()) {
                val o = rot.optJSONObject(i) ?: continue
                val who = o.optString("character").trim()
                if (who.isEmpty()) continue
                steps += ProposedStep(
                    character = who,
                    kind = o.optString("kind").trim(),
                    hit = o.optString("hit").trim(),
                    count = o.optString("count").trim().replace(',', '.').toFloatOrNull() ?: 1f,
                    reaction = o.optString("reaction").trim()
                )
            }
            return TeamProposal(
                title = args.optString("team_name").trim().ifEmpty { "Equipo propuesto" },
                summary = args.optString("summary").trim(),
                members = members,
                steps = steps,
                seconds = args.optString("rotation_seconds").trim().replace(',', '.').toFloatOrNull() ?: 0f
            )
        }
    }
}
