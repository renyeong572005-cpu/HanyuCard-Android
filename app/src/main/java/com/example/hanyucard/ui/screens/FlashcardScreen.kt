package com.example.hanyucard.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hanyucard.model.AppProgressState
import com.example.hanyucard.model.MascotMood
import com.example.hanyucard.model.StudySource
import com.example.hanyucard.model.VocabWord
import com.example.hanyucard.ui.components.BaoBaoMascot
import com.example.hanyucard.ui.components.ToneColoredPinyin
import com.example.hanyucard.ui.getTopicImage

@Composable
fun FlashcardScreen(
    source: StudySource,
    words: List<VocabWord>,
    progress: AppProgressState,
    onSpeakSlow: (String) -> Unit,
    onSpeakNormal: (String) -> Unit,
    onFlipLearn: () -> Unit,
    onMarkMastered: (String) -> Boolean,
    onMarkUnlearned: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onBackHome: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var currentIndex by remember(source) { mutableIntStateOf(0) }
    var isFlipped by remember(source) { mutableStateOf(false) }
    var showPinyin by remember { mutableStateOf(true) }
    var sessionDone by remember(source) { mutableStateOf(false) }
    var gainedXp by remember(source) { mutableIntStateOf(0) }
    var flippedSet by remember(source) { mutableStateOf(emptySet<String>()) }
    var mascotMood by remember(source) {
        mutableStateOf(if (progress.reviewedToday) MascotMood.NEUTRAL else MascotMood.SLEEPY)
    }
    var mascotMsg by remember(source) {
        mutableStateOf("Chạm thẻ để lật (+2 EXP) và xem màu 4 thanh điệu Pinyin!")
    }

    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
        label = "flashcard_flip"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (words.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    BaoBaoMascot(mood = MascotMood.NEUTRAL, size = 78.dp)
                    Spacer(Modifier.height(12.dp))
                    Text("Chưa có thẻ nào trong mục này", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onBackHome) { Text("Về trang chủ") }
                }
            }
            return
        }

        if (sessionDone) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BaoBaoMascot(mood = MascotMood.HAPPY, size = 84.dp)
                        Spacer(Modifier.height(10.dp))
                        Text("Hoàn thành phiên học!", style = MaterialTheme.typography.titleLarge)
                        Text("Bạn nhận được +$gainedXp EXP", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(20.dp))
                        Button(onClick = {
                            currentIndex = 0
                            isFlipped = false
                            sessionDone = false
                            gainedXp = 0
                            flippedSet = emptySet()
                            mascotMood = MascotMood.NEUTRAL
                        }) { Text("Học lại bộ thẻ") }
                    }
                }
            }
            return
        }

        val current = words[currentIndex.coerceIn(0, words.lastIndex)]
        val isFav = current.id in progress.favoriteIds

        // Bào Bào Companion Strip
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            BaoBaoMascot(
                mood = mascotMood,
                message = mascotMsg,
                size = 40.dp,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(source.label(), style = MaterialTheme.typography.titleMedium)
            Text(
                "Thẻ ${currentIndex + 1}/${words.size}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / words.size },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = MaterialTheme.colorScheme.tertiary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        // Controls row: Pinyin toggle + Dual-Speed TTS (0.75x & 1.0x) + Favorite
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = { showPinyin = !showPinyin }) {
                Icon(
                    if (showPinyin) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.size(4.dp))
                Text(if (showPinyin) "Ẩn Pinyin" else "Hiện Pinyin", fontSize = 12.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                OutlinedButton(onClick = { onSpeakSlow(current.hanzi) }) {
                    Text("🐢 0.75x", fontSize = 12.sp)
                }
                OutlinedButton(onClick = { onSpeakNormal(current.hanzi) }) {
                    Text("🚀 1.0x", fontSize = 12.sp)
                }
                IconButton(onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onToggleFavorite(current.id)
                }) {
                    Icon(
                        Icons.Rounded.Star,
                        contentDescription = "Yêu thích",
                        tint = if (isFav) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 3D Flip Card with Topic Image & 4-Tone Colored Pinyin
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clickable {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    val nextFlip = !isFlipped
                    isFlipped = nextFlip
                    if (nextFlip && current.id !in flippedSet) {
                        flippedSet = flippedSet + current.id
                        onFlipLearn()
                        gainedXp += 2
                        mascotMood = MascotMood.HAPPY
                        mascotMsg = "+2 EXP! Ghi nhớ màu 4 thanh điệu Pinyin nhé!"
                    }
                }
        ) {
            Card(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                if (rotation <= 90f) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Mặt trước · Chữ Hán",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        // Hình ảnh lấy trực tiếp từ enum TopicId của từ vựng hiện tại
                        Image(
                            painter = painterResource(id = getTopicImage(current.topicId)),
                            contentDescription = current.topicId.titleVi,
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(vertical = 6.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Fit
                        )

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = current.hanzi,
                                fontSize = 50.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.height(6.dp))
                            if (showPinyin) {
                                ToneColoredPinyin(
                                    pinyin = current.pinyin,
                                    darkTheme = progress.darkMode,
                                    fontSize = 20.sp,
                                    showLegend = true
                                )
                            } else {
                                Text(
                                    text = "Đã ẩn Pinyin",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Text(
                            "Chạm thẻ để lật (+2 EXP)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f }
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Mặt sau · Nghĩa & Ví dụ",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = current.meaningVi,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(6.dp))
                            ToneColoredPinyin(current.pinyin, darkTheme = progress.darkMode, fontSize = 18.sp)
                            Spacer(Modifier.height(12.dp))
                            HorizontalDivider()
                            Spacer(Modifier.height(10.dp))
                            Text(current.exampleHanzi, fontSize = 19.sp, textAlign = TextAlign.Center)
                            ToneColoredPinyin(current.examplePinyin, darkTheme = progress.darkMode, fontSize = 13.sp)
                            Text(
                                text = current.exampleVi,
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { onSpeakSlow(current.exampleHanzi) }) {
                                Text("Ví dụ 0.75x")
                            }
                            OutlinedButton(onClick = { onSpeakNormal(current.exampleHanzi) }) {
                                Text("Ví dụ 1.0x")
                            }
                        }
                    }
                }
            }
        }

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onMarkUnlearned(current.id)
                    mascotMood = MascotMood.CHEERING
                    mascotMsg = com.example.hanyucard.util.FunnyQuotes.randomWrong()
                    if (currentIndex + 1 < words.size) {
                        isFlipped = false
                        currentIndex++
                    } else sessionDone = true
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.size(6.dp))
                Text("Chưa thuộc")
            }

            Button(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    if (onMarkMastered(current.id)) gainedXp += 10
                    mascotMood = MascotMood.HAPPY
                    mascotMsg = "+10 EXP ⚡ ${com.example.hanyucard.util.FunnyQuotes.randomCorrect()}"
                    if (currentIndex + 1 < words.size) {
                        isFlipped = false
                        currentIndex++
                    } else sessionDone = true
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.size(6.dp))
                Text("Đã thuộc +10 EXP")
            }
        }
    }
}