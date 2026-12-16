package app.monbudget.android.ui.screens.analyse

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.model.Alerte
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.Indicateur
import app.monbudget.android.domain.model.UniteIndicateur
import app.monbudget.android.ui.components.ArcScore
import app.monbudget.android.ui.components.AxeRadar
import app.monbudget.android.ui.components.BarreComparaison
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.Encart
import app.monbudget.android.ui.components.JaugeIndicateur
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.Puce
import app.monbudget.android.ui.components.RadarSante
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.components.couleurGravite
import app.monbudget.android.ui.components.couleurNiveau
import app.monbudget.android.ui.theme.financeCouleurs
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.domain.i18n.nomVille
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.ui.i18n.textePluriel

/**
 * Analyse critique : le score, ses six piliers, les indicateurs détaillés avec
 * leur seuil, la position réelle par rapport à la ville, et toutes les alertes.
 */
@Composable
fun AnalyseEcran(analyse: AnalyseFinanciere, modifier: Modifier = Modifier) {
    val devise = analyse.devise

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item("score") { CarteScore(analyse) }
        item("radar") { CarteRadar(analyse) }

        item("indicateurs-titre") {
            TitreSection(
                texte(Cle.ANALYSE_INDICATEURS_TITRE),
                texte(Cle.ANALYSE_INDICATEURS_SOUS),
                modifier = Modifier.padding(top = 6.dp),
            )
        }
        items(analyse.indicateurs, key = { "ind-${it.cle.name}" }) { indicateur ->
            CarteIndicateur(indicateur, devise)
        }

        item("comparaison") { CarteComparaison(analyse) }

        item("alertes-titre") {
            TitreSection(
                texte(Cle.ANALYSE_REPERE_TITRE),
                textePluriel(analyse.alertes.size, Cle.ANALYSE_REPERE_SOUS_UN, Cle.ANALYSE_REPERE_SOUS),
                modifier = Modifier.padding(top = 6.dp),
            )
        }
        items(analyse.alertes, key = { "al-${it.titre}" }) { alerte ->
            LigneAlerte(alerte, devise)
        }
    }
}

@Composable
private fun CarteScore(analyse: AnalyseFinanciere) {
    val score = analyse.score
    val couleur = when {
        score.global >= 70 -> financeCouleurs.excellent
        score.global >= 50 -> financeCouleurs.correct
        score.global >= 30 -> financeCouleurs.alerte
        else -> financeCouleurs.critique
    }

    Carte(couleurAccent = couleur) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ArcScore(score.global, couleur, Modifier.width(104.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        score.global.toString(),
                        style = MaterialTheme.typography.displayMedium,
                        color = couleur,
                    )
                    Text(
                        texte(Cle.ANALYSE_SUR_100),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.width(18.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    texte(Cle.ANALYSE_SANTE),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(score.mention, style = MaterialTheme.typography.headlineSmall, color = couleur)
                Spacer(Modifier.height(8.dp))
                Puce(
                    texte(Cle.ANALYSE_PHASE_PUCE, analyse.allocation.phase.rang),
                    MaterialTheme.colorScheme.primary,
                )
            }
        }
        Spacer(Modifier.height(14.dp))
        SeparateurLeger()
        Spacer(Modifier.height(12.dp))
        Text(score.resume, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun CarteRadar(analyse: AnalyseFinanciere) {
    val piliers = analyse.score.piliers
    Carte {
        TitreSection(
            texte(Cle.ANALYSE_PILIERS_TITRE),
            texte(Cle.ANALYSE_PILIERS_SOUS),
        )
        Spacer(Modifier.height(8.dp))
        RadarSante(
            axes = piliers.map { AxeRadar(it.nom, it.score / 100f) },
            couleur = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(6.dp))
        piliers.sortedBy { it.score }.forEach { pilier ->
            val couleur = when {
                pilier.score >= 70 -> financeCouleurs.excellent
                pilier.score >= 50 -> financeCouleurs.correct
                pilier.score >= 30 -> financeCouleurs.alerte
                else -> financeCouleurs.critique
            }
            Column(Modifier.padding(vertical = 5.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(pilier.nom, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                    Text(
                        texte(Cle.ANALYSE_SCORE_SUR_100, pilier.score),
                        style = MaterialTheme.typography.titleSmall,
                        color = couleur,
                    )
                }
                Spacer(Modifier.height(3.dp))
                JaugeIndicateur(pilier.score / 100f, 0.7f, couleur, hauteur = 6)
                Text(
                    pilier.commentaire,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun CarteIndicateur(indicateur: Indicateur, devise: Devise) {
    val couleur = couleurNiveau(indicateur.niveau)
    // Sur un indicateur « plus bas = mieux », la jauge se lit à l'envers du score.
    val remplissage = when (indicateur.unite) {
        UniteIndicateur.POURCENTAGE -> indicateur.valeur.toFloat().coerceIn(0f, 1f)
        else -> indicateur.score.toFloat()
    }
    val reperCible = when (indicateur.unite) {
        UniteIndicateur.POURCENTAGE -> indicateur.cible.toFloat().coerceIn(0f, 1f)
        else -> 1f
    }

    Carte(couleurAccent = couleur) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(indicateur.libelle, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            Puce(indicateur.niveau.libelle, couleur)
        }
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                valeurFormatee(indicateur, indicateur.valeur, devise),
                style = MaterialTheme.typography.displaySmall,
                color = couleur,
            )
            Spacer(Modifier.width(10.dp))
            Text(
                texte(Cle.ANALYSE_CIBLE, valeurFormatee(indicateur, indicateur.cible, devise)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 5.dp),
            )
        }
        Spacer(Modifier.height(8.dp))
        JaugeIndicateur(remplissage, reperCible, couleur)
        Spacer(Modifier.height(6.dp))
        Text(
            indicateur.interpretation,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun valeurFormatee(indicateur: Indicateur, valeur: Double, devise: Devise): String {
    val textes = LocalTextes.current
    return when (indicateur.unite) {
        UniteIndicateur.POURCENTAGE -> Formats.pourcentage(valeur, 0, textes.locale)
        UniteIndicateur.MOIS -> textes.moisTexte(valeur)
        UniteIndicateur.MONNAIE -> Formats.montant(valeur, devise, locale = textes.locale)
        UniteIndicateur.ANNEES ->
            texte(Cle.ANNEES_UNITE, Formats.decimal(valeur, 1, textes.locale))
        UniteIndicateur.RATIO -> Formats.decimal(valeur, 2, textes.locale)
    }
}

@Composable
private fun CarteComparaison(analyse: AnalyseFinanciere) {
    val c = analyse.comparaison
    val devise = analyse.devise
    val format: (Double) -> String = { Formats.montant(it, devise) }

    Carte {
        TitreSection(
            texte(Cle.ANALYSE_FACE_A, LocalTextes.current.nomVille(c.ville)),
            texte(Cle.ANALYSE_FACE_A_SOUS),
        )
        Spacer(Modifier.height(16.dp))
        BarreComparaison(
            texte(Cle.ANALYSE_TON_REVENU), c.revenuParUC, c.revenuMedianParUC, format,
            couleur = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(14.dp))
        BarreComparaison(
            texte(Cle.ANALYSE_TON_LOGEMENT), c.loyerParUC, c.loyerMedianParUC, format,
            couleur = financeCouleurs.intouchable,
        )
        Spacer(Modifier.height(14.dp))
        BarreComparaison(
            texte(Cle.ANALYSE_TON_RESTE), c.resteAVivreParUC, c.resteAVivreMedianParUC, format,
            couleur = financeCouleurs.libre,
        )
        Spacer(Modifier.height(14.dp))
        SeparateurLeger()
        Spacer(Modifier.height(12.dp))
        Text(c.commentaire, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(10.dp))
        LigneValeur(texte(Cle.ANALYSE_POSITION_REVENU), indice(c.positionRevenu))
        LigneValeur(texte(Cle.ANALYSE_POSITION_LOGEMENT), indice(c.positionLoyer))
        LigneValeur(texte(Cle.ANALYSE_POSITION_RESTE), indice(c.positionResteAVivre), gras = true)
    }
}

/** « 1,24 × la médiane » — plus parlant qu'un pourcentage abstrait. */
@Composable
private fun indice(ratio: Double): String =
    texte(Cle.ANALYSE_FOIS_MEDIANE, Formats.decimal(ratio, 2, LocalTextes.current.locale))

@Composable
private fun LigneAlerte(alerte: Alerte, devise: Devise) {
    Encart(
        titre = alerte.titre,
        message = alerte.message,
        couleur = couleurGravite(alerte.gravite),
        icone = when (alerte.gravite) {
            GraviteAlerte.CRITIQUE, GraviteAlerte.IMPORTANTE -> Icons.Default.Warning
            GraviteAlerte.VIGILANCE -> Icons.Default.Info
            GraviteAlerte.POSITIVE -> Icons.Default.CheckCircle
        },
        pied = alerte.impactMensuel?.let { texte(Cle.ALERTE_ENJEU, Formats.montant(it, devise)) },
    )
}
