package com.example.composelists.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.composelists.R

// Семейство Montserrat (Google Fonts, лицензия OFL). Файлы лежат в res/font
val Montserrat = FontFamily(
    Font(R.font.montserrat_light, FontWeight.Light),
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

private fun TextStyle.withMontserrat(weight: FontWeight) =
    copy(fontFamily = Montserrat, fontWeight = weight)

private val base = Typography()

// Пользовательская типографика: размеры берутся из шкалы Material 3,
// заменяются семейство шрифта и насыщенность начертания
val AppTypography = Typography(
    displayLarge = base.displayLarge.withMontserrat(FontWeight.Bold),
    displayMedium = base.displayMedium.withMontserrat(FontWeight.Light),
    displaySmall = base.displaySmall.withMontserrat(FontWeight.Normal),
    headlineLarge = base.headlineLarge.withMontserrat(FontWeight.Medium),
    headlineMedium = base.headlineMedium.withMontserrat(FontWeight.Medium),
    headlineSmall = base.headlineSmall.withMontserrat(FontWeight.Medium),
    titleLarge = base.titleLarge.withMontserrat(FontWeight.Bold),
    titleMedium = base.titleMedium.withMontserrat(FontWeight.Medium),
    titleSmall = base.titleSmall.withMontserrat(FontWeight.Medium),
    bodyLarge = base.bodyLarge.withMontserrat(FontWeight.Normal),
    bodyMedium = base.bodyMedium.withMontserrat(FontWeight.Normal),
    bodySmall = base.bodySmall.withMontserrat(FontWeight.Light),
    labelLarge = base.labelLarge.withMontserrat(FontWeight.Medium),
    labelMedium = base.labelMedium.withMontserrat(FontWeight.Medium),
    labelSmall = base.labelSmall.withMontserrat(FontWeight.Normal)
)
