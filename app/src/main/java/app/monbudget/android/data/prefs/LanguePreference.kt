package app.monbudget.android.data.prefs

import app.monbudget.android.domain.i18n.Cle
import java.util.Locale

/**
 * Langue choisie dans l'application.
 *
 * Android ne propose de préférence de langue par application qu'à partir
 * d'Android 13. En dessous — et le socle minimal de MonBudget descend à
 * Android 8.1 — l'utilisateur devrait changer la langue de tout son téléphone
 * pour lire l'application dans une autre langue. Ce réglage interne comble
 * l'écart sur tout le parc.
 */
enum class LanguePreference(val cleLibelle: Cle, val locale: Locale?) {
    SYSTEME(Cle.LANGUE_SYSTEME, null),
    FRANCAIS(Cle.LANGUE_FRANCAIS, Locale.forLanguageTag("fr")),
    ANGLAIS(Cle.LANGUE_ANGLAIS, Locale.forLanguageTag("en")),
    ESPAGNOL(Cle.LANGUE_ESPAGNOL, Locale.forLanguageTag("es")),
    PORTUGAIS(Cle.LANGUE_PORTUGAIS, Locale.forLanguageTag("pt")),
    ;

    /** Locale effective, celle du système lorsque aucun choix n'est fait. */
    fun resoudre(systeme: Locale): Locale = locale ?: systeme
}
