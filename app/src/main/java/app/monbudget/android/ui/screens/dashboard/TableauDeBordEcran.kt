package app.monbudget.android.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.model.Alerte
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Enveloppe
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.SuiviMois
import app.monbudget.android.ui.components.AnneauAllocation
import app.monbudget.android.ui.components.BlocDepliable
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.Encart
import app.monbudget.android.ui.components.JaugeIndicateur
import app.monbudget.android.ui.components.LegendeSegments
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.Puce
import app.monbudget.android.ui.components.Segment
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.components.couleurEnveloppe
import app.monbudget.android.ui.components.couleurGravite
import app.monbudget.android.ui.theme.financeCouleurs
import app.monbudget.android.ui.i18n.description
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.ui.i18n.sousTitre
import app.monbudget.android.ui.i18n.titre
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.domain.i18n.villeComplete

/**
 * Tableau de bord : répond en une écran à la seule question qui compte vraiment
 * au quotidien — combien puis-je dépenser sans compromettre le reste ?
 */
@Composable
fun TableauDeBordEcran(
    analyse: AnalyseFinanciere,
    suivi: SuiviMois,
    onNoterDepense: () -> Unit,
    onOuvrirDepenses: () -> Unit,
    onOuvrirReglages: () -> Unit,
    onOuvrirPlan: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val devise = analyse.devise
    val allocation = analyse.allocation

    val segments = allocation.enveloppes
        .filter { it.montant > 0.0 }
        .map { Segment(it.type.libelle, it.montant, couleurEnveloppe(it.type)) }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item("entete") {
            EnTeteTableauDeBord(analyse, onOuvrirReglages)
        }

        item("aujourdhui") {
            CarteAujourdhui(
                suivi = suivi,
                enDeficit = analyse.allocation.enDeficit,
                devise = devise,
                onNoter = onNoterDepense,
                onDetail = onOuvrirDepenses,
            )
        }

        item("anneau") {
            CarteAllocation(analyse, segments)
        }

        val critiques = analyse.alertes.filter {
            it.gravite == GraviteAlerte.CRITIQUE || it.gravite == GraviteAlerte.IMPORTANTE
        }.take(2)
        if (critiques.isNotEmpty()) {
            items(critiques, key = { "alerte-${it.titre}" }) { alerte ->
                AlerteCompacte(alerte, devise)
            }
        }

        item("enveloppes-titre") {
            TitreSection(
                texte(Cle.BORD_ENVELOPPES_TITRE),
                texte(Cle.BORD_ENVELOPPES_SOUS),
                modifier = Modifier.padding(top = 6.dp),
            )
        }

        items(allocation.enveloppes, key = { "env-${it.type.name}" }) { enveloppe ->
            CarteEnveloppe(enveloppe, analyse)
        }

        item("urgence") {
            CarteFondsUrgence(analyse)
        }

        item("plan") {
            CarteApercuPlan(analyse, onOuvrirPlan)
        }

        item("note") {
            Text(
                texte(Cle.BORD_NOTE_REFERENTIEL, LocalTextes.current.villeComplete(analyse.ville)),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
            )
        }
    }
}

// ---------------------------------------------------------------------------
// En-tête
// ---------------------------------------------------------------------------

@Composable
private fun EnTeteTableauDeBord(analyse: AnalyseFinanciere, onReglages: () -> Unit) {
    val phase = analyse.allocation.phase
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                if (analyse.profil.prenom.isBlank()) {
                    texte(Cle.BORD_SANS_PRENOM)
                } else {
                    texte(Cle.BORD_SALUT, analyse.profil.prenom)
                },
                style = MaterialTheme.typography.headlineMedium,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                texte(
                    Cle.BORD_LIEU_INFLATION,
                    LocalTextes.current.villeComplete(analyse.ville),
                    Formats.points(analyse.inflationRetenue),
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            Puce(
                texte = texte(Cle.BORD_PHASE_PUCE, phase.rang, phase.titre),
                couleur = MaterialTheme.colorScheme.primary,
                icone = Icons.Default.Bolt,
            )
        }
        IconButton(onClick = onReglages) {
            Icon(
                Icons.Default.Settings,
                contentDescription = texte(Cle.BORD_REGLAGES),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Carte d'allocation
// ---------------------------------------------------------------------------

@Composable
private fun CarteAllocation(analyse: AnalyseFinanciere, segments: List<Segment>) {
    val devise = analyse.devise
    val allocation = analyse.allocation
    val couleurs = financeCouleurs

    Carte(couleurAccent = if (allocation.enDeficit) couleurs.decouvert else null) {
        Text(
            texte(Cle.BORD_REVENU_ENTETE, Formats.montant(allocation.revenuReference, devise)),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(14.dp))

        val montantCentral = Formats.montant(
            if (allocation.enDeficit) -allocation.margeManoeuvre else allocation.disponibleQuotidien,
            devise,
        )

        AnneauAllocation(
            segments = segments,
            modifier = Modifier
                .fillMaxWidth(0.72f)
                .align(Alignment.CenterHorizontally),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(0.62f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    texte(
                        if (allocation.enDeficit) Cle.BORD_IL_TE_MANQUE else Cle.BORD_TU_PEUX_DEPENSER,
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    montantCentral,
                    // Les devises à grands nombres (FCFA, TND) produisent des libellés
                    // longs : on descend d'un cran plutôt que de laisser déborder l'anneau.
                    style = if (montantCentral.length > 9) {
                        MaterialTheme.typography.headlineMedium
                    } else {
                        MaterialTheme.typography.displayMedium
                    },
                    color = if (allocation.enDeficit) couleurs.decouvert else couleurs.libre,
                    textAlign = TextAlign.Center,
                )
                if (!allocation.enDeficit) {
                    Text(
                        texte(Cle.BORD_PAR_JOUR, Formats.montant(allocation.depenseLibreParJour, devise)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))
        LegendeSegments(segments, { Formats.montant(it, devise) })
        Spacer(Modifier.height(14.dp))
        SeparateurLeger()
        Spacer(Modifier.height(12.dp))
        Text(
            allocation.phase.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// ---------------------------------------------------------------------------
// Enveloppes
// ---------------------------------------------------------------------------

@Composable
private fun CarteEnveloppe(enveloppe: Enveloppe, analyse: AnalyseFinanciere) {
    val devise = analyse.devise
    val couleur = couleurEnveloppe(enveloppe.type)

    Carte(couleurAccent = couleur) {
        BlocDepliable(
            entete = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .size(width = 4.dp, height = 34.dp)
                            .clip(RoundedCornerShape(50))
                            .background(couleur),
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(enveloppe.type.libelle, style = MaterialTheme.typography.titleMedium)
                        Text(
                            enveloppe.type.sousTitre,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            Formats.montant(enveloppe.montant, devise),
                            style = MaterialTheme.typography.titleLarge,
                            color = couleur,
                        )
                        Text(
                            texte(Cle.BORD_PART_REVENU, Formats.pourcentage(enveloppe.partRevenu, 0)),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            },
        ) {
            Text(
                enveloppe.justification,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (enveloppe.details.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                SeparateurLeger()
                Spacer(Modifier.height(4.dp))
                enveloppe.details.forEach { ligne ->
                    LigneValeur(ligne.libelle, Formats.montant(ligne.montant, devise))
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Fonds d'urgence
// ---------------------------------------------------------------------------

@Composable
private fun CarteFondsUrgence(analyse: AnalyseFinanciere) {
    val devise = analyse.devise
    val textes = LocalTextes.current
    val fu = analyse.allocation.fondsUrgence
    val couleurs = financeCouleurs
    val couleur = when {
        fu.complet -> couleurs.excellent
        fu.moisCouverts >= 1.0 -> couleurs.alerte
        else -> couleurs.critique
    }

    Carte(couleurAccent = couleur) {
        TitreSection(
            texte(Cle.FONDS_TITRE),
            texte(Cle.FONDS_SOUS_TITRE),
        )
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                textes.moisTexte(fu.moisCouverts),
                style = MaterialTheme.typography.displaySmall,
                color = couleur,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                texte(Cle.FONDS_COUVERTS_SUR, textes.moisTexte(fu.moisCible)),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }
        Spacer(Modifier.height(10.dp))
        JaugeIndicateur(
            remplissage = fu.progression,
            cible = 1f,
            couleur = couleur,
        )
        Spacer(Modifier.height(8.dp))
        LigneValeur(texte(Cle.FONDS_RESERVE_ACTUELLE), Formats.montant(fu.actuel, devise))
        LigneValeur(texte(Cle.FONDS_CIBLE_SITUATION), Formats.montant(fu.cible, devise), gras = true)
        if (!fu.complet) {
            LigneValeur(texte(Cle.FONDS_EFFORT_ALLOUE), Formats.montant(fu.effortMensuel, devise))
            fu.moisPourAtteindre?.let { mois ->
                Spacer(Modifier.height(8.dp))
                Encart(
                    titre = texte(Cle.FONDS_OBJECTIF_DANS, textes.dureeTexte(mois)),
                    message = texte(Cle.FONDS_OBJECTIF_MSG, Formats.montant(fu.cible, devise)),
                    couleur = couleur,
                    icone = Icons.Default.ArrowOutward,
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Alertes et plan
// ---------------------------------------------------------------------------

@Composable
private fun AlerteCompacte(alerte: Alerte, devise: Devise) {
    Encart(
        titre = alerte.titre,
        message = alerte.message,
        couleur = couleurGravite(alerte.gravite),
        icone = when (alerte.gravite) {
            GraviteAlerte.CRITIQUE, GraviteAlerte.IMPORTANTE -> Icons.Default.Warning
            GraviteAlerte.VIGILANCE -> Icons.Default.Info
            GraviteAlerte.POSITIVE -> Icons.Default.CheckCircle
        },
        pied = alerte.impactMensuel?.let {
            texte(Cle.ALERTE_ENJEU, Formats.montant(it, devise))
        },
    )
}

@Composable
private fun CarteApercuPlan(analyse: AnalyseFinanciere, onOuvrirPlan: () -> Unit) {
    val devise = analyse.devise
    val premier = analyse.conseils.firstOrNull() ?: return
    val gain = analyse.conseils.filter { it.chiffre }.sumOf { it.gainMensuel }

    Carte(couleurAccent = MaterialTheme.colorScheme.primary) {
        TitreSection(
            texte(Cle.BORD_PROCHAINE_ACTION),
            if (gain > 0) {
                texte(Cle.BORD_PLAN_PESE, Formats.montant(gain, devise))
            } else {
                texte(Cle.BORD_LEVIER_RENTABLE)
            },
        )
        Spacer(Modifier.height(12.dp))
        Text(premier.titre, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        Text(
            premier.action,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (premier.chiffre) {
            Spacer(Modifier.height(10.dp))
            Puce(
                texte = texte(Cle.BORD_GAIN_PUCE, Formats.montant(premier.gainMensuel, devise)),
                couleur = financeCouleurs.positif,
            )
        }
        Spacer(Modifier.height(6.dp))
        TextButton(onClick = onOuvrirPlan, modifier = Modifier.align(Alignment.End)) {
            Text(texte(Cle.BORD_VOIR_PLAN))
        }
    }
}
