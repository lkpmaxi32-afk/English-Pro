package com.englishpro.app.services

import timber.log.Timber

class PronunciationCheckerService {

    /**
     * Verifica la pronunciación de una frase comparándola con la correcta
     * Retorna un Score de 0-100
     */
    fun checkPronunciation(spokenText: String, correctText: String): PronunciationResult {
        // Normalizar textos
        val spoken = spokenText.trim().lowercase()
        val correct = correctText.trim().lowercase()

        // Calcular similitud usando Levenshtein distance
        val similarity = calculateSimilarity(spoken, correct)
        val score = (similarity * 100).toInt()

        val isCorrect = score >= 80
        val feedback = generateFeedback(spoken, correct, score)

        Timber.d("Pronunciation check - Spoken: '$spoken' | Correct: '$correct' | Score: $score")

        return PronunciationResult(
            score = score,
            isCorrect = isCorrect,
            feedback = feedback
        )
    }

    /**
     * Calcula similitud entre dos strings (0.0 a 1.0)
     */
    private fun calculateSimilarity(s1: String, s2: String): Double {
        val longer = if (s1.length > s2.length) s1 else s2
        val shorter = if (s1.length > s2.length) s2 else s1

        if (longer.length == 0) return 1.0

        val editDistance = levenshteinDistance(longer, shorter)
        return (longer.length - editDistance) / longer.length.toDouble()
    }

    /**
     * Calcula la distancia de Levenshtein entre dos strings
     */
    private fun levenshteinDistance(s1: String, s2: String): Int {
        val dp = Array(s1.length + 1) { IntArray(s2.length + 1) }

        for (i in 0..s1.length) dp[i][0] = i
        for (j in 0..s2.length) dp[0][j] = j

        for (i in 1..s1.length) {
            for (j in 1..s2.length) {
                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,      // Eliminar
                    dp[i][j - 1] + 1,      // Insertar
                    dp[i - 1][j - 1] + cost // Reemplazar
                )
            }
        }

        return dp[s1.length][s2.length]
    }

    /**
     * Genera retroalimentación basada en el score
     */
    private fun generateFeedback(spoken: String, correct: String, score: Int): String {
        return when {
            score >= 90 -> "¡Perfecto! Tu pronunciación es excelente."
            score >= 80 -> "¡Muy bien! Solo necesitas mejorar algunos detalles."
            score >= 70 -> "Bien intento. Escucha la pronunciación correcta e intenta de nuevo."
            score >= 60 -> "Vas por buen camino. Practica un poco más."
            else -> "Intenta de nuevo. Presta atención a la pronunciación de cada palabra."
        }
    }
}

data class PronunciationResult(
    val score: Int,
    val isCorrect: Boolean,
    val feedback: String
)
