package com.github.junfeng52.rotationdpsforgi.dpscalc.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.junfeng52.rotationdpsforgi.dpscalc.ui.theme.Palette

private val Round = RoundedCornerShape(14.dp)

@Composable
fun Panel(p: Palette, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) = Column(
    modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(p.card)
        .border(1.dp, p.accent.copy(alpha = .12f), RoundedCornerShape(20.dp)).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp), content = content
)

@Composable
fun SectionHeader(p: Palette, n: Int, title: String, action: String? = null, onAction: () -> Unit = {}) =
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(26.dp).clip(RoundedCornerShape(13.dp)).background(p.field), Alignment.Center) {
            Text("$n", color = p.accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(10.dp))
        Text(title, color = p.text, fontSize = 16.sp, modifier = Modifier.weight(1f))
        if (action != null) Text(action, color = p.accent, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable(onClick = onAction))
    }

@Composable
fun Pill(p: Palette, text: String, modifier: Modifier = Modifier) = Text(
    text, color = p.accent, fontSize = 11.sp, modifier = modifier.clip(RoundedCornerShape(10.dp))
        .background(p.field).padding(horizontal = 10.dp, vertical = 4.dp)
)

@Composable
private fun FieldBox(p: Palette, label: String, highlight: Boolean, modifier: Modifier, content: @Composable () -> Unit) =
    Column(
        modifier.clip(Round).background(p.field.copy(alpha = .6f))
            .border(1.dp, if (highlight) p.accent else p.accent.copy(alpha = .1f), Round)
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Text(label.uppercase(), color = p.muted, fontSize = 10.sp, letterSpacing = .5.sp)
        Spacer(Modifier.height(4.dp)); content()
    }

@Composable
fun NumberField(p: Palette, label: String, value: String, suffix: String, highlight: Boolean,
                onChange: (String) -> Unit, modifier: Modifier = Modifier) =
    FieldBox(p, label, highlight, modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(value, onChange, singleLine = true, modifier = Modifier.weight(1f),
                textStyle = TextStyle(color = p.text, fontSize = 18.sp),
                cursorBrush = SolidColor(p.accent),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
            if (suffix.isNotEmpty()) Text(suffix, color = p.muted, fontSize = 12.sp)
        }
    }

@Composable
fun DropdownBox(p: Palette, label: String, value: String, options: List<String>, badge: String? = null,
                highlight: Boolean = false, onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    var open by remember { mutableStateOf(false) }
    Box(modifier) {
        FieldBox(p, label, highlight, Modifier.fillMaxWidth().clickable { open = true }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(value, color = p.text, fontSize = 17.sp, modifier = Modifier.weight(1f))
                if (badge != null) Pill(p, badge)
                Text(" ▾", color = p.muted)
            }
        }
        DropdownMenu(open, { open = false }) {
            options.forEachIndexed { i, o -> DropdownMenuItem(text = { Text(o) }, onClick = { open = false; onSelect(i) }) }
        }
    }
}
