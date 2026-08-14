package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberPink
import com.example.ui.theme.CyberViolet

@Composable
fun PromptLabScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .testTag("prompt_lab_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Column {
                    Text(
                        text = "MULTI-MODAL PROMPT LAB",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Generative tools engineered for Midjourney v6.1, DALL-E 3, Sora, Runway Gen-2, and ElevenLabs.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        item {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = CyberCyan,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = CyberCyan
                    )
                },
                modifier = Modifier.clip(RoundedCornerShape(12.dp))
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Image (MJ/DALL-E)", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    icon = { Icon(Icons.Default.Palette, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Video (Sora/Runway)", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    icon = { Icon(Icons.Default.Movie, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Audio (ElevenLabs)", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    icon = { Icon(Icons.Default.RecordVoiceOver, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }
        }

        item {
            when (selectedTab) {
                0 -> ImagePromptWorkshop(context)
                1 -> VideoPromptWorkshop(context)
                2 -> AudioScriptWorkshop(context)
            }
        }
    }
}

@Composable
private fun ImagePromptWorkshop(context: Context) {
    var subject by remember { mutableStateOf("Futuristic neon neural brain network floating in cyberpunk cityscape") }
    var aspectRatio by remember { mutableStateOf("16:9") }
    var style by remember { mutableStateOf("Cyberpunk Octane Render") }
    var lighting by remember { mutableStateOf("Volumetric Neon Cyan & Violet") }

    val fullPrompt = "$subject, $style, $lighting, hyper-realistic, photorealistic, 8k resolution, unreal engine 5 render --ar $aspectRatio --v 6.1 --stylize 300"

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Subject Concept:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberViolet)
            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CyberViolet)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Aspect Ratio Tag:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberViolet)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                listOf("16:9", "1:1", "9:16", "21:9").forEach { ratio ->
                    FilterChip(
                        selected = aspectRatio == ratio,
                        onClick = { aspectRatio = ratio },
                        label = { Text(ratio, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CyberViolet)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text("Generated Midjourney / DALL-E 3 Prompt:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberCyan)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0F172A))
                    .border(1.dp, CyberViolet, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Text(text = fullPrompt, fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = Color.White)
            }

            Button(
                onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("Prompt", fullPrompt))
                    Toast.makeText(context, "Copied Midjourney prompt!", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = CyberViolet),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Copy Midjourney Prompt", color = Color.White)
            }
        }
    }
}

@Composable
private fun VideoPromptWorkshop(context: Context) {
    var videoSubject by remember { mutableStateOf("Drone camera tracking cinematic flight above futuristic multi-AI matrix core") }
    var cameraMotion by remember { mutableStateOf("Orbit 180-degree sweep, 35mm lens, 60fps slow motion") }

    val fullVideoPrompt = "Sora Text-to-Video: $videoSubject. Camera Movement: $cameraMotion. Volumetric lighting, anamorphic lens flare, motion blur, photorealistic particle rendering."

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Video Subject & Scene:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberPink)
            OutlinedTextField(
                value = videoSubject,
                onValueChange = { videoSubject = it },
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CyberPink)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Camera Vector & Lens Direction:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberPink)
            OutlinedTextField(
                value = cameraMotion,
                onValueChange = { cameraMotion = it },
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CyberPink)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Generated Sora / Runway Prompt:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberPink)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0F172A))
                    .border(1.dp, CyberPink, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Text(text = fullVideoPrompt, fontFamily = FontFamily.Monospace, fontSize = 12.sp, color = Color.White)
            }

            Button(
                onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("Video Prompt", fullVideoPrompt))
                    Toast.makeText(context, "Copied Sora/Runway video prompt!", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = CyberPink),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Copy Sora / Runway Prompt", color = Color.White)
            }
        }
    }
}

@Composable
private fun AudioScriptWorkshop(context: Context) {
    var voiceScript by remember { mutableStateOf("[Tone: Inspiring & Deep] Welcome to the Synergy AI Orchestrator. [Pause: 1s] Combining ChatGPT logic, Claude precision, and Gemini data into unified clarity.") }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("ElevenLabs Vocal Script & Cues:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberAmber)
            OutlinedTextField(
                value = voiceScript,
                onValueChange = { voiceScript = it },
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                maxLines = 4,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CyberAmber)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Voice Settings Spec:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CyberCyan)
            Text("Voice: Adam (Deep Narrative) | Stability: 0.75 | Clarity: 0.85 | Style Exaggeration: 0.15", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Button(
                onClick = {
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    clipboard.setPrimaryClip(ClipData.newPlainText("Voice Script", voiceScript))
                    Toast.makeText(context, "Copied ElevenLabs script!", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = CyberAmber),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Copy ElevenLabs Script", color = Color.Black)
            }
        }
    }
}
