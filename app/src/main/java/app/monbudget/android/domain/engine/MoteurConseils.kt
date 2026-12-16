package app.monbudget.android.domain.engine

import app.monbudget.android.core.Formats
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.nomVille
import app.monbudget.android.domain.i18n.dureeAnnees
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.Allocation
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.CategorieConseil
import app.monbudget.android.domain.model.Conseil
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.Projection
import app.monbudget.android.domain.model.TypeDette

/**
 * Moteur de recommandations. Chaque conseil doit répondre à trois exigences :
 * être déclenché par une situation réellement observée, être immédiatement
 * actionnable, et porter un chiffre — un conseil sans montant ne se transforme
 * jamais en décision.
 */
object MoteurConseils {

    /** Économie typiquement obtenue en remettant en concurrence un contrat. */
    private const val GAIN_MISE_EN_CONCURRENCE = 0.18

    /** Part des abonnements de confort qu'un audit permet généralement de couper. */
    private const val GAIN_AUDIT_ABONNEMENTS = 0.30

    fun conseils(
        ctx: ContexteFinancier,
        allocation: Allocation,
        projection: Projection,
    ): List<Conseil> {
        val t = ctx.textes
        val loc = t.locale
        val devise = ctx.ville.devise
        val liste = mutableListOf<Conseil>()

        fun montant(valeur: Double) = Formats.montant(valeur, devise, locale = loc)
        fun points(valeur: Double) = Formats.points(valeur, locale = loc)

        // --- Urgences ------------------------------------------------------
        if (ctx.margeManoeuvre < 0) {
            val trou = -ctx.margeManoeuvre
            liste += Conseil(
                titre = t.t(Cle.CONS_DEFICIT_TITRE, montant(trou)),
                explication = t.t(Cle.CONS_DEFICIT_EXPL),
                action = t.t(Cle.CONS_DEFICIT_ACTION, montant(trou)),
                categorie = CategorieConseil.URGENCE,
                gainMensuel = trou,
                priorite = 1,
            )
        }

        ctx.dettes
            .filter { it.type == TypeDette.RENOUVELABLE || it.type == TypeDette.DECOUVERT }
            .forEach { dette ->
                liste += Conseil(
                    titre = t.t(Cle.CONS_REVOLVING_TITRE, dette.libelle),
                    explication = t.t(
                        Cle.CONS_REVOLVING_EXPL,
                        points(dette.tauxAnnuel),
                        montant(dette.interetsMensuels),
                        montant(dette.capitalRestant),
                        montant(dette.interetsMensuels * 12),
                    ),
                    action = t.t(Cle.CONS_REVOLVING_ACTION),
                    categorie = CategorieConseil.DETTE,
                    gainMensuel = dette.interetsMensuels * 0.7,
                    priorite = 1,
                )
            }

        if (allocation.fondsUrgence.moisCouverts < 1.0 && ctx.margeManoeuvre > 0) {
            liste += Conseil(
                titre = t.t(Cle.CONS_PREMIER_MOIS_TITRE),
                explication = t.t(Cle.CONS_PREMIER_MOIS_EXPL),
                action = t.t(
                    Cle.CONS_PREMIER_MOIS_ACTION,
                    montant(allocation.montantImprevus),
                    montant(ctx.socle.total),
                ),
                categorie = CategorieConseil.EPARGNE,
                gainMensuel = allocation.montantImprevus,
                priorite = 1,
            )
        }

        // --- Dettes coûteuses ----------------------------------------------
        ctx.detteToxique
            ?.takeIf { it.type != TypeDette.RENOUVELABLE && it.type != TypeDette.DECOUVERT }
            ?.let { dette ->
                liste += Conseil(
                    titre = t.t(Cle.CONS_DETTE_CHERE_TITRE, dette.libelle),
                    explication = t.t(
                        Cle.CONS_DETTE_CHERE_EXPL,
                        points(dette.tauxAnnuel),
                        points(ctx.profil.profilRisque.rendementAnnuel),
                    ),
                    action = t.t(Cle.CONS_DETTE_CHERE_ACTION),
                    categorie = CategorieConseil.DETTE,
                    gainMensuel = dette.interetsMensuels * 0.5,
                    priorite = 2,
                )
            }

        // --- Logement -------------------------------------------------------
        if (ctx.tauxEffortLogement > 0.33) {
            val exces = (ctx.tauxEffortLogement - 0.33) * ctx.revenuReference
            liste += Conseil(
                titre = t.t(Cle.CONS_LOGEMENT_TITRE),
                explication = t.t(
                    Cle.CONS_LOGEMENT_EXPL,
                    Formats.pourcentage(ctx.tauxEffortLogement, 0, loc),
                    montant(exces),
                    montant(exces * 12),
                ),
                action = if (ctx.profil.statutLogement.provisionTravaux) {
                    t.t(Cle.CONS_LOGEMENT_ACTION_PROPRIETAIRE)
                } else {
                    t.t(
                        Cle.CONS_LOGEMENT_ACTION_LOCATAIRE,
                        t.nomVille(ctx.ville),
                        montant(ctx.ville.loyerMedianParUC),
                    )
                },
                categorie = CategorieConseil.LOGEMENT,
                gainMensuel = exces,
                priorite = 2,
            )
        }

        // --- Charges fixes --------------------------------------------------
        if (ctx.chargesConfort > ctx.revenuReference * 0.08) {
            val gain = ctx.chargesConfort * GAIN_AUDIT_ABONNEMENTS
            liste += Conseil(
                titre = t.t(Cle.CONS_ABONNEMENTS_TITRE),
                explication = t.t(Cle.CONS_ABONNEMENTS_EXPL, montant(ctx.chargesConfort)),
                action = t.t(Cle.CONS_ABONNEMENTS_ACTION, montant(gain)),
                categorie = CategorieConseil.CHARGES,
                gainMensuel = gain,
                priorite = 3,
            )
        }

        val contratsRenegociables = ctx.charges.filter {
            it.active && (
                it.categorie == CategorieCharge.ASSURANCE ||
                    it.categorie == CategorieCharge.TELECOM ||
                    it.categorie == CategorieCharge.ENERGIE
                )
        }
        if (contratsRenegociables.isNotEmpty()) {
            val total = contratsRenegociables.sumOf { it.montantMensualise }
            val gain = total * GAIN_MISE_EN_CONCURRENCE
            if (gain >= ctx.revenuReference * 0.005) {
                liste += Conseil(
                    titre = t.t(Cle.CONS_CONCURRENCE_TITRE),
                    explication = t.t(Cle.CONS_CONCURRENCE_EXPL, montant(total)),
                    action = if (contratsRenegociables.size == 1) {
                        t.t(Cle.CONS_CONCURRENCE_ACTION_UN, montant(gain))
                    } else {
                        t.t(Cle.CONS_CONCURRENCE_ACTION, contratsRenegociables.size, montant(gain))
                    },
                    categorie = CategorieConseil.CHARGES,
                    gainMensuel = gain,
                    priorite = 3,
                )
            }
        }

        if (ctx.chargesLissees > ctx.revenuReference * 0.03) {
            liste += Conseil(
                titre = t.t(Cle.CONS_PROVISION_TITRE),
                explication = t.t(Cle.CONS_PROVISION_EXPL, montant(ctx.chargesLissees)),
                action = t.t(Cle.CONS_PROVISION_ACTION, montant(ctx.chargesLissees)),
                categorie = CategorieConseil.CHARGES,
                gainMensuel = 0.0,
                priorite = 4,
            )
        }

        // --- Épargne et automatisation --------------------------------------
        if (allocation.tauxEpargneAlloue < allocation.tauxEpargneCible && ctx.margeManoeuvre > 0) {
            val ecart =
                (allocation.tauxEpargneCible - allocation.tauxEpargneAlloue) * ctx.revenuReference
            liste += Conseil(
                titre = t.t(Cle.CONS_AUTOMATISER_TITRE),
                explication = t.t(Cle.CONS_AUTOMATISER_EXPL, montant(ecart)),
                action = t.t(Cle.CONS_AUTOMATISER_ACTION),
                categorie = CategorieConseil.EPARGNE,
                gainMensuel = ecart,
                priorite = 3,
            )
        }

        // --- Excès de liquidité ---------------------------------------------
        val excesLiquidite = ctx.profil.epargneDisponible - allocation.fondsUrgence.cible * 1.5
        if (excesLiquidite > ctx.socle.total * 2 &&
            allocation.phase.rang >= PhaseFinanciere.CONSTRUCTION.rang
        ) {
            val ecartRendement =
                (ctx.profil.profilRisque.rendementAnnuel - ctx.ville.rendementSansRisque)
                    .coerceAtLeast(0.0)
            val manqueAGagner = excesLiquidite * (ecartRendement / 100.0) / 12.0
            liste += Conseil(
                titre = t.t(Cle.CONS_LIQUIDITE_TITRE, montant(excesLiquidite)),
                explication = t.t(
                    Cle.CONS_LIQUIDITE_EXPL,
                    points(ctx.ville.rendementSansRisque),
                    points(ctx.profil.profilRisque.rendementAnnuel),
                    montant(manqueAGagner),
                ),
                action = t.t(Cle.CONS_LIQUIDITE_ACTION),
                categorie = CategorieConseil.INVESTISSEMENT,
                gainMensuel = manqueAGagner,
                priorite = 4,
            )
        }

        if (ctx.profil.patrimoineInvesti <= 0 &&
            allocation.phase.rang >= PhaseFinanciere.CONSTRUCTION.rang &&
            ctx.profil.horizonInvestissementAnnees >= 8
        ) {
            liste += Conseil(
                titre = t.t(Cle.CONS_PREMIER_INVEST_TITRE),
                explication = t.t(
                    Cle.CONS_PREMIER_INVEST_EXPL,
                    t.dureeAnnees(ctx.profil.horizonInvestissementAnnees),
                ),
                action = t.t(
                    Cle.CONS_PREMIER_INVEST_ACTION,
                    montant(allocation.montantInvestissement),
                ),
                categorie = CategorieConseil.INVESTISSEMENT,
                gainMensuel = allocation.montantInvestissement,
                priorite = 4,
            )
        }

        // --- Revenu et inflation ---------------------------------------------
        if (ctx.inflation > 3.0) {
            val perte = ctx.socle.total * (ctx.inflation / 100.0)
            liste += Conseil(
                titre = t.t(Cle.CONS_REVALORISATION_TITRE, points(ctx.inflation)),
                explication = t.t(Cle.CONS_REVALORISATION_EXPL, t.nomVille(ctx.ville), montant(perte)),
                action = t.t(Cle.CONS_REVALORISATION_ACTION),
                categorie = CategorieConseil.REVENU,
                gainMensuel = perte / 12.0,
                priorite = 3,
            )
        }

        projection.moisRuptureBudget?.let { mois ->
            liste += Conseil(
                titre = t.t(Cle.CONS_BASCULE_TITRE, t.dureeTexte(mois)),
                explication = t.t(
                    Cle.CONS_BASCULE_EXPL,
                    points(ctx.inflation),
                    points(MoteurProjection.croissanceRevenuAnnuelle(ctx)),
                    mois,
                    t.dureeTexte(mois),
                ),
                action = t.t(Cle.CONS_BASCULE_ACTION),
                categorie = CategorieConseil.URGENCE,
                gainMensuel = 0.0,
                priorite = 2,
            )
        }

        // --- Horizon retraite -------------------------------------------------
        if (ctx.profil.age >= 45 && ctx.profil.patrimoineInvesti < ctx.revenuAnnuel * 2) {
            val effort = (ctx.revenuAnnuel * 2 - ctx.profil.patrimoineInvesti) /
                (ctx.profil.horizonInvestissementAnnees.coerceAtLeast(1) * 12.0)
            liste += Conseil(
                titre = t.t(Cle.CONS_RETRAITE_TITRE),
                explication = t.t(
                    Cle.CONS_RETRAITE_EXPL,
                    t.dureeAnnees(ctx.profil.horizonInvestissementAnnees),
                ),
                action = t.t(Cle.CONS_RETRAITE_ACTION, montant(effort)),
                categorie = CategorieConseil.INVESTISSEMENT,
                gainMensuel = 0.0,
                priorite = 5,
            )
        }

        if (ctx.objectifs.isEmpty() && ctx.margeManoeuvre > 0) {
            liste += Conseil(
                titre = t.t(Cle.CONS_OBJECTIF_TITRE),
                explication = t.t(Cle.CONS_OBJECTIF_EXPL),
                action = t.t(
                    Cle.CONS_OBJECTIF_ACTION,
                    montant(allocation.montantEpargne),
                    montant(allocation.montantEpargne * 12),
                ),
                categorie = CategorieConseil.OPTIMISATION,
                gainMensuel = 0.0,
                priorite = 6,
            )
        }

        if (ctx.profil.revenusVariables > 0 &&
            ctx.profil.stabiliteRevenu.coefficientPrudence <= 0.70
        ) {
            liste += Conseil(
                titre = t.t(Cle.CONS_TAMPON_TITRE),
                explication = t.t(Cle.CONS_TAMPON_EXPL),
                action = t.t(Cle.CONS_TAMPON_ACTION, montant(ctx.revenuReference)),
                categorie = CategorieConseil.REVENU,
                gainMensuel = 0.0,
                priorite = 4,
            )
        }

        return liste
            .sortedWith(compareBy({ it.priorite }, { -it.gainMensuel }))
            .take(8)
    }
}
