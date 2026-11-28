package com.sabry.mynotes

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String = "",
    val content: String = "",
    val date: Long = 0,
    val category: String = "عام"
)

val Categories = listOf("عام", "عمل", "شخصي", "أفكار")
