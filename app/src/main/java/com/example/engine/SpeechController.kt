package com.example.engine

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

data class VoiceOption(
    val id: String,
    val displayLabel: String,
    val regionLabel: String,
    val isOffline: Boolean
)

class SpeechController(context: Context) {

    private var tts: TextToSpeech? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _completedUtteranceId = MutableStateFlow<String?>(null)
    val completedUtteranceId: StateFlow<String?> = _completedUtteranceId.asStateFlow()

    private val _availableVoices = MutableStateFlow<List<VoiceOption>>(
        listOf(
            VoiceOption(
                id = "",
                displayLabel = "Standard-Stimme (Deutsch)",
                regionLabel = "Automatisch",
                isOffline = true
            )
        )
    )
    val availableVoices: StateFlow<List<VoiceOption>> = _availableVoices.asStateFlow()

    private var voiceLookup: Map<String, Voice> = emptyMap()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                val langResult = engine.setLanguage(Locale.GERMAN)
                if (langResult == TextToSpeech.LANG_MISSING_DATA ||
                    langResult == TextToSpeech.LANG_NOT_SUPPORTED
                ) {
                    engine.setLanguage(Locale.getDefault())
                }

                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                        if (utteranceId != null) {
                            _completedUtteranceId.value = utteranceId
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                    }
                })

                loadGermanVoices(engine)
                _isReady.value = true
            }
        }
    }

    private fun loadGermanVoices(engine: TextToSpeech) {
        val rawVoices = runCatching { engine.voices.orEmpty() }.getOrDefault(emptySet())
        val germanVoices = rawVoices
            .filter { voice ->
                voice.locale.language.equals("de", ignoreCase = true)
            }
            .sortedWith(
                compareBy<Voice> { it.isNetworkConnectionRequired }
                    .thenBy { it.locale.country }
                    .thenBy { it.name }
            )
            .take(8)

        voiceLookup = germanVoices.associateBy { it.name }

        val mapped = mutableListOf(
            VoiceOption(
                id = "",
                displayLabel = "Standard-Stimme (Deutsch)",
                regionLabel = "Empfohlen",
                isOffline = true
            )
        )

        germanVoices.forEachIndexed { index, voice ->
            val countryLabel = when (voice.locale.country.uppercase(Locale.ROOT)) {
                "DE" -> "Deutschland"
                "AT" -> "Österreich"
                "CH" -> "Schweiz"
                else -> "Deutsch"
            }
            val qualityTag = if (voice.isNetworkConnectionRequired) "Online" else "Offline"
            mapped += VoiceOption(
                id = voice.name,
                displayLabel = "Stimme ${index + 1} ($countryLabel)",
                regionLabel = qualityTag,
                isOffline = !voice.isNetworkConnectionRequired
            )
        }

        _availableVoices.value = mapped
    }

    fun speak(
        text: String,
        speechRate: Float = 0.9f,
        voiceId: String = ""
    ): String? {
        val engine = tts ?: return null
        if (!_isReady.value || text.isBlank()) return null

        engine.setSpeechRate(speechRate.coerceIn(0.5f, 1.6f))

        if (voiceId.isNotEmpty()) {
            val targetVoice = voiceLookup[voiceId]
            if (targetVoice != null) {
                runCatching { engine.voice = targetVoice }
            }
        } else {
            runCatching { engine.setLanguage(Locale.GERMAN) }
        }

        val params = Bundle()
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(text.trim(), TextToSpeech.QUEUE_FLUSH, params, utteranceId)
        return utteranceId
    }

    fun stop() {
        runCatching { tts?.stop() }
        _isSpeaking.value = false
    }

    fun shutdown() {
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        _isReady.value = false
        _isSpeaking.value = false
    }
}
