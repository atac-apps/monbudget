package app.monbudget.android.domain.model

import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.t

// ---------------------------------------------------------------------------
// Allocation du revenu
// ---------------------------------------------------------------------------

/**
 * Les cinq destinations possibles d'un euro de revenu. L'ordre de déclaration est
 * l'ordre de priorité du moteur : on sert le socle vital avant tout le reste et
 * la dépense libre n'est que le solde de ce qui n'a pas été mobilisé ailleurs.
 */
enum class TypeEnveloppe(val cleLibelle: Cle, val cleSousTitre: Cle) {
    INTOUCHABLE(Cle.ENVELOPPE_INTOUCHABLE, Cle.ENVELOPPE_INTOUCHABLE_SOUS),
    IMPREVUS(Cle.ENVELOPPE_IMPREVUS, Cle.ENVELOPPE_IMPREVUS_SOUS),
    EPARGNE(Cle.ENVELOPPE_EPARGNE, Cle.ENVELOPPE_EPARGNE_SOUS),
    INVESTISSEMENT(Cle.ENVELOPPE_INVESTISSEMENT, Cle.ENVELOPPE_INVESTISSEMENT_SOUS),
    LIBRE(Cle.ENVELOPPE_LIBRE, Cle.ENVELOPPE_LIBRE_SOUS),
    DECOUVERT(Cle.ENVELOPPE_DECOUVERT, Cle.ENVELOPPE_DECOUVERT_SOUS),
}

data class Enveloppe(
    val type: TypeEnveloppe,
    val montant: Double,
    /** Part du revenu de référence, entre 0 et 1. */
    val partRevenu: Double,
    /** Pourquoi le moteur a retenu ce montant, en une phrase. */
    val justification: String,
    /** Détail ligne à ligne, affiché au dépliage de l'enveloppe. */
    val details: List<LigneDetail> = emptyList(),
)

data class LigneDetail(val libelle: String, val montant: Double)

/** Décomposition du minimum vital mensuel du foyer. */
data class SocleVital(
    val logement: Double,
    val chargesLogement: Double,
    val chargesFixesEssentielles: Double,
    val vieCourante: Double,
    val mensualitesDettes: Double,
) {
    val total: Double
        get() = logement + chargesLogement + chargesFixesEssentielles + vieCourante + mensualitesDettes

    /** Le socle hors remboursement de dettes, base de calcul du fonds d'urgence. */
    val totalHorsDettes: Double
        get() = logement + chargesLogement + chargesFixesEssentielles + vieCourante

    fun lignes(textes: Textes): List<LigneDetail> = listOf(
        LigneDetail(textes.t(Cle.LIGNE_LOYER_MENSUALITE), logement),
        LigneDetail(textes.t(Cle.LIGNE_CHARGES_LOGEMENT), chargesLogement),
        LigneDetail(textes.t(Cle.LIGNE_CHARGES_ESSENTIELLES), chargesFixesEssentielles),
        LigneDetail(textes.t(Cle.LIGNE_VIE_COURANTE), vieCourante),
        LigneDetail(textes.t(Cle.LIGNE_REMBOURSEMENT_DETTES), mensualitesDettes),
    ).filter { it.montant > 0.0 }
}

/**
 * Étape du parcours financier. Chaque phase change radicalement l'arbitrage :
 * on n'investit pas quand on est à découvert, on ne thésaurise pas quand on a
 * déjà dix ans de dépenses de côté.
 */
enum class PhaseFinanciere(
    val rang: Int,
    val cleTitre: Cle,
    val cleDescription: Cle,
) {
    REDRESSEMENT(1, Cle.PHASE_REDRESSEMENT, Cle.PHASE_REDRESSEMENT_DESC),
    STABILISATION(2, Cle.PHASE_STABILISATION, Cle.PHASE_STABILISATION_DESC),
    SECURISATION(3, Cle.PHASE_SECURISATION, Cle.PHASE_SECURISATION_DESC),
    CONSTRUCTION(4, Cle.PHASE_CONSTRUCTION, Cle.PHASE_CONSTRUCTION_DESC),
    OPTIMISATION(5, Cle.PHASE_OPTIMISATION, Cle.PHASE_OPTIMISATION_DESC),
    LIBERTE(6, Cle.PHASE_LIBERTE, Cle.PHASE_LIBERTE_DESC),
}

/** État et trajectoire du fonds d'urgence. */
data class FondsUrgence(
    val actuel: Double,
    val cible: Double,
    val moisCouverts: Double,
    val moisCible: Double,
    val effortMensuel: Double,
    /** Nombre de mois avant d'atteindre la cible au rythme actuel, `null` si hors d'atteinte. */
    val moisPourAtteindre: Int?,
) {
    val progression: Float
        get() = if (cible <= 0.0) 1f else (actuel / cible).toFloat().coerceIn(0f, 1f)

    val complet: Boolean get() = actuel >= cible
}

data class Allocation(
    val revenuReference: Double,
    val revenuOptimiste: Double,
    val socle: SocleVital,
    val margeManoeuvre: Double,
    val enveloppes: List<Enveloppe>,
    val phase: PhaseFinanciere,
    val fondsUrgence: FondsUrgence,
    val tauxEpargneCible: Double,
    val tauxEpargneAlloue: Double,
    /** Enveloppe libre, abonnements de confort déjà engagés déduits. */
    val disponibleQuotidien: Double,
    val depenseLibreParJour: Double,
    val depenseLibreParUC: Double,
) {
    fun enveloppe(type: TypeEnveloppe): Enveloppe? = enveloppes.firstOrNull { it.type == type }

    val montantLibre: Double get() = enveloppe(TypeEnveloppe.LIBRE)?.montant ?: 0.0
    val montantIntouchable: Double get() = enveloppe(TypeEnveloppe.INTOUCHABLE)?.montant ?: 0.0
    val montantImprevus: Double get() = enveloppe(TypeEnveloppe.IMPREVUS)?.montant ?: 0.0
    val montantEpargne: Double get() = enveloppe(TypeEnveloppe.EPARGNE)?.montant ?: 0.0
    val montantInvestissement: Double get() = enveloppe(TypeEnveloppe.INVESTISSEMENT)?.montant ?: 0.0
    val enDeficit: Boolean get() = margeManoeuvre < 0.0

    /**
     * Tout ce qui n'est pas consommé : provision d'imprévus, épargne et
     * investissement. Isoler la seule épargne donnerait zéro en phase de
     * stabilisation, alors que l'effort est bien réel — il part simplement
     * dans la reconstitution du fonds d'urgence.
     */
    val montantMisDeCote: Double
        get() = montantImprevus + montantEpargne + montantInvestissement
}

// ---------------------------------------------------------------------------
// Diagnostic
// ---------------------------------------------------------------------------

enum class NiveauIndicateur(val cleLibelle: Cle) {
    CRITIQUE(Cle.NIVEAU_CRITIQUE),
    ALERTE(Cle.NIVEAU_ALERTE),
    CORRECT(Cle.NIVEAU_CORRECT),
    EXCELLENT(Cle.NIVEAU_EXCELLENT),
}

enum class UniteIndicateur { POURCENTAGE, MOIS, MONNAIE, ANNEES, RATIO }

enum class CleIndicateur(val cleLibelle: Cle) {
    TAUX_EFFORT_LOGEMENT(Cle.INDICATEUR_TAUX_EFFORT_LOGEMENT),
    TAUX_ENDETTEMENT(Cle.INDICATEUR_TAUX_ENDETTEMENT),
    POIDS_CHARGES_FIXES(Cle.INDICATEUR_POIDS_CHARGES_FIXES),
    TAUX_EPARGNE(Cle.INDICATEUR_TAUX_EPARGNE),
    AUTONOMIE(Cle.INDICATEUR_AUTONOMIE),
    RESTE_A_VIVRE(Cle.INDICATEUR_RESTE_A_VIVRE),
    RESILIENCE_INFLATION(Cle.INDICATEUR_RESILIENCE_INFLATION),
    PATRIMOINE_RELATIF(Cle.INDICATEUR_PATRIMOINE_RELATIF),
}

data class Indicateur(
    val cle: CleIndicateur,
    val valeur: Double,
    val cible: Double,
    val unite: UniteIndicateur,
    val niveau: NiveauIndicateur,
    val interpretation: String,
    /** Qualité de l'indicateur ramenée entre 0 et 1, où 1 est la situation idéale. */
    val score: Double,
    /** `true` lorsqu'une valeur basse est souhaitable (endettement, charges). */
    val plusBasEstMieux: Boolean,
) {
    val cleLibelle: Cle get() = cle.cleLibelle
}

data class PilierScore(
    val nom: String,
    val score: Int,
    val poids: Double,
    val commentaire: String,
)

data class ScoreSante(
    val global: Int,
    val piliers: List<PilierScore>,
    val mention: String,
    val resume: String,
)

enum class GraviteAlerte(val cleLibelle: Cle) {
    CRITIQUE(Cle.GRAVITE_CRITIQUE),
    IMPORTANTE(Cle.GRAVITE_IMPORTANTE),
    VIGILANCE(Cle.GRAVITE_VIGILANCE),
    POSITIVE(Cle.GRAVITE_POSITIVE),
}

data class Alerte(
    val gravite: GraviteAlerte,
    val titre: String,
    val message: String,
    /** Enjeu mensuel chiffré lorsqu'il est calculable. */
    val impactMensuel: Double? = null,
)

enum class CategorieConseil(val cleLibelle: Cle) {
    URGENCE(Cle.CONSEIL_CAT_URGENCE),
    LOGEMENT(Cle.CONSEIL_CAT_LOGEMENT),
    DETTE(Cle.CONSEIL_CAT_DETTE),
    CHARGES(Cle.CONSEIL_CAT_CHARGES),
    EPARGNE(Cle.CONSEIL_CAT_EPARGNE),
    INVESTISSEMENT(Cle.CONSEIL_CAT_INVESTISSEMENT),
    REVENU(Cle.CONSEIL_CAT_REVENU),
    OPTIMISATION(Cle.CONSEIL_CAT_OPTIMISATION),
}

data class Conseil(
    val titre: String,
    val explication: String,
    val action: String,
    val categorie: CategorieConseil,
    /** Gain ou sécurisation mensuelle estimée. 0 si non chiffrable. */
    val gainMensuel: Double = 0.0,
    /** 1 = à faire en premier. */
    val priorite: Int = 5,
) {
    val gainAnnuel: Double get() = gainMensuel * 12.0
    val chiffre: Boolean get() = gainMensuel > 0.0
}

// ---------------------------------------------------------------------------
// Projection
// ---------------------------------------------------------------------------

data class PointProjection(
    val mois: Int,
    val epargneLiquide: Double,
    val patrimoineInvesti: Double,
    val detteRestante: Double,
    val socleIndexe: Double,
    val margeNominale: Double,
    /** Marge exprimée en pouvoir d'achat du mois 0. */
    val margeReelle: Double,
) {
    val patrimoineNet: Double get() = epargneLiquide + patrimoineInvesti - detteRestante
}

data class Projection(
    val points: List<PointProjection>,
    val horizonMois: Int,
    val patrimoineNetFinal: Double,
    val patrimoineNetInitial: Double,
    /** Mois où l'inflation fait passer la marge sous zéro, si cela se produit. */
    val moisRuptureBudget: Int?,
    /** Mois où la dernière dette est soldée, si applicable. */
    val moisSortieDette: Int?,
    /** Perte de pouvoir d'achat cumulée sur l'horizon, en devise. */
    val coutInflationCumule: Double,
)

// ---------------------------------------------------------------------------
// Comparaison au niveau de vie local
// ---------------------------------------------------------------------------

data class ComparaisonLocale(
    val ville: Ville,
    val revenuParUC: Double,
    val revenuMedianParUC: Double,
    val loyerParUC: Double,
    val loyerMedianParUC: Double,
    val resteAVivreParUC: Double,
    val resteAVivreMedianParUC: Double,
    val commentaire: String,
) {
    /** 1,0 = exactement la médiane locale. */
    val positionRevenu: Double
        get() = if (revenuMedianParUC <= 0.0) 1.0 else revenuParUC / revenuMedianParUC

    val positionLoyer: Double
        get() = if (loyerMedianParUC <= 0.0) 1.0 else loyerParUC / loyerMedianParUC

    val positionResteAVivre: Double
        get() = if (resteAVivreMedianParUC <= 0.0) 1.0 else resteAVivreParUC / resteAVivreMedianParUC
}

// ---------------------------------------------------------------------------
// Synthèse
// ---------------------------------------------------------------------------

/** Résultat complet d'une passe du moteur : tout ce que le tableau de bord affiche. */
data class AnalyseFinanciere(
    val profil: ProfilUtilisateur,
    val ville: Ville,
    val inflationRetenue: Double,
    val allocation: Allocation,
    val indicateurs: List<Indicateur>,
    val score: ScoreSante,
    val alertes: List<Alerte>,
    val conseils: List<Conseil>,
    val projection: Projection,
    val comparaison: ComparaisonLocale,
) {
    fun indicateur(cle: CleIndicateur): Indicateur? = indicateurs.firstOrNull { it.cle == cle }

    val devise: Devise get() = ville.devise
}

/** Jeu de curseurs du simulateur « et si… ». Les valeurs neutres laissent l'analyse inchangée. */
data class Simulation(
    val deltaRevenuPct: Double = 0.0,
    val deltaLoyerPct: Double = 0.0,
    val deltaChargesPct: Double = 0.0,
    val inflationSimulee: Double? = null,
    val revenuSupprime: Boolean = false,
) {
    val neutre: Boolean
        get() = deltaRevenuPct == 0.0 && deltaLoyerPct == 0.0 && deltaChargesPct == 0.0 &&
            inflationSimulee == null && !revenuSupprime
}
