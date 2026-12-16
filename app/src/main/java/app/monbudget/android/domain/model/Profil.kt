package app.monbudget.android.domain.model

import app.monbudget.android.domain.i18n.Cle

import kotlin.math.max

enum class SituationPro(val cleLibelle: Cle) {
    ETUDIANT(Cle.SITUATION_ETUDIANT),
    SALARIE(Cle.SITUATION_SALARIE),
    FONCTIONNAIRE(Cle.SITUATION_FONCTIONNAIRE),
    INDEPENDANT(Cle.SITUATION_INDEPENDANT),
    ENTREPRENEUR(Cle.SITUATION_ENTREPRENEUR),
    RETRAITE(Cle.SITUATION_RETRAITE),
    SANS_EMPLOI(Cle.SITUATION_SANS_EMPLOI),
}

/**
 * Stabilité perçue des revenus. C'est le paramètre le plus structurant du moteur :
 * il pilote la prudence appliquée aux revenus variables et la taille du fonds d'urgence.
 */
enum class StabiliteRevenu(
    val cleLibelle: Cle,
    /** Libellé long, avec les exemples de contrats correspondants. */
    val cleDetail: Cle,
    /** Fraction des revenus variables retenue dans le revenu de référence. */
    val coefficientPrudence: Double,
    /** Nombre de mois de socle vital visés en fonds d'urgence. */
    val moisUrgenceCible: Double,
) {
    TRES_STABLE(Cle.STABILITE_TRES_STABLE, Cle.STABILITE_TRES_STABLE_DETAIL, 0.95, 3.0),
    STABLE(Cle.STABILITE_STABLE, Cle.STABILITE_STABLE_DETAIL, 0.85, 4.0),
    VARIABLE(Cle.STABILITE_VARIABLE, Cle.STABILITE_VARIABLE_DETAIL, 0.70, 6.0),
    TRES_VARIABLE(Cle.STABILITE_TRES_VARIABLE, Cle.STABILITE_TRES_VARIABLE_DETAIL, 0.55, 9.0),
}

enum class StatutLogement(val cleLibelle: Cle, val provisionTravaux: Boolean) {
    LOCATAIRE(Cle.LOGEMENT_LOCATAIRE, false),
    COLOCATION(Cle.LOGEMENT_COLOCATION, false),
    PROPRIETAIRE_AVEC_PRET(Cle.LOGEMENT_PROPRIETAIRE_CREDIT, true),
    PROPRIETAIRE_SANS_PRET(Cle.LOGEMENT_PROPRIETAIRE_SANS_CREDIT, true),
    HEBERGE(Cle.LOGEMENT_HEBERGE, false),
}

/**
 * Appétence au risque. Détermine la part de l'épargne longue orientée vers
 * l'investissement plutôt que vers des supports liquides garantis.
 */
enum class ProfilRisque(
    val cleLibelle: Cle,
    val cleDescription: Cle,
    /** Part cible de l'épargne longue investie sur des supports risqués. */
    val partInvestie: Double,
    /** Rendement annuel net moyen retenu pour la projection, en %. */
    val rendementAnnuel: Double,
) {
    PRUDENT(Cle.RISQUE_PRUDENT, Cle.RISQUE_PRUDENT_DESC, 0.20, 3.0),
    EQUILIBRE(Cle.RISQUE_EQUILIBRE, Cle.RISQUE_EQUILIBRE_DESC, 0.45, 5.0),
    DYNAMIQUE(Cle.RISQUE_DYNAMIQUE, Cle.RISQUE_DYNAMIQUE_DESC, 0.68, 6.5),
    OFFENSIF(Cle.RISQUE_OFFENSIF, Cle.RISQUE_OFFENSIF_DESC, 0.85, 8.0),
}

/**
 * Photographie complète de la situation de l'utilisateur.
 * Tous les montants sont mensuels et exprimés dans la devise de la ville de référence.
 */
data class ProfilUtilisateur(
    val prenom: String = "",
    val age: Int = 30,
    val situation: SituationPro = SituationPro.SALARIE,
    val stabiliteRevenu: StabiliteRevenu = StabiliteRevenu.STABLE,

    /** Revenu net régulier, celui qui tombe tous les mois. */
    val revenuNetMensuel: Double = 0.0,
    /** Revenus récurrents annexes : allocations, pension, loyer perçu. */
    val revenusComplementaires: Double = 0.0,
    /** Moyenne mensualisée des revenus incertains : primes, missions, commissions. */
    val revenusVariables: Double = 0.0,

    val villeId: String = "fr-paris",
    val nbAdultes: Int = 1,
    val nbEnfants: Int = 0,

    val statutLogement: StatutLogement = StatutLogement.LOCATAIRE,
    /** Loyer ou mensualité de crédit immobilier. */
    val loyer: Double = 0.0,
    /** Charges liées au logement : énergie, eau, copropriété, taxe. */
    val chargesLogement: Double = 0.0,

    /** Épargne immédiatement mobilisable (comptes, livrets). */
    val epargneDisponible: Double = 0.0,
    /** Patrimoine déjà investi sur des supports long terme. */
    val patrimoineInvesti: Double = 0.0,

    val profilRisque: ProfilRisque = ProfilRisque.EQUILIBRE,
    /** Inflation annuelle personnalisée en %, sinon celle du référentiel de la ville. */
    val inflationPersonnalisee: Double? = null,
    /** Âge visé de fin d'activité, utilisé comme horizon d'investissement. */
    val ageRetraite: Int = 64,

    val onboardingTermine: Boolean = false,
) {
    /**
     * Unités de consommation selon l'échelle OCDE modifiée : le premier adulte compte
     * pour 1, chaque adulte supplémentaire pour 0,5 et chaque enfant pour 0,3.
     * C'est ce qui permet de comparer un célibataire et une famille de quatre.
     */
    val unitesConsommation: Double
        get() = 1.0 + 0.5 * max(0, nbAdultes - 1) + 0.3 * max(0, nbEnfants)

    val tailleFoyer: Int get() = max(1, nbAdultes) + max(0, nbEnfants)

    /** Revenu de référence : les revenus incertains sont pondérés par la prudence. */
    val revenuReference: Double
        get() = revenuNetMensuel + revenusComplementaires +
            revenusVariables * stabiliteRevenu.coefficientPrudence

    /** Revenu de trésorerie réel, revenus variables inclus à 100 %. */
    val revenuOptimiste: Double
        get() = revenuNetMensuel + revenusComplementaires + revenusVariables

    val horizonInvestissementAnnees: Int
        get() = max(0, ageRetraite - age)

    val estRenseigne: Boolean get() = revenuNetMensuel > 0.0
}
