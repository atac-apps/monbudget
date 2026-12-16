package app.monbudget.android.domain.i18n

import app.monbudget.android.core.Formats

/**
 * Rendu des durées, qui portent des mots et doivent donc passer par le catalogue.
 *
 * Le singulier est traité séparément du pluriel : « 1 mois » puis « 4 mois » en
 * français, mais « 1 month » puis « 4 months » en anglais — une simple
 * concaténation produirait « 1 months ».
 */
fun Textes.moisTexte(valeur: Double): String =
    t(Cle.MOIS_UNITE, Formats.nombreMois(valeur, locale))

fun Textes.anneesTexte(valeur: Double): String =
    t(Cle.ANNEES_UNITE, Formats.decimal(valeur, 1, locale))

/** « 2 ans et 6 mois », « 2 years and 6 months ». */
fun Textes.dureeTexte(moisTotal: Int): String = when {
    moisTotal <= 0 -> t(Cle.DUREE_IMMEDIAT)
    moisTotal == 1 -> t(Cle.DUREE_UN_MOIS)
    moisTotal < 12 -> t(Cle.DUREE_MOIS, moisTotal)
    else -> {
        val ans = moisTotal / 12
        val reste = moisTotal % 12
        val partAns = if (ans == 1) t(Cle.DUREE_UN_AN) else t(Cle.DUREE_ANS, ans)
        if (reste == 0) {
            partAns
        } else {
            val partMois = if (reste == 1) t(Cle.DUREE_UN_MOIS) else t(Cle.DUREE_MOIS, reste)
            t(Cle.DUREE_ANS_ET_MOIS, partAns, partMois)
        }
    }
}

/** Durée exprimée en années entières, telle qu'utilisée pour les horizons. */
fun Textes.dureeAnnees(annees: Int): String =
    if (annees == 1) t(Cle.DUREE_UN_AN) else t(Cle.DUREE_ANS, annees)
