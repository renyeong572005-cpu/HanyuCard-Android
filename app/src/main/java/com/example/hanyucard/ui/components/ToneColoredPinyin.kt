package com.example.hanyucard.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hanyucard.util.PinyinTone
import com.example.hanyucard.util.PinyinTones

@Composable
fun ToneColoredPinyin(
    pinyin: String,
    darkTheme: Boolean,
    fontSize: TextUnit = 20.sp,
    showLegend: Boolean = false
) {
    val c1 = if (darkTheme) Color(0xFFF87171) else Color(0xFFDC2626) // Thanh 1: Đỏ
    val c2 = if (darkTheme) Color(0xFF4ADE80) else Color(0xFF15803D) // Thanh 2: Xanh lá
    val c3 = if (darkTheme) Color(0xFF60A5FA) else Color(0xFF1D4ED8) // Thanh 3: Xanh dương
    val c4 = if (darkTheme) Color(0xFFC084FC) else Color(0xFF7E22CE) // Thanh 4: Tím
    val c5 = MaterialTheme.colorScheme.onSurfaceVariant

    val annotated = buildAnnotatedString {
        PinyinTones.parse(pinyin).forEach { seg ->
            val color = when (seg.tone) {
                PinyinTone.TONE_1 -> c1
                PinyinTone.TONE_2 -> c2
                PinyinTone.TONE_3 -> c3
                PinyinTone.TONE_4 -> c4
                PinyinTone.NEUTRAL -> c5
            }
            withStyle(SpanStyle(color = color, fontWeight = FontWeight.SemiBold)) {
                append(seg.text)
            }
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = annotated, fontSize = fontSize)
        if (showLegend) {
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("🔴 1 Đỏ", color = c1, fontSize = 11.sp)
                Text("🟢 2 Lá", color = c2, fontSize = 11.sp)
                Text("🔵 3 Dương", color = c3, fontSize = 11.sp)
                Text("🟣 4 Tím", color = c4, fontSize = 11.sp)
            }
        }
    }
}
