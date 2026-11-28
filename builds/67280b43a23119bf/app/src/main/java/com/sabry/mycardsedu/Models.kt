package com.sabry.mycardsedu

data class Card(val id: Long, val question: String, val answer: String, val groupId: Long)
data class Group(val id: Long, val name: String, val cardCount: Int)

val sampleGroups: List<Group> = listOf(
    Group(1, "مجموعة الترحيب", 0)
)

val sampleCards: List<Card> = listOf(
    Card(1, "ما هو Kotlin؟", "لغة برمجة حديثة للأندرويد", 1),
    Card(2, "ما هو Compose؟", "إطار عمل لبناء واجهات المستخدم", 1)
)
