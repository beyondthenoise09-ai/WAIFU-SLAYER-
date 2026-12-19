package moe.rukamori.archivetune.ui.waifuslayer

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WaifuLiquidGlassNavBar(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .fillMaxWidth()
            .height(62.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Brush.verticalGradient(listOf(Color(0xFF222230).copy(alpha = 0.78f), Color(0xFF101018).copy(alpha = 0.88f))))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.28f), Color.White.copy(alpha = 0.06f), Color(0xFF9C7BFF).copy(alpha = 0.25f))),
                shape = RoundedCornerShape(32.dp)
            )
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        tabs.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            val pillScale by animateFloatAsState(
                targetValue = if (selected) 1f else 0.94f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                label = "tabScale"
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(46.dp)
                    .graphicsLayer { scaleX = pillScale; scaleY = pillScale }
                    .clip(RoundedCornerShape(24.dp))
                    .background(if (selected) Color.White.copy(alpha = 0.14f) else Color.Transparent)
                    .clickable { onSelect(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(label, color = if (selected) Color.White else Color(0xFF9E9EB0), fontSize = 12.5.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
            }
        }
    }
}

@Composable
fun WaifuPremiumPlayerView(
    style: WaifuPlayerStyle,
    title: String,
    artist: String,
    progress: Float,
    currentTime: String,
    totalTime: String,
    isPlaying: Boolean,
    accentColor: Color,
    artworkContent: @Composable (Modifier) -> Unit,
    onSeek: (Float) -> Unit,
    onPlayPause: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    defaultPlayerContent: @Composable () -> Unit
) {
    if (style == WaifuPlayerStyle.DEFAULT) {
        defaultPlayerContent()
        return
    }

    val artScale by animateFloatAsState(
        targetValue = if (isPlaying) 1f else 0.90f,
        animationSpec = spring(Spring.DampingRatioLowBouncy, Spring.StiffnessLow),
        label = "artScale"
    )
    val vinylTransition = rememberInfiniteTransition(label = "vinylSpin")
    val vinylAngle by vinylTransition.animateFloat(0f, 360f, infiniteRepeatable(tween(9000, easing = LinearEasing)), label = "vinylAngle")

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF07070B))) {
        artworkContent(
            Modifier.fillMaxSize()
                .blur(if (style == WaifuPlayerStyle.APPLE_GLASS) 55.dp else 32.dp)
                .graphicsLayer {
                    alpha = when (style) {
                        WaifuPlayerStyle.APPLE_GLASS -> 0.52f
                        WaifuPlayerStyle.SPOTIFY_CANVAS -> 0.34f
                        else -> 0.22f
                    }
                }
        )
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.25f), Color(0xFF09090F).copy(alpha = 0.85f), Color.Black.copy(alpha = 0.96f)))
            )
        )
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier.clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = 0.10f)).border(1.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(50)).padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text("WAIFU SLAYER • ${style.title.uppercase()}", color = Color.White.copy(alpha = 0.9f), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            }

            when (style) {
                WaifuPlayerStyle.VINYL_3D -> {
                    Box(
                        modifier = Modifier.size(286.dp)
                            .graphicsLayer { rotationZ = if (isPlaying) vinylAngle else 0f; scaleX = artScale; scaleY = artScale }
                            .clip(CircleShape).background(Color(0xFF121216)).border(14.dp, Color(0xFF1D1D24), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        artworkContent(Modifier.size(196.dp).clip(CircleShape))
                        Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color.Black).border(2.dp, style.accent, CircleShape))
                    }
                }
                WaifuPlayerStyle.CYBER_WAVE -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier.size(250.dp).graphicsLayer { scaleX = artScale; scaleY = artScale }
                                .clip(RoundedCornerShape(28.dp)).border(2.dp, style.accent, RoundedCornerShape(28.dp))
                        ) { artworkContent(Modifier.fillMaxSize()) }
                        Spacer(Modifier.height(18.dp))
                        CyberSpectrumWave(isPlaying = isPlaying, color = style.accent)
                    }
                }
                else -> {
                    val corner = if (style == WaifuPlayerStyle.APPLE_GLASS) 26.dp else 14.dp
                    Box(
                        modifier = Modifier.fillMaxWidth().aspectRatio(1f).graphicsLayer { scaleX = artScale; scaleY = artScale }
                            .clip(RoundedCornerShape(corner)).border(1.dp, Color.White.copy(alpha = if (style == WaifuPlayerStyle.APPLE_GLASS) 0.22f else 0.08f), RoundedCornerShape(corner))
                    ) { artworkContent(Modifier.fillMaxSize()) }
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(26.dp))
                    .background(if (style == WaifuPlayerStyle.APPLE_GLASS) Color.White.copy(alpha = 0.10f) else Color.Transparent)
                    .padding(if (style == WaifuPlayerStyle.APPLE_GLASS) 18.dp else 4.dp)
            ) {
                Text(title, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(3.dp))
                Text(artist, color = Color(0xFFB5B5C5), fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(12.dp))
                Slider(
                    value = progress.coerceIn(0f, 1f),
                    onValueChange = onSeek,
                    colors = SliderDefaults.colors(
                        thumbColor = Color.White,
                        activeTrackColor = if (style == WaifuPlayerStyle.SPOTIFY_CANVAS) Color(0xFF1DB954) else accentColor,
                        inactiveTrackColor = Color.White.copy(alpha = 0.20f)
                    )
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(currentTime, color = Color(0xFFA0A0B0), fontSize = 11.sp)
                    Text(totalTime, color = Color(0xFFA0A0B0), fontSize = 11.sp)
                }
                Spacer(Modifier.height(14.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    Text("⏮", color = Color.White, fontSize = 26.sp, modifier = Modifier.clip(CircleShape).clickable { onPrevious() }.padding(12.dp))
                    Box(
                        modifier = Modifier.size(66.dp).clip(CircleShape)
                            .background(if (style == WaifuPlayerStyle.SPOTIFY_CANVAS) Color.White else style.accent)
                            .clickable { onPlayPause() },
                        contentAlignment = Alignment.Center
                    ) { PlayPauseGlyph(isPlaying = isPlaying, tint = Color.Black, modifier = Modifier.size(22.dp)) }
                    Text("⏭", color = Color.White, fontSize = 26.sp, modifier = Modifier.clip(CircleShape).clickable { onNext() }.padding(12.dp))
                }
            }
        }
    }
}

@Composable
private fun CyberSpectrumWave(isPlaying: Boolean, color: Color) {
    val infinite = rememberInfiniteTransition(label = "cyberSpec")
    val phase by infinite.animateFloat(0f, 6.283f, infiniteRepeatable(tween(1100, easing = LinearEasing)), label = "specPhase")
    Canvas(modifier = Modifier.fillMaxWidth().height(34.dp)) {
        val bars = 24
        val w = size.width / (bars * 1.8f)
        val step = size.width / bars
        for (i in 0 until bars) {
            val wave = if (isPlaying) (kotlin.math.sin(phase + i * 0.55f).toFloat() * 0.4f + 0.55f) else 0.18f
            val h = size.height * wave.coerceIn(0.15f, 1f)
            drawRoundRect(color.copy(alpha = 0.85f), Offset(i * step + (step - w) / 2f, (size.height - h) / 2f), Size(w, h), CornerRadius(w / 2f, w / 2f))
        }
    }
}
