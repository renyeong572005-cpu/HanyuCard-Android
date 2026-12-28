package com.example.hanyucard.util

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TtsManager(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isReady = false

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.SIMPLIFIED_CHINESE)
            isReady = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
            tts?.setSpeechRate(1.0f)
        }
    }

    fun speakSlow(text: String) = speak(text, rate = 0.75f)

    fun speakNormal(text: String) = speak(text, rate = 1.0f)

    fun speak(text: String, rate: Float = 1.0f) {
        if (!isReady) return
        tts?.setSpeechRate(rate.coerceIn(0.5f, 1.5f))
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "hanyucard_${System.currentTimeMillis()}")
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
