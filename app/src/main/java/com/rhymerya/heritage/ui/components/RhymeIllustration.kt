package com.rhymerya.heritage.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.data.model.IllustrationTheme
import com.rhymerya.heritage.ui.theme.GoldAccent
import com.rhymerya.heritage.ui.theme.Lavender
import com.rhymerya.heritage.ui.theme.MintAccent
import com.rhymerya.heritage.ui.theme.PastelPink
import com.rhymerya.heritage.ui.theme.RoyalPurple

@Composable
fun RhymeIllustration(
    theme: IllustrationTheme,
    modifier: Modifier = Modifier
) {
    val description = when (theme) {
        IllustrationTheme.STARS -> "Cartoon night sky with glowing golden stars"
        IllustrationTheme.RAIN -> "Cartoon cloud with gentle raindrops"
        IllustrationTheme.FARM -> "Cartoon sunny farm with green hills"
        IllustrationTheme.MOON -> "Cartoon crescent moon and jasmine sky"
        IllustrationTheme.NATURE -> "Cartoon green tree and rolling hills"
        IllustrationTheme.FAMILY -> "Cartoon warm family heart and sun"
        IllustrationTheme.FESTIVAL -> "Cartoon Pongal pot and festival rays"
        IllustrationTheme.ANIMALS -> "Cartoon friendly animal silhouettes"
        IllustrationTheme.RIVER -> "Cartoon gentle blue river waves"
        IllustrationTheme.SCHOOL -> "Cartoon open book and learning star"
    }

    val bgColors = when (theme) {
        IllustrationTheme.STARS, IllustrationTheme.MOON -> listOf(Color(0xFF2D163A), RoyalPurple)
        IllustrationTheme.RAIN, IllustrationTheme.RIVER -> listOf(Color(0xFFE0F7FA), Lavender)
        IllustrationTheme.FARM, IllustrationTheme.NATURE -> listOf(Color(0xFFE8F5E9), MintAccent.copy(alpha = 0.45f))
        IllustrationTheme.FESTIVAL, IllustrationTheme.FAMILY -> listOf(PastelPink.copy(alpha = 0.6f), GoldAccent.copy(alpha = 0.35f))
        IllustrationTheme.ANIMALS, IllustrationTheme.SCHOOL -> listOf(Lavender, PastelPink.copy(alpha = 0.5f))
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(bgColors))
            .semantics { contentDescription = description }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            when (theme) {
                IllustrationTheme.STARS, IllustrationTheme.MOON -> {
                    drawCircle(GoldAccent, radius = w * 0.14f, center = Offset(w * 0.3f, h * 0.35f))
                    drawCircle(Color.White.copy(alpha = 0.85f), radius = w * 0.04f, center = Offset(w * 0.72f, h * 0.28f))
                    drawCircle(GoldAccent.copy(alpha = 0.9f), radius = w * 0.03f, center = Offset(w * 0.62f, h * 0.62f))
                }
                IllustrationTheme.RAIN, IllustrationTheme.RIVER -> {
                    drawCircle(Color.White, radius = w * 0.16f, center = Offset(w * 0.42f, h * 0.36f))
                    drawCircle(Color.White, radius = w * 0.13f, center = Offset(w * 0.58f, h * 0.38f))
                    drawLine(Color(0xFF29B6F6), Offset(w * 0.38f, h * 0.6f), Offset(w * 0.34f, h * 0.76f), strokeWidth = 6f)
                    drawLine(Color(0xFF29B6F6), Offset(w * 0.55f, h * 0.6f), Offset(w * 0.51f, h * 0.76f), strokeWidth = 6f)
                }
                IllustrationTheme.FARM, IllustrationTheme.NATURE -> {
                    drawCircle(GoldAccent, radius = w * 0.11f, center = Offset(w * 0.78f, h * 0.25f))
                    val hill = Path().apply {
                        moveTo(0f, h)
                        quadraticTo(w * 0.5f, h * 0.45f, w, h)
                        close()
                    }
                    drawPath(hill, color = Color(0xFF66BB6A))
                }
                IllustrationTheme.FESTIVAL, IllustrationTheme.FAMILY -> {
                    drawOval(
                        color = Color(0xFFD84315),
                        topLeft = Offset(w * 0.32f, h * 0.42f),
                        size = Size(w * 0.36f, h * 0.36f)
                    )
                    drawCircle(GoldAccent, radius = w * 0.08f, center = Offset(w * 0.5f, h * 0.3f))
                }
                IllustrationTheme.ANIMALS, IllustrationTheme.SCHOOL -> {
                    drawRoundRect(
                        color = Color.White,
                        topLeft = Offset(w * 0.24f, h * 0.3f),
                        size = Size(w * 0.52f, h * 0.42f)
                    )
                    drawLine(RoyalPurple, Offset(w * 0.5f, h * 0.3f), Offset(w * 0.5f, h * 0.72f), strokeWidth = 5f)
                }
            }
        }
    }
}
