package app.monbudget.android.core

import app.monbudget.android.domain.model.Devise
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Mise en forme des grandeurs numériques et monétaires.
 *
 * Les séparateurs suivent la langue de l'utilisateur, pas celle du développeur :
 * « 1 240,50 € » en français, « 1,240.50 € » en anglais. La devise, elle, reste
 * celle de la ville de référence — quelqu'un qui vit à Abidjan et lit l'anglais
 * doit voir des francs CFA formatés à l'anglaise.
 */
object Formats {

    private val cacheFormats = HashMap<String, DecimalFormat>()

    @Synchronized
    private fun formatteur(decimales: Int, locale: Locale): DecimalFormat {
        val cle = "${locale.toLanguageTag()}#$decimales"
        return cacheFormats.getOrPut(cle) {
            val motif = if (decimales > 0) "#,##0." + "0".repeat(decimales) else "#,##0"
            DecimalFormat(motif, DecimalFormatSymbols.getInstance(locale))
        }
    }

    private fun anglais(locale: Locale) = locale.language == "en"

    /** L'anglais écrit « £14 » et « $14 », mais garde l'espace après des lettres : « CHF 14 ». */
    private fun colle(devise: Devise, locale: Locale) =
        anglais(locale) && devise.symboleAvant && !devise.symbole.last().isLetter()

    /** Le signe passe devant le symbole : « -£14 », et non « £-14 ». */
    private fun String.signeDevant(symbole: String) =
        if (startsWith("-")) "-$symbole${drop(1)}" else "$symbole$this"

    /** « 2,1 % » en français, en espagnol et en portugais, « 2.1% » en anglais. */
    fun signePourcent(locale: Locale = Locale.getDefault()) = if (anglais(locale)) "%" else " %"

    /** Montant complet : « 1 240 € », « 95 000 FCFA », « CHF 3 200 ». */

    /** Rendu des valeurs qui n'en sont pas : ni nombre, ni infini. */
    const val INDISPONIBLE = "—"

    /**
     * Dernier filet avant l'écran.
     *
     * Le moteur garde ses divisions, mais il en compte des dizaines et une
     * seule oubliée suffit à afficher « ∞ % de tes revenus » — ce qui est
     * arrivé, à revenu nul avec des abonnements. Une valeur non finie n'est
     * pas un nombre à mettre en forme : c'est une absence de réponse, et
     * l'application le dit plutôt que d'inventer un chiffre.
     */
    private inline fun fini(valeur: Double, rendu: (Double) -> String): String =
        if (valeur.isFinite()) rendu(valeur) else INDISPONIBLE

    fun montant(
        valeur: Double,
        devise: Devise,
        decimales: Int = 0,
        locale: Locale = Locale.getDefault(),
    ): String {
        return fini(valeur) {
            val nombre = formatteur(decimales, locale).format(it)
            when {
                colle(devise, locale) -> nombre.signeDevant(devise.symbole)
                devise.symboleAvant -> "${devise.symbole} $nombre"
                else -> "$nombre ${devise.symbole}"
            }
        }
    }

    /** Montant abrégé pour les axes de graphique : « 12,4 k€ », « 1,2 M€ ». */
    fun montantCompact(
        valeur: Double,
        devise: Devise,
        locale: Locale = Locale.getDefault(),
    ): String {
        if (!valeur.isFinite()) return INDISPONIBLE
        val a = abs(valeur)
        val signe = if (valeur < 0) "-" else ""
        val colle = colle(devise, locale)
        val espace = if (colle) "" else " "
        val corps = when {
            a >= 1_000_000 -> formatteur(1, locale).format(a / 1_000_000) + "${espace}M"
            a >= 10_000 -> formatteur(0, locale).format(a / 1_000) + "${espace}k"
            a >= 1_000 -> formatteur(1, locale).format(a / 1_000) + "${espace}k"
            else -> formatteur(0, locale).format(a)
        }
        return if (colle) "$signe${devise.symbole}$corps" else "$signe$corps${devise.symbole}"
    }

    /** Fraction 0..1 rendue en pourcentage : 0,335 → « 33,5 % ». */
    fun pourcentage(
        fraction: Double,
        decimales: Int = 1,
        locale: Locale = Locale.getDefault(),
    ): String = fini(fraction) { formatteur(decimales, locale).format(it * 100.0) + signePourcent(locale) }

    /** Valeur déjà exprimée en points de pourcentage : 2,1 → « 2,1 % ». */
    fun points(
        valeur: Double,
        decimales: Int = 1,
        locale: Locale = Locale.getDefault(),
    ): String = fini(valeur) { formatteur(decimales, locale).format(it) + signePourcent(locale) }

    /** Nombre de mois arrondi au dixième, sans unité : « 2,1 ». */
    fun nombreMois(valeur: Double, locale: Locale = Locale.getDefault()): String =
        fini(valeur) {
            val arrondi = (it * 10).roundToInt() / 10.0
            formatteur(if (arrondi % 1.0 == 0.0) 0 else 1, locale).format(arrondi)
        }

    /** Décimal générique arrondi, sans unité : « 1,4 ». */
    fun decimal(
        valeur: Double,
        decimales: Int = 1,
        locale: Locale = Locale.getDefault(),
    ): String = fini(valeur) { formatteur(decimales, locale).format(it) }
}
