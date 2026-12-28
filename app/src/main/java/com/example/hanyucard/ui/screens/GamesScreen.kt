package com.example.hanyucard.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hanyucard.model.VocabWord
import kotlinx.coroutines.delay

private enum class GameMode { HUB, QUIZ, MATCHING }

private data class QuizItem(
    val word: VocabWord,
    val hanziToVi: Boolean,
    val choices: List<VocabWord>
)

@Composable
fun GamesScreen(
    allWords: List<VocabWord>,
    onSpeak: (String) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var mode by remember { mutableStateOf(GameMode.HUB) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    var timerRunning by remember { mutableStateOf(false) }

    // Quiz state
    var questions by remember { mutableStateOf(emptyList<QuizItem>()) }
    var qIndex by remember { mutableIntStateOf(0) }
    var selectedId by remember { mutableStateOf<String?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var quizDone by remember { mutableStateOf(false) }

    // Matching state
    var hanziList by remember { mutableStateOf(emptyList<VocabWord>()) }
    var meaningList by remember { mutableStateOf(emptyList<VocabWord>()) }
    var pickedHanziId by remember { mutableStateOf<String?>(null) }
    var pickedMeaningId by remember { mutableStateOf<String?>(null) }
    var matchedIds by remember { mutableStateOf(emptySet<String>()) }
    var mistakes by remember { mutableIntStateOf(0) }
    var matchDone by remember { mutableStateOf(false) }

    LaunchedEffect(timerRunning) {
        while (timerRunning) {
            delay(1000)
            elapsedSec++
        }
    }

    fun startQuiz() {
        val picked = allWords.shuffled().take(10)
        questions = picked.mapIndexed { idx, w ->
            val distractors = allWords.filter { it.id != w.id }.shuffled().take(3)
            QuizItem(w, hanziToVi = idx % 2 == 0, choices = (listOf(w) + distractors).shuffled())
        }
        qIndex = 0
        selectedId = null
        correctCount = 0
        quizDone = false
        elapsedSec = 0
        timerRunning = true
        mode = GameMode.QUIZ
    }

    fun startMatching() {
        val four = allWords.shuffled().take(4)
        hanziList = four.shuffled()
        meaningList = four.shuffled()
        pickedHanziId = null
        pickedMeaningId = null
        matchedIds = emptySet()
        mistakes = 0
        matchDone = false
        elapsedSec = 0
        timerRunning = true
        mode = GameMode.MATCHING
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        when (mode) {
            GameMode.HUB -> {
                Text("Trò chơi & Kiểm tra", style = MaterialTheme.typography.headlineMedium)
                Text(
                    "Luyện phản xạ nhanh và cộng XP trực tiếp vào hồ sơ học tập.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(4.dp))
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Trắc nghiệm nhanh (Quiz)", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "10 câu hỏi 4 đáp án (kết hợp Chữ Hán → Nghĩa và Nghĩa → Chữ Hán).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(onClick = ::startQuiz, modifier = Modifier.fillMaxWidth()) {
                            Text("Bắt đầu trắc nghiệm")
                        }
                    }
                }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Ghép cặp từ (Matching)", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Ghép 4 thẻ Chữ Hán với 4 thẻ Nghĩa tiếng Việt xáo trộn.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(onClick = ::startMatching, modifier = Modifier.fillMaxWidth()) {
                            Text("Chơi ghép cặp")
                        }
                    }
                }
            }

            GameMode.QUIZ -> {
                if (quizDone) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Kết quả trắc nghiệm", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "$correctCount / ${questions.size}",
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Thời gian: ${elapsedSec}s · +${correctCount * 10} XP")
                            Spacer(Modifier.height(18.dp))
                            Button(onClick = ::startQuiz) { Text("Làm đề mới") }
                            OutlinedButton(onClick = { mode = GameMode.HUB }) { Text("Về chọn chế độ") }
                        }
                    }
                } else {
                    val item = questions[qIndex]
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Câu ${qIndex + 1}/${questions.size}", fontWeight = FontWeight.SemiBold)
                        Text("${elapsedSec}s · ${correctCount * 10} XP")
                    }
                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / questions.size },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (item.hanziToVi) item.word.hanzi else item.word.meaningVi,
                                fontSize = if (item.hanziToVi) 48.sp else 26.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            if (item.hanziToVi) {
                                Text(item.word.pinyin, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                    item.choices.forEach { choice ->
                        val isAnswered = selectedId != null
                        val isCorrect = choice.id == item.word.id
                        val isSelected = selectedId == choice.id
                        val borderColor = when {
                            isAnswered && isCorrect -> MaterialTheme.colorScheme.tertiary
                            isAnswered && isSelected && !isCorrect -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline
                        }
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, borderColor),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !isAnswered) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    selectedId = choice.id
                                    if (isCorrect) {
                                        correctCount++
                                        onAwardXp(10)
                                    }
                                }
                        ) {
                            Text(
                                text = if (item.hanziToVi) choice.meaningVi else "${choice.hanzi} (${choice.pinyin})",
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                    if (selectedId != null) {
                        Button(
                            onClick = {
                                if (qIndex + 1 < questions.size) {
                                    qIndex++
                                    selectedId = null
                                } else {
                                    timerRunning = false
                                    quizDone = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (qIndex + 1 < questions.size) "Câu tiếp theo" else "Xem tổng kết")
                        }
                    }
                }
            }

            GameMode.MATCHING -> {
                if (matchDone) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Hoàn thành ghép cặp!", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(8.dp))
                            Text("Thời gian: ${elapsedSec}s · Chọn sai: $mistakes")
                            Text("+20 XP", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(16.dp))
                            Button(onClick = ::startMatching) { Text("Chơi ván mới") }
                            OutlinedButton(onClick = { mode = GameMode.HUB }) { Text("Về chọn chế độ") }
                        }
                    }
                } else {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Ghép ${matchedIds.size}/4", fontWeight = FontWeight.SemiBold)
                        Text("Sai: $mistakes · ${elapsedSec}s")
                    }

                    fun checkMatch(hId: String, mId: String) {
                        if (hId == mId) {
                            matchedIds = matchedIds + hId
                            onAwardXp(5)
                            if (matchedIds.size == 4) {
                                timerRunning = false
                                matchDone = true
                            }
                        } else {
                            mistakes++
                        }
                        pickedHanziId = null
                        pickedMeaningId = null
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            hanziList.forEach { w ->
                                val done = w.id in matchedIds
                                val selected = pickedHanziId == w.id
                                Card(
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(
                                        if (selected) 2.dp else 1.dp,
                                        if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                    ),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(82.dp)
                                        .alpha(if (done) 0f else 1f)
                                        .clickable(enabled = !done) {
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            onSpeak(w.hanzi)
                                            pickedHanziId = w.id
                                            val m = pickedMeaningId
                                            if (m != null) checkMatch(w.id, m)
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier.fillMaxSize(),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(w.hanzi, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                        Text(w.pinyin, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            meaningList.forEach { w ->
                                val done = w.id in matchedIds
                                val selected = pickedMeaningId == w.id
                                Card(
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(
                                        if (selected) 2.dp else 1.dp,
                                        if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                                    ),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(82.dp)
                                        .alpha(if (done) 0f else 1f)
                                        .clickable(enabled = !done) {
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            pickedMeaningId = w.id
                                            val h = pickedHanziId
                                            if (h != null) checkMatch(h, w.id)
                                        }
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(8.dp),
                                        verticalArrangement = Arrangement.Center,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(w.meaningVi, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
