package com.example.hanyucard.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.hanyucard.data.DefaultVocabulary
import com.example.hanyucard.data.ProgressRepository
import com.example.hanyucard.model.AppProgressState
import com.example.hanyucard.model.StudySource
import com.example.hanyucard.model.TopicId
import com.example.hanyucard.model.VocabWord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HanyuCardViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = ProgressRepository(application)

    private val _progress = MutableStateFlow(repository.load())
    val progress: StateFlow<AppProgressState> = _progress.asStateFlow()

    private val _studySource = MutableStateFlow<StudySource>(StudySource.All)
    val studySource: StateFlow<StudySource> = _studySource.asStateFlow()

    val allWords: List<VocabWord>
        get() = DefaultVocabulary.items + _progress.value.customWords

    fun wordsFor(source: StudySource): List<VocabWord> {
        val state = _progress.value
        return when (source) {
            is StudySource.Topic -> allWords.filter { it.topicId == source.topicId }
            StudySource.Favorites -> allWords.filter { state.favoriteIds.contains(it.id) }
            StudySource.Unlearned -> allWords.filter { !state.masteredIds.contains(it.id) }
            StudySource.All -> allWords
        }
    }

    fun selectStudySource(source: StudySource) {
        _studySource.value = source
    }

    fun toggleDarkMode() {
        updateState { it.copy(darkMode = !it.darkMode) }
    }

    fun toggleFavorite(wordId: String) {
        updateState { state ->
            val next = if (wordId in state.favoriteIds) {
                state.favoriteIds - wordId
            } else {
                state.favoriteIds + wordId
            }
            state.copy(favoriteIds = next)
        }
    }

    fun onFlipLearn() {
        awardXp(2)
    }

    fun markMastered(wordId: String): Boolean {
        val wasMastered = wordId in _progress.value.masteredIds
        updateState { state ->
            val (streak, today) = computeStreak(state.lastStudyDate, state.streak)
            state.copy(
                xp = if (wasMastered) state.xp else state.xp + 10,
                streak = streak,
                lastStudyDate = today,
                reviewedToday = true,
                masteredIds = state.masteredIds + wordId
            )
        }
        return !wasMastered
    }

    fun markUnlearned(wordId: String) {
        updateState { state ->
            state.copy(masteredIds = state.masteredIds - wordId)
        }
    }

    fun awardXp(amount: Int) {
        if (amount <= 0) return
        updateState { state ->
            val (streak, today) = computeStreak(state.lastStudyDate, state.streak)
            state.copy(
                xp = state.xp + amount,
                streak = streak,
                lastStudyDate = today,
                reviewedToday = true
            )
        }
    }

    fun addCustomWord(
        topicId: TopicId,
        hanzi: String,
        pinyin: String,
        meaningVi: String,
        exampleHanzi: String,
        examplePinyin: String,
        exampleVi: String
    ) {
        val word = VocabWord(
            id = "custom_${System.currentTimeMillis()}",
            topicId = topicId,
            hanzi = hanzi.trim(),
            pinyin = pinyin.trim(),
            meaningVi = meaningVi.trim(),
            exampleHanzi = exampleHanzi.trim().ifEmpty { "${hanzi.trim()}。" },
            examplePinyin = examplePinyin.trim().ifEmpty { pinyin.trim() },
            exampleVi = exampleVi.trim().ifEmpty { "Ví dụ với từ \"${meaningVi.trim()}\"." },
            isCustom = true
        )
        updateState { state ->
            state.copy(customWords = listOf(word) + state.customWords)
        }
    }

    private fun updateState(transform: (AppProgressState) -> AppProgressState) {
        _progress.update { prev ->
            val next = transform(prev)
            repository.save(next)
            next
        }
    }

    private fun computeStreak(lastDate: String, currentStreak: Int): Pair<Int, String> {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = fmt.format(Date())
        if (lastDate.isEmpty()) return 1 to today
        if (lastDate == today) return currentStreak.coerceAtLeast(1) to today
        return try {
            val prevMs = fmt.parse(lastDate)?.time ?: return 1 to today
            val todayMs = fmt.parse(today)?.time ?: return 1 to today
            val diffDays = ((todayMs - prevMs) / 86_400_000L).toInt()
            if (diffDays == 1) (currentStreak + 1) to today else 1 to today
        } catch (_: Exception) {
            1 to today
        }
    }
}
