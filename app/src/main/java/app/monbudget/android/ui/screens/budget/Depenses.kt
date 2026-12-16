package app.monbudget.android.ui.screens.budget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.jourTexte
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.SuiviMois
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.ChampMontant
import app.monbudget.android.ui.components.ChampTexte
import app.monbudget.android.ui.components.EtatVide
import app.monbudget.android.ui.components.JaugeIndicateur
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.SelecteurOptions
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.components.versMontant
import app.monbudget.android.ui.components.versSaisie
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.ui.screens.dashboard.couleurRythme
import java.time.LocalDate
import java.time.YearMonth

/** Les dépenses du mois : le total, sa répartition, puis chaque ligne, par jour. */
@Composable
internal fun OngletDepenses(
    suivi: SuiviMois,
    depenses: List<Depense>,
    aujourdhui: LocalDate,
    devise: Devise,
    onNoter: () -> Unit,
    onEditer: (Depense) -> Unit,
) {
    val parJour = remember(depenses, aujourdhui) {
        depenses.filter { YearMonth.from(it.date) == YearMonth.from(aujourdhui) }
            .sortedWith(compareByDescending<Depense> { it.date }.thenByDescending { it.id })
            .groupBy { it.date }
            .toList()
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item("resume") { CarteResume(suivi, devise) }

        item("noter") {
            Button(
                onClick = onNoter,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Default.Add, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(texte(Cle.JOUR_BOUTON))
            }
        }

        if (parJour.isEmpty()) {
            item("vide") {
                EtatVide(texte(Cle.DEPENSES_VIDE_TITRE), texte(Cle.RYTHME_VIDE))
            }
        }

        items(parJour, key = { (jour, _) -> "jour-$jour" }) { (jour, lignes) ->
            Carte {
                LigneValeur(
                    libelleJour(jour, aujourdhui),
                    montantExact(lignes.sumOf { it.montant }, devise),
                    gras = true,
                )
                SeparateurLeger()
                lignes.forEach { depense -> LigneDepense(depense, devise) { onEditer(depense) } }
            }
        }
    }
}

@Composable
private fun LigneDepense(depense: Depense, devise: Devise, onClic: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClic)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                depense.note.ifBlank { depense.categorie.libelle },
                style = MaterialTheme.typography.bodyLarge,
            )
            if (depense.note.isNotBlank()) {
                Text(
                    depense.categorie.libelle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Text(montantExact(depense.montant, devise), style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun CarteResume(suivi: SuiviMois, devise: Devise) {
    val couleur = couleurRythme(suivi.etat)
    Carte(couleurAccent = couleur) {
        TitreSection(texte(Cle.DEPENSES_TITRE))
        Spacer(Modifier.height(12.dp))
        JaugeIndicateur(suivi.progression, 1f, couleur)
        LigneValeur(
            texte(Cle.DEPENSES_TOTAL),
            Formats.montant(suivi.depense, devise),
            gras = true,
        )
        LigneValeur(texte(Cle.DEPENSES_BUDGET), Formats.montant(suivi.budget, devise))
        suivi.prevision?.let {
            LigneValeur(
                texte(Cle.DEPENSES_PREVISION),
                Formats.montant(it, devise),
                couleurValeur = couleur,
            )
        }
        suivi.moisPrecedent?.let {
            LigneValeur(texte(Cle.DEPENSES_MOIS_PRECEDENT), Formats.montant(it, devise))
        }
        if (suivi.parCategorie.isNotEmpty()) {
            SeparateurLeger()
            suivi.parCategorie.forEach { (categorie, montant) ->
                LigneValeur(categorie.libelle, Formats.montant(montant, devise))
            }
        }
        // Un budget au prorata surprend si l'on ne dit pas d'où il vient.
        if (suivi.depense > 0.0 && suivi.debut.dayOfMonth > 1) {
            Spacer(Modifier.height(6.dp))
            Text(
                texte(Cle.JOUR_COMPTE_DEPUIS, LocalTextes.current.jourTexte(suivi.debut)),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/**
 * Saisie d'une dépense. Le clavier s'ouvre sur le montant et tout le reste est
 * prérempli : taper un nombre puis valider au clavier suffit.
 */
@Composable
fun DialogueDepense(
    initiale: Depense?,
    aujourdhui: LocalDate,
    devise: Devise,
    habituelles: List<Depense>,
    categorieParDefaut: CategorieDepense,
    onFermer: () -> Unit,
    onValider: (Depense) -> Unit,
    onSupprimer: (() -> Unit)?,
) {
    var montant by rememberSaveable { mutableStateOf(initiale?.montant?.versSaisie() ?: "") }
    var categorie by rememberSaveable { mutableStateOf(initiale?.categorie ?: categorieParDefaut) }
    var date by rememberSaveable { mutableStateOf(initiale?.date ?: aujourdhui) }
    var note by rememberSaveable { mutableStateOf(initiale?.note ?: "") }
    val focus = remember { FocusRequester() }

    LaunchedEffect(Unit) { if (initiale == null) focus.requestFocus() }

    val jours = remember(aujourdhui, initiale) {
        val recents = listOf(aujourdhui, aujourdhui.minusDays(1), aujourdhui.minusDays(2))
        (recents + listOfNotNull(initiale?.date)).distinct()
    }

    fun valider() {
        if (montant.versMontant() <= 0) return
        onValider(
            Depense(
                id = initiale?.id ?: 0L,
                montant = montant.versMontant(),
                categorie = categorie,
                date = date,
                note = note.trim(),
            ),
        )
    }

    DialogueEdition(
        titre = texte(if (initiale == null) Cle.DEPENSE_NOUVELLE else Cle.DEPENSE_MODIFIER),
        valide = montant.versMontant() > 0,
        onFermer = onFermer,
        onValider = ::valider,
        onSupprimer = onSupprimer,
    ) {
        ChampMontant(
            texte(Cle.CHAMP_MONTANT), montant, { montant = it }, devise,
            focus = focus, onTermine = ::valider,
        )
        if (habituelles.isNotEmpty()) {
            Column {
                Text(
                    texte(Cle.DEPENSE_HABITUELLES),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    habituelles.forEach { modele ->
                        val nom = modele.note.ifBlank { modele.categorie.libelle }
                        SuggestionChip(
                            onClick = { onValider(modele.copy(date = date)) },
                            label = { Text("$nom · ${montantExact(modele.montant, devise)}") },
                            shape = MaterialTheme.shapes.small,
                        )
                    }
                }
            }
        }
        SelecteurOptions(
            texte(Cle.CHAMP_CATEGORIE), CategorieDepense.entries, categorie, { it.libelle },
            { categorie = it },
        )
        SelecteurOptions(
            texte(Cle.DEPENSE_QUAND), jours, date, { libelleJour(it, aujourdhui) }, { date = it },
        )
        ChampTexte(texte(Cle.DEPENSE_NOTE), note, { note = it })
    }
}

@Composable
private fun libelleJour(jour: LocalDate, aujourdhui: LocalDate): String = when (jour) {
    aujourdhui -> texte(Cle.QUAND_AUJOURDHUI)
    aujourdhui.minusDays(1) -> texte(Cle.QUAND_HIER)
    aujourdhui.minusDays(2) -> texte(Cle.QUAND_AVANT_HIER)
    else -> LocalTextes.current.jourTexte(jour)
}

/** Un café à 2,50 € ne doit pas s'afficher 2 € : les centimes ne sortent que s'ils existent. */
private fun montantExact(montant: Double, devise: Devise): String =
    Formats.montant(montant, devise, if (montant % 1.0 == 0.0) 0 else devise.decimales)
