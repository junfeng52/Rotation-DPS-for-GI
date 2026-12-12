package com.github.junfeng52.rotationdpsforgi.chat

import org.json.JSONObject

/** Un miembro tal como lo propone Gemini (sin validar contra el catálogo de la app). */
class ProposedMember(
    val character: String,
    val weaponKey: String,
    val refinement: Int,
    val role: String,
    val reason: String
)

class TeamProposal(val title: String, val summary: String, val members: List<ProposedMember>) {
    companion object {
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
                    refinement = o.optString("refinement").trim().toDoubleOrNull()?.toInt() ?: 0,
                    role = o.optString("role").trim(),
                    reason = o.optString("reason").trim()
                )
            }
            return TeamProposal(
                title = args.optString("team_name").trim().ifEmpty { "Equipo propuesto" },
                summary = args.optString("summary").trim(),
                members = members
            )
        }
    }
}
