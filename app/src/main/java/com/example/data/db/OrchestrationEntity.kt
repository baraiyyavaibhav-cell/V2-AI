package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orchestrations")
data class OrchestrationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val queryText: String,
    val cognitiveSynthesisJson: String, // JSON array or formatted string
    val textPerspectiveDeep: String,
    val textPerspectiveBreakdownJson: String,
    val textPerspectiveCode: String?,
    val visualPerspectivePrompt: String,
    val visualPerspectiveParams: String,
    val visualPerspectiveTagsJson: String,
    val visualPerspectiveDesignLayers: String?,
    val motionPerspectiveVideoPrompt: String,
    val motionPerspectiveCamera: String,
    val motionPerspectiveVoiceoverScript: String,
    val motionPerspectiveAudioSetting: String,
    val activatedPersonasJson: String,
    val isFavorite: Boolean = false,
    val category: String = "General",
    val timestamp: Long = System.currentTimeMillis()
)
