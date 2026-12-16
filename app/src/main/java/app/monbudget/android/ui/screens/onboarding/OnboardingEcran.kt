package app.monbudget.android.ui.screens.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.monbudget.android.core.Formats
import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.model.ProfilRisque
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.SituationPro
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.Ville
import app.monbudget.android.ui.components.Carte
import app.monbudget.android.ui.components.ChampMontant
import app.monbudget.android.ui.components.ChampTexte
import app.monbudget.android.ui.components.CompteurEntier
import app.monbudget.android.ui.components.LigneValeur
import app.monbudget.android.ui.components.SelecteurOptions
import app.monbudget.android.ui.components.versMontant
import app.monbudget.android.ui.components.versSaisie
import app.monbudget.android.ui.i18n.description
import app.monbudget.android.ui.i18n.libelle
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte
import app.monbudget.android.domain.i18n.dureeAnnees
import app.monbudget.android.domain.i18n.nomVille
import android.content.res.Resources
import android.net.Uri
import app.monbudget.android.ui.EtatSauvegarde
import app.monbudget.android.ui.screens.reglages.BoutonRestaurer
import app.monbudget.android.ui.screens.reglages.MessageSauvegarde
import app.monbudget.android.domain.i18n.pays
import app.monbudget.android.domain.i18n.villeComplete

private const val NB_ETAPES = 8

/**
 * Parcours d'installation. Chaque étape ne pose que des questions dont la réponse
 * change réellement l'analyse, et explique brièvement pourquoi elle les pose :
 * c'est ce qui fait la différence entre un formulaire et un diagnostic.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingEcran(
    profilInitial: ProfilUtilisateur,
    onTerminer: (ProfilUtilisateur, Boolean) -> Unit,
    sauvegarde: EtatSauvegarde,
    onOuvrirSauvegarde: (Uri) -> Unit,
    onEchecSauvegarde: () -> Unit,
) {
    var etape by remember { mutableIntStateOf(0) }
    // Au premier lancement, partir du pays du téléphone plutôt que de Paris.
    var profil by remember {
        val locale = ReferentielVilles.parPays(paysDuTelephone())
        mutableStateOf(if (locale == null) profilInitial else profilInitial.copy(villeId = locale.id))
    }
    var suggestions by remember { mutableStateOf(true) }

    // Les montants restent en texte tant que l'utilisateur saisit.
    var revenuNet by remember { mutableStateOf(profilInitial.revenuNetMensuel.versSaisie()) }
    var revenuComplement by remember { mutableStateOf(profilInitial.revenusComplementaires.versSaisie()) }
    var revenuVariable by remember { mutableStateOf(profilInitial.revenusVariables.versSaisie()) }
    var loyer by remember { mutableStateOf(profilInitial.loyer.versSaisie()) }
    var chargesLogement by remember { mutableStateOf(profilInitial.chargesLogement.versSaisie()) }
    var epargne by remember { mutableStateOf(profilInitial.epargneDisponible.versSaisie()) }
    var investi by remember { mutableStateOf(profilInitial.patrimoineInvesti.versSaisie()) }

    val ville = ReferentielVilles.parId(profil.villeId)
    val devise = ville.devise

    fun consolider(): ProfilUtilisateur = profil.copy(
        revenuNetMensuel = revenuNet.versMontant(),
        revenusComplementaires = revenuComplement.versMontant(),
        revenusVariables = revenuVariable.versMontant(),
        loyer = loyer.versMontant(),
        chargesLogement = chargesLogement.versMontant(),
        epargneDisponible = epargne.versMontant(),
        patrimoineInvesti = investi.versMontant(),
    )

    val peutAvancer = when (etape) {
        3 -> revenuNet.versMontant() > 0.0
        else -> true
    }

    val progression by animateFloatAsState((etape + 1f) / NB_ETAPES, tween(300), label = "progression")

    // Sans cela, le retour système quitte l'application au milieu de l'installation.
    BackHandler(enabled = etape > 0) { etape-- }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            // En mode bord à bord, un bottomBar personnalisé ne reçoit aucun encart :
            // sans cette marge, le bouton passe sous la barre de navigation système.
            Column(
                Modifier
                    .background(MaterialTheme.colorScheme.background)
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(horizontal = 20.dp, vertical = 14.dp),
            ) {
                Button(
                    onClick = {
                        if (etape < NB_ETAPES - 1) etape++ else onTerminer(consolider(), suggestions)
                    },
                    enabled = peutAvancer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Text(
                        when {
                            etape == NB_ETAPES - 1 -> texte(Cle.ONB_LANCER)
                            etape == 0 -> texte(Cle.ONB_COMMENCER)
                            else -> texte(Cle.ONB_CONTINUER)
                        },
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (!peutAvancer) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        texte(Cle.ONB_REVENU_REQUIS),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
        },
    ) { interieur ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(interieur),
        ) {
            Row(
                Modifier.padding(start = 8.dp, end = 20.dp, top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (etape > 0) {
                    TextButton(onClick = { etape-- }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(texte(Cle.ACTION_RETOUR))
                    }
                } else {
                    Spacer(Modifier.width(12.dp))
                }
                Spacer(Modifier.weight(1f))
                Text(
                    texte(Cle.ONB_ETAPE_SUR, etape + 1, NB_ETAPES),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            LinearProgressIndicator(
                progress = { progression },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .clip(CircleShape),
            )

            AnimatedContent(
                targetState = etape,
                transitionSpec = {
                    val sens = if (targetState > initialState) 1 else -1
                    (slideInHorizontally { it / 4 * sens } + fadeIn(tween(200)))
                        .togetherWith(slideOutHorizontally { -it / 4 * sens } + fadeOut(tween(150)))
                },
                label = "etape",
                modifier = Modifier.weight(1f),
            ) { index ->
                Column(
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    when (index) {
                        0 -> {
                            EtapeBienvenue(profil) { profil = it }
                            Column {
                                BoutonRestaurer(
                                    texte(Cle.SAUV_DEJA), onOuvrirSauvegarde, onEchecSauvegarde,
                                )
                                MessageSauvegarde(sauvegarde)
                            }
                        }
                        1 -> EtapeVille(profil) { profil = it }
                        2 -> EtapeFoyer(profil) { profil = it }
                        3 -> EtapeRevenus(
                            profil, revenuNet, revenuComplement, revenuVariable, devise,
                            { revenuNet = it }, { revenuComplement = it }, { revenuVariable = it },
                        ) { profil = it }
                        4 -> EtapeLogement(
                            profil, loyer, chargesLogement, devise,
                            { loyer = it }, { chargesLogement = it },
                        ) { profil = it }
                        5 -> EtapeEpargne(epargne, investi, devise, { epargne = it }) { investi = it }
                        6 -> EtapeRisque(profil) { profil = it }
                        7 -> EtapeRecapitulatif(
                            consolider(), ville, suggestions,
                        ) { suggestions = it }
                    }
                    Spacer(Modifier.height(12.dp))
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Étapes
// ---------------------------------------------------------------------------

@Composable
private fun EnTeteEtape(titre: String, explication: String) {
    Column {
        Text(titre, style = MaterialTheme.typography.displaySmall)
        Spacer(Modifier.height(8.dp))
        Text(
            explication,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun EtapeBienvenue(profil: ProfilUtilisateur, onProfil: (ProfilUtilisateur) -> Unit) {
    EnTeteEtape(
        texte(Cle.ONB_BIENVENUE_TITRE),
        texte(Cle.ONB_BIENVENUE_TEXTE),
    )
    Carte {
        Text(texte(Cle.ONB_BIENVENUE_LISTE), style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))
        listOf(
            texte(Cle.ONB_PROMESSE_1),
            texte(Cle.ONB_PROMESSE_2),
            texte(Cle.ONB_PROMESSE_3),
            texte(Cle.ONB_PROMESSE_4),
        ).forEach { ligne ->
            Row(Modifier.padding(vertical = 4.dp)) {
                Icon(
                    Icons.Default.Check, null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(17.dp),
                )
                Spacer(Modifier.width(10.dp))
                Text(ligne, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
    ChampTexte(
        libelle = texte(Cle.ONB_PRENOM),
        valeur = profil.prenom,
        onValeurChange = { onProfil(profil.copy(prenom = it)) },
    )
}

/** Pays réglé dans le système : la langue choisie dans l'application ne le change pas. */
private fun paysDuTelephone(): String =
    Resources.getSystem().configuration.locales[0].country

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EtapeVille(profil: ProfilUtilisateur, onProfil: (ProfilUtilisateur) -> Unit) {
    var recherche by remember { mutableStateOf("") }
    val textes = LocalTextes.current
    val pays = paysDuTelephone()
    val resultats = remember(recherche, textes) { ReferentielVilles.rechercher(recherche, textes, pays) }
    val selectionnee = ReferentielVilles.parId(profil.villeId)

    EnTeteEtape(
        texte(Cle.ONB_VILLE_TITRE),
        texte(Cle.ONB_VILLE_TEXTE),
    )
    OutlinedTextField(
        value = recherche,
        onValueChange = { recherche = it },
        label = { Text(texte(Cle.ONB_VILLE_RECHERCHE)) },
        singleLine = true,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
    )
    LazyColumn(
        Modifier.heightIn(max = 320.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        items(resultats, key = { it.id }) { ville ->
            LigneVille(ville, ville.id == profil.villeId) {
                onProfil(profil.copy(villeId = ville.id))
            }
        }
    }
    Carte(couleurAccent = MaterialTheme.colorScheme.primary) {
        Text(
            texte(Cle.ONB_VILLE_REPERES, textes.villeComplete(selectionnee)),
            style = MaterialTheme.typography.titleMedium,
        )
        Spacer(Modifier.height(6.dp))
        LigneValeur(
            texte(Cle.ONB_VILLE_LOYER_MEDIAN),
            Formats.montant(selectionnee.loyerMedianParUC, selectionnee.devise),
        )
        LigneValeur(
            texte(Cle.ONB_VILLE_PANIER),
            Formats.montant(selectionnee.panierVitalParUC, selectionnee.devise),
        )
        LigneValeur(
            texte(Cle.ONB_VILLE_REVENU_MEDIAN),
            Formats.montant(selectionnee.revenuMedianParUC, selectionnee.devise),
        )
        LigneValeur(texte(Cle.ONB_VILLE_INFLATION), Formats.points(selectionnee.inflationAnnuelle))
        if (selectionnee.estimation) {
            Spacer(Modifier.height(6.dp))
            Text(
                texte(Cle.ONB_VILLE_ESTIMATION),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun LigneVille(ville: Ville, selectionnee: Boolean, onClic: () -> Unit) {
    val fond = if (selectionnee) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    Row(
        Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.small)
            .background(fond)
            .clickable(onClick = onClic)
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                LocalTextes.current.nomVille(ville),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = if (selectionnee) FontWeight.SemiBold else FontWeight.Medium,
            )
            Text(
                texte(Cle.ONB_VILLE_META, LocalTextes.current.pays(ville), ville.indiceCoutVie.toInt()),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (selectionnee) {
            Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun EtapeFoyer(profil: ProfilUtilisateur, onProfil: (ProfilUtilisateur) -> Unit) {
    val textes = LocalTextes.current
    EnTeteEtape(
        texte(Cle.ONB_FOYER_TITRE),
        texte(Cle.ONB_FOYER_TEXTE),
    )
    CompteurEntier(
        texte(Cle.ONB_TON_AGE),
        profil.age,
        { onProfil(profil.copy(age = it)) },
        minimum = 16,
        maximum = 99,
    )
    CompteurEntier(
        texte(Cle.ONB_ADULTES),
        profil.nbAdultes,
        { onProfil(profil.copy(nbAdultes = it)) },
        minimum = 1,
        maximum = 6,
    )
    CompteurEntier(
        texte(Cle.ONB_ENFANTS),
        profil.nbEnfants,
        { onProfil(profil.copy(nbEnfants = it)) },
        maximum = 10,
    )
    SelecteurOptions(
        titre = texte(Cle.ONB_SITUATION_PRO),
        options = SituationPro.entries,
        selection = profil.situation,
        libelle = { it.libelle },
        onSelection = { onProfil(profil.copy(situation = it)) },
    )
    Carte {
        LigneValeur(
            texte(Cle.ONB_UC_TITRE),
            texte(Cle.ONB_UC_VALEUR, Formats.decimal(profil.unitesConsommation, 1, textes.locale)),
            gras = true,
        )
        Text(
            texte(Cle.ONB_UC_EXPLICATION),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun EtapeRevenus(
    profil: ProfilUtilisateur,
    net: String,
    complement: String,
    variable: String,
    devise: app.monbudget.android.domain.model.Devise,
    onNet: (String) -> Unit,
    onComplement: (String) -> Unit,
    onVariable: (String) -> Unit,
    onProfil: (ProfilUtilisateur) -> Unit,
) {
    val textes = LocalTextes.current
    EnTeteEtape(
        texte(Cle.ONB_REVENUS_TITRE),
        texte(Cle.ONB_REVENUS_TEXTE),
    )
    ChampMontant(
        texte(Cle.CHAMP_REVENU_NET),
        net,
        onNet,
        devise,
        obligatoire = true,
        aide = texte(Cle.ONB_REVENU_NET_AIDE),
    )
    ChampMontant(
        texte(Cle.CHAMP_REVENUS_COMPLEMENTAIRES),
        complement,
        onComplement,
        devise,
        aide = texte(Cle.ONB_REVENU_COMPL_AIDE),
    )
    ChampMontant(
        texte(Cle.ONB_REVENU_VARIABLE),
        variable,
        onVariable,
        devise,
        aide = texte(Cle.ONB_REVENU_VARIABLE_AIDE),
    )
    SelecteurOptions(
        titre = texte(Cle.ONB_STABILITE_QUESTION),
        options = StabiliteRevenu.entries,
        selection = profil.stabiliteRevenu,
        libelle = { it.libelle },
        onSelection = { onProfil(profil.copy(stabiliteRevenu = it)) },
        description = { stabilite ->
            texte(
                Cle.ONB_STABILITE_DETAIL,
                Formats.pourcentage(stabilite.coefficientPrudence, 0),
                textes.moisTexte(stabilite.moisUrgenceCible),
            )
        },
    )
}

@Composable
private fun EtapeLogement(
    profil: ProfilUtilisateur,
    loyer: String,
    charges: String,
    devise: app.monbudget.android.domain.model.Devise,
    onLoyer: (String) -> Unit,
    onCharges: (String) -> Unit,
    onProfil: (ProfilUtilisateur) -> Unit,
) {
    EnTeteEtape(
        texte(Cle.ONB_LOGEMENT_TITRE),
        texte(Cle.ONB_LOGEMENT_TEXTE),
    )
    SelecteurOptions(
        titre = texte(Cle.ONB_TA_SITUATION),
        options = StatutLogement.entries,
        selection = profil.statutLogement,
        libelle = { it.libelle },
        onSelection = { onProfil(profil.copy(statutLogement = it)) },
    )
    ChampMontant(texte(Cle.ONB_LOYER), loyer, onLoyer, devise)
    ChampMontant(
        texte(Cle.LIGNE_CHARGES_LOGEMENT), charges, onCharges, devise,
        aide = texte(Cle.ONB_CHARGES_LOGEMENT_AIDE),
    )
}

@Composable
private fun EtapeEpargne(
    epargne: String,
    investi: String,
    devise: app.monbudget.android.domain.model.Devise,
    onEpargne: (String) -> Unit,
    onInvesti: (String) -> Unit,
) {
    EnTeteEtape(
        texte(Cle.ONB_EPARGNE_TITRE),
        texte(Cle.ONB_EPARGNE_TEXTE),
    )
    ChampMontant(
        texte(Cle.CHAMP_EPARGNE_DISPONIBLE), epargne, onEpargne, devise,
        aide = texte(Cle.ONB_EPARGNE_AIDE),
    )
    ChampMontant(
        texte(Cle.ONB_PATRIMOINE_INVESTI), investi, onInvesti, devise,
        aide = texte(Cle.ONB_PATRIMOINE_AIDE),
    )
}

@Composable
private fun EtapeRisque(profil: ProfilUtilisateur, onProfil: (ProfilUtilisateur) -> Unit) {
    val textes = LocalTextes.current
    EnTeteEtape(
        texte(Cle.ONB_RISQUE_TITRE),
        texte(Cle.ONB_RISQUE_TEXTE),
    )
    SelecteurOptions(
        titre = texte(Cle.ONB_RISQUE_QUESTION),
        options = ProfilRisque.entries,
        selection = profil.profilRisque,
        libelle = { it.libelle },
        onSelection = { onProfil(profil.copy(profilRisque = it)) },
        description = { risque ->
            texte(
                Cle.ONB_RISQUE_DETAIL,
                risque.description,
                Formats.points(risque.rendementAnnuel),
            )
        },
    )
    CompteurEntier(
        texte(Cle.ONB_AGE_RETRAITE),
        profil.ageRetraite,
        { onProfil(profil.copy(ageRetraite = it)) },
        minimum = 45,
        maximum = 75,
    )
    Carte {
        LigneValeur(
            texte(Cle.ONB_HORIZON_TITRE),
            textes.dureeAnnees(profil.horizonInvestissementAnnees),
            gras = true,
        )
        Text(
            if (profil.horizonInvestissementAnnees >= 8) {
                texte(Cle.ONB_HORIZON_CONFORTABLE)
            } else {
                texte(Cle.ONB_HORIZON_COURT)
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun EtapeRecapitulatif(
    profil: ProfilUtilisateur,
    ville: Ville,
    suggestions: Boolean,
    onSuggestions: (Boolean) -> Unit,
) {
    val devise = ville.devise
    val textes = LocalTextes.current
    EnTeteEtape(
        texte(Cle.ONB_RECAP_TITRE),
        texte(Cle.ONB_RECAP_TEXTE),
    )
    Carte {
        LigneValeur(texte(Cle.ONB_RECAP_VILLE), textes.villeComplete(ville))
        LigneValeur(
            texte(Cle.ONB_RECAP_FOYER),
            texte(
                Cle.ONB_RECAP_FOYER_VALEUR,
                profil.tailleFoyer,
                texte(if (profil.tailleFoyer > 1) Cle.ONB_PERSONNES else Cle.ONB_PERSONNE),
                Formats.decimal(profil.unitesConsommation, 1, textes.locale),
            ),
        )
        LigneValeur(
            texte(Cle.LIGNE_REVENU_REFERENCE),
            Formats.montant(profil.revenuReference, devise),
            gras = true,
        )
        LigneValeur(
            texte(Cle.REGLAGES_LOGEMENT),
            Formats.montant(profil.loyer + profil.chargesLogement, devise),
        )
        LigneValeur(
            texte(Cle.CHAMP_EPARGNE_DISPONIBLE),
            Formats.montant(profil.epargneDisponible, devise),
        )
        LigneValeur(
            texte(Cle.ONB_RECAP_INFLATION),
            Formats.points(profil.inflationPersonnalisee ?: ville.inflationAnnuelle),
        )
    }
    Carte(couleurAccent = MaterialTheme.colorScheme.primary) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(texte(Cle.ONB_PREREMPLIR_TITRE), style = MaterialTheme.typography.titleMedium)
                Text(
                    texte(Cle.ONB_PREREMPLIR_TEXTE, textes.nomVille(ville)),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.width(12.dp))
            Switch(checked = suggestions, onCheckedChange = onSuggestions)
        }
    }
    Box(Modifier.height(4.dp))
}
