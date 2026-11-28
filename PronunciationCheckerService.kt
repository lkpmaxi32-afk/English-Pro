package com.englishpro.app.services

import android.app.Service
import android.content.Intent
import android.os.IBinder

class PronunciationCheckerService : Service() {

    override fun onBind(intent: Intent?): IBinder? = null

    /**
     * Verifica la pronunciación de una frase comparándola con la correcta
     * Retorna un Score de 0-100
     */
    fun checkPronunciation(spokenText: String, correctText: String): PronunciationResult {
        // Normalizar textos
        val spoken = spokenText.trim().lowercase()\n        val correct = correctText.trim().lowercase()\n\n        // Calcular similitud usando Levenshtein distance\n        val similarity = calculateSimilarity(spoken, correct)\n        val score = (similarity * 100).toInt()\n\n        return PronunciationResult(\n            score = score,\n            isCorrect = score >= 80,\n            feedback = generateFeedback(spoken, correct, score)\n        )\n    }\n\n    /**\n     * Calcula similitud entre dos strings (0.0 a 1.0)\n     */\n    private fun calculateSimilarity(s1: String, s2: String): Double {\n        val longer = if (s1.length > s2.length) s1 else s2\n        val shorter = if (s1.length > s2.length) s2 else s1\n\n        if (longer.length == 0) return 1.0\n\n        val editDistance = levenshteinDistance(longer, shorter)\n        return (longer.length - editDistance) / longer.length.toDouble()\n    }\n\n    /**\n     * Calcula la distancia de Levenshtein entre dos strings\n     */\n    private fun levenshteinDistance(s1: String, s2: String): Int {\n        val dp = Array(s1.length + 1) { IntArray(s2.length + 1) }\n\n        for (i in 0..s1.length) dp[i][0] = i\n        for (j in 0..s2.length) dp[0][j] = j\n\n        for (i in 1..s1.length) {\n            for (j in 1..s2.length) {\n                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1\n                dp[i][j] = minOf(\n                    dp[i - 1][j] + 1,      // Eliminar\n                    dp[i][j - 1] + 1,      // Insertar\n                    dp[i - 1][j - 1] + cost // Reemplazar\n                )\n            }\n        }\n\n        return dp[s1.length][s2.length]\n    }\n\n    /**\n     * Genera retroalimentación basada en el score\n     */\n    private fun generateFeedback(spoken: String, correct: String, score: Int): String {\n        return when {\n            score >= 90 -> \"¡Perfecto! Tu pronunciación es excelente.\"\n            score >= 80 -> \"¡Muy bien! Solo necesitas mejorar algunos detalles.\"\n            score >= 70 -> \"Bien intento. Escucha la pronunciación correcta e intenta de nuevo.\"\n            score >= 60 -> \"Vas por buen camino. Practica un poco más.\"\n            else -> \"Intenta de nuevo. Presta atención a la pronunciación de cada palabra.\"\n        }\n    }\n}\n\ndata class PronunciationResult(\n    val score: Int,\n    val isCorrect: Boolean,\n    val feedback: String\n)\n