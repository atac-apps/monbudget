package app.monbudget.android.domain.engine

import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.EtatRythme
import app.monbudget.android.domain.model.SuiviMois
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit
import kotlin.math.ceil

/**
 * Suit l'enveloppe libre au jour le jour et prévoit la fin du mois.
 *
 * Tout est calculé sur l'appareil, à partir des seules dépenses notées. Une règle
 * de trois naïve serait pire que rien : un achat de 200 € le 2 du mois annoncerait
 * 3 000 € au 31. Deux précautions l'évitent.
 *
 * - Une dépense exceptionnelle compte dans le total, jamais dans le rythme.
 * - Le rythme observé est tempéré par un rythme de référence — celui des mois
 *   précédents, à défaut le budget lui-même — dont le poids s'efface à mesure
 *   que les jours passent.
 */
object MoteurRythme {

    /** Au-delà de cette part du budget mensuel, une dépense ne fait pas un rythme. */
    private const val PART_EXCEPTIONNELLE = 0.25

    /** Poids du rythme de référence, en jours d'observation équivalents. */
    private const val POIDS_HISTORIQUE = 7.0
    private const val POIDS_BUDGET = 4.0

    private const val JOURS_MINIMUM = 3
    private const val MOIS_DE_REFERENCE = 3L
    private const val TOLERANCE = 1.05
    private const val FENETRE_HABITUDES_JOURS = 90L

    fun calculer(
        depenses: List<Depense>,
        budgetMensuel: Double,
        aujourdhui: LocalDate,
    ): SuiviMois {
        val connues = depenses.filter { !it.date.isAfter(aujourdhui) && it.montant > 0.0 }
        val mois = YearMonth.from(aujourdhui)
        val joursDuMois = mois.lengthOfMonth()
        val budgetPlein = budgetMensuel.takeIf { it.isFinite() }?.coerceAtLeast(0.0) ?: 0.0

        // Qui commence le 16 n'a pas dépensé zéro du 1er au 15 : on n'en sait rien.
        // Ne compter que la période observée évite d'offrir deux semaines de budget.
        val premiere = connues.minOfOrNull { it.date }
        val debut = when {
            premiere == null -> aujourdhui
            premiere.isBefore(mois.atDay(1)) -> mois.atDay(1)
            else -> premiere
        }
        val budget = budgetPlein * (joursDuMois - debut.dayOfMonth + 1) / joursDuMois

        val duMois = connues.filter { YearMonth.from(it.date) == mois }
        val total = duMois.sumOf { it.montant }
        val ceJour = duMois.filter { it.date == aujourdhui }.sumOf { it.montant }
        val joursRestants = joursDuMois - aujourdhui.dayOfMonth + 1
        val joursApres = joursRestants - 1
        val budgetDuJour = ((budget - (total - ceJour)) / joursRestants).coerceAtLeast(0.0)
        val reste = budget - total

        val seuil = if (budgetPlein > 0.0) budgetPlein * PART_EXCEPTIONNELLE else Double.MAX_VALUE
        val joursObserves = ChronoUnit.DAYS.between(debut, aujourdhui).toInt() + 1
        val ordinaire = duMois.filter { it.montant < seuil }.sumOf { it.montant }
        val habituel = rythmeHabituel(connues, mois, premiere, seuil)
        val poids = if (habituel != null) POIDS_HISTORIQUE else POIDS_BUDGET
        val reference = habituel ?: (budgetPlein / joursDuMois)
        val rythme = (ordinaire + poids * reference) / (joursObserves + poids)

        val previsible = premiere != null && (joursObserves >= JOURS_MINIMUM || habituel != null)
        val prevision = if (previsible) total + rythme * joursApres else null

        val etat = when {
            premiere == null -> EtatRythme.VIDE
            reste < -0.005 -> EtatRythme.DEPASSE
            prevision == null -> EtatRythme.OBSERVATION
            prevision > budget * TOLERANCE -> EtatRythme.RISQUE
            else -> EtatRythme.MAITRISE
        }
        val epuisement = if (etat == EtatRythme.RISQUE && rythme > 0.0) {
            aujourdhui.plusDays(ceil(reste / rythme).toLong().coerceIn(0L, joursApres.toLong()))
        } else {
            null
        }

        val precedent = mois.minusMonths(1)
        val precedentComplet = premiere != null && !premiere.isAfter(precedent.atDay(1))
        val totalPrecedent = connues.filter { YearMonth.from(it.date) == precedent }.sumOf { it.montant }

        return SuiviMois(
            debut = debut,
            budget = budget,
            depense = total,
            depenseAujourdhui = ceJour,
            budgetDuJour = budgetDuJour,
            parJourEnsuite = if (joursApres > 0) (reste / joursApres).coerceAtLeast(0.0) else 0.0,
            etat = etat,
            prevision = prevision,
            epuisement = epuisement,
            parCategorie = duMois.groupBy { it.categorie }
                .map { (categorie, liste) -> categorie to liste.sumOf { it.montant } }
                .sortedByDescending { it.second },
            moisPrecedent = totalPrecedent.takeIf { precedentComplet && it > 0.0 },
        )
    }

    /**
     * Dépense quotidienne ordinaire des derniers mois suivis. Un mois sans aucune
     * saisie est ignoré : il raconte un oubli, pas une sobriété exemplaire.
     */
    private fun rythmeHabituel(
        depenses: List<Depense>,
        mois: YearMonth,
        premiere: LocalDate?,
        seuil: Double,
    ): Double? {
        if (premiere == null) return null
        var total = 0.0
        var jours = 0L
        for (recul in 1..MOIS_DE_REFERENCE) {
            val passe = mois.minusMonths(recul)
            val lignes = depenses.filter { YearMonth.from(it.date) == passe }
            if (lignes.isEmpty()) continue
            val depuis = maxOf(premiere, passe.atDay(1))
            total += lignes.filter { it.montant < seuil }.sumOf { it.montant }
            jours += ChronoUnit.DAYS.between(depuis, passe.atEndOfMonth()) + 1
        }
        return if (jours >= JOURS_MINIMUM) total / jours else null
    }

    /**
     * Dépenses qui reviennent à l'identique — le café, le ticket — proposées pour
     * être notées d'un geste. La date rendue est sans signification.
     */
    fun habituelles(
        depenses: List<Depense>,
        aujourdhui: LocalDate,
        maximum: Int = 3,
    ): List<Depense> = depenses
        .filter { it.date.isAfter(aujourdhui.minusDays(FENETRE_HABITUDES_JOURS)) }
        .groupBy { Triple(it.montant, it.categorie, it.note) }
        .filterValues { it.size >= 2 }
        .entries
        .sortedWith(compareByDescending<Map.Entry<*, List<Depense>>> { it.value.size }
            .thenByDescending { entree -> entree.value.maxOf { it.date } })
        .take(maximum)
        .map { it.value.first().copy(id = 0L) }
}
