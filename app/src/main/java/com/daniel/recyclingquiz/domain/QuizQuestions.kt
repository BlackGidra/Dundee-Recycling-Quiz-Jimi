package com.daniel.recyclingquiz.domain

data class QuizQuestions(
    val topicTitle: String,
    val tip: String,
    val questions: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)
