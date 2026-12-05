package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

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

