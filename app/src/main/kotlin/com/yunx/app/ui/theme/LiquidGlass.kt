/*
 * YunX (云析) - A network drive share-link parser and high-speed downloader for Android.
 * Copyright (C) 2026 CYQawa
 *
 * The visual treatment in this file is a native Compose adaptation of the
 * liquid-glass language from https://github.com/bilalgursen/liquid-glass.
 * The referenced project is MIT licensed. No React/WebGL code is bundled here.
 */

package com.yunx.app.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Shape

/**
 * A lightweight native glass surface for Compose.
 *
 * It intentionally keeps the effect GPU-cheap. A translucent layered gradient,
 * a soft rim and a moving-looking highlight give the same depth cue as a glass
 * lens while remaining usable on Android 8+ devices where a true backdrop blur
 * is unavailable.
 */
fun Modifier.liquidGlass(
    shape: Shape = RoundedCornerShape(28.dp),
    tint: Color,
    cornerRadius: Dp = 28.dp,
    shadowElevation: Dp = 14.dp
): Modifier = this
    .shadow(
        elevation = shadowElevation,
        shape = shape,
        ambientColor = Color.Black.copy(alpha = 0.14f),
        spotColor = tint.copy(alpha = 0.22f)
    )
    .clip(shape)
    .background(
        Brush.linearGradient(
            colors = listOf(
                tint.copy(alpha = 0.72f),
                tint.copy(alpha = 0.40f),
                tint.copy(alpha = 0.58f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    )
    .border(1.dp, tint.copy(alpha = 0.30f), shape)
    .drawWithCache {
        val radius = cornerRadius.toPx()
        val rim = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.52f),
                Color.White.copy(alpha = 0.10f),
                tint.copy(alpha = 0.26f)
            ),
            start = Offset(0f, 0f),
            end = Offset(size.width, size.height)
        )
        val sheen = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.16f),
                Color.Transparent,
                Color.White.copy(alpha = 0.05f)
            ),
            start = Offset(0f, 0f),
            end = Offset(size.width * 0.72f, size.height)
        )
        onDrawWithContent {
            drawContent()
            withTransform({ rotate(-8f, pivot = Offset(size.width * 0.48f, size.height * 0.45f)) }) {
                drawRect(sheen, topLeft = Offset(-size.width * 0.25f, 0f), size = Size(size.width * 0.24f, size.height * 1.8f))
            }
            drawRoundRect(
                brush = rim,
                topLeft = Offset(0.75.dp.toPx(), 0.75.dp.toPx()),
                size = Size(size.width - 1.5.dp.toPx(), size.height - 1.5.dp.toPx()),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(radius, radius),
                style = Stroke(width = 1.dp.toPx())
            )
        }
    }

/**
 * Ambient background used behind glass surfaces. The soft color blooms are
 * deliberately static, so scrolling does not allocate or animate extra work.
 */
@Composable
fun LiquidGlassBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val scheme = MaterialTheme.colorScheme
    val background = Brush.linearGradient(
        colors = listOf(
            scheme.background,
            scheme.surfaceContainerLow,
            scheme.surface
        ),
        start = Offset.Zero,
        end = Offset.Infinite
    )
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
            .drawWithCache {
                val blueBloom = Brush.radialGradient(
                    colors = listOf(scheme.primary.copy(alpha = 0.16f), Color.Transparent),
                    center = Offset(size.width * 0.12f, size.height * 0.10f),
                    radius = size.minDimension * 0.78f
                )
                val violetBloom = Brush.radialGradient(
                    colors = listOf(scheme.tertiary.copy(alpha = 0.13f), Color.Transparent),
                    center = Offset(size.width * 0.92f, size.height * 0.68f),
                    radius = size.minDimension * 0.84f
                )
                onDrawWithContent {
                    drawRect(blueBloom)
                    drawRect(violetBloom)
                    drawContent()
                }
            },
        content = content
    )
}
