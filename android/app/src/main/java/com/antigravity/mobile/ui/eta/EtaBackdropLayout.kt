package com.antigravity.mobile.ui.eta

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth

/**
 * Ported verbatim from Mangi-11/Eta `TopBarBackdropLayout.kt`.
 * Extends progressive blur backdrop downward without expanding list avoidance insets.
 */
@Composable
internal fun EtaTopBarBackdropLayout(
    backgroundHeight: Density.(barHeight: Int) -> Int,
    modifier: Modifier = Modifier,
    backgroundModifier: Modifier = Modifier,
    background: @Composable BoxScope.() -> Unit = {},
    content: @Composable () -> Unit,
) {
    Layout(
        modifier = modifier,
        content = {
            Box(modifier = backgroundModifier, content = background)
            Box { content() }
        },
    ) { (backgroundMeasurable, contentMeasurable), constraints ->
        val foreground = contentMeasurable.measure(constraints.copy(minWidth = 0, minHeight = 0))
        val width = constraints.constrainWidth(foreground.width)
        val height = constraints.constrainHeight(foreground.height)
        val backdrop = backgroundMeasurable.measure(Constraints.fixed(width, backgroundHeight(height)))
        layout(width, height) {
            backdrop.placeRelative(0, 0)
            foreground.placeRelative(0, 0)
        }
    }
}

/**
 * Ported verbatim from Mangi-11/Eta `BottomBarBackdropLayout`.
 */
@Composable
internal fun EtaBottomBarBackdropLayout(
    backgroundHeight: Density.(barHeight: Int) -> Int,
    modifier: Modifier = Modifier,
    backgroundModifier: Modifier = Modifier,
    background: @Composable BoxScope.() -> Unit = {},
    content: @Composable () -> Unit,
) {
    Layout(
        modifier = modifier,
        content = {
            Box(modifier = backgroundModifier, content = background)
            Box { content() }
        },
    ) { (backgroundMeasurable, contentMeasurable), constraints ->
        val foreground = contentMeasurable.measure(constraints.copy(minWidth = 0, minHeight = 0))
        val width = constraints.constrainWidth(foreground.width)
        val height = constraints.constrainHeight(foreground.height)
        val bgHeight = backgroundHeight(height).coerceAtLeast(height)
        val backdrop = backgroundMeasurable.measure(Constraints.fixed(width, bgHeight))
        layout(width, height) {
            backdrop.placeRelative(0, height - bgHeight)
            foreground.placeRelative(0, 0)
        }
    }
}
