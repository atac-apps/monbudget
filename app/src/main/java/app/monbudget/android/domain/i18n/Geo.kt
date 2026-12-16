package app.monbudget.android.domain.i18n

import app.monbudget.android.domain.model.Ville
import java.util.Locale

/**
 * Rendu des noms de lieux, dans la langue de lecture : un hispanophone doit lire
 * « Londres, Reino Unido », un anglophone « London, United Kingdom ».
 */
fun Textes.nomVille(ville: Ville): String = ville.cleNom?.let { t(it) } ?: ville.nomDans(locale)

/** « Cotonou, Bénin » — ville et pays, dans la langue de lecture. */
fun Textes.villeComplete(ville: Ville): String = "${nomVille(ville)}, ${pays(ville)}"

/** Pays seul. Le système tient déjà les noms de tous les pays dans les quatre langues. */
fun Textes.pays(ville: Ville): String = Locale.Builder().setRegion(ville.paysCode).build().getDisplayCountry(locale)
