package com.sabry.flashcards

import kotlinx.coroutines.flow.update

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CardsViewModel : ViewModel() {
    private val _cards = MutableStateFlow<List<FlashCard>>(emptyList())
    val cards: StateFlow<List<FlashCard>> = _cards.asStateFlow()

    private val _groups = MutableStateFlow<List<CardGroup>>(emptyList())
    val groups: StateFlow<List<CardGroup>> = _groups.asStateFlow()

    init {
        loadAllData()
    }

    private fun loadAllData() {
        viewModelScope.launch {
            // Load groups first
            val groupList = loadGroups()
            _groups.value = groupList
            
            // Load all cards
            val cardList = loadCards()
            _cards.value = cardList
        }
    }

    fun loadCards(): List<FlashCard> {
        // In a real implementation, this would query the Room database
        // For now, we return the current state
        return _cards.value
    }

    fun getCardsByGroup(groupId: Long): List<FlashCard> {
        return _cards.value.filter { it.groupId == groupId }
    }

    fun addCard(card: FlashCard) {
        viewModelScope.launch {
            val currentCards = _cards.value.toMutableList()
            currentCards.add(card)
            _cards.value = currentCards
            
            // In a real implementation, this would save to Room database
            // db.flashCardDao.insert(card)
        }
    }

    fun addGroup(group: CardGroup) {
        viewModelScope.launch {
            val currentGroups = _groups.value.toMutableList()
            currentGroups.add(group)
            _groups.value = currentGroups
            
            // In a real implementation, this would save to Room database
            // db.cardGroupDao.insert(group)
        }
    }

    fun deleteGroup(groupId: Long) {
        viewModelScope.launch {
            val currentGroups = _groups.value.toMutableList()
            currentGroups.removeAll { it.id == groupId }
            _groups.value = currentGroups
            
            // Also delete all cards in this group
            val currentCards = _cards.value.toMutableList()
            currentCards.removeAll { it.groupId == groupId }
            _cards.value = currentCards
            
            // In a real implementation, this would delete from Room database
            // db.cardGroupDao.delete(groupId)
            // db.flashCardDao.deleteByGroup(groupId)
        }
    }

    fun deleteCard(cardId: Long) {
        viewModelScope.launch {
            val currentCards = _cards.value.toMutableList()
            currentCards.removeAll { it.id == cardId }
            _cards.value = currentCards
            
            // In a real implementation, this would delete from Room database
            // db.flashCardDao.delete(cardId)
        }
    }

    fun updateCard(card: FlashCard) {
        viewModelScope.launch {
            val currentCards = _cards.value.toMutableList()
            val index = currentCards.indexOfFirst { it.id == card.id }
            if (index != -1) {
                currentCards[index] = card
                _cards.value = currentCards
            }
            
            // In a real implementation, this would update in Room database
            // db.flashCardDao.update(card)
        }
    }
}
