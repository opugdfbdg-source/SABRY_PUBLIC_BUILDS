package com.sabry.mycards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class Card(val id: Int, val question: String, val answer: String, val isFavorite: Boolean = false)

class CardsViewModel : ViewModel() {
    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards: StateFlow<List<Card>> = _cards.asStateFlow()

    private var nextId = 1

    init {
        // Initialize with some sample data if empty
        if (_cards.value.isEmpty()) {
            addCard("ما هي عاصمة مصر؟", "القاهرة")
            addCard("ما هو أكبر كوكب في المجموعة الشمسية؟", "المشتري")
            addCard("كم عدد أيام السنة الكبيسة؟", "366 يوم")
        }
    }

    fun addCard(question: String, answer: String) {
        if (question.isBlank() || answer.isBlank()) return
        val newCard = Card(nextId++, question.trim(), answer.trim())
        val updated = _cards.value.toMutableList()
        updated.add(0, newCard)
        _cards.value = updated
    }

    fun getCards(): List<Card> = _cards.value

    fun deleteCard(id: Int) {
        val updated = _cards.value.filterNot { it.id == id }
        _cards.value = updated
    }

    fun toggleFavorite(id: Int) {
        val updated = _cards.value.map { card ->
            if (card.id == id) card.copy(isFavorite = !card.isFavorite) else card
        }
        _cards.value = updated
    }

    fun getRandomCard(): Card? {
        val list = _cards.value
        if (list.isEmpty()) return null
        return list.random()
    }

    fun getQuizCards(count: Int = 5): List<Card> {
        val list = _cards.value
        if (list.isEmpty()) return emptyList()
        return list.shuffled().take(count)
    }
}
