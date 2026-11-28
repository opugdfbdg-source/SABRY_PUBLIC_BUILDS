package com.sabry.flashcards

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "card_groups")
data class CardGroup(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val name: String
)

@Entity(tableName = "flash_cards")
data class FlashCard(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val groupId: Long,
    val question: String,
    val answer: String
)

fun newCard(id: Long, groupId: Long, question: String, answer: String): FlashCard {
    return FlashCard(id, groupId, question, answer)
}

fun newGroup(id: Long, name: String): CardGroup {
    return CardGroup(id, name)
}
