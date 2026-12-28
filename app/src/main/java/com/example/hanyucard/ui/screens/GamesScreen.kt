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
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hanyucard.model.MascotMood
import com.example.hanyucard.model.VocabWord
import com.example.hanyucard.model.getComboMultiplier
import com.example.hanyucard.ui.components.BaoBaoMascot
import com.example.hanyucard.ui.components.ToneColoredPinyin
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
    darkTheme: Boolean,
    onSpeak: (String) -> Unit,
    onAwardXp: (Int) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var mode by remember { mutableStateOf(GameMode.HUB) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    var timerRunning by remember { mutableStateOf(false) }

    var mascotMood by remember { mutableStateOf(MascotMood.NEUTRAL) }
    var mascotMsg by remember { mutableStateOf("Chọn chế độ để vào Đấu Trường Phản Xạ!") }

    // Quiz 10s countdown + Combo
    var questions by remember { mutableStateOf(emptyList<QuizItem>()) }
    var qIndex by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(10) }
    var timedOut by remember { mutableStateOf(false) }
    var selectedId by remember { mutableStateOf<String?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var maxCombo by remember { mutableIntStateOf(0) }
    var earnedXp by remember { mutableIntStateOf(0) }
    var quizDone by remember { mutableStateOf(false) }

    // Matching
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

    LaunchedEffect(mode, qIndex, selectedId, timedOut, quizDone) {
        if (mode == GameMode.QUIZ && !quizDone && selectedId == null && !timedOut) {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            timedOut = true
            combo = 0
            mascotMood = MascotMood.CHEERING
            mascotMsg = com.example.hanyucard.util.FunnyQuotes.randomTimeout()
        }
    }

    fun startQuiz() {
        val picked = allWords.shuffled().take(10)
        questions = picked.mapIndexed { idx, w ->
            val distractors = allWords.filter { it.id != w.id }.shuffled().take(3)
            QuizItem(w, hanziToVi = idx % 2 == 0, choices = (listOf(w) + distractors).shuffled())
        }
        qIndex = 0
        timeLeft = 10
        timedOut = false
        selectedId = null
        correctCount = 0
        combo = 0
        maxCombo = 0
        earnedXp = 0
        quizDone = false
        mascotMood = MascotMood.NEUTRAL
        mascotMsg = "Đúng 3 câu liên tiếp x2 EXP, 5 câu x3 EXP!"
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
        mascotMood = MascotMood.NEUTRAL
        mascotMsg = "Chạm ghép chữ Hán với nghĩa tiếng Việt nhé!"
        mode = GameMode.MATCHING
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            BaoBaoMascot(
                mood = mascotMood,
                message = mascotMsg,
                size = 46.dp,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }

        when (mode) {
            GameMode.HUB -> {
                Text("Đấu Trường Phản Xạ", style = MaterialTheme.typography.headlineMedium)
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Trắc nghiệm đếm ngược 10 giây", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "10 câu hỏi 4 đáp án có chuỗi Combo nhân điểm (x2, x3).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(onClick = ::startQuiz, modifier = Modifier.fillMaxWidth()) {
                            Text("Vào đấu trường trắc nghiệm")
                        }
                    }
                }
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Ghép cặp Hán tự – Nghĩa Việt", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "4 thẻ chữ Hán tô màu thanh điệu ghép với 4 nghĩa tiếng Việt (+10 EXP thưởng thắng).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = ::startMatching,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                        ) {
                            Text("Chơi ghép cặp ngay")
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
                            Text("Tổng kết Đấu Trường", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                "$correctCount / ${questions.size}",
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Combo max: $maxCombo (x${getComboMultiplier(maxCombo)}) · +$earnedXp EXP")
                            Spacer(Modifier.height(18.dp))
                            Button(onClick = ::startQuiz) { Text("Chơi ván mới") }
                            OutlinedButton(onClick = { mode = GameMode.HUB }) { Text("Về Đấu Trường") }
                        }
                    }
                } else {
                    val item = questions[qIndex]
                    val mult = getComboMultiplier(combo)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Câu ${qIndex + 1}/${questions.size} · ${timeLeft}s", fontWeight = FontWeight.Bold)
                        Text("Combo $combo (x$mult) · $earnedXp EXP", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                    }
                    LinearProgressIndicator(
                        progress = { timeLeft / 10f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = if (timeLeft <= 3) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (item.hanziToVi) item.word.hanzi else item.word.meaningVi,
                                fontSize = if (item.hanziToVi) 48.sp else 26.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            if (item.hanziToVi) {
                                Spacer(Modifier.height(6.dp))
                                ToneColoredPinyin(item.word.pinyin, darkTheme = darkTheme, fontSize = 18.sp)
                            }
                        }
                    }
                    val answered = selectedId != null || timedOut
                    item.choices.forEach { choice ->
                        val isCorrect = choice.id == item.word.id
                        val isSelected = selectedId == choice.id
                        val borderColor = when {
                            answered && isCorrect -> MaterialTheme.colorScheme.tertiary
                            answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline
                        }
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, borderColor),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    selectedId = choice.id
                                    if (isCorrect) {
                                        val nextCombo = combo + 1
                                        val mult = getComboMultiplier(nextCombo)
                                        val gain = 10 * mult
                                        combo = nextCombo
                                        if (nextCombo > maxCombo) maxCombo = nextCombo
                                        correctCount++
                                        earnedXp += gain
                                        onAwardXp(gain)
                                        mascotMood = MascotMood.HAPPY
                                        mascotMsg = if (mult > 1) {
                                            com.example.hanyucard.util.FunnyQuotes.randomCombo(nextCombo, mult, gain)
                                        } else {
                                            "+$gain EXP ⚡ ${com.example.hanyucard.util.FunnyQuotes.randomCorrect()}"
                                        }
                                    } else {
                                        combo = 0
                                        mascotMood = MascotMood.CHEERING
                                        mascotMsg = com.example.hanyucard.util.FunnyQuotes.randomWrong()
                                    }
                                }
                        ) {
                            Text(
                                text = if (item.hanziToVi) choice.meaningVi else "${choice.hanzi} (${choice.pinyin})",
                                modifier = Modifier.padding(14.dp),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                    if (answered) {
                        Button(
                            onClick = {
                                if (qIndex + 1 < questions.size) {
                                    qIndex++
                                    selectedId = null
                                    timedOut = false
                                    timeLeft = 10
                                } else {
                                    quizDone = true
                                    mascotMood = MascotMood.HAPPY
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
                            Text("Chiến thắng ghép cặp!", style = MaterialTheme.typography.titleLarge)
                            Spacer(Modifier.height(8.dp))
                            Text("Thời gian: ${elapsedSec}s · Sai: $mistakes")
                            Text("+30 EXP", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(16.dp))
                            Button(onClick = ::startMatching) { Text("Chơi ván mới") }
                            OutlinedButton(onClick = { mode = GameMode.HUB }) { Text("Về Đấu Trường") }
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
                            mascotMood = MascotMood.HAPPY
                            mascotMsg = "+5 EXP ⚡ ${com.example.hanyucard.util.FunnyQuotes.randomCorrect()}"
                            if (matchedIds.size == 4) {
                                timerRunning = false
                                onAwardXp(10)
                                mascotMsg = "Quá đỉnh nóc! 🎉 Thắng trận thưởng thêm +10 EXP 💥!"
                                matchDone = true
                            }
                        } else {
                            mistakes++
                            mascotMood = MascotMood.CHEERING
                            mascotMsg = com.example.hanyucard.util.FunnyQuotes.randomWrong()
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
                                        ToneColoredPinyin(w.pinyin, darkTheme = darkTheme, fontSize = 12.sp)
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
                                        if (selected) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline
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
