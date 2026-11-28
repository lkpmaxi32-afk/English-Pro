package com.englishpro.app.services

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import android.content.Context
import timber.log.Timber

class SpeechRecognitionService : Service() {

    private var speechRecognizer: SpeechRecognizer? = null
    private var listeners = mutableListOf<SpeechRecognitionListener>()

    interface SpeechRecognitionListener {
        fun onSpeechStart()
        fun onSpeechEnd()
        fun onResult(text: String)
        fun onError(errorCode: Int)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        initializeSpeechRecognizer()
    }

    private fun initializeSpeechRecognizer() {
        if (SpeechRecognizer.isRecognitionAvailable(this)) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
            speechRecognizer?.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: android.os.Bundle?) {
                    listeners.forEach { it.onSpeechStart() }
                    Timber.d("Speech recognition ready")
                }

                override fun onBeginningOfSpeech() {}

                override fun onRmsChanged(rmsdB: Float) {}

                override fun onBufferReceived(buffer: ByteArray?) {}

                override fun onEndOfSpeech() {
                    listeners.forEach { it.onSpeechEnd() }
                    Timber.d("Speech recognition ended")
                }

                override fun onError(error: Int) {
                    listeners.forEach { it.onError(error) }
                    Timber.e("Speech recognition error: $error")
                }

                override fun onResults(results: android.os.Bundle?) {
                    val matches = results?.getStringArrayList(android.speech.SpeechRecognizer.RESULTS_RECOGNITION)
                    if (!matches.isNullOrEmpty()) {
                        listeners.forEach { it.onResult(matches[0]) }
                        Timber.d("Speech result: ${matches[0]}")
                    }
                }

                override fun onPartialResults(partialResults: android.os.Bundle?) {}

                override fun onEvent(eventType: Int, params: android.os.Bundle?) {}
            })
        }
    }

    fun startListening(language: String = "en-US") {
        val intent = Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE, language)
            putExtra(android.speech.RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
        }
        speechRecognizer?.startListening(intent)
    }

    fun stopListening() {
        speechRecognizer?.stopListening()
    }

    fun addListener(listener: SpeechRecognitionListener) {
        listeners.add(listener)
    }

    fun removeListener(listener: SpeechRecognitionListener) {
        listeners.remove(listener)
    }

    override fun onDestroy() {
        super.onDestroy()
        speechRecognizer?.destroy()
    }
}
