package com.daniel.recyclingquiz.domain

class QuizSession(val questions: List<QuizQuestion>) {
    var currentIndex: Int = 0
        private set
    var score: Int = 0
        private set
    var selectedOptionIndex: Int? = null
        private set
    var isSubmitted: Boolean = false
        private set

    fun currentQuestion(): QuizQuestion {
        return questions[currentIndex]
    }

    fun selectOption(index: Int) {
        if (!isSubmitted && index in currentQuestion().options.indices) {
            selectedOptionIndex = index
        }
    }

    fun submitAnswer(): Boolean {
        val selected = selectedOptionIndex ?: return false
        if (isSubmitted) return false

        isSubmitted = true
        val correct = currentQuestion().isCorrect(selected)
        if (correct) {
            score++
        }
        return correct
    }

    fun isSelectedCorrect(): Boolean {
        val selected = selectedOptionIndex ?: return false
        return currentQuestion().isCorrect(selected)
    }

    fun nextQuestion(): Boolean {
        if (currentIndex < questions.lastIndex) {
            currentIndex++
            selectedOptionIndex = null
            isSubmitted = false
            return true
        }
        return false
    }

    fun getActionButtonText(): String {
        return when {
            !isSubmitted -> "Submit Answer"
            currentIndex == questions.lastIndex -> "See Results"
            (currentIndex + 1) % 4 == 0 -> "Next Topic"
            else -> "Next Question"
        }
    }
    //Reset data on retry quiz
    fun reset() {
        currentIndex = 0
        score = 0
        selectedOptionIndex = null
        isSubmitted = false
    }
}