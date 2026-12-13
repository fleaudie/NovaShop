
package com.fleaudie.novashop.core.designsystem

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.fleaudie.novashop.R

@OptIn(ExperimentalTextApi::class)
private fun variableFontFamily(
    resourceId: Int,
): FontFamily {
    val weights = listOf(
        FontWeight.Normal,
        FontWeight.Medium,
        FontWeight.SemiBold,
        FontWeight.Bold,
        FontWeight.ExtraBold,
    )

    return FontFamily(
        weights.map { weight ->
            Font(
                resId = resourceId,
                weight = weight,
                variationSettings = FontVariation.Settings(
                    FontVariation.weight(weight.weight),
                ),
            )
        },
    )
}

internal val NovaManrope = variableFontFamily(
    resourceId = R.font.manrope_variable,
)

internal val NovaInter = variableFontFamily(
    resourceId = R.font.inter_variable,
)