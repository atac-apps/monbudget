package app.monbudget.android.domain.i18n

import java.time.LocalDate
import java.time.format.DateTimeFormatter

/** « 16 décembre », « December 16 », « 16 de diciembre » : sans année, lisible dans une phrase. */
fun Textes.jourTexte(date: LocalDate): String {
    val motif = when (locale.language) {
        "en" -> "MMMM d"
        "es", "pt" -> "d 'de' MMMM"
        else -> "d MMMM"
    }
    return date.format(DateTimeFormatter.ofPattern(motif, locale))
}
