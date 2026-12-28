package com.github.junfeng52.rotationdpsforgi.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.github.junfeng52.rotationdpsforgi.model.Character
import com.github.junfeng52.rotationdpsforgi.model.CharacterNames
import com.github.junfeng52.rotationdpsforgi.model.HitKind

/**
 * Recurso de un icono del personaje en res-char-icon: «<clave>_skill_1» (habilidad), «<clave>_ult» (definitiva),
 * «<clave>_const_0»…«_const_5» (constelaciones) o «<clave>_passive_N». Devuelve 0 si ese icono no existe
 * (por ejemplo, el Viajero).
 */
@Composable
fun rememberCharIcon(character: Character?, ownerName: String, icon: String): Int {
    val ctx = LocalContext.current
    val key = character?.iconKey ?: CharacterNames.iconKey(ownerName)
    return remember(key, icon) { ctx.resources.getIdentifier("${key}_$icon", "drawable", ctx.packageName) }
}

/** Icono de un talento: ataque normal (icono del tipo de arma), habilidad o definitiva (iconos del personaje). */
@Composable
fun TalentIcon(character: Character, kind: HitKind, size: Dp, ring: Color = character.element.secondaryColor, modifier: Modifier = Modifier) {
    val skill = rememberCharIcon(character, character.name, "skill_1")
    val ult = rememberCharIcon(character, character.name, "ult")
    val res = when (kind) {
        HitKind.Skill -> skill
        HitKind.Burst -> ult
        else -> 0
    }
    val painter = when {
        res != 0 -> res
        kind == HitKind.Normal || kind == HitKind.Charged || kind == HitKind.Plunge -> character.weaponType.iconId
        else -> character.imageId
    }
    Image(
        painter = painterResource(painter), contentDescription = null,
        modifier = modifier.size(size).clip(CircleShape).border(2.dp, ring, CircleShape).padding(if (res == 0 && painter == character.weaponType.iconId) size * 0.14f else 0.dp),
        contentScale = if (res == 0 && painter == character.imageId) ContentScale.Crop else ContentScale.Fit
    )
}

/**
 * Las 6 constelaciones del personaje con sus iconos: las desbloqueadas a todo color y el resto atenuadas.
 * Con [onToggle] se pueden tocar (se recibe el nº de constelación, 1 a 6). No dibuja nada si el personaje no tiene iconos.
 */
@Composable
fun ConstellationRow(character: Character, size: Dp = 34.dp, onToggle: ((Int) -> Unit)? = null) {
    val ids = (0..5).map { rememberCharIcon(character, character.name, "const_$it") }
    if (ids.all { it == 0 }) return
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        ids.forEachIndexed { i, id ->
            if (id == 0) return@forEachIndexed
            val unlocked = i < character.constelacion
            Image(
                painter = painterResource(id), contentDescription = "C${i + 1}",
                modifier = Modifier.size(size).alpha(if (unlocked) 1f else 0.3f)
                    .let { m -> if (onToggle != null) m.clickable { onToggle(i + 1) } else m }
            )
        }
    }
}
