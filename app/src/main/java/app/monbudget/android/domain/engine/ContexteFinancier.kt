package app.monbudget.android.domain.engine

import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.SocleVital
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.Ville

/**
 * Base de calcul commune à tous les moteurs. On la construit une fois par passe
 * d'analyse : elle consolide le profil, les charges et les dettes en grandeurs
 * mensuelles homogènes, en neutralisant les doubles comptages.
 */
data class ContexteFinancier(
    val profil: ProfilUtilisateur,
    val ville: Ville,
    val charges: List<ChargeFixe>,
    val dettes: List<Dette>,
    val objectifs: List<Objectif>,
    val inflation: Double,
    /** Catalogue de textes de la langue courante, porté ici pour tous les moteurs. */
    val textes: Textes,

    val revenuReference: Double,
    val revenuOptimiste: Double,
    val uc: Double,

    val chargesEssentielles: Double,
    val chargesConfort: Double,
    /** Part des charges essentielles qui ne tombe pas tous les mois et doit être provisionnée. */
    val chargesLissees: Double,

    val mensualitesDettes: Double,
    val interetsMensuels: Double,
    /** Mensualité de crédit immobilier, qui figure dans le logement et non dans les dettes. */
    val mensualiteImmobiliere: Double,

    val vieCourante: Double,
    val socle: SocleVital,
    val margeManoeuvre: Double,

    val tauxEffortLogement: Double,
    val tauxEndettement: Double,
    val poidsChargesFixes: Double,

    /** Dette la plus coûteuse au-delà du seuil de toxicité, s'il en existe une. */
    val detteToxique: Dette?,
    /** Charges essentielles saisies qui recoupent peut-être les charges du logement du profil. */
    val doublonLogementPossible: Boolean,
) {
    val revenuAnnuel: Double get() = revenuReference * 12.0
    val patrimoineTotal: Double get() = profil.epargneDisponible + profil.patrimoineInvesti
    val detteTotale: Double get() = dettes.sumOf { it.capitalRestant }
    val patrimoineNet: Double get() = patrimoineTotal - detteTotale

    /** Nombre de mois de socle vital couverts par l'épargne disponible. */
    val autonomieMois: Double
        get() = if (socle.total <= 0.0) 0.0 else profil.epargneDisponible / socle.total

    companion object {
        /** Au-delà de ce taux annuel, rembourser rapporte davantage que placer. */
        const val SEUIL_DETTE_TOXIQUE = 6.0

        /**
         * Même lorsque l'utilisateur détaille son alimentation et ses transports,
         * on conserve cette fraction du panier vital local : hygiène, dépannages,
         * petites dépenses contraintes qui ne sont jamais budgétées.
         */
        private const val PLANCHER_PANIER_VITAL = 0.25

        fun construire(
            profil: ProfilUtilisateur,
            ville: Ville,
            charges: List<ChargeFixe>,
            dettes: List<Dette>,
            objectifs: List<Objectif>,
            textes: Textes = Textes.parDefaut(),
        ): ContexteFinancier {
            val actives = charges.filter { it.active }
            val essentielles = actives.filter { it.essentielle }
            val confort = actives.filter { !it.essentielle }

            val chargesEssentielles = essentielles.sumOf { it.montantMensualise }
            val chargesConfort = confort.sumOf { it.montantMensualise }
            val chargesLissees = essentielles.sumOf { it.provisionNonMensuelle } +
                confort.sumOf { it.provisionNonMensuelle }

            // Le panier vital du référentiel couvre alimentation, transport et télécom.
            // Ce que l'utilisateur a déjà détaillé dans ces postes en est retranché.
            val panierTheorique = ville.panierVitalParUC * profil.unitesConsommation
            val dejaDetaille = essentielles
                .filter {
                    it.categorie == CategorieCharge.ALIMENTATION ||
                        it.categorie == CategorieCharge.TRANSPORT ||
                        it.categorie == CategorieCharge.TELECOM
                }
                .sumOf { it.montantMensualise }
            val vieCourante = (panierTheorique - dejaDetaille)
                .coerceAtLeast(panierTheorique * PLANCHER_PANIER_VITAL)

            val mensualitesDettes = dettes.sumOf { it.mensualite }
            val interets = dettes.sumOf { it.interetsMensuels }
            val mensualiteImmobiliere =
                if (profil.statutLogement == StatutLogement.PROPRIETAIRE_AVEC_PRET) profil.loyer else 0.0

            val socle = SocleVital(
                logement = profil.loyer,
                chargesLogement = profil.chargesLogement,
                chargesFixesEssentielles = chargesEssentielles,
                vieCourante = vieCourante,
                mensualitesDettes = mensualitesDettes,
            )

            val revenu = profil.revenuReference
            val marge = revenu - socle.total

            val diviseur = revenu.takeIf { it > 0.0 } ?: 1.0
            val tauxEffortLogement = (profil.loyer + profil.chargesLogement) / diviseur
            val tauxEndettement = (mensualitesDettes + mensualiteImmobiliere) / diviseur
            val poidsChargesFixes =
                (profil.loyer + profil.chargesLogement + chargesEssentielles + chargesConfort) / diviseur

            val detteToxique = dettes
                .filter { it.tauxAnnuel >= SEUIL_DETTE_TOXIQUE && it.capitalRestant > 0.0 }
                .maxByOrNull { it.tauxAnnuel }

            val doublonLogement = profil.chargesLogement > 0.0 && essentielles.any {
                it.categorie == CategorieCharge.ENERGIE || it.categorie == CategorieCharge.LOGEMENT
            }

            return ContexteFinancier(
                profil = profil,
                ville = ville,
                charges = charges,
                dettes = dettes,
                objectifs = objectifs,
                inflation = profil.inflationPersonnalisee ?: ville.inflationAnnuelle,
                textes = textes,
                revenuReference = revenu,
                revenuOptimiste = profil.revenuOptimiste,
                uc = profil.unitesConsommation,
                chargesEssentielles = chargesEssentielles,
                chargesConfort = chargesConfort,
                chargesLissees = chargesLissees,
                mensualitesDettes = mensualitesDettes,
                interetsMensuels = interets,
                mensualiteImmobiliere = mensualiteImmobiliere,
                vieCourante = vieCourante,
                socle = socle,
                margeManoeuvre = marge,
                tauxEffortLogement = tauxEffortLogement,
                tauxEndettement = tauxEndettement,
                poidsChargesFixes = poidsChargesFixes,
                detteToxique = detteToxique,
                doublonLogementPossible = doublonLogement,
            )
        }
    }
}
