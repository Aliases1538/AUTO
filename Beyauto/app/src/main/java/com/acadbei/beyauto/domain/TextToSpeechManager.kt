package com.acadbei.beyauto.domain

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TextToSpeechManager @Inject constructor(
    private val context: Context
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            // Set Uzbek language (if available, otherwise use English)
            val uzbekLocale = Locale("uz", "UZ")
            val result = tts?.setLanguage(uzbekLocale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                // Fallback to English
                tts?.setLanguage(Locale.ENGLISH)
            }
            isReady = true
        }
    }

    fun speak(text: String) {
        if (isReady) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null)
        }
    }

    fun speakIncomingCall(callerName: String) {
        val callText = "$callerName qo'ng'iroq qilmoqda"
        speak(callText)
    }

    fun cleanup() {
        tts?.stop()
        tts?.shutdown()
    }
}
