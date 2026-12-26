package com.antigravity.mobile.ui.theme

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.squircle.squircleBorder
import top.yukonga.miuix.kmp.squircle.squircleSurface
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * Eta / Miuix 1:1 visual tokens & glass/squircle primitives for Multigravity Android.
 *
 * Uses `miuix-squircle` and `MiuixTheme` tokens with graceful fallbacks on API < 33
 * so surfaces stay crisp and high-contrast across all supported Android versions.
 */
object EtaTokens {
    val CardCornerRadius: Dp = 20.dp
    val PillCornerRadius: Dp = 26.dp
    val BubbleCornerRadius: Dp = 22.dp
    val GroupGap: Dp = 12.dp
    val HorizontalMargin: Dp = 12.dp
    val CardInnerPadding: Dp = 16.dp
    val TopBarButtonSize: Dp = 42.dp
    val TopBarIconSize: Dp = 22.dp

    fun isBlurCapable(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
}

@Composable
fun Modifier.etaSquircleCard(
    cornerRadius: Dp = EtaTokens.CardCornerRadius,
    backgroundColor: Color = AntigravityTheme.colors.surface,
    borderColor: Color = AntigravityTheme.colors.border,
    borderWidth: Dp = 0.5.dp,
    shadowElevation: Dp = if (AntigravityTheme.colors.isDark) 0.dp else 4.dp
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .then(
            if (shadowElevation > 0.dp) {
                Modifier.shadow(
                    elevation = shadowElevation,
                    shape = shape,
                    ambientColor = AntigravityTheme.colors.cardShadow,
                    spotColor = AntigravityTheme.colors.cardShadow
                )
            } else Modifier
        )
        .squircleSurface(
            color = backgroundColor,
            cornerRadius = cornerRadius
        )
        .squircleBorder(
            width = borderWidth,
            color = borderColor,
            cornerRadius = cornerRadius
        )
}

@Composable
fun Modifier.etaGlassPill(
    cornerRadius: Dp = EtaTokens.PillCornerRadius,
    isDark: Boolean = AntigravityTheme.colors.isDark,
    shadowElevation: Dp = if (isDark) 10.dp else 8.dp
): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    val fill = if (isDark) {
        Color(0xE8242424)
    } else {
        Color(0xF5FFFFFF)
    }
    val edgeColor = if (isDark) {
        Color.White.copy(alpha = 0.11f)
    } else {
        Color.Black.copy(alpha = 0.06f)
    }
    return this
        .shadow(
            elevation = shadowElevation,
            shape = shape,
            ambientColor = if (isDark) Color(0x55000000) else Color(0x16000000),
            spotColor = if (isDark) Color(0x55000000) else Color(0x16000000)
        )
        .clip(shape)
        .background(fill)
        .border(0.6.dp, edgeColor, shape)
}

@Composable
fun EtaGlassCircleButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = EtaTokens.TopBarButtonSize,
    enabled: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = AntigravityTheme.colors.isDark
    val fill = if (isDark) Color(0xCC242424) else Color(0xE6FFFFFF)
    val border = if (isDark) Color.White.copy(alpha = 0.12f) else Color.Black.copy(alpha = 0.06f)
    val interaction = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = if (isDark) 4.dp else 6.dp,
                shape = CircleShape,
                ambientColor = if (isDark) Color(0x40000000) else Color(0x14000000),
                spotColor = if (isDark) Color(0x40000000) else Color(0x14000000)
            )
            .clip(CircleShape)
            .background(fill)
            .border(0.6.dp, border, CircleShape)
            .clickable(
                enabled = enabled,
                interactionSource = interaction,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center,
        content = content
    )
}

@Composable
fun EtaSectionHeader(
    text: String,
    modifier: Modifier = Modifier
) {
    SmallTitle(
        text = text,
        modifier = modifier.padding(top = 6.dp, bottom = 4.dp),
        textColor = MiuixTheme.colorScheme.onSurfaceVariantSummary
    )
}

@Composable
fun EtaTopBarScrim(
    backgroundColor: Color = AntigravityTheme.colors.background,
    height: Dp = 76.dp,
    modifier: Modifier = Modifier
) {
    val brush = remember(backgroundColor) {
        Brush.verticalGradient(
            0f to backgroundColor.copy(alpha = 0.94f),
            0.35f to backgroundColor.copy(alpha = 0.80f),
            0.68f to backgroundColor.copy(alpha = 0.42f),
            1f to Color.Transparent
        )
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(brush)
    )
}
