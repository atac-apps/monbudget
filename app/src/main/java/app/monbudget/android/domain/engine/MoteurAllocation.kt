package app.monbudget.android.domain.engine

import app.monbudget.android.core.Formats
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.dureeAnnees
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.Allocation
import app.monbudget.android.domain.model.Enveloppe
import app.monbudget.android.domain.model.FondsUrgence
import app.monbudget.android.domain.model.LigneDetail
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.SituationPro
import app.monbudget.android.domain.model.TypeEnveloppe
import kotlin.math.ceil

/**
 * Moteur d'allocation : répartit chaque unité de revenu entre les cinq enveloppes.
 *
 * Le principe directeur est une cascade de priorités. Le socle vital est prélevé en
 * premier parce qu'il n'est pas négociable ; vient ensuite le coussin d'imprévus, qui
 * est ce qui empêche un accident de se transformer en dette ; puis l'épargne longue,
 * dont le montant dépend de la phase financière et du niveau de vie local ; la dépense
 * libre n'est jamais un objectif, c'est ce qui reste une fois la sécurité assurée.
 */
object MoteurAllocation {

    /** Fraction maximale du revenu qu'on accepte de laisser en dépense libre, par phase. */
    private val PLAFOND_LIBRE = mapOf(
        PhaseFinanciere.REDRESSEMENT to 0.04,
        PhaseFinanciere.STABILISATION to 0.10,
        PhaseFinanciere.SECURISATION to 0.18,
        PhaseFinanciere.CONSTRUCTION to 0.26,
        PhaseFinanciere.OPTIMISATION to 0.32,
        PhaseFinanciere.LIBERTE to 0.42,
    )

    private const val JOURS_PAR_MOIS = 30.44

    fun calculer(ctx: ContexteFinancier): Allocation {
        val devise = ctx.ville.devise
        val revenu = ctx.revenuReference
        val marge = ctx.margeManoeuvre

        val moisCible = moisUrgenceCible(ctx)
        val cibleUrgence = ctx.socle.total * moisCible
        val moisCouverts = ctx.autonomieMois
        val deficitUrgence = (cibleUrgence - ctx.profil.epargneDisponible).coerceAtLeast(0.0)

        val phase = determinerPhase(ctx, moisCouverts, moisCible)

        val enveloppeSocle = Enveloppe(
            type = TypeEnveloppe.INTOUCHABLE,
            montant = ctx.socle.total,
            partRevenu = part(ctx.socle.total, revenu),
            justification = justificationSocle(ctx),
            details = ctx.socle.lignes(ctx.textes),
        )

        // --- Cas de découvert structurel : la cascade ne peut pas démarrer. -----------
        if (marge <= 0.0) {
            val trou = -marge
            return Allocation(
                revenuReference = revenu,
                revenuOptimiste = ctx.revenuOptimiste,
                socle = ctx.socle,
                margeManoeuvre = marge,
                phase = PhaseFinanciere.REDRESSEMENT,
                enveloppes = listOf(
                    enveloppeSocle,
                    Enveloppe(
                        type = TypeEnveloppe.DECOUVERT,
                        montant = trou,
                        partRevenu = part(trou, revenu),
                        justification = ctx.textes.t(
                            Cle.DECOUVERT_JUSTIFICATION,
                            Formats.montant(trou, devise),
                            Formats.montant(trou * 12, devise),
                        ),
                        details = listOf(
                            LigneDetail(ctx.textes.t(Cle.LIGNE_REVENU_REFERENCE), revenu),
                            LigneDetail(ctx.textes.t(Cle.LIGNE_SOCLE_VITAL), ctx.socle.total),
                        ),
                    ),
                ),
                fondsUrgence = FondsUrgence(
                    actuel = ctx.profil.epargneDisponible,
                    cible = cibleUrgence,
                    moisCouverts = moisCouverts,
                    moisCible = moisCible,
                    effortMensuel = 0.0,
                    moisPourAtteindre = null,
                ),
                tauxEpargneCible = 0.0,
                tauxEpargneAlloue = 0.0,
                disponibleQuotidien = 0.0,
                depenseLibreParJour = 0.0,
                depenseLibreParUC = 0.0,
            )
        }

        // --- 1. Imprévus : lissage des aléas + reconstitution du fonds d'urgence ------
        val provisionAleas = ctx.socle.totalHorsDettes * tauxAleas(ctx)
        val (horizonReconstitution, partMaxUrgence) = when (phase) {
            PhaseFinanciere.STABILISATION -> 6.0 to 0.80
            PhaseFinanciere.SECURISATION -> 15.0 to 0.55
            else -> 24.0 to 0.30
        }
        val reconstitution = if (deficitUrgence <= 0.0) 0.0 else minOf(
            deficitUrgence / horizonReconstitution,
            marge * partMaxUrgence,
        )
        val imprevus = (provisionAleas + reconstitution).coerceAtMost(marge)
        val resteApresImprevus = (marge - imprevus).coerceAtLeast(0.0)

        // --- 2. Arbitrage épargne longue / dépense libre -----------------------------
        val tauxEpargneCible = tauxEpargneCible(ctx, phase)
        val plafondLibre = maxOf(
            revenu * (PLAFOND_LIBRE[phase] ?: 0.20),
            ctx.chargesConfort,
        )
        val libreSouhaite = resteApresImprevus.coerceAtMost(plafondLibre)
        val cibleEpargneLongue = (revenu * tauxEpargneCible - imprevus).coerceAtLeast(0.0)
        val epargneLongue = (resteApresImprevus - libreSouhaite)
            .coerceAtLeast(minOf(resteApresImprevus, cibleEpargneLongue))
        val libre = (resteApresImprevus - epargneLongue).coerceAtLeast(0.0)
        val disponibleQuotidien = (libre - ctx.chargesConfort).coerceAtLeast(0.0)

        // --- 3. Répartition sécurisé / investi ---------------------------------------
        val partInvestie = partInvestieEffective(ctx, phase)
        val investissement = epargneLongue * partInvestie
        val epargne = epargneLongue - investissement

        val effortUrgenceTotal = reconstitution + epargne
        val moisPourAtteindre = when {
            deficitUrgence <= 0.0 -> 0
            effortUrgenceTotal <= 0.0 -> null
            else -> ceil(deficitUrgence / effortUrgenceTotal).toInt()
        }

        val enveloppes = buildList {
            add(enveloppeSocle)
            add(
                Enveloppe(
                    type = TypeEnveloppe.IMPREVUS,
                    montant = imprevus,
                    partRevenu = part(imprevus, revenu),
                    justification = justificationImprevus(ctx, provisionAleas, reconstitution, moisCible),
                    details = buildList {
                        if (provisionAleas > 0) {
                            add(LigneDetail(ctx.textes.t(Cle.LIGNE_PROVISION_ALEAS), provisionAleas))
                        }
                        if (reconstitution > 0) {
                            add(LigneDetail(ctx.textes.t(Cle.LIGNE_RECONSTITUTION), reconstitution))
                        }
                        if (ctx.chargesLissees > 0) {
                            add(LigneDetail(ctx.textes.t(Cle.LIGNE_CHARGES_LISSEES), ctx.chargesLissees))
                        }
                    },
                ),
            )
            add(
                Enveloppe(
                    type = TypeEnveloppe.EPARGNE,
                    montant = epargne,
                    partRevenu = part(epargne, revenu),
                    justification = justificationEpargne(ctx, phase, epargne),
                ),
            )
            add(
                Enveloppe(
                    type = TypeEnveloppe.INVESTISSEMENT,
                    montant = investissement,
                    partRevenu = part(investissement, revenu),
                    justification = justificationInvestissement(ctx, phase, partInvestie),
                ),
            )
            add(
                Enveloppe(
                    type = TypeEnveloppe.LIBRE,
                    montant = libre,
                    partRevenu = part(libre, revenu),
                    justification = justificationLibre(ctx, libre),
                    details = buildList {
                        if (ctx.chargesConfort > 0) {
                            add(
                                LigneDetail(
                                    ctx.textes.t(Cle.LIGNE_ABONNEMENTS_ENGAGES),
                                    ctx.chargesConfort,
                                ),
                            )
                            add(
                                LigneDetail(
                                    ctx.textes.t(Cle.LIGNE_DISPONIBLE_QUOTIDIEN),
                                    disponibleQuotidien,
                                ),
                            )
                        }
                    },
                ),
            )
        }

        val tauxAlloue = part(imprevus + epargne + investissement, revenu)

        return Allocation(
            revenuReference = revenu,
            revenuOptimiste = ctx.revenuOptimiste,
            socle = ctx.socle,
            margeManoeuvre = marge,
            enveloppes = enveloppes,
            phase = phase,
            fondsUrgence = FondsUrgence(
                actuel = ctx.profil.epargneDisponible,
                cible = cibleUrgence,
                moisCouverts = moisCouverts,
                moisCible = moisCible,
                effortMensuel = effortUrgenceTotal,
                moisPourAtteindre = moisPourAtteindre,
            ),
            tauxEpargneCible = tauxEpargneCible,
            tauxEpargneAlloue = tauxAlloue,
            disponibleQuotidien = disponibleQuotidien,
            depenseLibreParJour = disponibleQuotidien / JOURS_PAR_MOIS,
            depenseLibreParUC = if (ctx.uc > 0) libre / ctx.uc else libre,
        )
    }

    // -----------------------------------------------------------------------
    // Règles
    // -----------------------------------------------------------------------

    /**
     * Taille du matelas de sécurité. Elle part de la stabilité des revenus puis
     * s'ajuste aux facteurs qui augmentent la probabilité d'un choc : propriété,
     * enfants à charge, absence d'employeur.
     */
    internal fun moisUrgenceCible(ctx: ContexteFinancier): Double {
        val p = ctx.profil
        var mois = p.stabiliteRevenu.moisUrgenceCible
        if (p.statutLogement.provisionTravaux) mois += 1.0
        mois += 0.5 * p.nbEnfants
        if (p.situation == SituationPro.INDEPENDANT ||
            p.situation == SituationPro.ENTREPRENEUR ||
            p.situation == SituationPro.SANS_EMPLOI
        ) {
            mois += 1.0
        }
        // Un foyer à deux revenus mutualise le risque de perte d'emploi.
        if (p.nbAdultes >= 2) mois -= 0.5
        return mois.coerceIn(2.0, 12.0)
    }

    /** Part du socle vital provisionnée chaque mois pour les aléas non budgétés. */
    internal fun tauxAleas(ctx: ContexteFinancier): Double {
        val p = ctx.profil
        var taux = 0.040
        if (p.statutLogement.provisionTravaux) taux += 0.020
        taux += 0.010 * p.nbEnfants
        if (p.stabiliteRevenu.coefficientPrudence <= 0.70) taux += 0.015
        if (ctx.ville.inflationAnnuelle > 4.0) taux += 0.010
        return taux.coerceAtMost(0.12)
    }

    internal fun determinerPhase(
        ctx: ContexteFinancier,
        moisCouverts: Double,
        moisCible: Double,
    ): PhaseFinanciere {
        val depensesAnnuelles = ctx.socle.totalHorsDettes * 12.0
        return when {
            ctx.margeManoeuvre <= 0.0 -> PhaseFinanciere.REDRESSEMENT
            ctx.tauxEndettement > 0.45 -> PhaseFinanciere.REDRESSEMENT
            moisCouverts < 1.0 -> PhaseFinanciere.STABILISATION
            moisCouverts < moisCible -> PhaseFinanciere.SECURISATION
            // Règle des 4 % : un patrimoine de 25 années de dépenses est autoportant.
            depensesAnnuelles > 0 && ctx.patrimoineNet >= 25.0 * depensesAnnuelles -> PhaseFinanciere.LIBERTE
            ctx.profil.patrimoineInvesti >= 3.0 * ctx.revenuAnnuel -> PhaseFinanciere.OPTIMISATION
            else -> PhaseFinanciere.CONSTRUCTION
        }
    }

    /**
     * Taux d'épargne visé. Il n'a de sens que relativement au niveau de vie local :
     * exiger 20 % de quelqu'un qui gagne sous la médiane de sa ville est absurde,
     * se contenter de 20 % de quelqu'un qui gagne le triple l'est tout autant.
     */
    internal fun tauxEpargneCible(ctx: ContexteFinancier, phase: PhaseFinanciere): Double {
        if (phase == PhaseFinanciere.REDRESSEMENT) return 0.0

        val revenuParUC = if (ctx.uc > 0) ctx.revenuReference / ctx.uc else ctx.revenuReference
        val ratioLocal =
            if (ctx.ville.revenuMedianParUC > 0) revenuParUC / ctx.ville.revenuMedianParUC else 1.0

        val base = when {
            ratioLocal < 0.75 -> 0.08
            ratioLocal < 1.00 -> 0.14
            ratioLocal < 1.50 -> 0.20
            ratioLocal < 2.50 -> 0.28
            else -> 0.36
        }

        // Rattrapage : plus on démarre tard, plus l'effort mensuel doit être soutenu.
        val rattrapageAge = (0.005 * (ctx.profil.age - 30)).coerceIn(0.0, 0.10)

        val ajustementPhase = when (phase) {
            PhaseFinanciere.STABILISATION -> 0.04
            PhaseFinanciere.SECURISATION -> 0.02
            PhaseFinanciere.LIBERTE -> -0.10
            else -> 0.0
        }

        return (base + rattrapageAge + ajustementPhase).coerceIn(0.0, 0.50)
    }

    /**
     * Part de l'épargne longue orientée vers des supports risqués. On part de
     * l'appétence déclarée, puis on la bride par l'horizon de placement, la phase
     * financière et la présence d'une dette chère — rembourser à 12 % est un
     * placement garanti à 12 %, aucun marché ne le bat sans risque.
     */
    internal fun partInvestieEffective(ctx: ContexteFinancier, phase: PhaseFinanciere): Double {
        val horizon = ctx.profil.horizonInvestissementAnnees
        val facteurHorizon = when {
            horizon < 3 -> 0.10
            horizon < 5 -> 0.35
            horizon < 8 -> 0.65
            horizon < 15 -> 0.88
            else -> 1.0
        }
        val facteurPhase = when (phase) {
            PhaseFinanciere.REDRESSEMENT -> 0.0
            PhaseFinanciere.STABILISATION -> 0.0
            PhaseFinanciere.SECURISATION -> 0.30
            PhaseFinanciere.CONSTRUCTION -> 1.0
            PhaseFinanciere.OPTIMISATION -> 1.0
            PhaseFinanciere.LIBERTE -> 0.85
        }
        val facteurDette = if (ctx.detteToxique != null) 0.35 else 1.0
        return (ctx.profil.profilRisque.partInvestie * facteurHorizon * facteurPhase * facteurDette)
            .coerceIn(0.0, 0.95)
    }

    private fun part(montant: Double, revenu: Double): Double =
        if (revenu <= 0.0) 0.0 else (montant / revenu).coerceIn(0.0, 1.0)

    // -----------------------------------------------------------------------
    // Justifications
    // -----------------------------------------------------------------------

    private fun justificationSocle(ctx: ContexteFinancier): String {
        val t = ctx.textes
        val devise = ctx.ville.devise
        val part = ctx.socle.total / ctx.revenuReference.coerceAtLeast(1.0)
        val commentaire = when {
            part > 0.80 -> t.t(Cle.SOCLE_COMMENTAIRE_TRES_ELEVE)
            part > 0.65 -> t.t(Cle.SOCLE_COMMENTAIRE_ELEVE)
            else -> t.t(Cle.SOCLE_COMMENTAIRE_CONFORTABLE)
        }
        val foyer = if (ctx.profil.tailleFoyer > 1) {
            t.t(Cle.SOCLE_FOYER_PLURIEL, ctx.profil.tailleFoyer)
        } else {
            t.t(Cle.SOCLE_FOYER_SEUL)
        }
        return t.t(
            Cle.SOCLE_JUSTIFICATION,
            Formats.pourcentage(part, 0, t.locale),
            Formats.montant(ctx.socle.total, devise, locale = t.locale),
            foyer,
            commentaire,
        )
    }

    private fun justificationImprevus(
        ctx: ContexteFinancier,
        aleas: Double,
        reconstitution: Double,
        moisCible: Double,
    ): String {
        val t = ctx.textes
        val devise = ctx.ville.devise
        val base = t.t(Cle.IMPREVUS_BASE, Formats.montant(aleas, devise, locale = t.locale))
        return if (reconstitution > 0.0) {
            t.t(
                Cle.IMPREVUS_AVEC_RECONSTITUTION,
                base,
                Formats.montant(reconstitution, devise, locale = t.locale),
                t.moisTexte(moisCible),
            )
        } else {
            t.t(Cle.IMPREVUS_DEJA_COMPLET, base)
        }
    }

    private fun justificationEpargne(
        ctx: ContexteFinancier,
        phase: PhaseFinanciere,
        montant: Double,
    ): String {
        val t = ctx.textes
        if (montant <= 0.0) return t.t(Cle.EPARGNE_AUCUNE)
        val rendement = Formats.points(ctx.ville.rendementSansRisque, locale = t.locale)
        return when (phase) {
            PhaseFinanciere.STABILISATION, PhaseFinanciere.SECURISATION ->
                t.t(Cle.EPARGNE_SECURISATION, rendement)
            else -> t.t(Cle.EPARGNE_LIQUIDITE, rendement)
        }
    }

    private fun justificationInvestissement(
        ctx: ContexteFinancier,
        phase: PhaseFinanciere,
        partInvestie: Double,
    ): String {
        val t = ctx.textes
        val horizon = ctx.profil.horizonInvestissementAnnees
        return when {
            phase == PhaseFinanciere.REDRESSEMENT || phase == PhaseFinanciere.STABILISATION ->
                t.t(Cle.INVEST_PREMATURE)
            ctx.detteToxique != null -> t.t(
                Cle.INVEST_BRIDE_DETTE,
                ctx.detteToxique.libelle,
                Formats.points(ctx.detteToxique.tauxAnnuel, locale = t.locale),
            )
            horizon < 5 -> t.t(Cle.INVEST_HORIZON_COURT, t.dureeAnnees(horizon))
            else -> t.t(
                Cle.INVEST_LONG_TERME,
                t.dureeAnnees(horizon),
                Formats.pourcentage(partInvestie, 0, t.locale),
                t.t(ctx.profil.profilRisque.cleLibelle).lowercase(t.locale),
            )
        }
    }

    private fun justificationLibre(ctx: ContexteFinancier, libre: Double): String {
        val t = ctx.textes
        val devise = ctx.ville.devise
        val engage = ctx.chargesConfort
        return if (engage > 0.0 && engage >= libre * 0.6) {
            t.t(
                Cle.LIBRE_AVEC_ABONNEMENTS,
                Formats.montant(libre, devise, locale = t.locale),
                Formats.montant(engage, devise, locale = t.locale),
                Formats.montant(
                    (libre - engage).coerceAtLeast(0.0) / JOURS_PAR_MOIS,
                    devise,
                    locale = t.locale,
                ),
            )
        } else {
            t.t(
                Cle.LIBRE_SIMPLE,
                Formats.montant(libre, devise, locale = t.locale),
                Formats.montant(libre / JOURS_PAR_MOIS, devise, locale = t.locale),
            )
        }
    }
}
