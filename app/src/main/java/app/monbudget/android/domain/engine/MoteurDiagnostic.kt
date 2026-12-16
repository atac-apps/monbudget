package app.monbudget.android.domain.engine

import app.monbudget.android.core.Formats
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.nomVille
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.Alerte
import app.monbudget.android.domain.model.Allocation
import app.monbudget.android.domain.model.CleIndicateur
import app.monbudget.android.domain.model.ComparaisonLocale
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.Indicateur
import app.monbudget.android.domain.model.NiveauIndicateur
import app.monbudget.android.domain.model.PilierScore
import app.monbudget.android.domain.model.ScoreSante
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.model.UniteIndicateur
import kotlin.math.roundToInt

/**
 * Moteur de diagnostic : transforme la situation brute en indicateurs comparables,
 * en score de santé financière et en alertes hiérarchisées.
 */
object MoteurDiagnostic {

    // Seuils de référence, exprimés en fraction du revenu.
    private const val SEUIL_LOGEMENT_CIBLE = 0.33
    private const val SEUIL_LOGEMENT_CRITIQUE = 0.45
    private const val SEUIL_ENDETTEMENT_CIBLE = 0.35
    private const val SEUIL_ENDETTEMENT_CRITIQUE = 0.50
    private const val SEUIL_CHARGES_CIBLE = 0.55
    private const val SEUIL_CHARGES_CRITIQUE = 0.80

    fun indicateurs(ctx: ContexteFinancier, allocation: Allocation): List<Indicateur> {
        val t = ctx.textes
        val loc = t.locale
        val devise = ctx.ville.devise
        val liste = mutableListOf<Indicateur>()

        // --- Logement -------------------------------------------------------
        val logement = ctx.tauxEffortLogement
        liste += Indicateur(
            cle = CleIndicateur.TAUX_EFFORT_LOGEMENT,
            valeur = logement,
            cible = SEUIL_LOGEMENT_CIBLE,
            unite = UniteIndicateur.POURCENTAGE,
            niveau = niveauDecroissant(logement, 0.25, SEUIL_LOGEMENT_CIBLE, SEUIL_LOGEMENT_CRITIQUE),
            score = scoreDecroissant(logement, 0.20, 0.60),
            plusBasEstMieux = true,
            interpretation = when {
                logement <= 0.0 -> t.t(Cle.IND_LOGEMENT_AUCUN)
                logement > SEUIL_LOGEMENT_CRITIQUE ->
                    t.t(Cle.IND_LOGEMENT_CRITIQUE, Formats.pourcentage(logement, 0, loc))
                logement > SEUIL_LOGEMENT_CIBLE -> t.t(
                    Cle.IND_LOGEMENT_ALERTE,
                    Formats.pourcentage(logement, 0, loc),
                    Formats.montant(ctx.revenuReference * 0.01, devise, locale = loc),
                )
                else -> t.t(Cle.IND_LOGEMENT_SAIN, Formats.pourcentage(logement, 0, loc))
            },
        )

        // --- Endettement ----------------------------------------------------
        val endettement = ctx.tauxEndettement
        liste += Indicateur(
            cle = CleIndicateur.TAUX_ENDETTEMENT,
            valeur = endettement,
            cible = SEUIL_ENDETTEMENT_CIBLE,
            unite = UniteIndicateur.POURCENTAGE,
            niveau = niveauDecroissant(endettement, 0.15, SEUIL_ENDETTEMENT_CIBLE, SEUIL_ENDETTEMENT_CRITIQUE),
            score = scoreDecroissant(endettement, 0.0, 0.55),
            plusBasEstMieux = true,
            interpretation = when {
                endettement <= 0.0 -> t.t(Cle.IND_ENDETTEMENT_AUCUN)
                endettement > SEUIL_ENDETTEMENT_CRITIQUE ->
                    t.t(Cle.IND_ENDETTEMENT_CRITIQUE, Formats.pourcentage(endettement, 0, loc))
                endettement > SEUIL_ENDETTEMENT_CIBLE ->
                    t.t(Cle.IND_ENDETTEMENT_ALERTE, Formats.pourcentage(endettement, 0, loc))
                else -> t.t(Cle.IND_ENDETTEMENT_SAIN, Formats.pourcentage(endettement, 0, loc))
            },
        )

        // --- Poids des charges fixes ---------------------------------------
        val charges = ctx.poidsChargesFixes
        liste += Indicateur(
            cle = CleIndicateur.POIDS_CHARGES_FIXES,
            valeur = charges,
            cible = SEUIL_CHARGES_CIBLE,
            unite = UniteIndicateur.POURCENTAGE,
            niveau = niveauDecroissant(charges, 0.45, SEUIL_CHARGES_CIBLE, SEUIL_CHARGES_CRITIQUE),
            score = scoreDecroissant(charges, 0.35, 0.90),
            plusBasEstMieux = true,
            interpretation = t.t(
                Cle.IND_CHARGES_BASE,
                Formats.pourcentage(charges, 0, loc),
                if (charges > SEUIL_CHARGES_CIBLE) {
                    t.t(Cle.IND_CHARGES_RIGIDE)
                } else {
                    t.t(Cle.IND_CHARGES_SOUPLE)
                },
            ),
        )

        // --- Taux d'épargne -------------------------------------------------
        val epargne = allocation.tauxEpargneAlloue
        val cibleEpargne = allocation.tauxEpargneCible
        liste += Indicateur(
            cle = CleIndicateur.TAUX_EPARGNE,
            valeur = epargne,
            cible = cibleEpargne,
            unite = UniteIndicateur.POURCENTAGE,
            // En déficit la cible tombe à zéro : ne rien épargner n'y est pas
            // pour autant « correct ».
            niveau = if (allocation.enDeficit) {
                NiveauIndicateur.CRITIQUE
            } else {
                niveauCroissant(epargne, cibleEpargne)
            },
            score = if (cibleEpargne <= 0.0) 0.0 else (epargne / cibleEpargne).coerceIn(0.0, 1.0),
            plusBasEstMieux = false,
            interpretation = when {
                cibleEpargne <= 0.0 -> t.t(Cle.IND_EPARGNE_AUCUNE_ATTENDUE)
                epargne >= cibleEpargne -> t.t(
                    Cle.IND_EPARGNE_AU_NIVEAU,
                    Formats.pourcentage(epargne, 0, loc),
                    Formats.pourcentage(cibleEpargne, 0, loc),
                )
                else -> t.t(
                    Cle.IND_EPARGNE_SOUS_CIBLE,
                    Formats.pourcentage(epargne, 0, loc),
                    Formats.pourcentage(cibleEpargne, 0, loc),
                    Formats.montant(
                        (cibleEpargne - epargne) * ctx.revenuReference * 12,
                        devise,
                        locale = loc,
                    ),
                )
            },
        )

        // --- Autonomie ------------------------------------------------------
        val fu = allocation.fondsUrgence
        liste += Indicateur(
            cle = CleIndicateur.AUTONOMIE,
            valeur = fu.moisCouverts,
            cible = fu.moisCible,
            unite = UniteIndicateur.MOIS,
            niveau = when {
                fu.moisCouverts >= fu.moisCible -> NiveauIndicateur.EXCELLENT
                fu.moisCouverts >= fu.moisCible * 0.6 -> NiveauIndicateur.CORRECT
                fu.moisCouverts >= 1.0 -> NiveauIndicateur.ALERTE
                else -> NiveauIndicateur.CRITIQUE
            },
            score = if (fu.moisCible <= 0) 1.0 else (fu.moisCouverts / fu.moisCible).coerceIn(0.0, 1.0),
            plusBasEstMieux = false,
            interpretation = when {
                fu.moisCouverts < 1.0 ->
                    t.t(Cle.IND_AUTONOMIE_CRITIQUE, t.moisTexte(fu.moisCouverts))
                fu.moisCouverts < fu.moisCible -> t.t(
                    Cle.IND_AUTONOMIE_PARTIELLE,
                    t.moisTexte(fu.moisCouverts),
                    t.moisTexte(fu.moisCible),
                    Formats.montant(fu.cible, devise, locale = loc),
                )
                else -> t.t(Cle.IND_AUTONOMIE_COMPLETE, t.moisTexte(fu.moisCouverts))
            },
        )

        // --- Reste à vivre par unité de consommation ------------------------
        val resteParUC = if (ctx.uc > 0) ctx.margeManoeuvre / ctx.uc else ctx.margeManoeuvre
        val resteMedian = resteAVivreMedian(ctx)
        liste += Indicateur(
            cle = CleIndicateur.RESTE_A_VIVRE,
            valeur = resteParUC,
            cible = resteMedian,
            unite = UniteIndicateur.MONNAIE,
            niveau = when {
                resteParUC <= 0 -> NiveauIndicateur.CRITIQUE
                resteParUC < resteMedian * 0.5 -> NiveauIndicateur.ALERTE
                resteParUC < resteMedian * 1.2 -> NiveauIndicateur.CORRECT
                else -> NiveauIndicateur.EXCELLENT
            },
            score = (resteParUC / (resteMedian * 1.5)).coerceIn(0.0, 1.0),
            plusBasEstMieux = false,
            interpretation = t.t(
                Cle.IND_RESTE_A_VIVRE,
                Formats.montant(resteParUC, devise, locale = loc),
                t.nomVille(ctx.ville),
                Formats.montant(resteMedian, devise, locale = loc),
            ),
        )

        // --- Résilience à l'inflation ---------------------------------------
        // Le socle vital est indexé, pas le salaire : la marge se dissout à mesure
        // que les prix montent. Cet indicateur mesure combien de points on encaisse.
        val resilience = if (ctx.socle.total <= 0.0) 1.0
        else (ctx.margeManoeuvre / ctx.socle.total).coerceAtLeast(-1.0)
        val cibleResilience = ((ctx.inflation * 2.0) / 100.0).coerceAtLeast(0.05)
        liste += Indicateur(
            cle = CleIndicateur.RESILIENCE_INFLATION,
            valeur = resilience,
            cible = cibleResilience,
            unite = UniteIndicateur.POURCENTAGE,
            niveau = when {
                resilience <= 0.0 -> NiveauIndicateur.CRITIQUE
                resilience < cibleResilience * 0.6 -> NiveauIndicateur.ALERTE
                resilience < cibleResilience * 1.5 -> NiveauIndicateur.CORRECT
                else -> NiveauIndicateur.EXCELLENT
            },
            score = (resilience / (cibleResilience * 2.0)).coerceIn(0.0, 1.0),
            plusBasEstMieux = false,
            interpretation = if (resilience <= 0.0) {
                t.t(Cle.IND_RESILIENCE_TENDUE)
            } else {
                val moisAvantBascule =
                    ((resilience / (ctx.inflation / 100.0).coerceAtLeast(0.001)) * 12).roundToInt()
                t.t(
                    Cle.IND_RESILIENCE_MARGE,
                    Formats.pourcentage(resilience, 1, loc),
                    Formats.points(ctx.inflation, locale = loc),
                    t.dureeTexte(moisAvantBascule),
                )
            },
        )

        // --- Patrimoine relatif ---------------------------------------------
        val ratioPatrimoine =
            if (ctx.revenuAnnuel <= 0.0) 0.0 else ctx.patrimoineNet / ctx.revenuAnnuel
        // Repère classique : à 40 ans, viser environ 4 années de revenu de patrimoine net.
        val ciblePatrimoine = (ctx.profil.age / 10.0 - 2.0).coerceAtLeast(0.3)
        liste += Indicateur(
            cle = CleIndicateur.PATRIMOINE_RELATIF,
            valeur = ratioPatrimoine,
            cible = ciblePatrimoine,
            unite = UniteIndicateur.ANNEES,
            niveau = when {
                ratioPatrimoine < 0 -> NiveauIndicateur.CRITIQUE
                ratioPatrimoine < ciblePatrimoine * 0.4 -> NiveauIndicateur.ALERTE
                ratioPatrimoine < ciblePatrimoine -> NiveauIndicateur.CORRECT
                else -> NiveauIndicateur.EXCELLENT
            },
            score = (ratioPatrimoine / ciblePatrimoine.coerceAtLeast(0.1)).coerceIn(0.0, 1.0),
            plusBasEstMieux = false,
            interpretation = if (ratioPatrimoine < 0) {
                t.t(Cle.IND_PATRIMOINE_NEGATIF)
            } else {
                t.t(
                    Cle.IND_PATRIMOINE_REPERE,
                    t.t(Cle.ANNEES_UNITE, Formats.decimal(ratioPatrimoine, 1, loc)),
                    ctx.profil.age,
                    t.t(Cle.ANNEES_UNITE, Formats.decimal(ciblePatrimoine, 1, loc)),
                )
            },
        )

        return liste
    }

    // -----------------------------------------------------------------------
    // Score de santé financière
    // -----------------------------------------------------------------------

    fun score(indicateurs: List<Indicateur>, ctx: ContexteFinancier): ScoreSante {
        val t = ctx.textes
        fun s(cle: CleIndicateur): Double = indicateurs.firstOrNull { it.cle == cle }?.score ?: 0.0

        val piliers = listOf(
            pilier(t, Cle.PILIER_LIQUIDITE, s(CleIndicateur.AUTONOMIE), 0.22, Cle.PILIER_LIQUIDITE_NOTE),
            pilier(t, Cle.PILIER_EPARGNE, s(CleIndicateur.TAUX_EPARGNE), 0.20, Cle.PILIER_EPARGNE_NOTE),
            pilier(t, Cle.PILIER_ENDETTEMENT, s(CleIndicateur.TAUX_ENDETTEMENT), 0.18, Cle.PILIER_ENDETTEMENT_NOTE),
            pilier(t, Cle.PILIER_LOGEMENT, s(CleIndicateur.TAUX_EFFORT_LOGEMENT), 0.15, Cle.PILIER_LOGEMENT_NOTE),
            pilier(t, Cle.PILIER_RESILIENCE, s(CleIndicateur.RESILIENCE_INFLATION), 0.13, Cle.PILIER_RESILIENCE_NOTE),
            pilier(t, Cle.PILIER_PATRIMOINE, s(CleIndicateur.PATRIMOINE_RELATIF), 0.12, Cle.PILIER_PATRIMOINE_NOTE),
        )

        val global = piliers.sumOf { it.score * it.poids }.roundToInt().coerceIn(0, 100)
        val mention = t.t(
            when {
                global >= 85 -> Cle.MENTION_EXCELLENTE
                global >= 70 -> Cle.MENTION_SOLIDE
                global >= 55 -> Cle.MENTION_CORRECTE
                global >= 40 -> Cle.MENTION_FRAGILE
                global >= 25 -> Cle.MENTION_TENDUE
                else -> Cle.MENTION_CRITIQUE
            },
        )

        val plusFaible = piliers.minByOrNull { it.score }
        val plusFort = piliers.maxByOrNull { it.score }
        val resume = t.t(
            Cle.SCORE_RESUME,
            plusFort?.nom?.lowercase(t.locale).orEmpty(),
            plusFaible?.nom?.lowercase(t.locale).orEmpty(),
        )

        return ScoreSante(global, piliers, mention, resume)
    }

    private fun pilier(t: Textes, nom: Cle, score: Double, poids: Double, note: Cle) =
        PilierScore(t.t(nom), (score * 100).roundToInt().coerceIn(0, 100), poids, t.t(note))

    // -----------------------------------------------------------------------
    // Alertes
    // -----------------------------------------------------------------------

    fun alertes(
        ctx: ContexteFinancier,
        allocation: Allocation,
        comparaison: ComparaisonLocale,
    ): List<Alerte> {
        val t = ctx.textes
        val loc = t.locale
        val devise = ctx.ville.devise
        val alertes = mutableListOf<Alerte>()

        if (ctx.margeManoeuvre < 0) {
            alertes += Alerte(
                GraviteAlerte.CRITIQUE,
                t.t(Cle.ALERTE_DEFICIT_TITRE),
                t.t(Cle.ALERTE_DEFICIT_MSG, Formats.montant(-ctx.margeManoeuvre, devise, locale = loc)),
                impactMensuel = -ctx.margeManoeuvre,
            )
        }

        val decouvert = ctx.dettes.filter {
            it.type == TypeDette.DECOUVERT || it.type == TypeDette.RENOUVELABLE
        }
        if (decouvert.isNotEmpty()) {
            val cout = decouvert.sumOf { it.interetsMensuels }
            alertes += Alerte(
                GraviteAlerte.CRITIQUE,
                t.t(Cle.ALERTE_REVOLVING_TITRE),
                t.t(
                    Cle.ALERTE_REVOLVING_MSG,
                    Formats.montant(cout, devise, locale = loc),
                    Formats.montant(cout * 12, devise, locale = loc),
                ),
                impactMensuel = cout,
            )
        }

        if (allocation.fondsUrgence.moisCouverts < 1.0 && ctx.margeManoeuvre >= 0) {
            alertes += Alerte(
                GraviteAlerte.CRITIQUE,
                t.t(Cle.ALERTE_SANS_MATELAS_TITRE),
                t.t(Cle.ALERTE_SANS_MATELAS_MSG, t.moisTexte(allocation.fondsUrgence.moisCouverts)),
                impactMensuel = allocation.fondsUrgence.effortMensuel,
            )
        }

        if (ctx.tauxEffortLogement > SEUIL_LOGEMENT_CRITIQUE) {
            val exces = (ctx.tauxEffortLogement - SEUIL_LOGEMENT_CIBLE) * ctx.revenuReference
            alertes += Alerte(
                GraviteAlerte.IMPORTANTE,
                t.t(Cle.ALERTE_LOGEMENT_TITRE),
                t.t(
                    Cle.ALERTE_LOGEMENT_MSG,
                    Formats.montant(exces, devise, locale = loc),
                    Formats.montant(exces * 60, devise, locale = loc),
                ),
                impactMensuel = exces,
            )
        }

        if (ctx.tauxEndettement > SEUIL_ENDETTEMENT_CIBLE) {
            alertes += Alerte(
                GraviteAlerte.IMPORTANTE,
                t.t(Cle.ALERTE_ENDETTEMENT_TITRE),
                t.t(Cle.ALERTE_ENDETTEMENT_MSG, Formats.pourcentage(ctx.tauxEndettement, 0, loc)),
                impactMensuel = null,
            )
        }

        ctx.detteToxique?.let { dette ->
            alertes += Alerte(
                GraviteAlerte.IMPORTANTE,
                t.t(Cle.ALERTE_DETTE_CHERE_TITRE, dette.libelle),
                t.t(
                    Cle.ALERTE_DETTE_CHERE_MSG,
                    Formats.points(dette.tauxAnnuel, locale = loc),
                    Formats.montant(dette.interetsMensuels, devise, locale = loc),
                ),
                impactMensuel = dette.interetsMensuels,
            )
        }

        // Le seuil est une part du revenu : sans revenu, il se reduirait a
        // « des abonnements existent », et le message afficherait une part
        // infinie. Un revenu nul releve d'une autre alerte, deja emise.
        if (ctx.revenuReference > 0.0 && ctx.chargesConfort > ctx.revenuReference * 0.12) {
            alertes += Alerte(
                GraviteAlerte.VIGILANCE,
                t.t(Cle.ALERTE_ABONNEMENTS_TITRE),
                t.t(
                    Cle.ALERTE_ABONNEMENTS_MSG,
                    Formats.montant(ctx.chargesConfort, devise, locale = loc),
                    Formats.pourcentage(ctx.chargesConfort / ctx.revenuReference, 0, loc),
                ),
                impactMensuel = ctx.chargesConfort,
            )
        }

        if (ctx.inflation > 4.0) {
            val cout = ctx.socle.total * (ctx.inflation / 100.0)
            alertes += Alerte(
                GraviteAlerte.VIGILANCE,
                t.t(Cle.ALERTE_INFLATION_TITRE, t.nomVille(ctx.ville)),
                t.t(
                    Cle.ALERTE_INFLATION_MSG,
                    Formats.points(ctx.inflation, locale = loc),
                    Formats.montant(cout, devise, locale = loc),
                ),
                impactMensuel = cout / 12.0,
            )
        }

        if (ctx.doublonLogementPossible) {
            alertes += Alerte(
                GraviteAlerte.VIGILANCE,
                t.t(Cle.ALERTE_DOUBLON_TITRE),
                t.t(Cle.ALERTE_DOUBLON_MSG),
            )
        }

        if (ctx.profil.revenusVariables > ctx.profil.revenuNetMensuel * 0.35) {
            alertes += Alerte(
                GraviteAlerte.VIGILANCE,
                t.t(Cle.ALERTE_REVENUS_VARIABLES_TITRE),
                t.t(
                    Cle.ALERTE_REVENUS_VARIABLES_MSG,
                    Formats.pourcentage(ctx.profil.stabiliteRevenu.coefficientPrudence, 0, loc),
                ),
            )
        }

        // Signaux positifs : ils comptent autant que les alarmes pour tenir dans la durée.
        if (allocation.fondsUrgence.complet) {
            alertes += Alerte(
                GraviteAlerte.POSITIVE,
                t.t(Cle.ALERTE_FONDS_COMPLET_TITRE),
                t.t(Cle.ALERTE_FONDS_COMPLET_MSG, t.moisTexte(allocation.fondsUrgence.moisCouverts)),
            )
        }
        if (allocation.tauxEpargneAlloue >= allocation.tauxEpargneCible && allocation.tauxEpargneCible > 0) {
            alertes += Alerte(
                GraviteAlerte.POSITIVE,
                t.t(Cle.ALERTE_EPARGNE_CIBLE_TITRE),
                t.t(
                    Cle.ALERTE_EPARGNE_CIBLE_MSG,
                    Formats.pourcentage(allocation.tauxEpargneAlloue, 0, loc),
                    Formats.montant(
                        allocation.montantEpargne + allocation.montantInvestissement,
                        devise,
                        locale = loc,
                    ),
                ),
            )
        }
        if (comparaison.positionResteAVivre > 1.3 && ctx.margeManoeuvre > 0) {
            alertes += Alerte(
                GraviteAlerte.POSITIVE,
                t.t(Cle.ALERTE_NIVEAU_VIE_TITRE, t.nomVille(ctx.ville)),
                t.t(
                    Cle.ALERTE_NIVEAU_VIE_MSG,
                    Formats.pourcentage(comparaison.positionResteAVivre - 1.0, 0, loc),
                ),
            )
        }

        val ordre = mapOf(
            GraviteAlerte.CRITIQUE to 0,
            GraviteAlerte.IMPORTANTE to 1,
            GraviteAlerte.VIGILANCE to 2,
            GraviteAlerte.POSITIVE to 3,
        )
        return alertes.sortedBy { ordre[it.gravite] ?: 9 }
    }

    // -----------------------------------------------------------------------
    // Comparaison au niveau de vie local
    // -----------------------------------------------------------------------

    fun comparaison(ctx: ContexteFinancier): ComparaisonLocale {
        val t = ctx.textes
        val uc = ctx.uc.coerceAtLeast(0.1)
        val revenuParUC = ctx.revenuReference / uc
        val loyerParUC = (ctx.profil.loyer + ctx.profil.chargesLogement) / uc
        val resteParUC = ctx.margeManoeuvre / uc
        val resteMedian = resteAVivreMedian(ctx)

        val ratioRevenu =
            if (ctx.ville.revenuMedianParUC > 0) revenuParUC / ctx.ville.revenuMedianParUC else 1.0
        val ratioLoyer =
            if (ctx.ville.loyerMedianParUC > 0) loyerParUC / ctx.ville.loyerMedianParUC else 1.0

        val surRevenu = t.t(
            when {
                ratioRevenu >= 1.6 -> Cle.COMPARAISON_REVENU_BIEN_SUPERIEUR
                ratioRevenu >= 1.1 -> Cle.COMPARAISON_REVENU_SUPERIEUR
                ratioRevenu >= 0.9 -> Cle.COMPARAISON_REVENU_MEDIAN
                else -> Cle.COMPARAISON_REVENU_INFERIEUR
            },
            t.nomVille(ctx.ville),
        )
        val surLoyer = t.t(
            when {
                ratioLoyer >= 1.35 -> Cle.COMPARAISON_LOYER_CHER
                ratioLoyer <= 0.75 -> Cle.COMPARAISON_LOYER_BON_MARCHE
                else -> Cle.COMPARAISON_LOYER_ALIGNE
            },
        )

        return ComparaisonLocale(
            ville = ctx.ville,
            revenuParUC = revenuParUC,
            revenuMedianParUC = ctx.ville.revenuMedianParUC,
            loyerParUC = loyerParUC,
            loyerMedianParUC = ctx.ville.loyerMedianParUC,
            resteAVivreParUC = resteParUC,
            resteAVivreMedianParUC = resteMedian,
            commentaire = surRevenu + surLoyer,
        )
    }

    // -----------------------------------------------------------------------
    // Outils
    // -----------------------------------------------------------------------

    /** Ce qu'il reste à un ménage médian de la ville une fois logé et nourri. */
    private fun resteAVivreMedian(ctx: ContexteFinancier): Double =
        (ctx.ville.revenuMedianParUC - ctx.ville.loyerMedianParUC - ctx.ville.panierVitalParUC)
            .coerceAtLeast(1.0)

    private fun niveauDecroissant(
        valeur: Double,
        excellent: Double,
        correct: Double,
        critique: Double,
    ): NiveauIndicateur = when {
        valeur <= excellent -> NiveauIndicateur.EXCELLENT
        valeur <= correct -> NiveauIndicateur.CORRECT
        valeur <= critique -> NiveauIndicateur.ALERTE
        else -> NiveauIndicateur.CRITIQUE
    }

    private fun niveauCroissant(valeur: Double, cible: Double): NiveauIndicateur = when {
        cible <= 0.0 -> NiveauIndicateur.CORRECT
        valeur >= cible * 1.2 -> NiveauIndicateur.EXCELLENT
        valeur >= cible -> NiveauIndicateur.CORRECT
        valeur >= cible * 0.5 -> NiveauIndicateur.ALERTE
        else -> NiveauIndicateur.CRITIQUE
    }

    /** Score linéaire entre une valeur idéale et une valeur rédhibitoire. */
    private fun scoreDecroissant(valeur: Double, ideal: Double, pire: Double): Double =
        if (pire <= ideal) 1.0 else ((pire - valeur) / (pire - ideal)).coerceIn(0.0, 1.0)
}
