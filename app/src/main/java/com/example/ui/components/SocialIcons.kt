package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.SocialPlatform

@Composable
fun WhatsAppBrandIcon(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tint: Color = Color(0xFF25D366)
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = w * 0.11f

        drawCircle(
            color = tint,
            radius = w * 0.40f,
            center = Offset(w * 0.52f, h * 0.48f),
            style = Stroke(width = stroke)
        )
        val tail = Path().apply {
            moveTo(w * 0.22f, h * 0.72f)
            lineTo(w * 0.13f, h * 0.89f)
            lineTo(w * 0.34f, h * 0.83f)
        }
        drawPath(
            path = tail,
            color = tint,
            style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        val phone = Path().apply {
            moveTo(w * 0.38f, h * 0.35f)
            cubicTo(w * 0.36f, h * 0.50f, w * 0.50f, h * 0.64f, w * 0.65f, h * 0.61f)
        }
        drawPath(
            path = phone,
            color = tint,
            style = Stroke(width = stroke * 1.15f, cap = StrokeCap.Round)
        )
    }
}

@Composable
fun SocialBrandIcon(
    platform: SocialPlatform,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tint: Color = Color.White
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = w * 0.095f

        when (platform) {
            SocialPlatform.FACEBOOK -> {
                drawCircle(
                    color = tint,
                    radius = w * 0.44f,
                    center = Offset(w * 0.5f, h * 0.5f),
                    style = Stroke(width = stroke)
                )
                val fPath = Path().apply {
                    moveTo(w * 0.54f, h * 0.84f)
                    lineTo(w * 0.54f, h * 0.36f)
                    quadraticTo(w * 0.54f, h * 0.24f, w * 0.66f, h * 0.24f)
                    moveTo(w * 0.40f, h * 0.50f)
                    lineTo(w * 0.66f, h * 0.50f)
                }
                drawPath(fPath, color = tint, style = Stroke(width = stroke * 1.1f, cap = StrokeCap.Round))
            }

            SocialPlatform.INSTAGRAM -> {
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.14f, h * 0.14f),
                    size = Size(w * 0.72f, h * 0.72f),
                    cornerRadius = CornerRadius(w * 0.22f, w * 0.22f),
                    style = Stroke(width = stroke)
                )
                drawCircle(
                    color = tint,
                    radius = w * 0.17f,
                    center = Offset(w * 0.5f, h * 0.5f),
                    style = Stroke(width = stroke)
                )
                drawCircle(
                    color = tint,
                    radius = w * 0.055f,
                    center = Offset(w * 0.70f, h * 0.30f)
                )
            }

            SocialPlatform.YOUTUBE -> {
                drawRoundRect(
                    color = tint,
                    topLeft = Offset(w * 0.10f, h * 0.22f),
                    size = Size(w * 0.80f, h * 0.56f),
                    cornerRadius = CornerRadius(w * 0.16f, w * 0.16f),
                    style = Stroke(width = stroke)
                )
                val play = Path().apply {
                    moveTo(w * 0.43f, h * 0.38f)
                    lineTo(w * 0.64f, h * 0.50f)
                    lineTo(w * 0.43f, h * 0.62f)
                    close()
                }
                drawPath(play, color = tint)
            }

            SocialPlatform.GITHUB -> {
                drawCircle(
                    color = tint,
                    radius = w * 0.42f,
                    center = Offset(w * 0.5f, h * 0.5f),
                    style = Stroke(width = stroke)
                )
                val cat = Path().apply {
                    moveTo(w * 0.34f, h * 0.78f)
                    lineTo(w * 0.34f, h * 0.62f)
                    cubicTo(w * 0.26f, h * 0.54f, w * 0.28f, h * 0.38f, w * 0.34f, h * 0.35f)
                    lineTo(w * 0.36f, h * 0.25f)
                    lineTo(w * 0.44f, h * 0.32f)
                    lineTo(w * 0.56f, h * 0.32f)
                    lineTo(w * 0.64f, h * 0.25f)
                    lineTo(w * 0.66f, h * 0.35f)
                    cubicTo(w * 0.72f, h * 0.38f, w * 0.74f, h * 0.54f, w * 0.66f, h * 0.62f)
                    lineTo(w * 0.66f, h * 0.78f)
                }
                drawPath(cat, color = tint, style = Stroke(width = stroke * 0.9f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
        }
    }
}
