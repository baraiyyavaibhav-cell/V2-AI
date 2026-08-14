package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "persona_configs")
data class PersonaConfigEntity(
    @PrimaryKey val modeKey: String,
    val isActive: Boolean,
    val temperature: Float,
    val customPrompt: String
)
