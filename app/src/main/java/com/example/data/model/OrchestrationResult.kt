package com.example.data.model

data class OrchestrationResult(
    val id: Long = 0,
    val queryText: String,
    val cognitiveSynthesis: List<String>, // List of short, practical sentences (under 10 words each)
    val textPerspective: TextResearchPerspective,
    val visualPerspective: VisualCreativePerspective,
    val motionPerspective: MotionAudioPerspective,
    val activatedPersonas: List<String>,
    val isFavorite: Boolean = false,
    val category: String = "General",
    val timestamp: Long = System.currentTimeMillis()
)

data class TextResearchPerspective(
    val title: String = "Text & Research Angle",
    val modeBadge: String = "ChatGPT + Claude + Perplexity Mode",
    val deepSolution: String,
    val analyticalBreakdown: List<String>,
    val verifiedFactsOrCode: String? = null
)

data class VisualCreativePerspective(
    val title: String = "Visual & Creative Angle",
    val modeBadge: String = "Midjourney + DALL-E + Firefly Mode",
    val primaryPrompt: String,
    val aspectRatioOptions: List<String> = listOf("16:9", "1:1", "9:16", "21:9"),
    val selectedAspectRatio: String = "16:9",
    val parameters: String = "--ar 16:9 --v 6.1 --stylize 250 --raw",
    val styleTags: List<String> = listOf("Cinematic Lighting", "Octane Render", "Photorealistic", "8k"),
    val designLayerInstructions: String? = null
)

data class MotionAudioPerspective(
    val title: String = "Motion & Audio Angle",
    val modeBadge: String = "Sora + Runway + ElevenLabs Mode",
    val videoPrompt: String,
    val cameraMovement: String,
    val voiceoverScript: String, // Script with audio markers like [Tone: Dramatic], [Pause: 1.5s]
    val audioSetting: String = "Voice: Deep Baritone | Emotion: Inspiring | Tempo: 110 BPM"
)
