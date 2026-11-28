package com.sabry.flashcards

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import java.util.Calendar

private val Application.store by preferencesDataStore("settings")
private val DARK = booleanPreferencesKey("dark")

private fun monthStart(): Long {
    val c = Calendar.getInstance()
    c.set(Calendar.DAY_OF_MONTH, 1)
    c.set(Calendar.HOUR_OF_DAY, 0)
    c.set(Calendar.MINUTE, 0)
    c.set(Calendar.SECOND, 0)
    c.set(Calendar.MILLISECOND, 0)
    return c.timeInMillis
}

class AppViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDb.get(app).items()
    val query = MutableStateFlow("")

    val items: StateFlow<List<Flashcard>> = combine(dao.all(), query) { list, q ->
        if (q.isBlank()) list else list.filter { it.question.contains(q, true) || it.answer.contains(q, true) || it.group.contains(q, true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val categories: StateFlow<List<CatTotal>> = dao.byCategory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dark: StateFlow<Boolean?> = getApplication<Application>().store.data
        .map { it[DARK] }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun setDark(v: Boolean) {
        viewModelScope.launch { getApplication<Application>().store.edit { it[DARK] = v } }
    }

    suspend fun load(id: Long): Flashcard? = dao.get(id)

    fun save(item: Flashcard) {
        viewModelScope.launch { dao.upsert(item) }
    }

    fun delete(item: Flashcard) {
        viewModelScope.launch { dao.delete(item) }
    }
}
