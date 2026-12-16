package app.monbudget.android.domain.model

import app.monbudget.android.domain.i18n.Cle
import java.time.LocalDate

/**
 * Nature d'une dépense libre. La liste reste courte à dessein : au-delà de
 * quelques puces, choisir prend plus de temps que dépenser, et on cesse de noter.
 */
enum class CategorieDepense(val cleLibelle: Cle) {
    RESTAURANT(Cle.CATDEP_RESTAURANT),
    SORTIES(Cle.CATDEP_SORTIES),
    ACHATS(Cle.CATDEP_ACHATS),
    LOISIRS(Cle.CATDEP_LOISIRS),
    TRAJETS(Cle.CATDEP_TRAJETS),
    CADEAUX(Cle.CATDEP_CADEAUX),
    AUTRE(Cle.CATDEP_AUTRE),
}

/**
 * Dépense prise sur l'enveloppe libre. Loyer, courses et factures n'ont rien à
 * faire ici : ils sont déjà dans le socle, et les noter les compterait deux fois.
 *
 * La date est un jour civil, sans heure : un voyage ne doit pas faire glisser un
 * café de la veille au lendemain.
 */
data class Depense(
    val id: Long = 0L,
    val montant: Double,
    val categorie: CategorieDepense,
    val date: LocalDate,
    val note: String = "",
)

/** Ce que l'on peut affirmer du mois en cours. */
enum class EtatRythme {
    /** Aucune dépense notée, jamais. */
    VIDE,

    /** Trop peu de recul pour prévoir honnêtement. */
    OBSERVATION,
    MAITRISE,
    RISQUE,
    DEPASSE,
}

/** Où en est l'enveloppe libre aujourd'hui, et où elle va. */
data class SuiviMois(
    /** Premier jour compté ce mois-ci : le 1er, ou celui de la toute première saisie. */
    val debut: LocalDate,
    /** Budget libre du mois, au prorata si le suivi a commencé en cours de mois. */
    val budget: Double,
    val depense: Double,
    val depenseAujourdhui: Double,
    /** Part du budget restant revenant à aujourd'hui, avant les dépenses du jour. */
    val budgetDuJour: Double,
    /** Ce qu'il faudrait ne pas dépasser chaque jour à partir de demain. */
    val parJourEnsuite: Double,
    val etat: EtatRythme,
    /** Total attendu à la fin du mois, ou `null` tant que le recul manque. */
    val prevision: Double?,
    /** Jour où le budget libre serait épuisé, s'il l'est avant la fin du mois. */
    val epuisement: LocalDate?,
    val parCategorie: List<Pair<CategorieDepense, Double>>,
    /** Total du mois précédent, s'il a été suivi en entier. */
    val moisPrecedent: Double?,
) {
    val reste: Double get() = budget - depense
    val resteAujourdhui: Double get() = budgetDuJour - depenseAujourdhui
    val progression: Float
        get() = when {
            budget > 0.0 -> (depense / budget).coerceIn(0.0, 1.0).toFloat()
            depense > 0.0 -> 1f
            else -> 0f
        }
}
