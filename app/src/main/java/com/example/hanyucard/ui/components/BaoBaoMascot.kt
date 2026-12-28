package com.example.hanyucard.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.hanyucard.model.MascotMood

@Composable
fun BaoBaoMascot(
    mood: MascotMood,
    message: String? = null,
    size: Dp = 64.dp,
    modifier: Modifier = Modifier
) {
    val haloColor = when (mood) {
        MascotMood.HAPPY -> Color(0xFF1F7A5C).copy(alpha = 0.14f)
        MascotMood.CHEERING -> Color(0xFFC78A1B).copy(alpha = 0.16f)
        MascotMood.SLEEPY -> Color(0xFF6C6058).copy(alpha = 0.12f)
        MascotMood.NEUTRAL -> Color(0xFFC44133).copy(alpha = 0.12f)
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val ink = Color(0xFF2A221F)
            val cream = Color(0xFFFFFDF8)
            val vermilion = Color(0xFFC44133)
            val gold = Color(0xFFE5B04C)

            // Halo
            drawCircle(color = haloColor, radius = w * 0.44f, center = Offset(w * 0.5f, h * 0.54f))

            // Ears
            drawCircle(color = ink, radius = w * 0.13f, center = Offset(w * 0.25f, h * 0.25f))
            drawCircle(color = ink, radius = w * 0.13f, center = Offset(w * 0.75f, h * 0.25f))
            drawCircle(color = Color(0xFF52433D), radius = w * 0.06f, center = Offset(w * 0.25f, h * 0.25f))
            drawCircle(color = Color(0xFF52433D), radius = w * 0.06f, center = Offset(w * 0.75f, h * 0.25f))

            // Cheering headband
            if (mood == MascotMood.CHEERING) {
                val band = Path().apply {
                    moveTo(w * 0.18f, h * 0.37f)
                    quadraticTo(w * 0.5f, h * 0.27f, w * 0.82f, h * 0.37f)
                }
                drawPath(band, color = vermilion, style = Stroke(width = w * 0.06f, cap = StrokeCap.Round))
            }

            // Face
            drawOval(
                color = cream,
                topLeft = Offset(w * 0.16f, h * 0.24f),
                size = Size(w * 0.68f, h * 0.60f)
            )
            drawOval(
                color = ink,
                topLeft = Offset(w * 0.16f, h * 0.24f),
                size = Size(w * 0.68f, h * 0.60f),
                style = Stroke(width = w * 0.022f)
            )

            // Eye patches
            drawOval(color = ink, topLeft = Offset(w * 0.26f, h * 0.42f), size = Size(w * 0.20f, h * 0.17f))
            drawOval(color = ink, topLeft = Offset(w * 0.54f, h * 0.42f), size = Size(w * 0.20f, h * 0.17f))

            // Eyes
            when (mood) {
                MascotMood.SLEEPY -> {
                    val left = Path().apply {
                        moveTo(w * 0.30f, h * 0.51f)
                        quadraticTo(w * 0.36f, h * 0.55f, w * 0.42f, h * 0.51f)
                    }
                    val right = Path().apply {
                        moveTo(w * 0.58f, h * 0.51f)
                        quadraticTo(w * 0.64f, h * 0.55f, w * 0.70f, h * 0.51f)
                    }
                    drawPath(left, color = cream, style = Stroke(width = w * 0.028f, cap = StrokeCap.Round))
                    drawPath(right, color = cream, style = Stroke(width = w * 0.028f, cap = StrokeCap.Round))
                }
                MascotMood.HAPPY -> {
                    val left = Path().apply {
                        moveTo(w * 0.30f, h * 0.52f)
                        quadraticTo(w * 0.36f, h * 0.45f, w * 0.42f, h * 0.52f)
                    }
                    val right = Path().apply {
                        moveTo(w * 0.58f, h * 0.52f)
                        quadraticTo(w * 0.64f, h * 0.45f, w * 0.70f, h * 0.52f)
                    }
                    drawPath(left, color = cream, style = Stroke(width = w * 0.028f, cap = StrokeCap.Round))
                    drawPath(right, color = cream, style = Stroke(width = w * 0.028f, cap = StrokeCap.Round))
                }
                MascotMood.CHEERING, MascotMood.NEUTRAL -> {
                    drawCircle(color = cream, radius = w * 0.036f, center = Offset(w * 0.36f, h * 0.50f))
                    drawCircle(color = cream, radius = w * 0.036f, center = Offset(w * 0.64f, h * 0.50f))
                    drawCircle(color = ink, radius = w * 0.015f, center = Offset(w * 0.37f, h * 0.49f))
                    drawCircle(color = ink, radius = w * 0.015f, center = Offset(w * 0.65f, h * 0.49f))
                }
            }

            // Cheeks
            drawOval(
                color = Color(0xFFECA297).copy(alpha = if (mood == MascotMood.SLEEPY) 0.4f else 0.75f),
                topLeft = Offset(w * 0.20f, h * 0.58f),
                size = Size(w * 0.10f, h * 0.06f)
            )
            drawOval(
                color = Color(0xFFECA297).copy(alpha = if (mood == MascotMood.SLEEPY) 0.4f else 0.75f),
                topLeft = Offset(w * 0.70f, h * 0.58f),
                size = Size(w * 0.10f, h * 0.06f)
            )

            // Nose
            drawOval(color = ink, topLeft = Offset(w * 0.455f, h * 0.54f), size = Size(w * 0.09f, h * 0.06f))

            // Mouth
            when (mood) {
                MascotMood.SLEEPY -> drawCircle(color = ink, radius = w * 0.025f, center = Offset(w * 0.50f, h * 0.66f))
                MascotMood.HAPPY -> {
                    val smile = Path().apply {
                        moveTo(w * 0.42f, h * 0.63f)
                        quadraticTo(w * 0.50f, h * 0.73f, w * 0.58f, h * 0.63f)
                        close()
                    }
                    drawPath(smile, color = vermilion)
                }
                else -> {
                    val smile = Path().apply {
                        moveTo(w * 0.43f, h * 0.64f)
                        quadraticTo(w * 0.50f, h * 0.70f, w * 0.57f, h * 0.64f)
                    }
                    drawPath(smile, color = ink, style = Stroke(width = w * 0.025f, cap = StrokeCap.Round))
                }
            }

            // Scarf + gold bell
            val scarf = Path().apply {
                moveTo(w * 0.29f, h * 0.79f)
                quadraticTo(w * 0.50f, h * 0.88f, w * 0.71f, h * 0.79f)
            }
            drawPath(scarf, color = vermilion, style = Stroke(width = w * 0.07f, cap = StrokeCap.Round))
            drawCircle(color = gold, radius = w * 0.045f, center = Offset(w * 0.50f, h * 0.835f))
        }

        if (!message.isNullOrBlank()) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Bào Bào ${com.example.hanyucard.util.FunnyQuotes.moodEmoji(mood)}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
