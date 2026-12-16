package app.monbudget.android.ui.screens.dashboard

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.jourTexte
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.EtatRythme
import app.monbudget.android.domain.model.SuiviMois
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.JaugeIndicateur
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.ui.theme.financeCouleurs
import kotlin.math.floor

/**
 * Première carte de l'application : le seul chiffre dont on a besoin debout, dans
 * un magasin, et le bouton pour le tenir à jour.
 */
@Composable
fun CarteAujourdhui(
    suivi: SuiviMois,
    enDeficit: Boolean,
    devise: Devise,
    onNoter: () -> Unit,
    onDetail: () -> Unit,
) {
    val depasse = suivi.resteAujourdhui < 0.0
    val couleur = couleurRythme(suivi.etat)

    Carte(couleurAccent = couleur) {
        Text(
            texte(if (depasse) Cle.JOUR_DEPASSE else Cle.JOUR_RESTE),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            // Arrondi vers le bas : annoncer 17 quand il reste 16,60 ferait dépasser.
            Formats.montant(
                if (depasse) -suivi.resteAujourdhui else floor(suivi.resteAujourdhui),
                devise,
            ),
            style = MaterialTheme.typography.displayMedium,
            color = if (depasse) financeCouleurs.negatif else couleur,
        )
        Spacer(Modifier.height(10.dp))
        JaugeIndicateur(suivi.progression, 1f, couleur)
        Text(
            texte(
                Cle.JOUR_MOIS_SUR,
                Formats.montant(suivi.depense, devise),
                Formats.montant(suivi.budget, devise),
            ),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            messageRythme(suivi, enDeficit, devise),
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(Modifier.height(14.dp))
        Button(
            onClick = onNoter,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = MaterialTheme.shapes.small,
        ) {
            Icon(Icons.Default.Add, null, Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(texte(Cle.JOUR_BOUTON))
        }
        if (suivi.etat != EtatRythme.VIDE) {
            TextButton(onClick = onDetail, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text(texte(Cle.JOUR_DETAIL))
            }
        }
    }
}

@Composable
fun couleurRythme(etat: EtatRythme): Color = when (etat) {
    EtatRythme.VIDE, EtatRythme.OBSERVATION -> financeCouleurs.libre
    EtatRythme.MAITRISE -> financeCouleurs.positif
    EtatRythme.RISQUE -> financeCouleurs.alerte
    EtatRythme.DEPASSE -> financeCouleurs.negatif
}

/** La prévision en une phrase, avec ce qu'elle implique de faire. */
@Composable
private fun messageRythme(suivi: SuiviMois, enDeficit: Boolean, devise: Devise): String {
    if (enDeficit) return texte(Cle.RYTHME_DEFICIT)
    val parJour = Formats.montant(floor(suivi.parJourEnsuite), devise)

    // Un écart d'un jour n'est pas une alerte, mais il dit quoi faire demain.
    val calme = suivi.etat == EtatRythme.OBSERVATION || suivi.etat == EtatRythme.MAITRISE
    if (calme && suivi.resteAujourdhui < 0.0 && suivi.parJourEnsuite > 0.0) {
        return texte(Cle.JOUR_ENSUITE, parJour)
    }

    return when (suivi.etat) {
        EtatRythme.VIDE -> texte(Cle.RYTHME_VIDE)
        EtatRythme.OBSERVATION -> texte(Cle.RYTHME_OBSERVATION)
        EtatRythme.DEPASSE -> texte(Cle.RYTHME_DEPASSE, Formats.montant(-suivi.reste, devise))
        EtatRythme.RISQUE -> texte(
            Cle.RYTHME_RISQUE,
            LocalTextes.current.jourTexte(suivi.epuisement ?: suivi.debut),
            parJour,
        )
        EtatRythme.MAITRISE -> {
            val avance = floor(suivi.budget - (suivi.prevision ?: suivi.budget))
            if (avance >= suivi.budget * 0.02 && avance >= 1.0) {
                texte(Cle.RYTHME_MAITRISE, Formats.montant(avance, devise))
            } else {
                texte(Cle.RYTHME_JUSTE)
            }
        }
    }
}
