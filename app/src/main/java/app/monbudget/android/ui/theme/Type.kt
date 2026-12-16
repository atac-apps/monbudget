package app.monbudget.android.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Systeme = FontFamily.Default

private val alignement = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None,
)

/**
 * Échelle typographique resserrée. Les montants sont l'information principale :
 * les graisses lourdes leur sont réservées, tout le reste reste discret.
 */
val TypographieMonBudget = Typography(
    displayLarge = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Bold, fontSize = 44.sp,
        lineHeight = 50.sp, letterSpacing = (-1).sp, lineHeightStyle = alignement,
    ),
    displayMedium = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Bold, fontSize = 34.sp,
        lineHeight = 40.sp, letterSpacing = (-0.6).sp, lineHeightStyle = alignement,
    ),
    displaySmall = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 28.sp,
        lineHeight = 34.sp, letterSpacing = (-0.4).sp, lineHeightStyle = alignement,
    ),
    headlineMedium = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 22.sp,
        lineHeight = 28.sp, letterSpacing = (-0.2).sp, lineHeightStyle = alignement,
    ),
    headlineSmall = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 19.sp,
        lineHeight = 25.sp, lineHeightStyle = alignement,
    ),
    titleLarge = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 17.sp,
        lineHeight = 23.sp, lineHeightStyle = alignement,
    ),
    titleMedium = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 15.sp,
        lineHeight = 21.sp, lineHeightStyle = alignement,
    ),
    titleSmall = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Medium, fontSize = 13.sp,
        lineHeight = 18.sp, lineHeightStyle = alignement,
    ),
    bodyLarge = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Normal, fontSize = 15.sp,
        lineHeight = 23.sp, lineHeightStyle = alignement,
    ),
    bodyMedium = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Normal, fontSize = 13.5.sp,
        lineHeight = 20.sp, lineHeightStyle = alignement,
    ),
    bodySmall = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Normal, fontSize = 12.sp,
        lineHeight = 17.sp, lineHeightStyle = alignement,
    ),
    labelLarge = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.SemiBold, fontSize = 13.sp,
        lineHeight = 17.sp, letterSpacing = 0.2.sp, lineHeightStyle = alignement,
    ),
    labelMedium = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Medium, fontSize = 11.5.sp,
        lineHeight = 15.sp, letterSpacing = 0.3.sp, lineHeightStyle = alignement,
    ),
    labelSmall = TextStyle(
        fontFamily = Systeme, fontWeight = FontWeight.Medium, fontSize = 10.5.sp,
        lineHeight = 14.sp, letterSpacing = 0.6.sp, lineHeightStyle = alignement,
    ),
)

val FormesMonBudget = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)
