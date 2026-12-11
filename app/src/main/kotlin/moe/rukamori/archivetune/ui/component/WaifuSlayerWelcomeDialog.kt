package moe.rukamori.archivetune.ui.component

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import moe.rukamori.archivetune.R

@Composable
fun WaifuSlayerWelcomeOverlay(
    visible: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (!visible) return

    var contentVisible by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        contentVisible = true
    }

    val dismissWithAnimation: () -> Unit = {
        scope.launch {
            contentVisible = false
            delay(220)
            onDismiss()
        }
    }

    BackHandler(enabled = contentVisible) {
        dismissWithAnimation()
    }

    val pulseTransition = rememberInfiniteTransition(label = "welcomeGlow")
    val glowAlpha by pulseTransition.animateFloat(
        initialValue = 0.55f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "glowAlpha",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xD905040A))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = dismissWithAnimation,
            )
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = contentVisible,
            enter = fadeIn(tween(320, easing = FastOutSlowInEasing)) +
                scaleIn(initialScale = 0.90f, animationSpec = tween(360, easing = FastOutSlowInEasing)),
            exit = fadeOut(tween(200, easing = FastOutSlowInEasing)) +
                scaleOut(targetScale = 0.92f, animationSpec = tween(200, easing = FastOutSlowInEasing)),
        ) {
            val cardShape = RoundedCornerShape(28.dp)
            val borderBrush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFFA855F7).copy(alpha = glowAlpha),
                    Color(0xFF7C3AED).copy(alpha = glowAlpha * 0.85f),
                    Color(0xFFD8B4FE).copy(alpha = glowAlpha),
                ),
            )

            Box(
                modifier = Modifier
                    .widthIn(max = 400.dp)
                    .fillMaxWidth()
                    .shadow(
                        elevation = 28.dp,
                        shape = cardShape,
                        ambientColor = Color(0xFFA855F7),
                        spotColor = Color(0xFF7C3AED),
                    )
                    .clip(cardShape)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF110D1A),
                                Color(0xFF08070D),
                            ),
                        ),
                    )
                    .border(width = 1.5.dp, brush = borderBrush, shape = cardShape)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    ),
            ) {
                IconButton(
                    onClick = dismissWithAnimation,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF171321)),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.close),
                        contentDescription = stringResource(R.string.close),
                        tint = Color(0xFFA5A0B2),
                        modifier = Modifier.size(18.dp),
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .size(104.dp)
                            .shadow(
                                elevation = 18.dp,
                                shape = RoundedCornerShape(24.dp),
                                ambientColor = Color(0xFFA855F7),
                                spotColor = Color(0xFFA855F7),
                            )
                            .clip(RoundedCornerShape(24.dp))
                            .border(
                                width = 1.dp,
                                color = Color(0xFFA855F7).copy(alpha = 0.65f),
                                shape = RoundedCornerShape(24.dp),
                            ),
                    ) {
                        Image(
                            painter = painterResource(R.drawable.waifu_slayer_logo),
                            contentDescription = stringResource(R.string.welcome_popup_title),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    Text(
                        text = stringResource(R.string.welcome_popup_title),
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.4.sp,
                        ),
                        color = Color.White,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = stringResource(R.string.welcome_popup_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFA5A0B2),
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = stringResource(R.string.welcome_popup_credit_prefix),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFA5A0B2),
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = stringResource(R.string.welcome_popup_developer),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.6.sp,
                        ),
                        color = Color(0xFFD8B4FE),
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(26.dp))

                    Button(
                        onClick = dismissWithAnimation,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFA855F7),
                            contentColor = Color.White,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .shadow(
                                elevation = 12.dp,
                                shape = RoundedCornerShape(16.dp),
                                ambientColor = Color(0xFFA855F7),
                                spotColor = Color(0xFF7C3AED),
                            ),
                    ) {
                        Text(
                            text = stringResource(R.string.welcome_popup_cta),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp,
                            ),
                        )
                    }
                }
            }
        }
    }
}
