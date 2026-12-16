package app.monbudget.android.ui.screens.budget

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import app.monbudget.android.core.Formats
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.SuiviMois
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.model.TypeObjectif
import app.monbudget.android.ui.components.BarreEmpilee
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.ChampMontant
import app.monbudget.android.ui.components.ChampTexte
import app.monbudget.android.ui.components.EtatVide
import app.monbudget.android.ui.components.JaugeIndicateur
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.Puce
import app.monbudget.android.ui.components.Segment
import app.monbudget.android.ui.components.SelecteurOptions
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.components.versMontant
import app.monbudget.android.ui.components.versSaisie
import app.monbudget.android.ui.theme.financeCouleurs
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import java.time.LocalDate

private val ONGLETS = listOf(
    Cle.BUDGET_ONGLET_DEPENSES,
    Cle.BUDGET_ONGLET_CHARGES,
    Cle.BUDGET_ONGLET_DETTES,
    Cle.BUDGET_ONGLET_OBJECTIFS,
)

/** Écran de saisie : tout ce que l'utilisateur possède, doit, ou vise. */
@Composable
fun BudgetEcran(
    analyse: AnalyseFinanciere,
    suivi: SuiviMois,
    depenses: List<Depense>,
    aujourdhui: LocalDate,
    charges: List<ChargeFixe>,
    dettes: List<Dette>,
    objectifs: List<Objectif>,
    onNoterDepense: () -> Unit,
    onEditerDepense: (Depense) -> Unit,
    onAjouterCharge: (ChargeFixe) -> Unit,
    onModifierCharge: (ChargeFixe) -> Unit,
    onSupprimerCharge: (ChargeFixe) -> Unit,
    onAjouterDette: (Dette) -> Unit,
    onModifierDette: (Dette) -> Unit,
    onSupprimerDette: (Dette) -> Unit,
    onAjouterObjectif: (Objectif) -> Unit,
    onModifierObjectif: (Objectif) -> Unit,
    onSupprimerObjectif: (Objectif) -> Unit,
    modifier: Modifier = Modifier,
) {
    var onglet by remember { mutableIntStateOf(0) }
    val devise = analyse.devise

    Column(modifier.fillMaxWidth()) {
        // Quatre libellés traduits ne tiennent pas côte à côte sur un petit écran.
        PrimaryScrollableTabRow(
            selectedTabIndex = onglet,
            containerColor = MaterialTheme.colorScheme.background,
            edgePadding = 8.dp,
        ) {
            ONGLETS.forEachIndexed { index, cle ->
                Tab(
                    selected = onglet == index,
                    onClick = { onglet = index },
                    text = { Text(texte(cle), style = MaterialTheme.typography.titleSmall) },
                )
            }
        }
        when (onglet) {
            0 -> OngletDepenses(suivi, depenses, aujourdhui, devise, onNoterDepense, onEditerDepense)
            1 -> OngletCharges(analyse, charges, devise, onAjouterCharge, onModifierCharge, onSupprimerCharge)
            2 -> OngletDettes(analyse, dettes, devise, onAjouterDette, onModifierDette, onSupprimerDette)
            else -> OngletObjectifs(analyse, objectifs, devise, onAjouterObjectif, onModifierObjectif, onSupprimerObjectif)
        }
    }
}

// ---------------------------------------------------------------------------
// Charges
// ---------------------------------------------------------------------------

@Composable
private fun OngletCharges(
    analyse: AnalyseFinanciere,
    charges: List<ChargeFixe>,
    devise: Devise,
    onAjouter: (ChargeFixe) -> Unit,
    onModifier: (ChargeFixe) -> Unit,
    onSupprimer: (ChargeFixe) -> Unit,
) {
    var edition by remember { mutableStateOf<ChargeFixe?>(null) }
    var creation by remember { mutableStateOf(false) }

    val essentielles = charges.filter { it.essentielle }
    val confort = charges.filterNot { it.essentielle }
    val totalEssentiel = essentielles.sumOf { it.montantMensualise }
    val totalConfort = confort.sumOf { it.montantMensualise }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item("resume") {
            Carte {
                TitreSection(
                    texte(Cle.CHARGES_TITRE),
                    texte(Cle.CHARGES_SOUS_TITRE),
                )
                Spacer(Modifier.height(14.dp))
                BarreEmpilee(
                    listOf(
                        Segment(texte(Cle.CHARGES_ESSENTIELLES), totalEssentiel, financeCouleurs.intouchable),
                        Segment(texte(Cle.CHARGES_CONFORT), totalConfort, financeCouleurs.libre),
                    ),
                )
                Spacer(Modifier.height(12.dp))
                LigneValeur(
                    texte(Cle.CHARGES_ESSENTIELLES), Formats.montant(totalEssentiel, devise),
                    accent = financeCouleurs.intouchable,
                )
                LigneValeur(
                    texte(Cle.CHARGES_CONFORT_LOISIRS), Formats.montant(totalConfort, devise),
                    accent = financeCouleurs.libre,
                )
                SeparateurLeger()
                LigneValeur(
                    texte(Cle.CHARGES_TOTAL),
                    Formats.montant(totalEssentiel + totalConfort, devise),
                    gras = true,
                )
            }
        }

        item("ajouter") {
            Button(
                onClick = { creation = true },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Default.Add, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(texte(Cle.CHARGES_AJOUTER))
            }
        }

        if (charges.isEmpty()) {
            item("vide") {
                EtatVide(
                    texte(Cle.CHARGES_VIDE_TITRE),
                    texte(Cle.CHARGES_VIDE_MSG),
                )
            }
        }

        items(charges, key = { "ch-${it.id}" }) { charge ->
            LigneCharge(charge, devise, onClic = { edition = charge }, onBasculer = {
                onModifier(charge.copy(active = !charge.active))
            })
        }
    }

    if (creation) {
        DialogueCharge(
            initiale = null,
            devise = devise,
            onFermer = { creation = false },
            onValider = { onAjouter(it); creation = false },
            onSupprimer = null,
        )
    }
    edition?.let { charge ->
        DialogueCharge(
            initiale = charge,
            devise = devise,
            onFermer = { edition = null },
            onValider = { onModifier(it); edition = null },
            onSupprimer = { onSupprimer(charge); edition = null },
        )
    }
}

@Composable
private fun LigneCharge(
    charge: ChargeFixe,
    devise: Devise,
    onClic: () -> Unit,
    onBasculer: () -> Unit,
) {
    val couleur = if (charge.essentielle) financeCouleurs.intouchable else financeCouleurs.libre
    Carte {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(if (charge.active) couleur else MaterialTheme.colorScheme.outline),
            )
            Spacer(Modifier.width(12.dp))
            Column(
                Modifier
                    .weight(1f)
                    .clickable(onClick = onClic),
            ) {
                Text(
                    charge.libelle,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (charge.active) null else TextDecoration.LineThrough,
                )
                Text(
                    texte(Cle.CHARGE_LIGNE_META, charge.categorie.libelle, charge.periodicite.libelle),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    Formats.montant(charge.montantMensualise, devise),
                    style = MaterialTheme.typography.titleMedium,
                    color = if (charge.active) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (charge.periodicite != Periodicite.MENSUELLE) {
                    Text(
                        texte(
                            Cle.CHARGE_LIGNE_PERIODIQUE,
                            Formats.montant(charge.montant, devise),
                            charge.periodicite.libelle.lowercase(),
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.width(4.dp))
            Switch(checked = charge.active, onCheckedChange = { onBasculer() })
        }
    }
}

@Composable
private fun DialogueCharge(
    initiale: ChargeFixe?,
    devise: Devise,
    onFermer: () -> Unit,
    onValider: (ChargeFixe) -> Unit,
    onSupprimer: (() -> Unit)?,
) {
    var libelle by remember { mutableStateOf(initiale?.libelle ?: "") }
    var montant by remember { mutableStateOf(initiale?.montant?.versSaisie() ?: "") }
    var categorie by remember { mutableStateOf(initiale?.categorie ?: CategorieCharge.ABONNEMENT) }
    var periodicite by remember { mutableStateOf(initiale?.periodicite ?: Periodicite.MENSUELLE) }
    var essentielle by remember { mutableStateOf(initiale?.essentielle ?: categorie.essentielleParDefaut) }

    DialogueEdition(
        titre = texte(if (initiale == null) Cle.CHARGE_NOUVELLE else Cle.CHARGE_MODIFIER),
        valide = libelle.isNotBlank() && montant.versMontant() > 0,
        onFermer = onFermer,
        onValider = {
            onValider(
                (initiale ?: ChargeFixe(libelle = "", montant = 0.0, categorie = categorie)).copy(
                    libelle = libelle.trim(),
                    montant = montant.versMontant(),
                    categorie = categorie,
                    periodicite = periodicite,
                    essentielle = essentielle,
                ),
            )
        },
        onSupprimer = onSupprimer,
    ) {
        ChampTexte(texte(Cle.CHAMP_INTITULE), libelle, { libelle = it })
        ChampMontant(texte(Cle.CHAMP_MONTANT), montant, { montant = it }, devise)
        SelecteurOptions(
            texte(Cle.CHAMP_CATEGORIE), CategorieCharge.entries, categorie, { it.libelle },
            {
                categorie = it
                essentielle = it.essentielleParDefaut
            },
        )
        SelecteurOptions(
            texte(Cle.CHAMP_PERIODICITE),
            Periodicite.entries,
            periodicite,
            { it.libelle },
            { periodicite = it },
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(texte(Cle.CHARGE_INCOMPRESSIBLE), style = MaterialTheme.typography.titleSmall)
                Text(
                    texte(Cle.CHARGE_INCOMPRESSIBLE_AIDE),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Switch(checked = essentielle, onCheckedChange = { essentielle = it })
        }
    }
}

// ---------------------------------------------------------------------------
// Dettes
// ---------------------------------------------------------------------------

@Composable
private fun OngletDettes(
    analyse: AnalyseFinanciere,
    dettes: List<Dette>,
    devise: Devise,
    onAjouter: (Dette) -> Unit,
    onModifier: (Dette) -> Unit,
    onSupprimer: (Dette) -> Unit,
) {
    var edition by remember { mutableStateOf<Dette?>(null) }
    var creation by remember { mutableStateOf(false) }

    val capital = dettes.sumOf { it.capitalRestant }
    val mensualites = dettes.sumOf { it.mensualite }
    val interets = dettes.sumOf { it.interetsMensuels }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item("resume") {
            Carte(couleurAccent = if (interets > 0) financeCouleurs.alerte else null) {
                TitreSection(
                    texte(Cle.DETTES_TITRE),
                    texte(Cle.DETTES_SOUS_TITRE),
                )
                Spacer(Modifier.height(12.dp))
                LigneValeur(texte(Cle.DETTES_CAPITAL_TOTAL), Formats.montant(capital, devise), gras = true)
                LigneValeur(texte(Cle.DETTES_MENSUALITES), Formats.montant(mensualites, devise))
                LigneValeur(
                    texte(Cle.DETTES_INTERETS_MOIS),
                    Formats.montant(interets, devise),
                    couleurValeur = financeCouleurs.negatif,
                )
                if (interets > 0) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        texte(Cle.DETTES_INTERETS_AN, Formats.montant(interets * 12, devise)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        item("ajouter") {
            Button(
                onClick = { creation = true },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Default.Add, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(texte(Cle.DETTES_AJOUTER))
            }
        }
        if (dettes.isEmpty()) {
            item("vide") {
                EtatVide(
                    texte(Cle.DETTES_VIDE_TITRE),
                    texte(Cle.DETTES_VIDE_MSG),
                )
            }
        }
        items(dettes, key = { "de-${it.id}" }) { dette ->
            LigneDette(dette, devise) { edition = dette }
        }
    }

    if (creation) {
        DialogueDette(null, devise, { creation = false }, { onAjouter(it); creation = false }, null)
    }
    edition?.let { dette ->
        DialogueDette(
            dette, devise, { edition = null },
            { onModifier(it); edition = null },
            { onSupprimer(dette); edition = null },
        )
    }
}

@Composable
private fun LigneDette(dette: Dette, devise: Devise, onClic: () -> Unit) {
    val couleur = if (dette.type.critique) financeCouleurs.critique else financeCouleurs.intouchable
    Carte(couleurAccent = if (dette.type.critique) couleur else null) {
        Column(Modifier.clickable(onClick = onClic)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(dette.libelle, style = MaterialTheme.typography.titleMedium)
                    Text(
                        dette.type.libelle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Puce(Formats.points(dette.tauxAnnuel), couleur)
            }
            Spacer(Modifier.height(10.dp))
            LigneValeur(texte(Cle.DETTE_CAPITAL_RESTANT), Formats.montant(dette.capitalRestant, devise))
            LigneValeur(texte(Cle.DETTE_MENSUALITE), Formats.montant(dette.mensualite, devise))
            LigneValeur(
                texte(Cle.DETTE_DONT_INTERETS),
                Formats.montant(dette.interetsMensuels, devise),
                couleurValeur = financeCouleurs.negatif,
            )
            if (dette.mensualite > 0) {
                Spacer(Modifier.height(6.dp))
                JaugeIndicateur(
                    remplissage = (dette.amortissementMensuel / dette.mensualite).toFloat(),
                    cible = 1f,
                    couleur = financeCouleurs.positif,
                    hauteur = 6,
                )
                Text(
                    texte(Cle.DETTE_PART_CAPITAL),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun DialogueDette(
    initiale: Dette?,
    devise: Devise,
    onFermer: () -> Unit,
    onValider: (Dette) -> Unit,
    onSupprimer: (() -> Unit)?,
) {
    var libelle by remember { mutableStateOf(initiale?.libelle ?: "") }
    var capital by remember { mutableStateOf(initiale?.capitalRestant?.versSaisie() ?: "") }
    var mensualite by remember { mutableStateOf(initiale?.mensualite?.versSaisie() ?: "") }
    var taux by remember { mutableStateOf(initiale?.tauxAnnuel?.versSaisie() ?: "") }
    var type by remember { mutableStateOf(initiale?.type ?: TypeDette.CONSOMMATION) }

    DialogueEdition(
        titre = texte(if (initiale == null) Cle.DETTE_NOUVELLE else Cle.DETTE_MODIFIER),
        valide = libelle.isNotBlank() && mensualite.versMontant() > 0,
        onFermer = onFermer,
        onValider = {
            onValider(
                (initiale ?: Dette(libelle = "", capitalRestant = 0.0, mensualite = 0.0, tauxAnnuel = 0.0)).copy(
                    libelle = libelle.trim(),
                    capitalRestant = capital.versMontant(),
                    mensualite = mensualite.versMontant(),
                    tauxAnnuel = taux.versMontant(),
                    type = type,
                ),
            )
        },
        onSupprimer = onSupprimer,
    ) {
        ChampTexte(texte(Cle.CHAMP_INTITULE), libelle, { libelle = it })
        SelecteurOptions(texte(Cle.CHAMP_TYPE), TypeDette.entries, type, { it.libelle }, { type = it })
        ChampMontant(texte(Cle.DETTES_CAPITAL_TOTAL), capital, { capital = it }, devise)
        ChampMontant(texte(Cle.DETTE_MENSUALITE), mensualite, { mensualite = it }, devise)
        ChampMontant(
            texte(Cle.CHAMP_TAUX_ANNUEL), taux, { taux = it },
            devise = Devise("PCT", "%", decimales = 2),
            aide = texte(Cle.CHAMP_TAUX_AIDE),
        )
    }
}

// ---------------------------------------------------------------------------
// Objectifs
// ---------------------------------------------------------------------------

@Composable
private fun OngletObjectifs(
    analyse: AnalyseFinanciere,
    objectifs: List<Objectif>,
    devise: Devise,
    onAjouter: (Objectif) -> Unit,
    onModifier: (Objectif) -> Unit,
    onSupprimer: (Objectif) -> Unit,
) {
    var edition by remember { mutableStateOf<Objectif?>(null) }
    var creation by remember { mutableStateOf(false) }
    val capaciteMensuelle = analyse.allocation.montantEpargne + analyse.allocation.montantInvestissement

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item("resume") {
            Carte(couleurAccent = financeCouleurs.epargne) {
                TitreSection(
                    texte(Cle.OBJECTIFS_TITRE),
                    texte(Cle.OBJECTIFS_SOUS_TITRE),
                )
                Spacer(Modifier.height(12.dp))
                LigneValeur(
                    texte(Cle.OBJECTIFS_CAPACITE),
                    Formats.montant(capaciteMensuelle, devise),
                    gras = true,
                )
                LigneValeur(
                    texte(Cle.OBJECTIFS_RESTE_FINANCER),
                    Formats.montant(objectifs.sumOf { it.restantAFinancer }, devise),
                )
            }
        }
        item("ajouter") {
            Button(
                onClick = { creation = true },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(Icons.Default.Add, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(texte(Cle.OBJECTIFS_AJOUTER))
            }
        }
        if (objectifs.isEmpty()) {
            item("vide") {
                EtatVide(
                    texte(Cle.OBJECTIFS_VIDE_TITRE),
                    texte(Cle.OBJECTIFS_VIDE_MSG),
                )
            }
        }
        items(objectifs, key = { "ob-${it.id}" }) { objectif ->
            LigneObjectif(objectif, devise, capaciteMensuelle) { edition = objectif }
        }
    }

    if (creation) {
        DialogueObjectif(null, devise, { creation = false }, { onAjouter(it); creation = false }, null)
    }
    edition?.let { objectif ->
        DialogueObjectif(
            objectif, devise, { edition = null },
            { onModifier(it); edition = null },
            { onSupprimer(objectif); edition = null },
        )
    }
}

@Composable
private fun LigneObjectif(
    objectif: Objectif,
    devise: Devise,
    capaciteMensuelle: Double,
    onClic: () -> Unit,
) {
    val couleur = if (objectif.atteint) financeCouleurs.excellent else financeCouleurs.epargne
    val moisRestants = if (capaciteMensuelle > 0) {
        Math.ceil(objectif.restantAFinancer / capaciteMensuelle).toInt()
    } else null

    Carte(couleurAccent = couleur) {
        Column(Modifier.clickable(onClick = onClic)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(objectif.libelle, style = MaterialTheme.typography.titleMedium)
                    Text(
                        objectif.type.libelle,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Text(
                    texte(Cle.POURCENT_ENTIER, (objectif.progression * 100).toInt()),
                    style = MaterialTheme.typography.titleLarge,
                    color = couleur,
                )
            }
            Spacer(Modifier.height(10.dp))
            JaugeIndicateur(objectif.progression, 1f, couleur)
            Spacer(Modifier.height(4.dp))
            LigneValeur(
                texte(Cle.OBJECTIF_AVANCEMENT),
                texte(
                    Cle.OBJECTIF_SUR,
                    Formats.montant(objectif.montantActuel, devise),
                    Formats.montant(objectif.montantCible, devise),
                ),
            )
            if (!objectif.atteint && moisRestants != null && moisRestants > 0) {
                Text(
                    texte(Cle.OBJECTIF_ATTEINT_DANS, LocalTextes.current.dureeTexte(moisRestants)),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun DialogueObjectif(
    initiale: Objectif?,
    devise: Devise,
    onFermer: () -> Unit,
    onValider: (Objectif) -> Unit,
    onSupprimer: (() -> Unit)?,
) {
    var libelle by remember { mutableStateOf(initiale?.libelle ?: "") }
    var cible by remember { mutableStateOf(initiale?.montantCible?.versSaisie() ?: "") }
    var actuel by remember { mutableStateOf(initiale?.montantActuel?.versSaisie() ?: "") }
    var type by remember { mutableStateOf(initiale?.type ?: TypeObjectif.PROJET) }

    DialogueEdition(
        titre = texte(if (initiale == null) Cle.OBJECTIF_NOUVEAU else Cle.OBJECTIF_MODIFIER),
        valide = libelle.isNotBlank() && cible.versMontant() > 0,
        onFermer = onFermer,
        onValider = {
            onValider(
                (initiale ?: Objectif(libelle = "", montantCible = 0.0)).copy(
                    libelle = libelle.trim(),
                    montantCible = cible.versMontant(),
                    montantActuel = actuel.versMontant(),
                    type = type,
                ),
            )
        },
        onSupprimer = onSupprimer,
    ) {
        ChampTexte(texte(Cle.CHAMP_INTITULE), libelle, { libelle = it })
        SelecteurOptions(texte(Cle.CHAMP_TYPE), TypeObjectif.entries, type, { it.libelle }, { type = it })
        ChampMontant(texte(Cle.CHAMP_MONTANT_VISE), cible, { cible = it }, devise)
        ChampMontant(texte(Cle.CHAMP_DEJA_REUNI), actuel, { actuel = it }, devise)
    }
}

// ---------------------------------------------------------------------------
// Coquille de dialogue commune
// ---------------------------------------------------------------------------

@Composable
internal fun DialogueEdition(
    titre: String,
    valide: Boolean,
    onFermer: () -> Unit,
    onValider: () -> Unit,
    onSupprimer: (() -> Unit)?,
    contenu: @Composable () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onFermer,
        // Sans cela le clavier recouvre les boutons : il faut le replier pour enregistrer.
        modifier = Modifier.imePadding(),
        properties = DialogProperties(decorFitsSystemWindows = false),
        title = { Text(titre, style = MaterialTheme.typography.headlineSmall) },
        text = {
            Column(
                Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) { contenu() }
        },
        confirmButton = {
            Button(onClick = onValider, enabled = valide, shape = MaterialTheme.shapes.small) {
                Text(texte(Cle.ACTION_ENREGISTRER))
            }
        },
        dismissButton = {
            Row {
                if (onSupprimer != null) {
                    IconButton(onClick = onSupprimer) {
                        Icon(
                            Icons.Default.Delete,
                            texte(Cle.ACTION_SUPPRIMER),
                            tint = MaterialTheme.colorScheme.error,
                        )
                    }
                }
                TextButton(onClick = onFermer) { Text(texte(Cle.ACTION_ANNULER)) }
            }
        },
        shape = MaterialTheme.shapes.large,
    )
}
