package app.monbudget.android.ui.screens.simulateur

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Simulation
import app.monbudget.android.domain.model.Snapshot
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.CourbeTemporelle
import app.monbudget.android.ui.components.CurseurHypothese
import app.monbudget.android.ui.components.Encart
import app.monbudget.android.ui.components.LegendeCourbe
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.Puce
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.SerieCourbe
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.theme.financeCouleurs
import kotlin.math.abs
import app.monbudget.android.ui.i18n.description
import app.monbudget.android.ui.i18n.titre
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte

/**
 * Projection et simulation. La projection montre où mène la trajectoire actuelle ;
 * le simulateur permet d'en changer les hypothèses et de mesurer immédiatement
 * l'écart, ce qui transforme une intuition en décision.
 */
@Composable
fun ProjectionEcran(
    reference: AnalyseFinanciere,
    simulee: AnalyseFinanciere,
    simulation: Simulation,
    historique: List<Snapshot>,
    onSimulation: ((Simulation) -> Simulation) -> Unit,
    onReinitialiser: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val devise = reference.devise

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item("courbe") { CarteProjection(simulee, devise) }
        item("hypotheses") { CarteHypotheses(simulee) }
        item("simulateur") {
            CarteSimulateur(
                simulation = simulation,
                inflationReference = reference.inflationRetenue,
                onSimulation = onSimulation,
                onReinitialiser = onReinitialiser,
            )
        }
        if (!simulation.neutre) {
            item("ecart") { CarteEcart(reference, simulee, devise) }
        }
        if (historique.size >= 2) {
            item("historique") { CarteHistorique(historique, devise) }
        }
    }
}

// ---------------------------------------------------------------------------
// Projection
// ---------------------------------------------------------------------------

@Composable
private fun CarteProjection(analyse: AnalyseFinanciere, devise: Devise) {
    val textes = LocalTextes.current
    val projection = analyse.projection
    val points = projection.points
    val couleurs = financeCouleurs

    val series = listOf(
        SerieCourbe(
            texte(Cle.PROJ_SERIE_PATRIMOINE),
            points.map { it.patrimoineNet },
            couleurs.investissement,
            remplie = true,
        ),
        SerieCourbe(
            texte(Cle.PROJ_SERIE_EPARGNE),
            points.map { it.epargneLiquide },
            couleurs.epargne,
        ),
    )
    val horizonAnnees = projection.horizonMois / 12
    // « aujourd'hui » déborde sur l'étiquette suivante : six repères doivent tenir
    // dans la largeur du graphique.
    val etiquettes = (0..horizonAnnees).map {
        when (it) {
            0 -> texte(Cle.PROJ_AXE_AUJOURDHUI)
            1 -> texte(Cle.PROJ_AXE_UN_AN)
            else -> texte(Cle.PROJ_AXE_ANS, it)
        }
    }

    Carte {
        TitreSection(
            texte(Cle.PROJ_TITRE),
            texte(
                Cle.PROJ_SOUS_TITRE,
                textes.dureeTexte(projection.horizonMois),
                Formats.points(analyse.inflationRetenue),
            ),
        )
        Spacer(Modifier.height(16.dp))
        CourbeTemporelle(
            series = series,
            etiquettesX = etiquettes,
            formatterY = { Formats.montantCompact(it, devise) },
            repereX = projection.moisRuptureBudget,
        )
        Spacer(Modifier.height(10.dp))
        LegendeCourbe(series)
        Spacer(Modifier.height(14.dp))
        SeparateurLeger()
        Spacer(Modifier.height(10.dp))
        LigneValeur(
            texte(Cle.PROJ_PATRIMOINE_AUJOURDHUI),
            Formats.montant(projection.patrimoineNetInitial, devise),
        )
        LigneValeur(
            texte(Cle.PROJ_PATRIMOINE_DANS, textes.dureeTexte(projection.horizonMois)),
            Formats.montant(projection.patrimoineNetFinal, devise),
            gras = true,
            couleurValeur = if (projection.patrimoineNetFinal >= projection.patrimoineNetInitial) {
                couleurs.positif
            } else {
                couleurs.negatif
            },
        )
        LigneValeur(
            texte(Cle.PROJ_COUT_INFLATION),
            Formats.montant(projection.coutInflationCumule, devise),
            couleurValeur = couleurs.negatif,
        )
        projection.moisSortieDette?.let {
            LigneValeur(texte(Cle.PROJ_SORTIE_DETTE), textes.dureeTexte(it))
        }

        projection.moisRuptureBudget?.let { mois ->
            Spacer(Modifier.height(12.dp))
            Encart(
                titre = texte(Cle.PROJ_BASCULE_TITRE, textes.dureeTexte(mois)),
                message = texte(Cle.PROJ_BASCULE_MSG, mois),
                couleur = couleurs.critique,
                icone = Icons.AutoMirrored.Filled.TrendingDown,
            )
        }
    }
}

@Composable
private fun CarteHypotheses(analyse: AnalyseFinanciere) {
    Carte {
        TitreSection(
            texte(Cle.PROJ_HYPOTHESES_TITRE),
            texte(Cle.PROJ_HYPOTHESES_SOUS),
        )
        Spacer(Modifier.height(10.dp))
        LigneValeur(texte(Cle.PROJ_INFLATION_ANNUELLE), Formats.points(analyse.inflationRetenue))
        LigneValeur(
            texte(Cle.PROJ_RENDEMENT_EPARGNE),
            Formats.points(analyse.ville.rendementSansRisque),
        )
        LigneValeur(
            texte(Cle.PROJ_RENDEMENT_PLACEMENTS),
            Formats.points(analyse.profil.profilRisque.rendementAnnuel),
        )
        LigneValeur(
            texte(Cle.PROJ_PROGRESSION_REVENUS),
            texte(Cle.PROJ_EFFET_CARRIERE, Formats.points(analyse.inflationRetenue * 0.7)),
        )
        Spacer(Modifier.height(8.dp))
        Text(
            texte(Cle.PROJ_NOTE_INDEXATION),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ---------------------------------------------------------------------------
// Simulateur
// ---------------------------------------------------------------------------

@Composable
private fun CarteSimulateur(
    simulation: Simulation,
    inflationReference: Double,
    onSimulation: ((Simulation) -> Simulation) -> Unit,
    onReinitialiser: () -> Unit,
) {
    Carte(couleurAccent = MaterialTheme.colorScheme.primary) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                TitreSection(
                    texte(Cle.SIM_TITRE),
                    texte(Cle.SIM_SOUS_TITRE),
                )
            }
            if (!simulation.neutre) {
                TextButton(onClick = onReinitialiser) {
                    Icon(Icons.Default.Refresh, null, Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(texte(Cle.SIM_REINITIALISER))
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        CurseurHypothese(
            texte(Cle.SIM_REVENU),
            simulation.deltaRevenuPct.toFloat(),
            -50f..50f,
            { valeur -> onSimulation { it.copy(deltaRevenuPct = valeur.toDouble()) } },
            aide = texte(Cle.SIM_REVENU_AIDE),
        )
        Spacer(Modifier.height(8.dp))
        CurseurHypothese(
            texte(Cle.SIM_LOGEMENT),
            simulation.deltaLoyerPct.toFloat(),
            -50f..50f,
            { valeur -> onSimulation { it.copy(deltaLoyerPct = valeur.toDouble()) } },
            aide = texte(Cle.SIM_LOGEMENT_AIDE),
        )
        Spacer(Modifier.height(8.dp))
        CurseurHypothese(
            texte(Cle.SIM_CHARGES),
            simulation.deltaChargesPct.toFloat(),
            -50f..50f,
            { valeur -> onSimulation { it.copy(deltaChargesPct = valeur.toDouble()) } },
            aide = texte(Cle.SIM_CHARGES_AIDE),
        )
        Spacer(Modifier.height(8.dp))
        // Le curseur part de l'inflation réellement retenue pour la ville : le
        // déplacer doit représenter un écart par rapport à la situation actuelle.
        CurseurHypothese(
            texte(Cle.SIM_INFLATION),
            (simulation.inflationSimulee ?: inflationReference).toFloat(),
            0f..15f,
            { valeur -> onSimulation { it.copy(inflationSimulee = valeur.toDouble()) } },
            aide = texte(Cle.SIM_INFLATION_AIDE, Formats.points(inflationReference)),
            signe = false,
            decimales = 1,
        )
        Spacer(Modifier.height(12.dp))
        SeparateurLeger()
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(texte(Cle.SIM_PERTE_REVENU), style = MaterialTheme.typography.titleSmall)
                Text(
                    texte(Cle.SIM_PERTE_REVENU_AIDE),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Switch(
                checked = simulation.revenuSupprime,
                onCheckedChange = { actif -> onSimulation { it.copy(revenuSupprime = actif) } },
            )
        }
    }
}

@Composable
private fun CarteEcart(
    reference: AnalyseFinanciere,
    simulee: AnalyseFinanciere,
    devise: Devise,
) {
    Carte(couleurAccent = MaterialTheme.colorScheme.tertiary) {
        TitreSection(texte(Cle.SIM_ECART_TITRE), texte(Cle.SIM_ECART_SOUS))
        Spacer(Modifier.height(14.dp))

        LigneEcart(
            texte(Cle.SIM_MARGE),
            reference.allocation.margeManoeuvre,
            simulee.allocation.margeManoeuvre,
            devise,
        )
        LigneEcart(
            texte(Cle.SIM_LIBRE),
            reference.allocation.montantLibre,
            simulee.allocation.montantLibre,
            devise,
        )
        LigneEcart(
            texte(Cle.SIM_MIS_DE_COTE),
            reference.allocation.montantMisDeCote,
            simulee.allocation.montantMisDeCote,
            devise,
        )
        if (simulee.allocation.montantEpargne + simulee.allocation.montantInvestissement <= 0.0 &&
            simulee.allocation.montantImprevus > 0.0
        ) {
            Text(
                texte(Cle.SIM_TOUT_VERS_URGENCE),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(8.dp))
        SeparateurLeger()
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                texte(Cle.SIM_SCORE_SANTE),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            Text("${reference.score.global}", style = MaterialTheme.typography.titleMedium)
            Text(
                "  →  ",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            val ecart = simulee.score.global - reference.score.global
            Text(
                "${simulee.score.global}",
                style = MaterialTheme.typography.titleMedium,
                color = when {
                    ecart > 0 -> financeCouleurs.positif
                    ecart < 0 -> financeCouleurs.negatif
                    else -> MaterialTheme.colorScheme.onSurface
                },
            )
        }
        Spacer(Modifier.height(10.dp))
        val phaseChange = simulee.allocation.phase != reference.allocation.phase
        if (phaseChange) {
            Puce(
                texte(Cle.SIM_CHANGEMENT_PHASE, simulee.allocation.phase.titre),
                MaterialTheme.colorScheme.tertiary,
            )
            Spacer(Modifier.height(8.dp))
        }
        Text(
            simulee.allocation.phase.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun LigneEcart(libelle: String, avant: Double, apres: Double, devise: Devise) {
    val ecart = apres - avant
    val signe = if (ecart > 0) "+" else "−"
    val couleur = when {
        ecart > 0.5 -> financeCouleurs.positif
        ecart < -0.5 -> financeCouleurs.negatif
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    Column(Modifier.padding(vertical = 6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                libelle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            Text(
                Formats.montant(apres, devise),
                style = MaterialTheme.typography.titleMedium,
                color = couleur,
            )
        }
        if (abs(ecart) > 0.5) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (ecart > 0) Icons.AutoMirrored.Filled.TrendingUp else Icons.AutoMirrored.Filled.TrendingDown,
                    null,
                    tint = couleur,
                    modifier = Modifier.size(14.dp),
                )
                Spacer(Modifier.width(5.dp))
                Text(
                    texte(
                        Cle.SIM_ECART_DETAIL,
                        signe + Formats.montant(abs(ecart), devise),
                        signe + Formats.montant(abs(ecart) * 12, devise),
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = couleur,
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Historique réel
// ---------------------------------------------------------------------------

@Composable
private fun CarteHistorique(historique: List<Snapshot>, devise: Devise) {
    val series = listOf(
        SerieCourbe(
            texte(Cle.HISTO_SERIE_MARGE),
            historique.map { it.margeManoeuvre },
            financeCouleurs.libre,
            remplie = true,
        ),
    )
    Carte {
        TitreSection(
            texte(Cle.HISTO_TITRE),
            texte(Cle.HISTO_SOUS_TITRE, historique.size),
        )
        Spacer(Modifier.height(14.dp))
        CourbeTemporelle(
            series = series,
            etiquettesX = listOf(
                historique.first().libelleCourt,
                historique.last().libelleCourt,
            ),
            formatterY = { Formats.montantCompact(it, devise) },
        )
        Spacer(Modifier.height(10.dp))
        val premier = historique.first()
        val dernier = historique.last()
        LigneValeur(
            texte(Cle.HISTO_SCORE_MOIS, premier.libelleCourt),
            premier.scoreGlobal.toString(),
        )
        LigneValeur(
            texte(Cle.HISTO_SCORE_MOIS, dernier.libelleCourt),
            dernier.scoreGlobal.toString(),
            gras = true,
            couleurValeur = if (dernier.scoreGlobal >= premier.scoreGlobal) {
                financeCouleurs.positif
            } else {
                financeCouleurs.negatif
            },
        )
    }
}
