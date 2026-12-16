package app.monbudget.android.ui.screens.reglages

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import app.monbudget.android.BuildConfig
import app.monbudget.android.core.Formats
import app.monbudget.android.data.prefs.ThemePreference
import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.model.ProfilRisque
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.SituationPro
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.ui.EtatSauvegarde
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.ChampMontant
import app.monbudget.android.ui.components.ChampTexte
import app.monbudget.android.ui.components.CompteurEntier
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.SelecteurOptions
import app.monbudget.android.ui.components.SeparateurLeger
import app.monbudget.android.ui.components.TitreSection
import app.monbudget.android.ui.components.versMontant
import app.monbudget.android.ui.components.versSaisie
import app.monbudget.android.ui.i18n.description
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.domain.i18n.nomVille
import app.monbudget.android.domain.i18n.pays
import app.monbudget.android.domain.i18n.villeComplete
import app.monbudget.android.data.prefs.LanguePreference

/**
 * Réglages : le profil est modifiable dans son intégralité, parce qu'une situation
 * financière change — un déménagement, une naissance, un changement de poste
 * doivent pouvoir être répercutés en trente secondes.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReglagesEcran(
    profil: ProfilUtilisateur,
    theme: ThemePreference,
    onProfil: (ProfilUtilisateur) -> Unit,
    onTheme: (ThemePreference) -> Unit,
    langue: LanguePreference,
    onLangue: (LanguePreference) -> Unit,
    onEnregistrerSnapshot: () -> Unit,
    sauvegarde: EtatSauvegarde,
    onExporter: (Uri) -> Unit,
    onOuvrirSauvegarde: (Uri) -> Unit,
    onEchecSauvegarde: () -> Unit,
    onReinitialiser: () -> Unit,
    onRetour: () -> Unit,
) {
    var brouillon by remember(profil) { mutableStateOf(profil) }
    var revenuNet by remember(profil) { mutableStateOf(profil.revenuNetMensuel.versSaisie()) }
    var complement by remember(profil) { mutableStateOf(profil.revenusComplementaires.versSaisie()) }
    var variable by remember(profil) { mutableStateOf(profil.revenusVariables.versSaisie()) }
    var loyer by remember(profil) { mutableStateOf(profil.loyer.versSaisie()) }
    var chargesLogement by remember(profil) { mutableStateOf(profil.chargesLogement.versSaisie()) }
    var epargne by remember(profil) { mutableStateOf(profil.epargneDisponible.versSaisie()) }
    var investi by remember(profil) { mutableStateOf(profil.patrimoineInvesti.versSaisie()) }
    var inflation by remember(profil) { mutableStateOf(profil.inflationPersonnalisee?.versSaisie() ?: "") }
    var rechercheVille by remember { mutableStateOf("") }
    var confirmationReset by remember { mutableStateOf(false) }
    var enregistre by remember { mutableStateOf(false) }
    val textes = LocalTextes.current

    val ville = ReferentielVilles.parId(brouillon.villeId)
    val devise = ville.devise

    fun consolider(): ProfilUtilisateur = brouillon.copy(
        revenuNetMensuel = revenuNet.versMontant(),
        revenusComplementaires = complement.versMontant(),
        revenusVariables = variable.versMontant(),
        loyer = loyer.versMontant(),
        chargesLogement = chargesLogement.versMontant(),
        epargneDisponible = epargne.versMontant(),
        patrimoineInvesti = investi.versMontant(),
        inflationPersonnalisee = inflation.versMontant().takeIf { it > 0.0 },
        onboardingTermine = true,
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(texte(Cle.REGLAGES_TITRE)) },
                navigationIcon = {
                    IconButton(onClick = onRetour) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, texte(Cle.ACTION_RETOUR))
                    }
                },
            )
        },
    ) { interieur ->
        LazyColumn(
            Modifier
                .fillMaxWidth()
                .padding(interieur),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item("identite") {
                Carte {
                    TitreSection(texte(Cle.REGLAGES_IDENTITE))
                    Spacer(Modifier.height(14.dp))
                    ChampTexte(
                        libelle = texte(Cle.CHAMP_PRENOM),
                        valeur = brouillon.prenom,
                        onValeurChange = { brouillon = brouillon.copy(prenom = it) },
                    )
                    Spacer(Modifier.height(10.dp))
                    CompteurEntier(
                        texte(Cle.CHAMP_AGE), brouillon.age,
                        { brouillon = brouillon.copy(age = it) },
                        minimum = 16, maximum = 99,
                    )
                    CompteurEntier(
                        texte(Cle.CHAMP_ADULTES), brouillon.nbAdultes,
                        { brouillon = brouillon.copy(nbAdultes = it) },
                        minimum = 1, maximum = 6,
                    )
                    CompteurEntier(
                        texte(Cle.CHAMP_ENFANTS), brouillon.nbEnfants,
                        { brouillon = brouillon.copy(nbEnfants = it) },
                        minimum = 0, maximum = 10,
                    )
                    Spacer(Modifier.height(10.dp))
                    SelecteurOptions(
                        texte(Cle.CHAMP_SITUATION), SituationPro.entries, brouillon.situation, { it.libelle },
                        { brouillon = brouillon.copy(situation = it) },
                    )
                }
            }

            item("ville") {
                Carte {
                    TitreSection(
                        texte(Cle.REGLAGES_VILLE_TITRE),
                        texte(
                            Cle.REGLAGES_VILLE_SOUS,
                            textes.villeComplete(ville),
                            Formats.points(ville.inflationAnnuelle),
                        ),
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = rechercheVille,
                        onValueChange = { rechercheVille = it },
                        label = { Text(texte(Cle.REGLAGES_CHANGER_VILLE)) },
                        singleLine = true,
                        shape = MaterialTheme.shapes.small,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            if (rechercheVille.isNotBlank()) {
                items(ReferentielVilles.rechercher(rechercheVille, textes).take(12), key = { it.id }) { candidate ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.small)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                brouillon = brouillon.copy(villeId = candidate.id)
                                rechercheVille = ""
                            }
                            .padding(horizontal = 14.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(textes.nomVille(candidate), style = MaterialTheme.typography.titleMedium)
                            Text(
                                textes.pays(candidate),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (candidate.id == brouillon.villeId) {
                            Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }

            item("revenus") {
                Carte {
                    TitreSection(texte(Cle.REGLAGES_REVENUS))
                    Spacer(Modifier.height(14.dp))
                    ChampMontant(texte(Cle.CHAMP_REVENU_NET), revenuNet, { revenuNet = it }, devise)
                    Spacer(Modifier.height(10.dp))
                    ChampMontant(
                        texte(Cle.CHAMP_REVENUS_COMPLEMENTAIRES),
                        complement,
                        { complement = it },
                        devise,
                    )
                    Spacer(Modifier.height(10.dp))
                    ChampMontant(texte(Cle.CHAMP_REVENUS_VARIABLES), variable, { variable = it }, devise)
                    Spacer(Modifier.height(12.dp))
                    SelecteurOptions(
                        texte(Cle.CHAMP_STABILITE), StabiliteRevenu.entries, brouillon.stabiliteRevenu,
                        { it.libelle },
                        { brouillon = brouillon.copy(stabiliteRevenu = it) },
                    )
                }
            }

            item("logement") {
                Carte {
                    TitreSection(texte(Cle.REGLAGES_LOGEMENT))
                    Spacer(Modifier.height(12.dp))
                    SelecteurOptions(
                        null, StatutLogement.entries, brouillon.statutLogement, { it.libelle },
                        { brouillon = brouillon.copy(statutLogement = it) },
                    )
                    Spacer(Modifier.height(12.dp))
                    ChampMontant(texte(Cle.CHAMP_LOYER), loyer, { loyer = it }, devise)
                    Spacer(Modifier.height(10.dp))
                    ChampMontant(
                        texte(Cle.LIGNE_CHARGES_LOGEMENT),
                        chargesLogement,
                        { chargesLogement = it },
                        devise,
                    )
                }
            }

            item("patrimoine") {
                Carte {
                    TitreSection(texte(Cle.REGLAGES_PATRIMOINE))
                    Spacer(Modifier.height(14.dp))
                    ChampMontant(texte(Cle.CHAMP_EPARGNE_DISPONIBLE), epargne, { epargne = it }, devise)
                    Spacer(Modifier.height(10.dp))
                    ChampMontant(texte(Cle.CHAMP_PATRIMOINE_INVESTI), investi, { investi = it }, devise)
                    Spacer(Modifier.height(12.dp))
                    SelecteurOptions(
                        texte(Cle.CHAMP_PROFIL_RISQUE), ProfilRisque.entries, brouillon.profilRisque, { it.libelle },
                        { brouillon = brouillon.copy(profilRisque = it) },
                        description = {
                            texte(
                                Cle.REGLAGES_RISQUE_DETAIL,
                                it.description,
                                Formats.points(it.rendementAnnuel),
                            )
                        },
                    )
                    Spacer(Modifier.height(6.dp))
                    CompteurEntier(
                        texte(Cle.CHAMP_AGE_RETRAITE), brouillon.ageRetraite,
                        { brouillon = brouillon.copy(ageRetraite = it) },
                        minimum = 45, maximum = 75,
                    )
                }
            }

            item("inflation") {
                Carte {
                    TitreSection(
                        texte(Cle.REGLAGES_INFLATION_TITRE),
                        texte(
                            Cle.REGLAGES_INFLATION_SOUS,
                            Formats.points(ville.inflationAnnuelle),
                        ),
                    )
                    Spacer(Modifier.height(12.dp))
                    ChampMontant(
                        texte(Cle.PROJ_INFLATION_ANNUELLE), inflation, { inflation = it },
                        devise = app.monbudget.android.domain.model.Devise("PCT", "%", decimales = 2),
                        aide = texte(Cle.REGLAGES_INFLATION_AIDE),
                    )
                }
            }

            item("langue") {
                Carte {
                    TitreSection(
                        texte(Cle.REGLAGES_LANGUE_TITRE),
                        texte(Cle.REGLAGES_LANGUE_SOUS),
                    )
                    Spacer(Modifier.height(12.dp))
                    SelecteurOptions(
                        null, LanguePreference.entries, langue, { texte(it.cleLibelle) }, onLangue,
                    )
                }
            }

            item("apparence") {
                Carte {
                    TitreSection(texte(Cle.REGLAGES_APPARENCE))
                    Spacer(Modifier.height(12.dp))
                    SelecteurOptions(
                        null, ThemePreference.entries, theme, { it.libelle }, onTheme,
                    )
                }
            }

            item("enregistrer") {
                Column {
                    Button(
                        onClick = {
                            onProfil(consolider())
                            enregistre = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = MaterialTheme.shapes.small,
                    ) { Text(texte(Cle.REGLAGES_ENREGISTRER)) }
                    if (enregistre) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            texte(Cle.REGLAGES_ENREGISTRE),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }

            item("suivi") {
                Carte {
                    TitreSection(
                        texte(Cle.REGLAGES_SUIVI_TITRE),
                        texte(Cle.REGLAGES_SUIVI_SOUS),
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = onEnregistrerSnapshot,
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.small,
                    ) { Text(texte(Cle.REGLAGES_SUIVI_BOUTON)) }
                }
            }

            item("sauvegarde") {
                CarteSauvegarde(sauvegarde, onExporter, onOuvrirSauvegarde, onEchecSauvegarde)
            }

            item("zone-rouge") {
                Carte(couleurAccent = MaterialTheme.colorScheme.error) {
                    TitreSection(
                        texte(Cle.REGLAGES_RESET_TITRE),
                        texte(Cle.REGLAGES_RESET_SOUS),
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = { confirmationReset = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.small,
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error,
                        ),
                    ) { Text(texte(Cle.REGLAGES_RESET_BOUTON)) }
                }
            }

            item("apropos") {
                Carte {
                    LigneValeur(texte(Cle.REGLAGES_VERSION), BuildConfig.VERSION_NAME)
                    LigneValeur(texte(Cle.REGLAGES_LICENCE), texte(Cle.REGLAGES_LICENCE_VALEUR))
                    LigneValeur(texte(Cle.REGLAGES_SOURCE), texte(Cle.REGLAGES_SOURCE_VALEUR))
                    LigneValeur(texte(Cle.REGLAGES_DONNEES), texte(Cle.REGLAGES_DONNEES_VALEUR))
                    SeparateurLeger()
                    Spacer(Modifier.height(8.dp))
                    Text(
                        texte(Cle.REGLAGES_HORS_CONNEXION),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }

    if (confirmationReset) {
        AlertDialog(
            onDismissRequest = { confirmationReset = false },
            title = { Text(texte(Cle.REGLAGES_RESET_CONFIRM_TITRE)) },
            text = {
                Text(
                    texte(Cle.REGLAGES_RESET_CONFIRM_MSG),
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        confirmationReset = false
                        onReinitialiser()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                    ),
                ) { Text(texte(Cle.REGLAGES_RESET_CONFIRM_BOUTON)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmationReset = false }) { Text(texte(Cle.ACTION_ANNULER)) }
            },
        )
    }
}
