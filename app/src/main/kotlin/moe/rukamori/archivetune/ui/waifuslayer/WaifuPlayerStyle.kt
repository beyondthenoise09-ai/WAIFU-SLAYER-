package moe.rukamori.archivetune.ui.waifuslayer

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class WaifuPlayerStyle(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val accent: Color
) {
    DEFAULT("default", "Default Classic", "Original WAIFU SLAYER player layout", "DEFAULT", Color(0xFF9C7BFF)),
    APPLE_GLASS("apple_glass", "Apple Liquid Glass", "Frosted glass depth + fluid spring motion", "PRO", Color(0xFFE5E5EA)),
    SPOTIFY_CANVAS("spotify_canvas", "Spotify Canvas Pro", "AMOLED gradient bleed + crisp bold controls", "SMOOTH", Color(0xFF1DB954)),
    VINYL_3D("vinyl_3d", "3D Vinyl Turntable", "Rotating disc + realistic playback physics", "3D", Color(0xFFFF6B9D)),
    CYBER_WAVE("cyber_wave", "Cyber Neon Wave", "Live animated spectrum bars + neon halo", "ANIMATED", Color(0xFF00F0FF));

    companion object {
        fun fromId(id: String?): WaifuPlayerStyle = entries.firstOrNull { it.id == id } ?: DEFAULT
    }
}

@Composable
fun WaifuPlayerStyleSelector(
    selectedStyle: WaifuPlayerStyle,
    onSelect: (WaifuPlayerStyle) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("WAIFU SLAYER Player Style", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Settings se kabhi bhi switch karo", color = Color(0xFF9A9AA8), fontSize = 12.sp)
        Spacer(Modifier.height(4.dp))

        WaifuPlayerStyle.entries.forEach { style ->
            val isSelected = style == selectedStyle
            val borderColor by animateColorAsState(
                targetValue = if (isSelected) style.accent else Color.White.copy(alpha = 0.10f),
                label = "styleBorder"
            )
            val borderWidth by animateDpAsState(
                targetValue = if (isSelected) 1.5.dp else 1.dp,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "styleBorderW"
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                if (isSelected) style.accent.copy(alpha = 0.18f) else Color(0xFF15151C),
                                Color(0xFF101016)
                            )
                        )
                    )
                    .border(borderWidth, borderColor, RoundedCornerShape(18.dp))
                    .clickable { onSelect(style) }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(style.title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(style.accent.copy(alpha = 0.20f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(style.badge, color = style.accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(style.subtitle, color = Color(0xFFA0A0B0), fontSize = 12.sp)
                }

                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(RoundedCornerShape(50))
                        .background(if (isSelected) style.accent else Color.Transparent)
                        .border(2.dp, borderColor, RoundedCornerShape(50))
                )
            }
        }
    }
}
