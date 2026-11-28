package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Models.kt - تحتوي على الكائنات الأساسية للبيانات والنصوص الثابتة للواجهة.

data class Group(val id: String, val name: String, val description: String)
data class Card(val id: String, val groupId: String, val front: String, val back: String)

val defaultGroups: List<Group> = listOf(
    Group("1", "مفردات يومية", "كلمات شائعة"),
    Group("2", "أسماء الأماكن", "مدن ودول")
)

@Composable
fun GroupsScreen(
    groups: List<Group>,
    onGroupClick: (String) -> Unit,
    onAddGroup: () -> Unit
) {
    AppScreen(
        title = "المجموعات",
        onBack = null,
        actions = {
            IconButton(onClick = onAddGroup) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة مجموعة")
            }
        }
    ) {
        if (groups.isEmpty()) {
            EmptyState(text = "لا توجد مجموعات. أضف مجموعة جديدة.")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)
            ) {
                items(groups) { group ->
                    ChoiceCard(
                        text = group.name,
                        state = 0,
                        enabled = true,
                        onClick = { onGroupClick(group.id) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = group.name,
                                modifier = Modifier.weight(1f),
                                fontSize = 18.sp,
                                textAlign = TextAlign.Start
                            )
                            IconButton(onClick = { /* Edit logic */ }) {
                                Icon(Icons.Filled.Edit, contentDescription = "تعديل")
                            }
                            IconButton(onClick = { /* Delete logic */ }) {
                                Icon(Icons.Filled.Delete, contentDescription = "حذف")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CardsScreen(
    cards: List<Card>,
    onBack: () -> Unit,
    onAddCard: () -> Unit
) {
    var currentCardIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(false) }

    AppScreen(
        title = "البطاقات",
        onBack = onBack,
        actions = {
            IconButton(onClick = onAddCard) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة بطاقة")
            }
            IconButton(onClick = { isFavorite = !isFavorite }) {
                Icon(
                    if (isFavorite) Icons.Filled.Star else Icons.Outlined.Star,
                    contentDescription = "مفضل"
                )
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات. أضف بطاقة جديدة.")
        } else {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(24.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    onClick = { isFlipped = !isFlipped },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                    ) {
                        Text(
                            text = if (isFlipped) cards[currentCardIndex].back else cards[currentCardIndex].front,
                            fontSize = 24.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
                ) {
                    SoftButton(
                        text = "السابق",
                        onClick = {
                            if (currentCardIndex > 0) {
                                currentCardIndex--
                                isFlipped = false
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                    SoftButton(
                        text = "التالي",
                        onClick = {
                            if (currentCardIndex < cards.size - 1) {
                                currentCardIndex++
                                isFlipped = false
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun AddCardScreen(
    groupId: String,
    onSave: (Card) -> Unit,
    onBack: () -> Unit
) {
    var frontText by remember { mutableStateOf("") }
    var backText by remember { mutableStateOf("") }
    var isSaving by remember { mutableStateOf(false) }

    AppScreen(
        title = "إضافة بطاقة",
        onBack = onBack,
        actions = {
            IconButton(onClick = {
                if (frontText.isNotBlank() && backText.isNotBlank()) {
                    isSaving = true
                    onSave(Card(
                        id = System.currentTimeMillis().toString(),
                        groupId = groupId,
                        front = frontText,
                        back = backText
                    ))
                    isSaving = false
                }
            }) {
                Icon(Icons.Filled.Check, contentDescription = "حفظ")
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)
        ) {
            androidx.compose.material3.OutlinedTextField(
                value = frontText,
                onValueChange = { frontText = it },
                label = { Text("الوجه الأمامي") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            androidx.compose.material3.OutlinedTextField(
                value = backText,
                onValueChange = { backText = it },
                label = { Text("الوجه الخلفي") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            BigButton(
                text = "حفظ البطاقة",
                onClick = {
                    if (frontText.isNotBlank() && backText.isNotBlank()) {
                        isSaving = true
                        onSave(Card(
                            id = System.currentTimeMillis().toString(),
                            groupId = groupId,
                            front = frontText,
                            back = backText
                        ))
                        isSaving = false
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun AppRoot() {
    var currentScreen by remember { mutableStateOf<String>("groups") }
    var selectedGroupId by remember { mutableStateOf<String?>(null) }
    var groups by remember { mutableStateOf(defaultGroups) }
    var cards by remember { mutableStateOf(mutableStateListOf<Card>()) }

    when (currentScreen) {
        "groups" -> GroupsScreen(
            groups = groups,
            onGroupClick = { groupId ->
                selectedGroupId = groupId
                currentScreen = "cards"
            },
            onAddGroup = {
                groups = groups + Group(
                    id = System.currentTimeMillis().toString(),
                    name = "مجموعة جديدة",
                    description = "وصف المجموعة"
                )
            }
        )
        "cards" -> CardsScreen(
            cards = cards.filter { it.groupId == selectedGroupId },
            onBack = { currentScreen = "groups" },
            onAddCard = {
                cards.add(Card(
                    id = System.currentTimeMillis().toString(),
                    groupId = selectedGroupId ?: "1",
                    front = "بطاقة جديدة",
                    back = "وصف البطاقة"
                ))
            }
        )
    }
}
