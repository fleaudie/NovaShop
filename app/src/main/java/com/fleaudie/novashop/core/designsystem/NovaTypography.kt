
package com.fleaudie.novashop.core.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal fun novaTypography(
    display: FontFamily = NovaManrope,
    body: FontFamily = NovaInter,
): Typography {

    fun style(
        size: Int,
        line: Int,
        weight: FontWeight,
        family: FontFamily,
        tracking: Float = 0f,
    ) = TextStyle(
        fontFamily = family,
        fontWeight = weight,
        fontSize = size.sp,
        lineHeight = line.sp,
        letterSpacing = tracking.sp,
    )

    return Typography(
        displayLarge = style(
            52, 60, FontWeight.ExtraBold, display, -1.5f,
        ),
        displayMedium = style(
            44, 52, FontWeight.Bold, display, -1f,
        ),
        displaySmall = style(
            36, 44, FontWeight.Bold, display, -0.8f,
        ),
        headlineLarge = style(
            32, 40, FontWeight.Bold, display, -0.6f,
        ),
        headlineMedium = style(
            28, 36, FontWeight.Bold, display, -0.5f,
        ),
        headlineSmall = style(
            24, 32, FontWeight.SemiBold, display, -0.3f,
        ),
        titleLarge = style(
            22, 28, FontWeight.SemiBold, display, -0.3f,
        ),
        titleMedium = style(
            16, 24, FontWeight.SemiBold, display,
        ),
        titleSmall = style(
            14, 20, FontWeight.SemiBold, display,
        ),
        bodyLarge = style(
            16, 24, FontWeight.Normal, body,
        ),
        bodyMedium = style(
            14, 21, FontWeight.Normal, body,
        ),
        bodySmall = style(
            12, 18, FontWeight.Normal, body,
        ),
        labelLarge = style(
            14, 20, FontWeight.SemiBold, body, 0.1f,
        ),
        labelMedium = style(
            12, 16, FontWeight.Medium, body, 0.2f,
        ),
        labelSmall = style(
            11, 16, FontWeight.Medium, body, 0.2f,
        ),
    )
}