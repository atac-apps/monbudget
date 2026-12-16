package app.monbudget.android.ui.screens.reglages

import android.content.ActivityNotFoundException
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.data.local.Sauvegarde
import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.jourTexte
import app.monbudget.android.ui.EtatSauvegarde
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import java.time.LocalDate

/**
 * Export et import. Le sélecteur de fichiers d'Android fait le travail : aucune
 * permission de stockage, et l'application ne voit que le fichier désigné.
 */
@Composable
internal fun CarteSauvegarde(
    etat: EtatSauvegarde,
    onExporter: (Uri) -> Unit,
    onOuvrir: (Uri) -> Unit,
    onEchec: () -> Unit,
) {
    val creation = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { uri -> uri?.let(onExporter) }

    Carte {
        TitreSection(texte(Cle.SAUV_TITRE), texte(Cle.SAUV_SOUS))
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                try {
                    creation.launch("monbudget-${LocalDate.now()}.json")
                } catch (_: ActivityNotFoundException) {
                    onEchec()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
        ) { Text(texte(Cle.SAUV_EXPORTER)) }
        BoutonRestaurer(texte(Cle.SAUV_IMPORTER), onOuvrir, onEchec)
        MessageSauvegarde(etat)
        Spacer(Modifier.height(8.dp))
        Text(
            texte(Cle.SAUV_EN_CLAIR),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
internal fun BoutonRestaurer(libelle: String, onOuvrir: (Uri) -> Unit, onEchec: () -> Unit) {
    val ouverture = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let(onOuvrir)
    }
    OutlinedButton(
        onClick = {
            try {
                // Les gestionnaires de fichiers étiquettent mal le JSON : le contenu tranchera.
                ouverture.launch(arrayOf("*/*"))
            } catch (_: ActivityNotFoundException) {
                onEchec()
            }
        },
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
    ) { Text(libelle) }
}

@Composable
internal fun MessageSauvegarde(etat: EtatSauvegarde) {
    if (etat !is EtatSauvegarde.Message) return
    val reussite = etat.cle == Cle.SAUV_EXPORT_OK || etat.cle == Cle.SAUV_IMPORT_OK
    Spacer(Modifier.height(6.dp))
    Text(
        texte(etat.cle),
        style = MaterialTheme.typography.bodyMedium,
        color = if (reussite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
    )
}

/** Montre ce que contient le fichier avant de remplacer quoi que ce soit. */
@Composable
internal fun ConfirmationRestauration(
    sauvegarde: Sauvegarde,
    remplace: Boolean,
    onConfirmer: () -> Unit,
    onAnnuler: () -> Unit,
) {
    val devise = ReferentielVilles.parId(sauvegarde.profil.villeId).devise
    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text(texte(Cle.SAUV_CONFIRM_TITRE)) },
        text = {
            Column {
                LigneValeur(
                    texte(Cle.SAUV_DATE),
                    "${LocalTextes.current.jourTexte(sauvegarde.date)} ${sauvegarde.date.year}",
                )
                LigneValeur(
                    texte(Cle.CHAMP_REVENU_NET),
                    Formats.montant(sauvegarde.profil.revenuNetMensuel, devise),
                )
                LigneValeur(texte(Cle.BUDGET_ONGLET_CHARGES), sauvegarde.charges.size.toString())
                LigneValeur(texte(Cle.BUDGET_ONGLET_DETTES), sauvegarde.dettes.size.toString())
                LigneValeur(texte(Cle.BUDGET_ONGLET_OBJECTIFS), sauvegarde.objectifs.size.toString())
                LigneValeur(texte(Cle.BUDGET_ONGLET_DEPENSES), sauvegarde.depenses.size.toString())
                if (remplace) {
                    Spacer(Modifier.height(10.dp))
                    Text(texte(Cle.SAUV_CONFIRM_MSG))
                }
            }
        },
        confirmButton = { Button(onClick = onConfirmer) { Text(texte(Cle.SAUV_CONFIRM_BOUTON)) } },
        dismissButton = { TextButton(onClick = onAnnuler) { Text(texte(Cle.ACTION_ANNULER)) } },
    )
}
