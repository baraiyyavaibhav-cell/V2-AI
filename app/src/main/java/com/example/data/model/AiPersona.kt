package com.example.data.model

import androidx.compose.ui.graphics.Color

enum class PersonaMode(
    val key: String,
    val title: String,
    val subtitle: String,
    val iconSymbol: String,
    val colorHex: Long,
    val description: String,
    val defaultSystemPrompt: String
) {
    CHATGPT(
        key = "chatgpt",
        title = "ChatGPT Mode",
        subtitle = "Logic & Brainstorming",
        iconSymbol = "🧠",
        colorHex = 0xFF10A37F,
        description = "Structured brainstorming, logical problem solving, and adaptive conversational depth.",
        defaultSystemPrompt = "Focus on logical breakdown, step-by-step clarity, and practical problem solving."
    ),
    GEMINI(
        key = "gemini",
        title = "Gemini Mode",
        subtitle = "Data & Multimodal Depth",
        iconSymbol = "✨",
        colorHex = 0xFF1A73E8,
        description = "Massive context analysis, real-time data synthesis, and multimodal reasoning.",
        defaultSystemPrompt = "Synthesize data, extract key insights, and connect multidimensional information."
    ),
    CLAUDE(
        key = "claude",
        title = "Claude Mode",
        subtitle = "Code & Precision Writing",
        iconSymbol = "📜",
        colorHex = 0xFFD97706,
        description = "Advanced coding, structural precision, deep analytical reading, and nuanced literature.",
        defaultSystemPrompt = "Deliver elegant architecture, strict structural accuracy, and polished prose."
    ),
    PERPLEXITY(
        key = "perplexity",
        title = "Perplexity Mode",
        subtitle = "Search & Research",
        iconSymbol = "🔍",
        colorHex = 0xFF00B4D8,
        description = "Fact-verified research engine with structured references, citations, and analytical rigor.",
        defaultSystemPrompt = "Provide verified facts, structural summaries, and research-backed perspective."
    ),
    MIDJOURNEY_DALLE(
        key = "midjourney_dalle",
        title = "Midjourney & DALL-E Mode",
        subtitle = "Image Prompting",
        iconSymbol = "🎨",
        colorHex = 0xFF9333EA,
        description = "Hyper-detailed artistic prompt engineering with parameter tags (--ar, --v, lighting, lens).",
        defaultSystemPrompt = "Craft photorealistic and artistic image prompts with aspect ratios, lighting, camera angles, and style tags."
    ),
    ADOBE_FIREFLY(
        key = "adobe_firefly",
        title = "Adobe Firefly Mode",
        subtitle = "Design & Vector Layout",
        iconSymbol = "📐",
        colorHex = 0xFFEC4899,
        description = "Layer-based graphics, vector composition rules, color theory, and commercial design specs.",
        defaultSystemPrompt = "Provide precise layer composition, color palette hex codes, and vector design parameters."
    ),
    SORA_RUNWAY(
        key = "sora_runway",
        title = "Sora & Runway Mode",
        subtitle = "Video & Motion Prompting",
        iconSymbol = "🎬",
        colorHex = 0xFFEF4444,
        description = "Cinematic video generation prompts with camera movements, lens choices, lighting, and FPS.",
        defaultSystemPrompt = "Generate scene-by-scene cinematic text-to-video prompts with explicit camera direction and motion vectors."
    ),
    ELEVENLABS(
        key = "elevenlabs",
        title = "ElevenLabs Mode",
        subtitle = "Audio & Expressive Voice",
        iconSymbol = "🎙️",
        colorHex = 0xFF6366F1,
        description = "Expressive TTS scripts with emotional markers, pacing cues, tone notes, and voice direction.",
        defaultSystemPrompt = "Write expressive vocal scripts with audio cue markers ([Tone: Dramatic], [Pause: 1s], [Emphasis])."
    );

    val badgeColor: Color
        get() = Color(colorHex)
}

data class AiPersonaState(
    val mode: PersonaMode,
    val isActive: Boolean = true,
    val temperature: Float = 0.7f,
    val customPrompt: String = mode.defaultSystemPrompt
)
