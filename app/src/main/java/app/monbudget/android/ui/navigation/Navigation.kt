package app.monbudget.android.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import app.monbudget.android.ui.BudgetViewModel
import app.monbudget.android.ui.EtatApplication
import app.monbudget.android.ui.screens.analyse.AnalyseEcran
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.ui.EtatSauvegarde
import app.monbudget.android.ui.screens.budget.BudgetEcran
import app.monbudget.android.ui.screens.reglages.ConfirmationRestauration
import app.monbudget.android.ui.screens.budget.DialogueDepense
import app.monbudget.android.ui.screens.dashboard.TableauDeBordEcran
import app.monbudget.android.ui.screens.onboarding.OnboardingEcran
import app.monbudget.android.ui.screens.plan.PlanEcran
import app.monbudget.android.ui.screens.reglages.ReglagesEcran
import app.monbudget.android.ui.screens.simulateur.ProjectionEcran
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.ui.i18n.texte

private object Routes {
    const val BORD = "bord"
    const val ANALYSE = "analyse"
    const val BUDGET = "budget"
    const val PROJECTION = "projection"
    const val PLAN = "plan"
    const val REGLAGES = "reglages"
}

private data class Onglet(val route: String, val cleLibelle: Cle, val icone: ImageVector)

private val ONGLETS = listOf(
    Onglet(Routes.BORD, Cle.NAV_BORD, Icons.Default.PieChart),
    Onglet(Routes.ANALYSE, Cle.NAV_ANALYSE, Icons.Default.Insights),
    Onglet(Routes.BUDGET, Cle.NAV_BUDGET, Icons.AutoMirrored.Filled.ReceiptLong),
    Onglet(Routes.PROJECTION, Cle.NAV_PROJETER, Icons.Default.Timeline),
    Onglet(Routes.PLAN, Cle.NAV_PLAN, Icons.Default.TipsAndUpdates),
)

/** Racine de l'application : aiguille entre installation, chargement et navigation principale. */
@Composable
fun RacineMonBudget(vm: BudgetViewModel) {
    val etat by vm.etat.collectAsStateWithLifecycle()

    val sauvegarde by vm.sauvegarde.collectAsStateWithLifecycle()
    (sauvegarde as? EtatSauvegarde.AConfirmer)?.let { attente ->
        ConfirmationRestauration(
            sauvegarde = attente.sauvegarde,
            remplace = etat.profil.onboardingTermine,
            onConfirmer = { vm.confirmerRestauration() },
            onAnnuler = { vm.oublierSauvegarde() },
        )
    }

    when {
        !etat.pret -> EcranChargement()
        !etat.profil.onboardingTermine -> OnboardingEcran(
            profilInitial = etat.profil,
            onTerminer = { profil, suggestions -> vm.terminerOnboarding(profil, suggestions) },
            sauvegarde = sauvegarde,
            onOuvrirSauvegarde = { vm.ouvrirSauvegarde(it) },
            onEchecSauvegarde = { vm.signalerSelecteurAbsent() },
        )
        else -> ApplicationPrincipale(vm, etat)
    }
}

@Composable
private fun EcranChargement() {
    Box(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun ApplicationPrincipale(vm: BudgetViewModel, etat: EtatApplication) {
    val controleur = rememberNavController()
    val entree by controleur.currentBackStackEntryAsState()
    val destination = entree?.destination
    val analyse = etat.analyse ?: return
    val simulation by vm.simulation.collectAsStateWithLifecycle()
    val simulee by vm.analyseSimulee.collectAsStateWithLifecycle()

    val suivi = etat.suivi ?: return
    val sauvegarde by vm.sauvegarde.collectAsStateWithLifecycle()
    var saisieOuverte by rememberSaveable { mutableStateOf(false) }
    var depenseEditee by remember { mutableStateOf<Depense?>(null) }

    fun ouvrirOnglet(route: String) = controleur.navigate(route) {
        popUpTo(controleur.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }

    // La saisie vit au-dessus des écrans : on note de partout, sans changer de page.
    if (saisieOuverte) {
        DialogueDepense(
            initiale = null,
            aujourdhui = etat.aujourdhui,
            devise = analyse.devise,
            habituelles = etat.depensesHabituelles,
            categorieParDefaut = etat.depenses.lastOrNull()?.categorie
                ?: CategorieDepense.RESTAURANT,
            onFermer = { saisieOuverte = false },
            onValider = { vm.ajouterDepense(it); saisieOuverte = false },
            onSupprimer = null,
        )
    }
    depenseEditee?.let { depense ->
        DialogueDepense(
            initiale = depense,
            aujourdhui = etat.aujourdhui,
            devise = analyse.devise,
            habituelles = emptyList(),
            categorieParDefaut = depense.categorie,
            onFermer = { depenseEditee = null },
            onValider = { vm.modifierDepense(it); depenseEditee = null },
            onSupprimer = { vm.supprimerDepense(depense); depenseEditee = null },
        )
    }

    val surOnglet = ONGLETS.any { onglet ->
        destination?.hierarchy?.any { it.route == onglet.route } == true
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (surOnglet) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    ONGLETS.forEach { onglet ->
                        val actif = destination?.hierarchy?.any { it.route == onglet.route } == true
                        NavigationBarItem(
                            selected = actif,
                            onClick = {
                                ouvrirOnglet(onglet.route)
                            },
                            icon = {
                                Icon(onglet.icone, contentDescription = texte(onglet.cleLibelle))
                            },
                            label = {
                                Text(
                                    texte(onglet.cleLibelle),
                                    style = MaterialTheme.typography.labelSmall,
                                    // Filet de securite : un libelle long ne doit jamais
                                    // deborder sur deux lignes dans la barre.
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                        )
                    }
                }
            }
        },
    ) { interieur ->
        NavHost(
            navController = controleur,
            startDestination = Routes.BORD,
            modifier = Modifier
                .fillMaxSize()
                .padding(interieur),
        ) {
            composable(Routes.BORD) {
                TableauDeBordEcran(
                    analyse = analyse,
                    suivi = suivi,
                    onNoterDepense = { saisieOuverte = true },
                    onOuvrirDepenses = { ouvrirOnglet(Routes.BUDGET) },
                    onOuvrirReglages = { controleur.navigate(Routes.REGLAGES) },
                    onOuvrirPlan = { controleur.navigate(Routes.PLAN) },
                )
            }
            composable(Routes.ANALYSE) {
                AnalyseEcran(analyse)
            }
            composable(Routes.BUDGET) {
                BudgetEcran(
                    analyse = analyse,
                    suivi = suivi,
                    depenses = etat.depenses,
                    aujourdhui = etat.aujourdhui,
                    onNoterDepense = { saisieOuverte = true },
                    onEditerDepense = { depenseEditee = it },
                    charges = etat.charges,
                    dettes = etat.dettes,
                    objectifs = etat.objectifs,
                    onAjouterCharge = { vm.ajouterCharge(it) },
                    onModifierCharge = { vm.modifierCharge(it) },
                    onSupprimerCharge = { vm.supprimerCharge(it) },
                    onAjouterDette = { vm.ajouterDette(it) },
                    onModifierDette = { vm.modifierDette(it) },
                    onSupprimerDette = { vm.supprimerDette(it) },
                    onAjouterObjectif = { vm.ajouterObjectif(it) },
                    onModifierObjectif = { vm.modifierObjectif(it) },
                    onSupprimerObjectif = { vm.supprimerObjectif(it) },
                )
            }
            composable(Routes.PROJECTION) {
                ProjectionEcran(
                    reference = analyse,
                    simulee = simulee ?: analyse,
                    simulation = simulation,
                    historique = etat.historique,
                    onSimulation = { transformation -> vm.majSimulation(transformation) },
                    onReinitialiser = { vm.reinitialiserSimulation() },
                )
            }
            composable(Routes.PLAN) {
                PlanEcran(analyse)
            }
            composable(Routes.REGLAGES) {
                ReglagesEcran(
                    profil = etat.profil,
                    theme = etat.theme,
                    onProfil = { vm.enregistrerProfil(it) },
                    onTheme = { vm.changerTheme(it) },
                    langue = etat.langue,
                    onLangue = { vm.changerLangue(it) },
                    onEnregistrerSnapshot = { vm.enregistrerSnapshot(System.currentTimeMillis()) },
                    sauvegarde = sauvegarde,
                    onExporter = { vm.exporter(it) },
                    onOuvrirSauvegarde = { vm.ouvrirSauvegarde(it) },
                    onEchecSauvegarde = { vm.signalerSelecteurAbsent() },
                    onReinitialiser = { vm.toutReinitialiser() },
                    onRetour = {
                        vm.oublierSauvegarde()
                        controleur.popBackStack()
                    },
                )
            }
        }
    }
}
