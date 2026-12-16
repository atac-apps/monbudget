package app.monbudget.android.domain.i18n

import java.util.Locale

/**
 * Catalogue de textes de l'application.
 *
 * Les messages vivent en Kotlin plutôt qu'en ressources Android pour deux
 * raisons. D'abord le moteur d'analyse est du domaine pur : il produit des
 * phrases sans jamais connaître Android, ce qui le laisse testable hors
 * appareil. Ensuite un test unique vérifie que chaque clé est traduite dans
 * chaque langue avec le même nombre de paramètres — une garantie qu'aucun
 * fichier `strings.xml` ne donne, où une clé manquante ne se voit qu'à
 * l'exécution, dans la langue concernée.
 *
 * Ajouter une langue consiste à écrire une seule classe et à l'enregistrer ici.
 */
interface Textes {

    val locale: Locale

    /** Gabarit brut associé à la clé, paramètres `%1$s` compris. */
    fun gabarit(cle: Cle): String

    companion object {

        private val catalogues: Map<String, Textes> = listOf(
            TextesFr, TextesEn, TextesEs, TextesPt,
        ).associateBy { it.locale.language }

        val langues: Set<String> get() = catalogues.keys

        /** Catalogue de la langue demandée, français par défaut. */
        fun pour(locale: Locale): Textes = catalogues[locale.language] ?: TextesFr

        fun parDefaut(): Textes = pour(Locale.getDefault())
    }
}

/**
 * Rend le message, paramètres substitués. Le formatage suit la locale du
 * catalogue afin que les nombres bruts éventuels s'écrivent correctement.
 */
fun Textes.t(cle: Cle, vararg args: Any?): String {
    val gabarit = gabarit(cle)
    return if (args.isEmpty()) gabarit else String.format(locale, gabarit, *args)
}

/**
 * Sélectionne le gabarit singulier ou pluriel selon la quantité. Zéro se lit au
 * singulier en français, au pluriel dans les trois autres langues.
 */
fun Textes.pluriel(quantite: Int, singulier: Cle, pluriel: Cle, vararg args: Any?): String =
    t(if (quantite == 1 || quantite == 0 && locale.language == "fr") singulier else pluriel, *args)
