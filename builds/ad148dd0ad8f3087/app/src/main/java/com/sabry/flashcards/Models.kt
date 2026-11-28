package com.sabry.flashcards

import androidx.compose.runtime.*

data class Card(val id: Long, val question: String, val answer: String, val groupId: Long)
data class Group(val id: Long, val name: String, val color: String)

val DEFAULT_GROUP_NAME = "مجموعتي"
val APP_NAME = "بطاقتي التعليمية"
