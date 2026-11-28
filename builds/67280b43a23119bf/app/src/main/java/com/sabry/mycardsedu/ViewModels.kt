package com.sabry.mycardsedu

import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GroupsViewModel(
    private val groupDao: GroupDao,
    private val cardDao: CardDao
) : AndroidViewModel(application) {

    private val _groups = MutableStateFlow<List<Group>>(emptyList())
    val groups: StateFlow<List<Group>> = _groups.asStateFlow()

    init {
        loadGroups()
    }

    private fun loadGroups() {
        viewModelScope.launch {
            val list = groupDao.getAll()
            _groups.value = list
        }
    }

    fun addGroup(name: String) {
        viewModelScope.launch {
            val newGroup = Group(id = 0, name = name, cardCount = 0)
            groupDao.insert(newGroup)
            loadGroups()
        }
    }

    fun deleteGroup(group: Group) {
        viewModelScope.launch {
            groupDao.delete(group)
            loadGroups()
        }
    }
}

class QuizViewModel(
    private val cardDao: CardDao
) : AndroidViewModel(application) {

    private val _currentCard = MutableStateFlow<Card?>(null)
    val currentCard: StateFlow<Card?> = _currentCard.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()

    private val _isFlipped = MutableStateFlow(false)
    val isFlipped: StateFlow<Boolean> = _isFlipped.asStateFlow()

    private var currentCards = mutableListOf<Card>()
    private var currentIndex = 0

    fun loadCardsForGroup(groupId: Long) {
        viewModelScope.launch {
            val cards = cardDao.getByGroup(groupId)
            currentCards = cards.toMutableList()
            currentIndex = 0
            _score.value = 0
            _isFlipped.value = false
            if (currentCards.isNotEmpty()) {
                _currentCard.value = currentCards[0]
            } else {
                _currentCard.value = null
            }
        }
    }

    fun flipCard() {
        _isFlipped.value = !_isFlipped.value
    }

    fun nextCard() {
        if (currentCards.isNotEmpty()) {
            currentIndex = (currentIndex + 1) % currentCards.size
            _currentCard.value = currentCards[currentIndex]
            _isFlipped.value = false
        }
    }

    fun recordAnswer(isCorrect: Boolean) {
        if (isCorrect) {
            _score.value = _score.value + 1
        }
    }
}
