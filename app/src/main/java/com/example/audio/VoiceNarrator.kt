package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.model.AppLanguage
import com.example.model.LocalizedText

class VoiceNarrator(context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    @Volatile
    private var isReady: Boolean = false
    @Volatile
    var enabled: Boolean = true
    @Volatile
    private var trackedUtteranceId: String? = null
    @Volatile
    private var onTrackedDone: ((String) -> Unit)? = null

    override fun onInit(status: Int) {
        isReady = status == TextToSpeech.SUCCESS
        if (isReady) {
            tts?.setSpeechRate(0.88f)
            tts?.setPitch(1.12f)
            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) = Unit

                override fun onDone(utteranceId: String?) {
                    val activeId = trackedUtteranceId
                    val callback = onTrackedDone
                    if (utteranceId != null && utteranceId == activeId && callback != null) {
                        trackedUtteranceId = null
                        onTrackedDone = null
                        callback(utteranceId)
                    }
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    if (utteranceId != null && utteranceId == trackedUtteranceId) {
                        trackedUtteranceId = null
                        onTrackedDone = null
                    }
                }
            })
        }
    }

    fun speak(text: String, language: AppLanguage, flush: Boolean = true) {
        if (!enabled || !isReady || text.isBlank()) return
        trackedUtteranceId = null
        onTrackedDone = null
        runCatching {
            val engine = tts ?: return
            val availability = engine.setLanguage(language.locale)
            if (availability == TextToSpeech.LANG_MISSING_DATA || availability == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.setLanguage(AppLanguage.EN.locale)
            }
            val queueMode = if (flush) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            engine.speak(text, queueMode, null, "lumi_${System.nanoTime()}")
        }
    }

    fun speakStoryPage(
        text: String,
        language: AppLanguage,
        onComplete: () -> Unit
    ) {
        if (!isReady || text.isBlank()) {
            onComplete()
            return
        }
        val uid = "story_${System.nanoTime()}"
        trackedUtteranceId = uid
        onTrackedDone = { finishedId ->
            if (finishedId == uid) {
                onComplete()
            }
        }
        runCatching {
            val engine = tts ?: return
            val availability = engine.setLanguage(language.locale)
            if (availability == TextToSpeech.LANG_MISSING_DATA || availability == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.setLanguage(AppLanguage.EN.locale)
            }
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, uid)
        }.onFailure {
            trackedUtteranceId = null
            onTrackedDone = null
        }
    }

    fun speakLocalized(
        localizedText: LocalizedText,
        primaryLanguage: AppLanguage,
        bilingualEcho: Boolean
    ) {
        if (!enabled || !isReady) return
        speak(localizedText.get(primaryLanguage), primaryLanguage, flush = true)
        if (bilingualEcho) {
            val secondLang = if (primaryLanguage == AppLanguage.RO) AppLanguage.EN else AppLanguage.RO
            speak(localizedText.get(secondLang), secondLang, flush = false)
        }
    }

    fun stop() {
        trackedUtteranceId = null
        onTrackedDone = null
        runCatching { tts?.stop() }
    }

    fun shutdown() {
        trackedUtteranceId = null
        onTrackedDone = null
        runCatching {
            tts?.stop()
            tts?.shutdown()
            tts = null
            isReady = false
        }
    }
}

