package app.monbudget.android.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// --- Palette de marque -------------------------------------------------------
val TealProfond = Color(0xFF12615C)
val TealMoyen = Color(0xFF1B8F86)
val TealClair = Color(0xFF7FD1C6)
val TealVoile = Color(0xFFDDF1EE)

val AmbreProfond = Color(0xFF9A6410)
val AmbreMoyen = Color(0xFFDD9A2B)
val AmbreClair = Color(0xFFF6D9A0)

val VioletProfond = Color(0xFF443A9B)
val VioletMoyen = Color(0xFF6C5CE7)
val VioletClair = Color(0xFFC7C0F5)

val Encre = Color(0xFF101828)
val EncreDouce = Color(0xFF344054)
val Ardoise = Color(0xFF667085)
val Brume = Color(0xFFD0D5DD)
val Nuage = Color(0xFFF2F4F7)
val Papier = Color(0xFFF8F9FC)
val Blanc = Color(0xFFFFFFFF)

val NuitProfonde = Color(0xFF0B1020)
val NuitSurface = Color(0xFF141B2E)
val NuitSurfaceHaute = Color(0xFF1D273D)
val NuitContour = Color(0xFF2C3A56)

// --- Sémantique financière ---------------------------------------------------
@Immutable
data class CouleursFinance(
    val intouchable: Color,
    val imprevus: Color,
    val epargne: Color,
    val investissement: Color,
    val libre: Color,
    val decouvert: Color,
    val critique: Color,
    val alerte: Color,
    val correct: Color,
    val excellent: Color,
    val positif: Color,
    val negatif: Color,
    val neutre: Color,
    val grille: Color,
    /** Fond légèrement contrasté pour les blocs secondaires posés sur une carte. */
    val fondSubtil: Color,
)

val CouleursFinanceClair = CouleursFinance(
    intouchable = Color(0xFF3F4C6B),
    imprevus = Color(0xFFCE8A22),
    epargne = Color(0xFF1B8F86),
    investissement = Color(0xFF6C5CE7),
    libre = Color(0xFF2F80ED),
    decouvert = Color(0xFFD32F2F),
    critique = Color(0xFFC62828),
    alerte = Color(0xFFCE8A22),
    correct = Color(0xFF2E7D5B),
    excellent = Color(0xFF15736A),
    positif = Color(0xFF2E7D5B),
    negatif = Color(0xFFC62828),
    neutre = Ardoise,
    grille = Color(0xFFE4E7EC),
    fondSubtil = Color(0xFFF4F6FA),
)

val CouleursFinanceSombre = CouleursFinance(
    intouchable = Color(0xFF8FA3C8),
    imprevus = Color(0xFFF0B429),
    epargne = Color(0xFF4ECDC0),
    investissement = Color(0xFF9B8CFF),
    libre = Color(0xFF6FB1FF),
    decouvert = Color(0xFFFF6B6B),
    critique = Color(0xFFFF6B6B),
    alerte = Color(0xFFF0B429),
    correct = Color(0xFF4CC38A),
    excellent = Color(0xFF4ECDC0),
    positif = Color(0xFF4CC38A),
    negatif = Color(0xFFFF6B6B),
    neutre = Color(0xFF98A2B3),
    grille = Color(0xFF2C3A56),
    fondSubtil = Color(0xFF1A2337),
)

val LocalCouleursFinance = staticCompositionLocalOf { CouleursFinanceClair }
