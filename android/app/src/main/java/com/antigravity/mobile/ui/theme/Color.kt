package com.antigravity.mobile.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Light Palette (1:1 Eta / Miuix Neutral + Soft Pane Hierarchy)
val LightSystemGroupedBackground = Color(0xFFF3F3F3)
val LightSecondarySystemGroupedBackground = Color(0xFFFFFFFF)
val LightSecondarySystemBackground = Color(0xFFEBEBEB)
val LightTertiarySystemBackground = Color(0xFFF7F7F7)
val LightSeparator = Color(0xFFE2E2E2)
val LightBorder = Color(0x14000000)

val LightLabel = Color(0xFF1A1A1A)
val LightSecondaryLabel = Color(0xA61A1A1A) // 65% Eta summary ink
val LightTertiaryLabel = Color(0x731A1A1A)  // 45% Eta action/meta ink

val LightAppleIndigo = Color(0xFF4285F4)
val LightAppleBlue = Color(0xFF4285F4)
val LightAppleGreen = Color(0xFF34A853)
val LightAppleOrange = Color(0xFFFF7043)
val LightAppleRed = Color(0xFFEA4335)
val LightAppleYellow = Color(0xFFFBBC04)
val LightApplePurple = Color(0xFF5C6BC0)
val LightOrchestratorSlate = Color(0xFF334155)
val LightCodeBlockBg = Color(0xFFF5F6F8)

// Dark Palette (1:1 Eta / Miuix Charcoal Canvas #141414 + Pane #1C1C1C + Card #242424)
val DarkSystemGroupedBackground = Color(0xFF141414)
val DarkSecondarySystemGroupedBackground = Color(0xFF1C1C1C)
val DarkSecondarySystemBackground = Color(0xFF242424)
val DarkTertiarySystemBackground = Color(0xFF2A2A2A)
val DarkSeparator = Color(0x17FFFFFF)
val DarkBorder = Color(0x1AFFFFFF)

val DarkLabel = Color(0xFFF2F2F2)
val DarkSecondaryLabel = Color(0xA6F2F2F2) // 65% Eta summary ink
val DarkTertiaryLabel = Color(0x7AF2F2F2)  // 48% Eta action/meta ink

val DarkAppleIndigo = Color(0xFF4C8DF6)
val DarkAppleBlue = Color(0xFF4C8DF6)
val DarkAppleGreen = Color(0xFF5BB974)
val DarkAppleOrange = Color(0xFFFF8A65)
val DarkAppleRed = Color(0xFFF28B82)
val DarkAppleYellow = Color(0xFFFDD663)
val DarkApplePurple = Color(0xFF8AB4F8)
val DarkOrchestratorSlate = Color(0xFFCBD5E1)
val DarkCodeBlockBg = Color(0xFF0F0F10)

// Common Accent references for backward compatibility
val AccentBlue = LightAppleBlue
val AccentGreen = LightAppleGreen
val AccentRed = LightAppleRed
val AccentYellow = LightAppleOrange
val AccentPurple = LightApplePurple
val TextPrimary = LightLabel
val TextSecondary = LightSecondaryLabel
val TextMuted = LightTertiaryLabel
val UserBubbleBg = LightAppleIndigo
val AgentBubbleBg = LightSecondarySystemGroupedBackground
val DarkBackground = DarkSystemGroupedBackground
val DarkSurface = DarkSecondarySystemGroupedBackground
val DarkSurfaceVariant = DarkSecondarySystemBackground

@Immutable
data class AppColors(
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val tertiaryBackground: Color,
    val border: Color,
    val separator: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val userBubbleBg: Color,
    val userBubbleText: Color,
    val userBubbleBorder: Color? = null,
    val userBubbleStyle: String = "indigo",
    val agentBubbleBg: Color,
    val agentBubbleText: Color,
    val accentBlue: Color,
    val accentIndigo: Color,
    val accentGreen: Color,
    val accentOrange: Color,
    val accentRed: Color,
    val accentYellow: Color,
    val accentPurple: Color,
    val accentOrchestrator: Color,
    val codeBlockBg: Color,
    val searchBarBg: Color,
    val inputBarBg: Color,
    val cardShadow: Color,
    val useNord: Boolean = false,
    val themeId: String = "default"
)

val LightAppColors = AppColors(
    isDark = false,
    background = LightSystemGroupedBackground,
    surface = LightSecondarySystemGroupedBackground,
    surfaceVariant = LightSecondarySystemBackground,
    tertiaryBackground = LightTertiarySystemBackground,
    border = LightBorder,
    separator = LightSeparator,
    textPrimary = LightLabel,
    textSecondary = LightSecondaryLabel,
    textMuted = LightTertiaryLabel,
    userBubbleBg = LightAppleIndigo,
    userBubbleText = Color.White,
    agentBubbleBg = LightSecondarySystemGroupedBackground,
    agentBubbleText = LightLabel,
    accentBlue = LightAppleBlue,
    accentIndigo = LightAppleIndigo,
    accentGreen = LightAppleGreen,
    accentOrange = LightAppleOrange,
    accentRed = LightAppleRed,
    accentYellow = LightAppleYellow,
    accentPurple = LightApplePurple,
    accentOrchestrator = LightOrchestratorSlate,
    codeBlockBg = LightCodeBlockBg,
    searchBarBg = Color(0xFFFFFFFF),
    inputBarBg = LightSecondarySystemGroupedBackground,
    cardShadow = Color(0x0D000000),
    themeId = "eta-light"
)

val DarkAppColors = AppColors(
    isDark = true,
    background = DarkSystemGroupedBackground,
    surface = DarkSecondarySystemGroupedBackground,
    surfaceVariant = DarkSecondarySystemBackground,
    tertiaryBackground = DarkTertiarySystemBackground,
    border = DarkBorder,
    separator = DarkSeparator,
    textPrimary = DarkLabel,
    textSecondary = DarkSecondaryLabel,
    textMuted = DarkTertiaryLabel,
    userBubbleBg = DarkAppleIndigo,
    userBubbleText = Color.White,
    agentBubbleBg = DarkSecondarySystemGroupedBackground,
    agentBubbleText = DarkLabel,
    accentBlue = DarkAppleBlue,
    accentIndigo = DarkAppleIndigo,
    accentGreen = DarkAppleGreen,
    accentOrange = DarkAppleOrange,
    accentRed = DarkAppleRed,
    accentYellow = DarkAppleYellow,
    accentPurple = DarkApplePurple,
    accentOrchestrator = DarkOrchestratorSlate,
    codeBlockBg = DarkCodeBlockBg,
    searchBarBg = Color(0xFF242424),
    inputBarBg = Color(0xFF1F1F1F),
    cardShadow = Color(0x40000000),
    themeId = "eta-dark"
)

// Official Antigravity 2.33.0 Nord Dark Palette
val NordBackground = Color(0xFF2E3440)
val NordSurface = Color(0xFF3B4252)
val NordSurfaceVariant = Color(0xFF434C5E)
val NordBorder = Color(0xFF4C566A)
val NordForeground = Color(0xFFD8DEE9)
val NordSecondaryForeground = Color(0xFFB8C2D4)
val NordMutedForeground = Color(0xFF616E88)
val NordFrostAccent = Color(0xFF88C0D0)

val NordAppColors = AppColors(
    isDark = true,
    background = NordBackground,
    surface = NordSurface,
    surfaceVariant = NordSurfaceVariant,
    tertiaryBackground = Color(0xFF434C5E),
    border = NordBorder,
    separator = Color(0xFF4C566A),
    textPrimary = NordForeground,
    textSecondary = NordSecondaryForeground,
    textMuted = NordMutedForeground,
    userBubbleBg = Color(0xFF5E81AC),
    userBubbleText = Color(0xFFECEFF4),
    agentBubbleBg = NordSurface,
    agentBubbleText = NordForeground,
    accentBlue = NordFrostAccent,
    accentIndigo = Color(0xFF81A1C1),
    accentGreen = Color(0xFFA3BE8C),
    accentOrange = Color(0xFFD08770),
    accentRed = Color(0xFFBF616A),
    accentYellow = Color(0xFFEBCB8B),
    accentPurple = Color(0xFF5E81AC),
    accentOrchestrator = Color(0xFF8FBCBB),
    codeBlockBg = Color(0xFF272C36),
    searchBarBg = Color(0xFF3B4252),
    inputBarBg = Color(0xFF292E39),
    cardShadow = Color(0x40000000),
    useNord = true,
    themeId = "nord"
)

/** 厂商专属强调色（Gemini 蓝 / Claude 橙 / Orchestrator 石墨钛灰 / Other 青）。 */
fun AppColors.modelProviderAccent(kind: String): Color = when (kind) {
    "claude" -> accentOrange
    "orchestrator" -> accentOrchestrator
    "other" -> Color(0xFF30B0C7)
    else -> accentBlue
}

typealias AntigravityColors = AppColors

@Immutable
data class UserBubbleStyleColors(
    val bg: Color,
    val fg: Color,
    val border: Color?,
    val isLightSurface: Boolean
)

enum class UserBubbleStyle(
    val id: String,
    val labelKey: String
) {
    INDIGO("indigo", "经典靛蓝"),
    GRAY("gray", "柔和灰"),
    BLUE("blue", "沉稳蓝"),
    ICEBLUE("iceblue", "雾蓝灰"),
    SAGE("sage", "松雾绿"),
    TEAL("teal", "深松石"),
    WARM("warm", "暖沙纸");

    fun resolve(isDark: Boolean): UserBubbleStyleColors = when (this) {
        INDIGO -> UserBubbleStyleColors(
            bg = if (isDark) DarkAppleIndigo else LightAppleIndigo,
            fg = Color.White,
            border = null,
            isLightSurface = false
        )
        GRAY -> if (isDark) {
            UserBubbleStyleColors(Color(0xFF2C2C2E), Color(0xFFF5F5F7), Color.White.copy(alpha = 0.09f), false)
        } else {
            UserBubbleStyleColors(Color(0xFFE5E5EA), Color(0xFF1C1C1E), Color.Black.copy(alpha = 0.06f), true)
        }
        BLUE -> UserBubbleStyleColors(
            bg = if (isDark) Color(0xFF2356C8) else Color(0xFF2563EB),
            fg = Color.White,
            border = null,
            isLightSurface = false
        )
        ICEBLUE -> if (isDark) {
            UserBubbleStyleColors(Color(0xFF1E2E44), Color(0xFFEAF2FD), Color(0xFF93C5FD).copy(alpha = 0.16f), false)
        } else {
            UserBubbleStyleColors(Color(0xFFDCE9FA), Color(0xFF13294B), Color(0xFF2563EB).copy(alpha = 0.13f), true)
        }
        SAGE -> if (isDark) {
            UserBubbleStyleColors(Color(0xFF1D3C31), Color(0xFFE9F5EE), Color(0xFF86EFAC).copy(alpha = 0.15f), false)
        } else {
            UserBubbleStyleColors(Color(0xFFDCEFE3), Color(0xFF132B1E), Color(0xFF15803D).copy(alpha = 0.12f), true)
        }
        TEAL -> if (isDark) {
            UserBubbleStyleColors(Color(0xFF15575C), Color.White, Color(0xFF5EEAD4).copy(alpha = 0.12f), false)
        } else {
            UserBubbleStyleColors(Color(0xFF0E7478), Color.White, null, false)
        }
        WARM -> if (isDark) {
            UserBubbleStyleColors(Color(0xFF322B23), Color(0xFFF5EFE6), Color(0xFFFDE68A).copy(alpha = 0.13f), false)
        } else {
            UserBubbleStyleColors(Color(0xFFEFE8DC), Color(0xFF2A221A), Color(0xFF785A32).copy(alpha = 0.12f), true)
        }
    }

    companion object {
        fun fromId(raw: String?): UserBubbleStyle {
            val clean = raw?.trim()?.lowercase().orEmpty()
            return entries.firstOrNull { it.id == clean } ?: INDIGO
        }
    }
}

