package moe.rukamori.archivetune.ui.waifuslayer

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DynamicIslandMiniPlayer(
    title: String,
    artist: String,
    timeLabel: String,
    isPlaying: Boolean,
    accentColor: Color = Color(0xFF1ED760),
    artworkContent: @Composable (Modifier) -> Unit,
    brandBadgeContent: @Composable (Modifier) -> Unit,
    onPlayPauseClick: () -> Unit,
    onOpenFullPlayer: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(true) }

    Box(
        modifier = modifier.fillMaxWidth().padding(horizontal = if (expanded) 16.dp else 56.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF050507))
                .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(50))
                .animateContentSize(spring(Spring.DampingRatioLowBouncy, Spring.StiffnessMediumLow))
                .clickable { if (expanded) onOpenFullPlayer() else expanded = true }
                .padding(horizontal = if (expanded) 12.dp else 16.dp, vertical = if (expanded) 10.dp else 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                if (expanded) {
                    artworkContent(Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)))
                    Spacer(Modifier.width(12.dp))
                }
                AnimatedEqBars(isPlaying = isPlaying, color = accentColor, modifier = Modifier.size(18.dp, 16.dp))
                Spacer(Modifier.width(8.dp))
                Text(timeLabel, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Medium)

                if (expanded) {
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(artist, color = Color(0xFF9C9CA8), fontSize = 11.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (expanded) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFF2A2A2E)).clickable { onPlayPauseClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        PlayPauseGlyph(isPlaying = isPlaying, tint = Color.White)
                    }
                    Spacer(Modifier.width(8.dp))
                }
                Box(
                    modifier = Modifier.size(if (expanded) 34.dp else 24.dp).clip(CircleShape).clickable { expanded = !expanded },
                    contentAlignment = Alignment.Center
                ) {
                    brandBadgeContent(Modifier.fillMaxSize().clip(CircleShape))
                }
            }
        }
    }
}

@Composable
fun AnimatedEqBars(isPlaying: Boolean, color: Color, modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "eqBars")
    val b1 by infinite.animateFloat(0.25f, 1f, infiniteRepeatable(tween(420), RepeatMode.Reverse), label = "b1")
    val b2 by infinite.animateFloat(0.9f, 0.2f, infiniteRepeatable(tween(530), RepeatMode.Reverse), label = "b2")
    val b3 by infinite.animateFloat(0.35f, 0.85f, infiniteRepeatable(tween(380), RepeatMode.Reverse), label = "b3")

    Canvas(modifier = modifier) {
        val heights = if (isPlaying) listOf(b1, b2, b3) else listOf(0.3f, 0.45f, 0.3f)
        val barW = size.width / 5f
        heights.forEachIndexed { idx, frac ->
            val h = size.height * frac
            drawRoundRect(color, Offset(idx * barW * 2f, size.height - h), Size(barW, h), CornerRadius(barW / 2f, barW / 2f))
        }
    }
}

@Composable
fun PlayPauseGlyph(isPlaying: Boolean, tint: Color, modifier: Modifier = Modifier.size(16.dp)) {
    Canvas(modifier = modifier) {
        if (isPlaying) {
            val w = size.width * 0.28f
            drawRoundRect(tint, Offset(size.width * 0.15f, 0f), Size(w, size.height), CornerRadius(3f, 3f))
            drawRoundRect(tint, Offset(size.width * 0.57f, 0f), Size(w, size.height), CornerRadius(3f, 3f))
        } else {
            val path = Path().apply {
                moveTo(size.width * 0.2f, 0f)
                lineTo(size.width * 0.9f, size.height * 0.5f)
                lineTo(size.width * 0.2f, size.height)
                close()
            }
            drawPath(path, tint)
        }
    }
}
