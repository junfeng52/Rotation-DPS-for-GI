package com.junfeng52.raidendpscalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val DarkBackground = Color(0xFF100A1C)
val CardBackground = Color(0xFF1B1229)
val BorderPurple = Color(0xFF7C3AED)
val HighlightPurple = Color(0xFF9333EA)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFF9CA3AF)
val AccentGold = Color(0xFFFBBF24)
val AccentCyan = Color(0xFF22D3EE)

@Composable
fun RaidenDpsCalculatorScreen() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Sección 1: Personaje y equipo
        CharacterAndEquipmentSection()

        // Sección 2: Estadísticas de combate
        CombatStatsSection()

        // Sección 3: Rotación
        RotationSection()

        // Botón principal de calcular
        CalculateDpsButton()

        // Resultado y desglose de daño
        ResultsSection()
    }
}

@Composable
fun HeaderSection() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Calculadora DPS",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            text = "Electro · 5★ | Raiden Shogun | DPS en campo · Emblema del Destino | Nv. 90 C2",
            fontSize = 12.sp,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun CharacterAndEquipmentSection() {
    CardContainer(title = "1  Personaje y equipo") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InputBox(
                label = "PERSONAJE",
                value = "Raiden Shogun",
                subValue = "Nv. 90",
                modifier = Modifier.weight(1.5f)
            )
            InputBox(label = "NIVEL", value = "90", modifier = Modifier.weight(1f))
            InputBox(
                label = "CONSTELACIÓN",
                value = "C2",
                modifier = Modifier.weight(1f),
                borderColor = BorderPurple
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        InputBox(
            label = "ARMA",
            value = "Luz del Segador",
            subValue = "REF. R1\nNv. 90 · ATQ base 608",
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun CombatStatsSection() {
    CardContainer(
        title = "2  Estadísticas de combate",
        actionText = "Importar"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(label = "ATQ", value = "2.180", modifier = Modifier.weight(1f))
                StatChip(label = "PROB. CRIT", value = "67,4 %", modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(
                    label = "DAÑO CRIT",
                    value = "142,5 %",
                    modifier = Modifier.weight(1f),
                    borderColor = BorderPurple
                )
                StatChip(label = "BONO ELECTRO", value = "46,6 %", modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(label = "TALENTO DEFINITIVO", value = "10", modifier = Modifier.weight(1f))
                StatChip(label = "RES. ENEMIGA", value = "10 %", modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(label = "NIVEL ENEMIGO", value = "100", modifier = Modifier.weight(1f))
                StatChip(label = "DEFENSA ENEMIGA", value = "950", modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun RotationSection() {
    CardContainer(
        title = "3  Rotación",
        actionText = "Editar"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF281C3E))
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("ROTACIÓN SELECCIONADA", fontSize = 10.sp, color = TextSecondary)
                        Text(
                            "Nacional de Raiden",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFF4C1D95)
                    ) {
                        Text(
                            "20,8 s",
                            color = TextPrimary,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SkillChip("E", isSelected = false, modifier = Modifier.weight(1f))
                SkillChip("Q", isSelected = true, modifier = Modifier.weight(1f))
                SkillChip("N3C", isSelected = false, modifier = Modifier.weight(1f))
                SkillChip("N3C", isSelected = false, modifier = Modifier.weight(1f))
                SkillChip("N1C", isSelected = false, modifier = Modifier.weight(1f))
            }

            Text(
                text = "18 impactos · Habilidad activa durante 7 s · Energía inicial completa",
                fontSize = 11.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun CalculateDpsButton() {
    Button(
        onClick = { /* Calcular DPS */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color(0xFF7C3AED), Color(0xFFA855F7), Color(0xFF7C3AED))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "CALCULAR DPS",
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ResultsSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text("DPS estimado PROMEDIO", fontSize = 12.sp, color = TextSecondary)
            Text("74.820 DPS", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Daño total: 1.556.256", fontSize = 12.sp, color = TextSecondary)
                Text("Duración: 20,8 s", fontSize = 12.sp, color = TextSecondary)
            }
        }

        HorizontalDivider(color = Color(0xFF2E2440))

        Text(
            "Desglose por habilidad",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        DamageBar(
            name = "Arte secreto: Musou Shinsetsu",
            damage = "980,4K",
            percentage = 0.63f,
            color = HighlightPurple
        )
        DamageBar(
            name = "Ataques coordinados",
            damage = "327,7K",
            percentage = 0.21f,
            color = BorderPurple
        )
        DamageBar(
            name = "Trascendencia: Luz aciaga",
            damage = "157,2K",
            percentage = 0.10f,
            color = AccentGold
        )
        DamageBar(
            name = "Ataques normales",
            damage = "90,9K",
            percentage = 0.06f,
            color = AccentCyan
        )

        Text(
            text = "Estimación teórica sin reacciones ni buffs externos. La defensa y resistencia enemigas ya están aplicadas al resultado.",
            fontSize = 10.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun CardContainer(
    title: String,
    actionText: String? = null,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            actionText?.let {
                Text(it, fontSize = 12.sp, color = AccentGold)
            }
        }
        content()
    }
}

@Composable
fun InputBox(
    label: String,
    value: String,
    subValue: String? = null,
    borderColor: Color = Color.Transparent,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF241A36))
            .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
            .padding(10.dp)
    ) {
        Text(label, fontSize = 9.sp, color = TextSecondary, fontWeight = FontWeight.SemiBold)
        Text(value, fontSize = 14.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
        subValue?.let {
            Text(it, fontSize = 10.sp, color = TextSecondary)
        }
    }
}

@Composable
fun StatChip(
    label: String,
    value: String,
    borderColor: Color = Color.Transparent,
    modifier: Modifier = Modifier
) {
    InputBox(label = label, value = value, borderColor = borderColor, modifier = modifier)
}

@Composable
fun SkillChip(name: String, isSelected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(44.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (isSelected) HighlightPurple else Color(0xFF241A36)),
        contentAlignment = Alignment.Center
    ) {
        Text(name, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
fun DamageBar(name: String, damage: String, percentage: Float, color: Color) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(name, fontSize = 12.sp, color = TextPrimary)
            Text(
                "$damage (${(percentage * 100).toInt()}%)",
                fontSize = 12.sp,
                color = TextSecondary
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color(0xFF281C3E))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(percentage)
                    .background(color)
            )
        }
    }
}