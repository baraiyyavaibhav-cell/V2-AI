package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversation_threads")
data class ConversationThreadEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val initialQuery: String,
    val activePersonaKeysJson: String,
    val timestamp: Long = System.currentTimeMillis()
)
