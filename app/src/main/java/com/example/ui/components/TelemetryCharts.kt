package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.HistoryChartProjection
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalKernelXColors
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private const val GAUGE_TICK_COUNT = 16
private const val GAUGE_START_ANGLE = 135f
private const val GAUGE_MAX_SWEEP = 270f

private val TICK_COS = FloatArray(GAUGE_TICK_COUNT + 1) { i ->
    val rad = Math.toRadians((GAUGE_START_ANGLE + (GAUGE_MAX_SWEEP / GAUGE_TICK_COUNT) * i).toDouble())
    cos(rad).toFloat()
}

private val TICK_SIN = FloatArray(GAUGE_TICK_COUNT + 1) { i ->
    val rad = Math.toRadians((GAUGE_START_ANGLE + (GAUGE_MAX_SWEEP / GAUGE_TICK_COUNT) * i).toDouble())
    sin(rad).toFloat()
}

private val TICK_RATIOS = FloatArray(GAUGE_TICK_COUNT + 1) { i -> i / GAUGE_TICK_COUNT.toFloat() }

@Composable
fun CircularTelemetryGauge(
    progress: Float?,
    title: String,
    centerValueText: String,
    subtitleText: String,
    modifier: Modifier = Modifier,
    size: Dp = 140.dp,
    strokeWidth: Dp = 12.dp,
    primaryColor: Color = LocalKernelXColors.current.cyanAccent,
    secondaryColor: Color = LocalKernelXColors.current.electricBlue
) {
    val ext = LocalKernelXColors.current
    val target = (progress ?: 0f).coerceIn(0f, 100f) / 100f
    // Keep State<Float> without delegating (`by`) so animation frames only trigger draw phase, never recomposition.
    val animatedRatioState = animateFloatAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "gauge_ratio"
    )

    val trackColor = ext.gridLine
    val activeStart = when {
        progress == null -> ext.cardBorder
        progress >= 90f -> ext.crimsonCrit
        progress >= 78f -> ext.amberAlert
        else -> primaryColor
    }
    val activeEnd = when {
        progress == null -> ext.cardBorder
        progress >= 90f -> ext.amberAlert
        progress >= 78f -> primaryColor
        else -> secondaryColor
    }
    val hasProgress = progress != null

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            Spacer(
                modifier = Modifier
                    .fillMaxSize()
                    .drawWithCache {
                        val strokePx = strokeWidth.toPx()
                        val inset = strokePx / 2f + 8.dp.toPx()
                        val arcSize = Size(this.size.width - inset * 2, this.size.height - inset * 2)
                        val topLeft = Offset(inset, inset)
                        val center = Offset(this.size.width / 2f, this.size.height / 2f)
                        val tickRadius = (this.size.minDimension / 2f) - 2.dp.toPx()
                        val majorTickRadius = 2.2.dp.toPx()
                        val minorTickRadius = 1.2.dp.toPx()
                        val tickOffsets = Array(GAUGE_TICK_COUNT + 1) { i ->
                            Offset(
                                x = center.x + tickRadius * TICK_COS[i],
                                y = center.y + tickRadius * TICK_SIN[i]
                            )
                        }
                        val arcStroke = Stroke(width = strokePx, cap = StrokeCap.Round)
                        val sweepBrush = Brush.sweepGradient(
                            colors = listOf(activeStart, activeEnd, activeStart),
                            center = center
                        )
                        val activeTickColor = activeStart.copy(alpha = 0.85f)
                        val inactiveTickColor = trackColor.copy(alpha = 0.45f)

                        onDrawBehind {
                            val ratio = animatedRatioState.value
                            for (i in 0..GAUGE_TICK_COUNT) {
                                val isActiveTick = hasProgress && TICK_RATIOS[i] <= ratio
                                drawCircle(
                                    color = if (isActiveTick) activeTickColor else inactiveTickColor,
                                    radius = if (i % 4 == 0) majorTickRadius else minorTickRadius,
                                    center = tickOffsets[i]
                                )
                            }

                            drawArc(
                                color = trackColor,
                                startAngle = GAUGE_START_ANGLE,
                                sweepAngle = GAUGE_MAX_SWEEP,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = arcStroke
                            )

                            if (hasProgress && ratio > 0.01f) {
                                drawArc(
                                    brush = sweepBrush,
                                    startAngle = GAUGE_START_ANGLE,
                                    sweepAngle = GAUGE_MAX_SWEEP * ratio,
                                    useCenter = false,
                                    topLeft = topLeft,
                                    size = arcSize,
                                    style = arcStroke
                                )
                            }
                        }
                    }
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 12.dp)
            ) {
                Text(
                    text = centerValueText,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = JetBrainsMonoFontFamily,
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = activeStart,
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = subtitleText,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}

@Composable
fun RealtimeLineChart(
    values: List<Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = LocalKernelXColors.current.cyanAccent,
    secondaryColor: Color = LocalKernelXColors.current.electricBlue,
    emptyMessage: String = "A recolher amostras em tempo real...",
    unitSuffix: String = "%",
    temporal: HistoryChartProjection? = null
) {
    if (temporal != null) {
        TemporalPercentChart(temporal, modifier, lineColor, emptyMessage, unitSuffix)
        return
    }
    val ext = LocalKernelXColors.current
    val stats = remember(values) {
        if (values.isEmpty()) Triple(0, 0, 0)
        else {
            var minV = Float.MAX_VALUE
            var maxV = -Float.MAX_VALUE
            for (v in values) {
                if (v < minV) minV = v
                if (v > maxV) maxV = v
            }
            Triple(minV.roundToInt(), values.last().roundToInt(), maxV.roundToInt())
        }
    }

    Column(modifier = modifier) {
        if (values.size < 2) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = emptyMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            val gridColor = ext.gridLine
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
                    .drawWithCache {
                        val w = size.width
                        val h = size.height
                        val topPad = 10.dp.toPx()
                        val bottomPad = 10.dp.toPx()
                        val plotH = (h - topPad - bottomPad).coerceAtLeast(1f)
                        val gridStroke = 1.dp.toPx()
                        val resolvedGridColor = gridColor.copy(alpha = 0.5f)
                        val gridYs = FloatArray(5) { i -> topPad + (plotH / 4f) * i }

                        val stepX = w / (values.size - 1).coerceAtLeast(1)
                        val strokePath = Path()
                        val fillPath = Path()
                        var prevX = 0f
                        var prevY = 0f
                        var lastX = 0f
                        var lastY = 0f

                        for (index in values.indices) {
                            val clamped = values[index].coerceIn(0f, 100f)
                            val x = index * stepX
                            val y = topPad + plotH * (1f - clamped / 100f)
                            if (index == 0) {
                                strokePath.moveTo(x, y)
                                fillPath.moveTo(x, h - bottomPad)
                                fillPath.lineTo(x, y)
                            } else {
                                val midX = (prevX + x) * 0.5f
                                strokePath.cubicTo(midX, prevY, midX, y, x, y)
                                fillPath.cubicTo(midX, prevY, midX, y, x, y)
                            }
                            prevX = x
                            prevY = y
                            lastX = x
                            lastY = y
                        }
                        fillPath.lineTo(lastX, h - bottomPad)
                        fillPath.close()

                        val fillBrush = Brush.verticalGradient(
                            colors = listOf(
                                lineColor.copy(alpha = 0.26f),
                                secondaryColor.copy(alpha = 0.06f),
                                Color.Transparent
                            ),
                            startY = topPad,
                            endY = h
                        )
                        val strokeBrush = Brush.horizontalGradient(listOf(secondaryColor, lineColor))
                        val strokeStyle = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
                        val lastPt = Offset(lastX, lastY)
                        val haloColor = lineColor.copy(alpha = 0.25f)
                        val haloRadius = 6.5.dp.toPx()
                        val dotRadius = 3.5.dp.toPx()

                        onDrawBehind {
                            for (y in gridYs) {
                                drawLine(
                                    color = resolvedGridColor,
                                    start = Offset(0f, y),
                                    end = Offset(w, y),
                                    strokeWidth = gridStroke
                                )
                            }
                            drawPath(path = fillPath, brush = fillBrush)
                            drawPath(path = strokePath, brush = strokeBrush, style = strokeStyle)
                            drawCircle(color = haloColor, radius = haloRadius, center = lastPt)
                            drawCircle(color = lineColor, radius = dotRadius, center = lastPt)
                        }
                    }
            )

            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Mín: ${stats.first}$unitSuffix",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Atual: ${stats.second}$unitSuffix",
                    style = MaterialTheme.typography.labelMedium,
                    color = lineColor
                )
                Text(
                    text = "Máx: ${stats.third}$unitSuffix",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


/** Draw only within contiguous segments; no interpolation across missing samples or source changes. */
@Composable
private fun TemporalPercentChart(
    data: HistoryChartProjection,
    modifier: Modifier,
    lineColor: Color,
    emptyMessage: String,
    unitSuffix: String
) {
    val grid = LocalKernelXColors.current.gridLine
    Column(modifier = modifier) {
        if (data.lastSample == null) {
            Box(Modifier.fillMaxWidth().height(132.dp), contentAlignment = Alignment.Center) {
                Text(emptyMessage, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        } else {
            Spacer(Modifier.fillMaxWidth().height(136.dp).drawWithCache {
                val inset = 10.dp.toPx()
                val w = (size.width - 2 * inset).coerceAtLeast(1f)
                val h = (size.height - 2 * inset).coerceAtLeast(1f)
                val paths = data.segments.map { segment ->
                    segment.map { point -> Offset(inset + w * point.xFraction,
                        inset + h * (1f - point.value / 100f)) }
                }
                val stroke = 2.4.dp.toPx()
                val gridStroke = 1.dp.toPx()
                val radius = 3.5.dp.toPx()
                onDrawBehind {
                    repeat(5) { i ->
                        val y = inset + h * i / 4f
                        drawLine(grid.copy(alpha = 0.5f), Offset(inset, y), Offset(inset + w, y), gridStroke)
                    }
                    paths.forEach { points ->
                        points.zipWithNext().forEach { (a, b) ->
                            drawLine(lineColor, a, b, strokeWidth = stroke, cap = StrokeCap.Round)
                        }
                        if (points.size == 1) drawCircle(lineColor, radius, points.first())
                    }
                    val last = paths.lastOrNull()?.lastOrNull()
                    if (last != null) drawCircle(lineColor, radius, last)
                }
            })
            Text("Histórico • ${data.sourceLabel ?: "Fonte não identificada"}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Mín: ${data.minimum?.roundToInt() ?: "N/D"}$unitSuffix", style = MaterialTheme.typography.labelSmall)
                Text("Última: ${data.lastSample.value.roundToInt()}$unitSuffix", style = MaterialTheme.typography.labelSmall, color = lineColor)
                Text("Máx: ${data.maximum?.roundToInt() ?: "N/D"}$unitSuffix", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
fun StorageDonutChart(
    usedPercent: Float?,
    centerLabel: String,
    modifier: Modifier = Modifier,
    size: Dp = 148.dp
) {
    val ext = LocalKernelXColors.current
    val validPercent = usedPercent?.takeIf { it.isFinite() && it in 0f..100f }
    val animatedPctState = animateFloatAsState(
        targetValue = validPercent ?: 0f,
        animationSpec = tween(durationMillis = 180, easing = FastOutSlowInEasing),
        label = "storage_donut"
    )
    val displayIntPct by remember {
        derivedStateOf { animatedPctState.value.roundToInt() }
    }
    val usedColor = when {
        validPercent == null -> ext.cardBorder
        validPercent >= 90f -> ext.crimsonCrit
        validPercent >= 78f -> ext.amberAlert
        else -> ext.cyanAccent
    }
    val trackColor = ext.gridLine
    val electricBlue = ext.electricBlue

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val stroke = 17.dp.toPx()
                    val inset = stroke / 2f + 4.dp.toPx()
                    val arcSize = Size(this.size.width - inset * 2, this.size.height - inset * 2)
                    val topLeft = Offset(inset, inset)
                    val trackStroke = Stroke(width = stroke, cap = StrokeCap.Butt)
                    val activeStroke = Stroke(width = stroke, cap = StrokeCap.Round)
                    val sweepBrush = Brush.sweepGradient(
                        colors = listOf(electricBlue, usedColor, electricBlue)
                    )

                    onDrawBehind {
                        drawArc(
                            color = trackColor,
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = trackStroke
                        )
                        val sweep = (animatedPctState.value / 100f) * 360f
                        if (validPercent != null && validPercent > 0f && sweep > 0.5f) {
                            drawArc(
                                brush = sweepBrush,
                                startAngle = -90f,
                                sweepAngle = sweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = activeStroke
                            )
                        }
                    }
                }
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (validPercent == null) "N/D" else "$displayIntPct%",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = centerLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
