package app.monbudget.android.domain.engine

import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Simulation
import app.monbudget.android.domain.model.Ville

/**
 * Point d'entrée unique du domaine. Enchaîne les quatre moteurs dans l'ordre où ils
 * se conditionnent : contexte, allocation, diagnostic, projection, puis conseils.
 *
 * L'appel est pur et synchrone — aucune entrée/sortie — ce qui le rend testable
 * directement et suffisamment rapide pour être rejoué à chaque mouvement de curseur
 * du simulateur.
 */
object AnalyseurFinancier {

    fun analyser(
        profil: ProfilUtilisateur,
        charges: List<ChargeFixe> = emptyList(),
        dettes: List<Dette> = emptyList(),
        objectifs: List<Objectif> = emptyList(),
        simulation: Simulation = Simulation(),
        horizonProjection: Int = MoteurProjection.HORIZON_DEFAUT,
        textes: Textes = Textes.parDefaut(),
    ): AnalyseFinanciere {
        val ville = ReferentielVilles.parId(profil.villeId)
        val profilEffectif = appliquer(simulation, profil, ville)
        val chargesEffectives = appliquer(simulation, charges)

        val ctx = ContexteFinancier.construire(
            profil = profilEffectif,
            ville = ville,
            charges = chargesEffectives,
            dettes = dettes,
            objectifs = objectifs,
            textes = textes,
        )

        val allocation = MoteurAllocation.calculer(ctx)
        val indicateurs = MoteurDiagnostic.indicateurs(ctx, allocation)
        val comparaison = MoteurDiagnostic.comparaison(ctx)
        val score = MoteurDiagnostic.score(indicateurs, ctx)
        val alertes = MoteurDiagnostic.alertes(ctx, allocation, comparaison)
        val projection = MoteurProjection.projeter(ctx, allocation, horizonProjection)
        val conseils = MoteurConseils.conseils(ctx, allocation, projection)

        return AnalyseFinanciere(
            profil = profilEffectif,
            ville = ville,
            inflationRetenue = ctx.inflation,
            allocation = allocation,
            indicateurs = indicateurs,
            score = score,
            alertes = alertes,
            conseils = conseils,
            projection = projection,
            comparaison = comparaison,
        )
    }

    // -----------------------------------------------------------------------
    // Application des hypothèses du simulateur
    // -----------------------------------------------------------------------

    private fun appliquer(
        simulation: Simulation,
        profil: ProfilUtilisateur,
        ville: Ville,
    ): ProfilUtilisateur {
        if (simulation.neutre) return profil
        val facteurRevenu = if (simulation.revenuSupprime) 0.0 else 1.0 + simulation.deltaRevenuPct / 100.0
        val facteurLoyer = 1.0 + simulation.deltaLoyerPct / 100.0
        return profil.copy(
            revenuNetMensuel = (profil.revenuNetMensuel * facteurRevenu).coerceAtLeast(0.0),
            revenusVariables = (profil.revenusVariables * facteurRevenu).coerceAtLeast(0.0),
            loyer = (profil.loyer * facteurLoyer).coerceAtLeast(0.0),
            chargesLogement = (profil.chargesLogement * facteurLoyer).coerceAtLeast(0.0),
            inflationPersonnalisee = simulation.inflationSimulee ?: profil.inflationPersonnalisee
                ?: ville.inflationAnnuelle,
        )
    }

    private fun appliquer(simulation: Simulation, charges: List<ChargeFixe>): List<ChargeFixe> {
        if (simulation.neutre || simulation.deltaChargesPct == 0.0) return charges
        val facteur = 1.0 + simulation.deltaChargesPct / 100.0
        return charges.map { it.copy(montant = (it.montant * facteur).coerceAtLeast(0.0)) }
    }
}
