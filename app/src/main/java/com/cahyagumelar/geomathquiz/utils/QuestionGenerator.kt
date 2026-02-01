package com.cahyagumelar.geomathquiz.utils

import kotlin.random.Random

data class Question(
    val id: Int,
    val shape: String,
    val questionText: String,
    val params: Map<String, Int>,
    val correctAnswer: Double,
    val formula: String,
    val options: List<Double>
)

object QuestionGenerator {

    fun generateQuestions(category: String, count: Int = 10): List<Question> {
        return if (category == Constants.CATEGORY_BANGUN_DATAR) {
            generateBangunDatarQuestions(count)
        } else {
            generateBangunRuangQuestions(count)
        }
    }

    private fun generateBangunDatarQuestions(count: Int): List<Question> {
        val questions = mutableListOf<Question>()
        val shapes = listOf("Persegi", "Persegi Panjang", "Segitiga", "Lingkaran")

        repeat(count) { i ->
            val shape = shapes.random()
            val question = when (shape) {
                "Persegi" -> generatePersegiQuestion(i + 1)
                "Persegi Panjang" -> generatePersegiPanjangQuestion(i + 1)
                "Segitiga" -> generateSegitigaQuestion(i + 1)
                else -> generateLingkaranQuestion(i + 1)
            }
            questions.add(question)
        }

        return questions
    }

    private fun generatePersegiQuestion(id: Int): Question {
        val sisi = Random.nextInt(5, 15)
        val isKeliling = Random.nextBoolean()

        return if (isKeliling) {
            val answer = (4 * sisi).toDouble()
            Question(
                id = id,
                shape = "Persegi",
                questionText = "Hitung keliling persegi dengan sisi $sisi cm",
                params = mapOf("sisi" to sisi),
                correctAnswer = answer,
                formula = "Keliling = 4 × sisi",
                options = generateOptions(answer)
            )
        } else {
            val answer = (sisi * sisi).toDouble()
            Question(
                id = id,
                shape = "Persegi",
                questionText = "Hitung luas persegi dengan sisi $sisi cm",
                params = mapOf("sisi" to sisi),
                correctAnswer = answer,
                formula = "Luas = sisi × sisi",
                options = generateOptions(answer)
            )
        }
    }

    private fun generatePersegiPanjangQuestion(id: Int): Question {
        val panjang = Random.nextInt(8, 20)
        val lebar = Random.nextInt(5, 15)
        val isKeliling = Random.nextBoolean()

        return if (isKeliling) {
            val answer = (2 * (panjang + lebar)).toDouble()
            Question(
                id = id,
                shape = "Persegi Panjang",
                questionText = "Hitung keliling persegi panjang",
                params = mapOf("panjang" to panjang, "lebar" to lebar),
                correctAnswer = answer,
                formula = "Keliling = 2 × (p + l)",
                options = generateOptions(answer)
            )
        } else {
            val answer = (panjang * lebar).toDouble()
            Question(
                id = id,
                shape = "Persegi Panjang",
                questionText = "Hitung luas persegi panjang",
                params = mapOf("panjang" to panjang, "lebar" to lebar),
                correctAnswer = answer,
                formula = "Luas = p × l",
                options = generateOptions(answer)
            )
        }
    }

    private fun generateSegitigaQuestion(id: Int): Question {
        val alas = Random.nextInt(6, 16)
        val tinggi = Random.nextInt(6, 16)
        val answer = (0.5 * alas * tinggi)

        return Question(
            id = id,
            shape = "Segitiga",
            questionText = "Hitung luas segitiga",
            params = mapOf("alas" to alas, "tinggi" to tinggi),
            correctAnswer = answer,
            formula = "Luas = ½ × alas × tinggi",
            options = generateOptions(answer)
        )
    }

    private fun generateLingkaranQuestion(id: Int): Question {
        val jariJari = Random.nextInt(5, 12)
        val isKeliling = Random.nextBoolean()

        return if (isKeliling) {
            val answer = 2 * 3.14 * jariJari
            Question(
                id = id,
                shape = "Lingkaran",
                questionText = "Hitung keliling lingkaran (π = 3.14)",
                params = mapOf("jari-jari" to jariJari),
                correctAnswer = answer,
                formula = "Keliling = 2 × π × r",
                options = generateOptions(answer)
            )
        } else {
            val answer = 3.14 * jariJari * jariJari
            Question(
                id = id,
                shape = "Lingkaran",
                questionText = "Hitung luas lingkaran (π = 3.14)",
                params = mapOf("jari-jari" to jariJari),
                correctAnswer = answer,
                formula = "Luas = π × r²",
                options = generateOptions(answer)
            )
        }
    }

    private fun generateBangunRuangQuestions(count: Int): List<Question> {
        val questions = mutableListOf<Question>()
        val shapes = listOf("Kubus", "Balok", "Tabung")

        repeat(count) { i ->
            val shape = shapes.random()
            val question = when (shape) {
                "Kubus" -> generateKubusQuestion(i + 1)
                "Balok" -> generateBalokQuestion(i + 1)
                else -> generateTabungQuestion(i + 1)
            }
            questions.add(question)
        }

        return questions
    }

    private fun generateKubusQuestion(id: Int): Question {
        val sisi = Random.nextInt(4, 12)
        val isVolume = Random.nextBoolean()

        return if (isVolume) {
            val answer = (sisi * sisi * sisi).toDouble()
            Question(
                id = id,
                shape = "Kubus",
                questionText = "Hitung volume kubus dengan sisi $sisi cm",
                params = mapOf("sisi" to sisi),
                correctAnswer = answer,
                formula = "Volume = sisi³",
                options = generateOptions(answer)
            )
        } else {
            val answer = (6 * sisi * sisi).toDouble()
            Question(
                id = id,
                shape = "Kubus",
                questionText = "Hitung luas permukaan kubus dengan sisi $sisi cm",
                params = mapOf("sisi" to sisi),
                correctAnswer = answer,
                formula = "Luas Permukaan = 6 × sisi²",
                options = generateOptions(answer)
            )
        }
    }

    private fun generateBalokQuestion(id: Int): Question {
        val panjang = Random.nextInt(6, 15)
        val lebar = Random.nextInt(5, 12)
        val tinggi = Random.nextInt(4, 10)
        val isVolume = Random.nextBoolean()

        return if (isVolume) {
            val answer = (panjang * lebar * tinggi).toDouble()
            Question(
                id = id,
                shape = "Balok",
                questionText = "Hitung volume balok",
                params = mapOf("panjang" to panjang, "lebar" to lebar, "tinggi" to tinggi),
                correctAnswer = answer,
                formula = "Volume = p × l × t",
                options = generateOptions(answer)
            )
        } else {
            val answer = (2 * (panjang * lebar + panjang * tinggi + lebar * tinggi)).toDouble()
            Question(
                id = id,
                shape = "Balok",
                questionText = "Hitung luas permukaan balok",
                params = mapOf("panjang" to panjang, "lebar" to lebar, "tinggi" to tinggi),
                correctAnswer = answer,
                formula = "LP = 2 × (pl + pt + lt)",
                options = generateOptions(answer)
            )
        }
    }

    private fun generateTabungQuestion(id: Int): Question {
        val jariJari = Random.nextInt(5, 10)
        val tinggi = Random.nextInt(8, 15)
        val answer = 3.14 * jariJari * jariJari * tinggi

        return Question(
            id = id,
            shape = "Tabung",
            questionText = "Hitung volume tabung (π = 3.14)",
            params = mapOf("jari-jari" to jariJari, "tinggi" to tinggi),
            correctAnswer = answer,
            formula = "Volume = π × r² × t",
            options = generateOptions(answer)
        )
    }

    private fun generateOptions(correctAnswer: Double): List<Double> {
        val options = mutableListOf(correctAnswer)

        repeat(3) {
            var wrongAnswer: Double
            do {
                val deviation = Random.nextInt(10, 50)
                wrongAnswer = if (Random.nextBoolean()) {
                    correctAnswer + deviation
                } else {
                    (correctAnswer - deviation).coerceAtLeast(1.0)
                }
            } while (options.any { kotlin.math.abs(it - wrongAnswer) < 1.0 })
            options.add(wrongAnswer)
        }

        return options.shuffled()
    }
}