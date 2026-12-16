package app.monbudget.android.domain.engine

import app.monbudget.android.domain.model.Allocation
import app.monbudget.android.domain.model.PointProjection
import app.monbudget.android.domain.model.Projection
import app.monbudget.android.domain.model.SituationPro
import kotlin.math.pow

/**
 * Moteur de projection : déroule la situation mois par mois.
 *
 * Deux forces s'opposent dans le temps. L'inflation indexe mécaniquement le socle
 * vital, alors que les revenus ne suivent qu'imparfaitement : c'est ce décalage qui
 * grignote la marge. À l'inverse, l'épargne et les investissements capitalisent, et
 * chaque dette soldée libère définitivement une mensualité. La projection montre
 * laquelle de ces deux forces l'emporte dans le cas particulier de l'utilisateur.
 */
object MoteurProjection {

    const val HORIZON_DEFAUT = 60

    fun projeter(
        ctx: ContexteFinancier,
        allocation: Allocation,
        horizonMois: Int = HORIZON_DEFAUT,
    ): Projection {
        val inflationAnnuelle = ctx.inflation / 100.0
        val croissanceRevenu = croissanceRevenuAnnuelle(ctx) / 100.0
        val tauxEpargneLiquide = ctx.ville.rendementSansRisque / 100.0
        val tauxInvesti = ctx.profil.profilRisque.rendementAnnuel / 100.0

        // Répartition de la marge conservée sur tout l'horizon.
        val margeInitiale = allocation.margeManoeuvre.coerceAtLeast(0.0)
        val partEpargne = if (margeInitiale > 0) {
            (allocation.montantEpargne + allocation.montantImprevus) / margeInitiale
        } else 0.0
        val partInvestie = if (margeInitiale > 0) allocation.montantInvestissement / margeInitiale else 0.0

        var epargneLiquide = ctx.profil.epargneDisponible
        var patrimoineInvesti = ctx.profil.patrimoineInvesti
        val capitaux = ctx.dettes.map { it.capitalRestant }.toDoubleArray()

        val points = ArrayList<PointProjection>(horizonMois + 1)
        var moisRupture: Int? = null
        var moisSortieDette: Int? = if (ctx.dettes.isEmpty()) null else -1
        var coutInflationCumule = 0.0

        points += PointProjection(
            mois = 0,
            epargneLiquide = epargneLiquide,
            patrimoineInvesti = patrimoineInvesti,
            detteRestante = capitaux.sum(),
            socleIndexe = ctx.socle.total,
            margeNominale = allocation.margeManoeuvre,
            margeReelle = allocation.margeManoeuvre,
        )

        for (mois in 1..horizonMois) {
            val annees = mois / 12.0
            val facteurInflation = (1.0 + inflationAnnuelle).pow(annees)
            val facteurRevenu = (1.0 + croissanceRevenu).pow(annees)

            // Amortissement des dettes : chaque crédit soldé libère sa mensualité.
            var mensualitesDettes = 0.0
            ctx.dettes.forEachIndexed { i, dette ->
                if (capitaux[i] > 0.0) {
                    mensualitesDettes += dette.mensualite
                    val interet = capitaux[i] * (dette.tauxAnnuel / 100.0) / 12.0
                    val amorti = (dette.mensualite - interet).coerceAtLeast(0.0)
                    capitaux[i] = (capitaux[i] - amorti).coerceAtLeast(0.0)
                }
            }
            val detteRestante = capitaux.sum()
            if (moisSortieDette == -1 && detteRestante <= 0.0) moisSortieDette = mois

            val socleHorsDettes = ctx.socle.totalHorsDettes * facteurInflation
            coutInflationCumule += socleHorsDettes - ctx.socle.totalHorsDettes

            val socleIndexe = socleHorsDettes + mensualitesDettes
            val revenu = ctx.revenuReference * facteurRevenu
            val marge = revenu - socleIndexe

            if (moisRupture == null && marge < 0.0) moisRupture = mois

            val flux = marge.coerceAtLeast(0.0)
            val versEpargne = flux * partEpargne
            val versInvest = flux * partInvestie

            epargneLiquide = epargneLiquide * (1.0 + tauxEpargneLiquide / 12.0) + versEpargne
            patrimoineInvesti = patrimoineInvesti * (1.0 + tauxInvesti / 12.0) + versInvest

            // Un budget en déficit se finance d'abord sur la réserve.
            if (marge < 0.0) {
                epargneLiquide = (epargneLiquide + marge).coerceAtLeast(0.0)
            }

            points += PointProjection(
                mois = mois,
                epargneLiquide = epargneLiquide,
                patrimoineInvesti = patrimoineInvesti,
                detteRestante = detteRestante,
                socleIndexe = socleIndexe,
                margeNominale = marge,
                margeReelle = marge / facteurInflation,
            )
        }

        val dernier = points.last()
        return Projection(
            points = points,
            horizonMois = horizonMois,
            patrimoineNetFinal = dernier.patrimoineNet,
            patrimoineNetInitial = points.first().patrimoineNet,
            moisRuptureBudget = moisRupture,
            moisSortieDette = moisSortieDette?.takeIf { it > 0 },
            coutInflationCumule = coutInflationCumule,
        )
    }

    /**
     * Hypothèse de progression des revenus. On considère qu'un revenu suit environ
     * 70 % de l'inflation — l'indexation intégrale est rare — auxquels s'ajoute un
     * effet de carrière qui s'atténue avec l'âge.
     */
    internal fun croissanceRevenuAnnuelle(ctx: ContexteFinancier): Double {
        val indexation = ctx.inflation * 0.7
        val carriere = when (ctx.profil.situation) {
            SituationPro.ETUDIANT -> 4.0
            SituationPro.SALARIE, SituationPro.INDEPENDANT, SituationPro.ENTREPRENEUR ->
                if (ctx.profil.age < 40) 1.2 else 0.5
            SituationPro.FONCTIONNAIRE -> 0.4
            SituationPro.RETRAITE -> 0.0
            SituationPro.SANS_EMPLOI -> 0.0
        }
        return indexation + carriere
    }
}
