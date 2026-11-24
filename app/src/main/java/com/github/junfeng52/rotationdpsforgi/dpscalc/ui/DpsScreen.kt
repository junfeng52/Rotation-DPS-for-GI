package com.github.junfeng52.rotationdpsforgi.dpscalc.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.DpsCalculator
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.DpsResult
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Element
import com.github.junfeng52.rotationdpsforgi.dpscalc.domain.Step
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components.DropdownBox
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components.NumberField
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components.Panel
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components.Pill
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components.SectionHeader
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.theme.Palette
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.theme.paletteFor
import com.github.junfeng52.rotationdpsforgi.dpscalc.data.Characters
import java.text.NumberFormat
import java.util.Locale

private val ES = Locale("es", "ES")
private fun int(d: Double) = NumberFormat.getIntegerInstance(ES).format(d)
private fun kilo(d: Double) = String.format(ES, "%.1fK", d / 1000)
private fun secs(d: Double) = String.format(ES, "%.1f s", d)

@Composable
fun DpsScreen(vm: DpsViewModel = viewModel(), paddingValues: PaddingValues) {
    val s by vm.state.collectAsStateWithLifecycle()
    val p = paletteFor(s.character.element)
    val c = s.character
    MaterialTheme(colorScheme = darkColorScheme(primary = p.accent, surface = p.card, background = p.bg)) {
        Column(
            Modifier.fillMaxSize().background(p.bg).statusBarsPadding().navigationBarsPadding()
                .imePadding().verticalScroll(rememberScrollState()).padding(paddingValues).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Cabecera
            Panel(p) {
                Text("● ${c.element.label.uppercase()} · 5★", color = p.accent, fontSize = 11.sp)
                Text(c.name, color = p.text, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(c.role, color = p.muted, fontSize = 13.sp)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Pill(p, "Nv. ${s.level}"); Pill(p, "C${s.constellation}")
                    Text(
                        "Cambiar",
                        color = p.accent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // 1 Personaje y equipo
            Panel(p) {
                SectionHeader(p, 1, "Personaje y equipo")
                DropdownBox(
                    p, "Personaje", c.name, Characters.all.map { it.name }, "Nv. ${s.level}",
                    onSelect = { vm.selectCharacter(Characters.all[it]) })
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NumberField(p, "Nivel", s.level, "", false, vm::setLevel, Modifier.weight(1f))
                    DropdownBox(
                        p,
                        "Constelación",
                        "C${s.constellation}",
                        (0..6).map { "C$it" },
                        highlight = true,
                        onSelect = vm::setConstellation,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                        .background(p.field.copy(alpha = .6f)).padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("ARMA", color = p.muted, fontSize = 10.sp)
                        Text(
                            c.weapon.name,
                            color = p.text,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Text(
                            "Nv. 90 · ATQ base ${c.weapon.baseAtk}",
                            color = p.accent,
                            fontSize = 12.sp
                        )
                    }
                    DropdownBox(
                        p, "Ref.", "R${s.refinement}", (1..5).map { "R$it" },
                        onSelect = { vm.setRefinement(it + 1) }, modifier = Modifier.width(88.dp)
                    )
                }
            }

            // 2 Estadísticas
            Panel(p) {
                SectionHeader(p, 2, "Estadísticas de combate", "Importar", vm::importStats)
                val labels = mapOf(
                    Field.ATK to "ATQ",
                    Field.CRIT_RATE to "Prob. CRIT",
                    Field.CRIT_DMG to "Daño CRIT",
                    Field.ELEM_BONUS to if (c.element == Element.NONE) "Bono de daño" else "Bono ${c.element.label}",
                    Field.TALENT to "Talento definitivo",
                    Field.ENEMY_RES to "Res. enemiga",
                    Field.ENEMY_LEVEL to "Nivel enemigo",
                    Field.ENEMY_DEF to "Defensa enemiga"
                )
                Field.values().toList().chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        row.forEach { f ->
                            NumberField(
                                p, labels.getValue(f), s.fields[f].orEmpty(), f.suffix,
                                f == Field.CRIT_RATE || f == Field.CRIT_DMG,
                                { vm.setField(f, it) }, Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // 3 Rotación
            Panel(p) {
                SectionHeader(p, 3, "Rotación", "Editar")
                DropdownBox(
                    p, "Rotación seleccionada", s.rotation.name, c.rotations.map { it.name },
                    secs(s.rotation.seconds), onSelect = vm::setRotation
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    s.rotation.steps.forEach { st ->
                        val sel = st == Step.Q
                        Box(
                            Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                                .background(if (sel) p.accent else p.field.copy(alpha = .7f))
                                .padding(vertical = 10.dp),
                            Alignment.Center
                        ) {
                            Text(
                                st.label,
                                color = if (sel) p.bg else p.text,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
                val hits = remember(s.rotation, c) {
                    DpsCalculator.calculate(
                        c,
                        c.defaults,
                        s.rotation,
                        90
                    ).hits
                }
                Text(
                    "$hits impactos · Habilidad activa durante ${c.burstSeconds} s · Energía inicial completa",
                    color = p.muted, fontSize = 12.sp
                )
            }

            Button(onClick = vm::calculate, modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = p.accent, contentColor = p.bg)) {
                Text("✦  CALCULAR DPS", fontWeight = FontWeight.SemiBold)
            }

            s.result?.let { r -> ResultCard(p, r); Breakdown(p, r) }

            Text("Estimación teórica sin reacciones ni buffs externos. La defensa y resistencia enemigas ya están aplicadas al resultado.",
                color = p.muted, fontSize = 12.sp,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(p.card).padding(14.dp))
        }
    }
}

@Composable
private fun ResultCard(p: Palette, r: DpsResult) = Column(
    Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(lerp(p.card, p.accent, .18f)).padding(20.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("DPS ESTIMADO", color = p.muted, fontSize = 12.sp)
        Pill(p, "● PROMEDIO")
    }
    Row(verticalAlignment = Alignment.Bottom) {
        Text(int(r.dps), color = p.accent, fontSize = 44.sp, fontWeight = FontWeight.Light)
        Text(" DPS", color = p.accent, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
    }
    HorizontalDivider(color = p.text.copy(alpha = .1f))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Column { Text("DAÑO TOTAL", color = p.muted, fontSize = 10.sp); Text(int(r.totalDamage), color = p.text, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
        Column(horizontalAlignment = Alignment.End) { Text("DURACIÓN", color = p.muted, fontSize = 10.sp); Text(secs(r.duration), color = p.text, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
    }
}

@Composable
private fun Breakdown(p: Palette, r: DpsResult) = Panel(p) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("Desglose por habilidad", color = p.text, fontWeight = FontWeight.Bold)
        Text("daño total", color = p.muted, fontSize = 12.sp)
    }
    r.breakdown.forEachIndexed { i, d ->
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(d.label, color = p.text, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text(kilo(d.damage), color = p.text, fontWeight = FontWeight.Bold)
                Text(
                    "  ${Math.round(d.share * 100)}%",
                    color = p.muted,
                    fontSize = 12.sp,
                    modifier = Modifier.width(44.dp)
                )
            }
            Box(
                Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp))
                    .background(p.field)
            ) {
                Box(
                    Modifier.fillMaxWidth(d.share.toFloat().coerceIn(0f, 1f)).fillMaxHeight()
                        .background(lerp(p.accent, Color.White, i * .2f))
                )
            }
        }
    }
}
