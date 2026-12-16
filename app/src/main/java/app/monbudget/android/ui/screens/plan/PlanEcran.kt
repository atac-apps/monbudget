package app.monbudget.android.ui.screens.plan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.core.RapportPdf
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.Conseil
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.EtatVide
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.Puce
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.theme.financeCouleurs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.ui.i18n.titre
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.ui.i18n.textePluriel

/**
 * Plan d'action : les recommandations ordonnées par urgence puis par gain,
 * chacune assortie du montant qu'elle libère réellement chaque mois.
 */
@Composable
fun PlanEcran(
    analyse: AnalyseFinanciere,
    modifier: Modifier = Modifier,
) {
    val devise = analyse.devise
    val contexte = LocalContext.current
    val portee = rememberCoroutineScope()
    val textes = LocalTextes.current
    val gainTotal = analyse.conseils.filter { it.chiffre }.sumOf { it.gainMensuel }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item("entete") {
            Carte(couleurAccent = MaterialTheme.colorScheme.primary) {
                TitreSection(
                    texte(Cle.PLAN_TITRE),
                    textePluriel(analyse.conseils.size, Cle.PLAN_SOUS_TITRE_UN, Cle.PLAN_SOUS_TITRE),
                )
                if (gainTotal > 0) {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        Formats.montant(gainTotal, devise),
                        style = MaterialTheme.typography.displayMedium,
                        color = financeCouleurs.positif,
                    )
                    Text(
                        texte(Cle.PLAN_GAIN_ANNUEL, Formats.montant(gainTotal * 12, devise)),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.height(14.dp))
                SeparateurLeger()
                Spacer(Modifier.height(12.dp))
                LigneValeur(texte(Cle.PLAN_SCORE_ACTUEL), texte(Cle.PLAN_SCORE_VALEUR, analyse.score.global))
                LigneValeur(texte(Cle.PLAN_PHASE), analyse.allocation.phase.titre, gras = true)
            }
        }

        if (analyse.conseils.isEmpty()) {
            item("vide") {
                EtatVide(
                    texte(Cle.PLAN_VIDE_TITRE),
                    texte(Cle.PLAN_VIDE_MSG),
                )
            }
        }

        itemsIndexed(analyse.conseils, key = { _, c -> "cs-${c.titre}" }) { index, conseil ->
            CarteConseil(index + 1, conseil, devise)
        }

        item("export") {
            OutlinedButton(
                onClick = {
                    portee.launch {
                        val fichier = withContext(Dispatchers.IO) {
                            RapportPdf.generer(contexte, analyse, textes)
                        }
                        RapportPdf.partager(contexte, fichier, textes)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Default.PictureAsPdf, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(texte(Cle.PLAN_EXPORTER_PDF))
            }
        }

        item("mention") {
            Text(
                texte(Cle.PLAN_MENTION),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
    }
}

@Composable
private fun CarteConseil(rang: Int, conseil: Conseil, devise: app.monbudget.android.domain.model.Devise) {
    val couleur = when (conseil.priorite) {
        1 -> financeCouleurs.critique
        2 -> financeCouleurs.alerte
        3 -> MaterialTheme.colorScheme.primary
        else -> financeCouleurs.neutre
    }

    Carte(couleurAccent = couleur) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(couleur.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    rang.toString(),
                    style = MaterialTheme.typography.titleSmall,
                    color = couleur,
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(conseil.titre, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Puce(conseil.categorie.libelle, couleur)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            conseil.explication,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.Top) {
            Box(
                Modifier
                    .width(3.dp)
                    .height(38.dp)
                    .clip(CircleShape)
                    .background(couleur),
            )
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    texte(Cle.PLAN_A_FAIRE),
                    style = MaterialTheme.typography.labelSmall,
                    color = couleur,
                )
                Text(conseil.action, style = MaterialTheme.typography.bodyMedium)
            }
        }
        if (conseil.chiffre) {
            Spacer(Modifier.height(12.dp))
            SeparateurLeger()
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    texte(Cle.PLAN_GAIN_ESTIME),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        texte(Cle.PLAN_PAR_MOIS, Formats.montant(conseil.gainMensuel, devise)),
                        style = MaterialTheme.typography.titleMedium,
                        color = financeCouleurs.positif,
                    )
                    Text(
                        texte(Cle.PLAN_PAR_AN, Formats.montant(conseil.gainAnnuel, devise)),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
