package com.rhymerya.heritage.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.ui.theme.CreamBackground
import com.rhymerya.heritage.ui.theme.GoldAccent
import com.rhymerya.heritage.ui.theme.Lavender
import com.rhymerya.heritage.ui.theme.PastelPink
import com.rhymerya.heritage.ui.theme.RoyalPurple
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    var startAnimation by remember { mutableStateOf(false) }
    val alphaAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "splashAlpha"
    )
    val scaleAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.75f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "splashScale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "notesFloat")
    val noteOffset by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "noteOffset"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2000)
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(CreamBackground, Lavender.copy(alpha = 0.45f), PastelPink.copy(alpha = 0.4f))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(32.dp)
                .alpha(alphaAnim)
                .scale(scaleAnim)
        ) {
            // Custom illustrated logo: cultural lotus arch + open book + floating musical notes
            Canvas(modifier = Modifier.size(160.dp)) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val cy = h / 2f

                // Cultural Kolam / Lotus Halo
                drawCircle(
                    color = RoyalPurple.copy(alpha = 0.12f),
                    radius = w * 0.45f,
                    center = Offset(cx, cy)
                )
                drawCircle(
                    color = GoldAccent.copy(alpha = 0.55f),
                    radius = w * 0.38f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 4f)
                )

                // Open Book Left Page
                val leftPage = Path().apply {
                    moveTo(cx - 52f, cy - 8f)
                    quadraticTo(cx - 26f, cy - 20f, cx, cy - 4f)
                    lineTo(cx, cy + 44f)
                    quadraticTo(cx - 26f, cy + 30f, cx - 52f, cy + 40f)
                    close()
                }
                drawPath(leftPage, color = Color.White)

                // Open Book Right Page
                val rightPage = Path().apply {
                    moveTo(cx + 52f, cy - 8f)
                    quadraticTo(cx + 26f, cy - 20f, cx, cy - 4f)
                    lineTo(cx, cy + 44f)
                    quadraticTo(cx + 26f, cy + 30f, cx + 52f, cy + 40f)
                    close()
                }
                drawPath(rightPage, color = PastelPink.copy(alpha = 0.65f))

                // Book Spine
                drawLine(
                    color = RoyalPurple,
                    start = Offset(cx, cy - 4f),
                    end = Offset(cx, cy + 46f),
                    strokeWidth = 5f
                )

                // Floating Musical Notes
                drawCircle(
                    color = RoyalPurple,
                    radius = 9f,
                    center = Offset(cx - 18f, cy - 34f + noteOffset)
                )
                drawLine(
                    color = RoyalPurple,
                    start = Offset(cx - 10f, cy - 34f + noteOffset),
                    end = Offset(cx - 10f, cy - 62f + noteOffset),
                    strokeWidth = 5f
                )
                drawCircle(
                    color = GoldAccent,
                    radius = 8f,
                    center = Offset(cx + 22f, cy - 42f - noteOffset)
                )
                drawLine(
                    color = GoldAccent,
                    start = Offset(cx + 29f, cy - 42f - noteOffset),
                    end = Offset(cx + 29f, cy - 68f - noteOffset),
                    strokeWidth = 5f
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Rhymerya",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = RoyalPurple
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Culture & Heritage",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}
