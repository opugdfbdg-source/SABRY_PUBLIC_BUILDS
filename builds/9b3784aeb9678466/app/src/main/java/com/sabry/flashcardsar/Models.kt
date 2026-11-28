package com.sabry.flashcardsar

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "groups")
data class Group(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String
)

@Entity(tableName = "cards")
data class Card(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val groupId: Long,
    val question: String,
    val answer: String
)

val DefaultGroups: List<Group> = listOf(
    Group(1, "مفردات اللغة", "كلمات يومية"),
    Group(2, "علوم", "حقائق علمية")
)

val DefaultCards: List<Card> = listOf(
    Card(1, 1, "ما معنى Hello؟", "مرحباً"),
    Card(2, 1, "ما معنى Goodbye؟", "مع السلامة")
)
