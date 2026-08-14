package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.TextSnippet
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.MotionAudioPerspective
import com.example.data.model.TextResearchPerspective
import com.example.data.model.VisualCreativePerspective
import com.example.ui.theme.CyberAmber
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.CyberPink
import com.example.ui.theme.CyberViolet

@Composable
fun TextResearchPerspectiveCard(
    perspective: TextResearchPerspective,
    modifier: Modifier = Modifier
) {
    PerspectiveContainer(
        title = "📝 Text & Research Angle",
        badgeText = perspective.modeBadge,
        accentColor = CyberCyan,
        icon = Icons.Default.TextSnippet,
        copyText = "${perspective.deepSolution}\n\n${perspective.verifiedFactsOrCode ?: ""}",
        modifier = modifier
    ) {
        Text(
            text = perspective.deepSolution,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Analytical Breakdown:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CyberCyan
        )

        perspective.analyticalBreakdown.forEach { item ->
            Text(
                text = "• $item",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 2.dp)
            )
        }

        perspective.verifiedFactsOrCode?.let { code ->
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Code / Structural Data:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = CyberAmber
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0F172A))
                    .border(1.dp, Color(0xFF334155), RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = code,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    color = Color(0xFF38BDF8)
                )
            }
        }
    }
}

@Composable
fun VisualCreativePerspectiveCard(
    perspective: VisualCreativePerspective,
    modifier: Modifier = Modifier
) {
    PerspectiveContainer(
        title = "🎨 Visual & Creative Angle",
        badgeText = perspective.modeBadge,
        accentColor = CyberViolet,
        icon = Icons.Default.Palette,
        copyText = perspective.primaryPrompt + " " + perspective.parameters,
        modifier = modifier
    ) {
        Text(
            text = "Midjourney / DALL-E 3 Prompt:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CyberViolet
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF1E1B4B))
                .border(1.dp, CyberViolet.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text(
                text = perspective.primaryPrompt,
                fontSize = 13.sp,
                color = Color.White,
                lineHeight = 18.sp
            )
        }

        Row(
            modifier = Modifier.padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            perspective.styleTags.forEach { tag ->
                SuggestionChip(
                    onClick = {},
                    label = { Text(text = tag, fontSize = 10.sp, color = CyberViolet) }
                )
            }
        }

        Text(
            text = "Parameters: ${perspective.parameters}",
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        perspective.designLayerInstructions?.let { layers ->
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Adobe Firefly Layout Spec:",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = CyberPink
            )
            Text(
                text = layers,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun MotionAudioPerspectiveCard(
    perspective: MotionAudioPerspective,
    modifier: Modifier = Modifier
) {
    PerspectiveContainer(
        title = "🎬 Motion & Audio Angle",
        badgeText = perspective.modeBadge,
        accentColor = CyberPink,
        icon = Icons.Default.Movie,
        copyText = "Sora Video: ${perspective.videoPrompt}\n\nElevenLabs Script: ${perspective.voiceoverScript}",
        modifier = modifier
    ) {
        Text(
            text = "Sora / Runway Text-to-Video:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = CyberPink
        )
        Text(
            text = perspective.videoPrompt,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface,
            lineHeight = 18.sp,
            modifier = Modifier.padding(top = 2.dp, bottom = 6.dp)
        )

        Text(
            text = "Camera Vector: ${perspective.cameraMovement}",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
        )

        Spacer(modifier = Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.RecordVoiceOver,
                contentDescription = null,
                tint = CyberAmber,
                modifier = Modifier.padding(end = 6.dp)
            )
            Text(
                text = "ElevenLabs Expressive Voiceover Script:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = CyberAmber
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF1E293B))
                .border(1.dp, CyberAmber.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Column {
                Text(
                    text = perspective.voiceoverScript,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    color = Color(0xFFFDE047),
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = perspective.audioSetting,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PerspectiveContainer(
    title: String,
    badgeText: String,
    accentColor: Color,
    icon: ImageVector,
    copyText: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var expanded by remember { mutableStateOf(true) }
    val rotation by animateFloatAsState(if (expanded) 180f else 0f, label = "expand_rotation")
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .testTag("perspective_card_${title.take(10)}"),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = badgeText,
                        fontSize = 11.sp,
                        color = accentColor,
                        fontWeight = FontWeight.Medium
                    )
                }

                IconButton(
                    onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Synergy AI", copyText)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(context, "Copied perspective to clipboard!", Toast.LENGTH_SHORT).show()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "Copy",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.rotate(rotation)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 12.dp)
                ) {
                    content()
                }
            }
        }
    }
}
