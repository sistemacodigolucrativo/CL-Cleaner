package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors

private val KernelCardShape = RoundedCornerShape(18.dp)
private val PillShape = RoundedCornerShape(999.dp)
private val SectionBarShape = RoundedCornerShape(2.dp)

@Composable
fun KernelCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    borderColor: Color = LocalKernelXColors.current.cardBorder,
    containerColor: Color = LocalKernelXColors.current.cardBackground,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
            ),
        shape = KernelCardShape,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun SectionHeader(
    title: String,
    icon: ImageVector? = null,
    badgeText: String? = null,
    badgeColor: Color = LocalKernelXColors.current.cyanAccent,
    modifier: Modifier = Modifier
) {
    val ext = LocalKernelXColors.current
    val accentBrush = remember(ext.cyanAccent, ext.electricBlue) {
        Brush.verticalGradient(listOf(ext.cyanAccent, ext.electricBlue))
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(18.dp)
                    .clip(SectionBarShape)
                    .background(accentBrush)
            )
            Spacer(modifier = Modifier.width(10.dp))
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = ext.cyanAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (badgeText != null) {
            Spacer(modifier = Modifier.width(8.dp))
            StatusBadge(text = badgeText, color = badgeColor)
        }
    }
}

@Composable
fun StatusBadge(
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
    showDot: Boolean = false
) {
    Surface(
        modifier = modifier,
        shape = PillShape,
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showDot) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(color)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = color,
                maxLines = 1
            )
        }
    }
}

@Composable
fun TelemetrySpecRow(
    label: String,
    value: String?,
    modifier: Modifier = Modifier,
    valueColor: Color? = null
) {
    val isUnavailable = value.isNullOrBlank() || value.equals("Não disponível", ignoreCase = true)
    val displayValue = if (isUnavailable) "Não disponível" else value!!
    val resolvedColor = if (isUnavailable) {
        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
    } else {
        valueColor ?: MaterialTheme.colorScheme.onSurface
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.45f)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = displayValue,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = if (isUnavailable) FontWeight.Normal else FontWeight.Medium
            ),
            color = resolvedColor,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(0.55f),
            textAlign = TextAlign.End
        )
    }
}

@Composable
fun LinearMetricBar(
    progressPercent: Float?,
    modifier: Modifier = Modifier,
    heightDp: Int = 8,
    accentColor: Color = LocalKernelXColors.current.cyanAccent
) {
    val ext = LocalKernelXColors.current
    val validProgress = progressPercent?.takeIf { it.isFinite() && it in 0f..100f }
    val animatedState = animateFloatAsState(
        targetValue = (validProgress ?: 0f) / 100f,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "linear_metric"
    )
    val endColor = when {
        validProgress == null -> ext.cardBorder
        validProgress >= 90f -> ext.crimsonCrit
        validProgress >= 78f -> ext.amberAlert
        else -> accentColor
    }
    val trackColor = ext.gridLine
    val barBrush = remember(ext.electricBlue, endColor) {
        Brush.horizontalGradient(listOf(ext.electricBlue, endColor))
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
    ) {
        val radius = size.height / 2f
        val corner = CornerRadius(radius, radius)
        drawRoundRect(
            color = trackColor,
            cornerRadius = corner
        )
        val fillRatio = animatedState.value
        if (validProgress != null && validProgress > 0f && fillRatio > 0f) {
            drawRoundRect(
                brush = barBrush,
                size = Size(width = size.width * fillRatio, height = size.height),
                cornerRadius = corner
            )
        }
    }
}
