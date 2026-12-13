package com.daniel.recyclingquiz.domain

data class QuizQuestion(
    val id: Int,
    val topicTitle: String,
    val questionNumber: Int,
    val tip: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
){
    //check if answer is correct
    fun isCorrect(selectedIndex: Int): Boolean{
        return selectedIndex == correctAnswerIndex
    }

    //progress bar progression
    fun getTopicProgress(): Float{
        return questionNumber / 4f
    }
}
