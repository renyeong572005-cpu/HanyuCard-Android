package com.example.hanyucard.data

import android.content.Context
import com.example.hanyucard.model.AppProgressState
import com.example.hanyucard.model.TopicId
import com.example.hanyucard.model.VocabWord
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProgressRepository(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val dateFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun load(): AppProgressState {
        val xp = prefs.getInt(KEY_XP, 0)
        val streak = prefs.getInt(KEY_STREAK, 0)
        val lastDate = prefs.getString(KEY_LAST_DATE, "") ?: ""
        val today = dateFmt.format(Date())
        val reviewedToday = prefs.getBoolean(KEY_REVIEWED_TODAY, false) && lastDate == today
        val mastered = prefs.getStringSet(KEY_MASTERED, emptySet())?.toSet() ?: emptySet()
        val favorites = prefs.getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()
        val darkMode = prefs.getBoolean(KEY_DARK_MODE, false)
        val customWords = decodeWords(prefs.getString(KEY_CUSTOM_WORDS, "[]") ?: "[]")

        return AppProgressState(
            xp = xp,
            streak = streak,
            lastStudyDate = lastDate,
            reviewedToday = reviewedToday,
            masteredIds = mastered,
            favoriteIds = favorites,
            customWords = customWords,
            darkMode = darkMode
        )
    }

    fun save(state: AppProgressState) {
        prefs.edit()
            .putInt(KEY_XP, state.xp)
            .putInt(KEY_STREAK, state.streak)
            .putString(KEY_LAST_DATE, state.lastStudyDate)
            .putBoolean(KEY_REVIEWED_TODAY, state.reviewedToday)
            .putStringSet(KEY_MASTERED, state.masteredIds)
            .putStringSet(KEY_FAVORITES, state.favoriteIds)
            .putBoolean(KEY_DARK_MODE, state.darkMode)
            .putString(KEY_CUSTOM_WORDS, encodeWords(state.customWords))
            .apply()
    }

    private fun encodeWords(words: List<VocabWord>): String {
        val arr = JSONArray()
        words.forEach { w ->
            arr.put(
                JSONObject().apply {
                    put("id", w.id)
                    put("topicId", w.topicId.name)
                    put("hanzi", w.hanzi)
                    put("pinyin", w.pinyin)
                    put("meaningVi", w.meaningVi)
                    put("exampleHanzi", w.exampleHanzi)
                    put("examplePinyin", w.examplePinyin)
                    put("exampleVi", w.exampleVi)
                }
            )
        }
        return arr.toString()
    }

    private fun decodeWords(raw: String): List<VocabWord> = try {
        val arr = JSONArray(raw)
        buildList {
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val topic = TopicId.entries.firstOrNull { it.name == obj.optString("topicId") }
                    ?: TopicId.GREETINGS
                add(
                    VocabWord(
                        id = obj.getString("id"),
                        topicId = topic,
                        hanzi = obj.getString("hanzi"),
                        pinyin = obj.getString("pinyin"),
                        meaningVi = obj.getString("meaningVi"),
                        exampleHanzi = obj.optString("exampleHanzi"),
                        examplePinyin = obj.optString("examplePinyin"),
                        exampleVi = obj.optString("exampleVi"),
                        isCustom = true
                    )
                )
            }
        }
    } catch (_: Exception) {
        emptyList()
    }

    companion object {
        private const val PREFS_NAME = "hanyucard_rpg_prefs"
        private const val KEY_XP = "xp"
        private const val KEY_STREAK = "streak"
        private const val KEY_LAST_DATE = "last_study_date"
        private const val KEY_REVIEWED_TODAY = "reviewed_today"
        private const val KEY_MASTERED = "mastered_ids"
        private const val KEY_FAVORITES = "favorite_ids"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_CUSTOM_WORDS = "custom_words_json"
    }
}
