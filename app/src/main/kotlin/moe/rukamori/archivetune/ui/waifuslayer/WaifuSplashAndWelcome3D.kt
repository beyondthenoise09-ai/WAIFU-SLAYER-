package moe.rukamori.archivetune.ui.waifuslayer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun WaifuAnimatedSplashOverlay(
    visible: Boolean,
    logoContent: @Composable (Modifier) -> Unit,
    onFinished: () -> Unit
) {
    val scale = remember { Animatable(0.65f) }
    val alphaAnim = remember { Animatable(0f) }

    val infinite = rememberInfiniteTransition(label = "splashRing")
    val ringRotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "ringRot"
    )

    LaunchedEffect(visible) {
        if (visible) {
            alphaAnim.animateTo(1f, tween(350))
            scale.animateTo(1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessLow))
            delay(950)
            alphaAnim.animateTo(0f, tween(350))
            onFinished()
        }
    }

    if (visible && alphaAnim.value > 0.01f) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = alphaAnim.value }
                .background(Brush.radialGradient(listOf(Color(0xFF1D1135), Color(0xFF09090E), Color.Black))),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(136.dp).graphicsLayer { scaleX = scale.value; scaleY = scale.value }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawArc(
                            brush = Brush.sweepGradient(listOf(Color(0xFFFF2E93), Color(0xFF7B61FF), Color(0xFF00F0FF), Color(0xFFFF2E93))),
                            startAngle = ringRotation,
                            sweepAngle = 290f,
                            useCenter = false,
                            style = Stroke(width = 6f, cap = StrokeCap.Round)
                        )
                    }
                    logoContent(Modifier.size(108.dp).clip(CircleShape))
                }
                Spacer(Modifier.height(22.dp))
                Text("WAIFU SLAYER", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 3.sp)
                Spacer(Modifier.height(6.dp))
                Text("BY CHANDAN NAYAK", color = Color(0xFFB5A8FF), fontSize = 11.sp, fontWeight = FontWeight.Medium, letterSpacing = 2.5.sp)
            }
        }
    }
}

@Composable
fun WaifuWelcomePopup3D(
    visible: Boolean,
    logoContent: @Composable (Modifier) -> Unit,
    onDismiss: () -> Unit
) {
    val tiltX = remember { Animatable(28f) }
    val cardScale = remember { Animatable(0.84f) }

    val infinite = rememberInfiniteTransition(label = "popupFloat")
    val floatY by infinite.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "floatY"
    )

    LaunchedEffect(visible) {
        if (visible) {
            tiltX.snapTo(28f)
            cardScale.snapTo(0.84f)
            tiltX.animateTo(0f, spring(Spring.DampingRatioLowBouncy, Spring.StiffnessLow))
            cardScale.animateTo(1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMediumLow))
        }
    }

    AnimatedVisibility(visible = visible, enter = fadeIn(tween(260)), exit = fadeOut(tween(220))) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.68f))
                .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }, onClick = onDismiss),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 28.dp)
                    .fillMaxWidth()
                    .graphicsLayer {
                        rotationX = tiltX.value
                        scaleX = cardScale.value
                        scaleY = cardScale.value
                        translationY = floatY
                        cameraDistance = 16f * density
                    }
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.verticalGradient(listOf(Color(0xFF1F1638).copy(alpha = 0.96f), Color(0xFF101018).copy(alpha = 0.98f))))
                    .border(
                        width = 1.2.dp,
                        brush = Brush.linearGradient(listOf(Color(0xFFFF4DA6).copy(alpha = 0.7f), Color(0xFF7B61FF).copy(alpha = 0.35f), Color(0xFF00F0FF).copy(alpha = 0.6f))),
                        shape = RoundedCornerShape(28.dp)
                    )
                    .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }, onClick = {})
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(86.dp).clip(CircleShape).border(2.dp, Color(0xFFFF4DA6), CircleShape).padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    logoContent(Modifier.fillMaxSize().clip(CircleShape))
                }
                Spacer(Modifier.height(16.dp))
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(50)).background(Color(0xFF7B61FF).copy(alpha = 0.22f)).padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text("PREMIUM EDITION", color = Color(0xFFCBB8FF), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.8.sp)
                }
                Spacer(Modifier.height(12.dp))
                Text("WAIFU SLAYER", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Crafted by Chandan Nayak\nLossless Audio • Liquid Glass UI • 5 Animated Players",
                    color = Color(0xFFB3B3C4),
                    fontSize = 12.5.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 18.sp
                )
                Spacer(Modifier.height(22.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.horizontalGradient(listOf(Color(0xFFFF2E93), Color(0xFF7B61FF))))
                        .clickable { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text("Start Listening", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
