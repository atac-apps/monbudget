package app.monbudget.android.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import app.monbudget.android.data.prefs.ThemePreference
import app.monbudget.android.data.repository.BudgetRepository
import app.monbudget.android.domain.engine.AnalyseurFinancier
import app.monbudget.android.domain.engine.MoteurRythme
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.ChargeFixe
import android.net.Uri
import app.monbudget.android.data.local.LectureSauvegarde
import app.monbudget.android.data.local.Sauvegarde
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Simulation
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.model.Snapshot
import app.monbudget.android.domain.model.SuiviMois
import java.time.LocalDate
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import app.monbudget.android.data.prefs.LanguePreference

/** Tout ce dont l'interface a besoin, dans un seul objet immuable. */
data class EtatApplication(
    val pret: Boolean = false,
    val profil: ProfilUtilisateur = ProfilUtilisateur(),
    val charges: List<ChargeFixe> = emptyList(),
    val dettes: List<Dette> = emptyList(),
    val objectifs: List<Objectif> = emptyList(),
    val historique: List<Snapshot> = emptyList(),
    val depenses: List<Depense> = emptyList(),
    val theme: ThemePreference = ThemePreference.SYSTEME,
    val langue: LanguePreference = LanguePreference.SYSTEME,
    val analyse: AnalyseFinanciere? = null,
    val aujourdhui: LocalDate = LocalDate.now(),
    val suivi: SuiviMois? = null,
    val depensesHabituelles: List<Depense> = emptyList(),
) {
    val onboardingRequis: Boolean get() = pret && !profil.onboardingTermine
}

private data class Preferences(
    val theme: ThemePreference,
    val langue: LanguePreference,
)

private data class Collections(
    val charges: List<ChargeFixe>,
    val dettes: List<Dette>,
    val objectifs: List<Objectif>,
    val historique: List<Snapshot>,
    val depenses: List<Depense>,
)

/** Où en est l'export ou l'import demandé. */
sealed interface EtatSauvegarde {
    data object Repos : EtatSauvegarde
    data class AConfirmer(val sauvegarde: Sauvegarde) : EtatSauvegarde
    data class Message(val cle: Cle) : EtatSauvegarde
}

/**
 * Modèle de vue unique, partagé par tous les écrans. L'application manipule un seul
 * agrégat cohérent — profil, collections, analyse — que rien ne gagnerait à découper
 * en modèles séparés qu'il faudrait ensuite resynchroniser.
 */
class BudgetViewModel(private val depot: BudgetRepository) : ViewModel() {

    private val _simulation = MutableStateFlow(Simulation())
    val simulation: StateFlow<Simulation> = _simulation.asStateFlow()

    private val collections = combine(
        depot.charges,
        depot.dettes,
        depot.objectifs,
        depot.historique,
        depot.depenses,
    ) { c, d, o, h, dep -> Collections(c, d, o, h, dep) }

    private val preferences = combine(depot.theme, depot.langue, ::Preferences)

    /** Jour civil courant : l'application peut rester ouverte passé minuit. */
    private val aujourdhui = MutableStateFlow(LocalDate.now())

    val etat: StateFlow<EtatApplication> =
        combine(depot.profil, collections, preferences, aujourdhui) { profil, col, prefs, jour ->
            val analyse = AnalyseurFinancier.analyser(
                profil,
                col.charges,
                col.dettes,
                col.objectifs,
                textes = catalogue(prefs.langue),
            )
            EtatApplication(
                pret = true,
                profil = profil,
                charges = col.charges,
                dettes = col.dettes,
                objectifs = col.objectifs,
                historique = col.historique,
                depenses = col.depenses,
                theme = prefs.theme,
                langue = prefs.langue,
                analyse = analyse,
                aujourdhui = jour,
                suivi = MoteurRythme.calculer(
                    col.depenses,
                    analyse.allocation.disponibleQuotidien,
                    jour,
                ),
                depensesHabituelles = MoteurRythme.habituelles(col.depenses, jour),
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), EtatApplication())

    /** Analyse recalculée sous les hypothèses du simulateur. */
    val analyseSimulee: StateFlow<AnalyseFinanciere?> =
        combine(etat, _simulation) { e, sim ->
            when {
                !e.pret -> null
                sim.neutre -> e.analyse
                else -> AnalyseurFinancier.analyser(
                    e.profil,
                    e.charges,
                    e.dettes,
                    e.objectifs,
                    sim,
                    textes = catalogue(e.langue),
                )
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    // -----------------------------------------------------------------------
    // Actions
    // -----------------------------------------------------------------------

    fun enregistrerProfil(profil: ProfilUtilisateur) = viewModelScope.launch {
        depot.enregistrerProfil(profil)
    }

    /** Clôture de l'onboarding : on fige le profil puis on amorce les charges. */
    fun terminerOnboarding(profil: ProfilUtilisateur, avecSuggestions: Boolean) =
        viewModelScope.launch {
            depot.enregistrerProfil(profil.copy(onboardingTermine = true))
            if (avecSuggestions) depot.preremplirCharges(profil, catalogue(etat.value.langue))
        }

    fun changerTheme(theme: ThemePreference) = viewModelScope.launch {
        depot.enregistrerTheme(theme)
    }

    fun changerLangue(langue: LanguePreference) = viewModelScope.launch {
        depot.enregistrerLangue(langue)
    }

    /**
     * Catalogue correspondant a la preference. En mode systeme on suit la locale
     * par defaut, que le theme aligne deja sur celle de l'appareil.
     */
    private fun catalogue(langue: LanguePreference): Textes =
        Textes.pour(langue.resoudre(Locale.getDefault()))

    fun ajouterCharge(charge: ChargeFixe) = viewModelScope.launch { depot.ajouterCharge(charge) }
    fun modifierCharge(charge: ChargeFixe) = viewModelScope.launch { depot.modifierCharge(charge) }
    fun supprimerCharge(charge: ChargeFixe) = viewModelScope.launch { depot.supprimerCharge(charge) }
    fun basculerCharge(charge: ChargeFixe) = viewModelScope.launch {
        depot.modifierCharge(charge.copy(active = !charge.active))
    }

    fun ajouterDepense(depense: Depense) = viewModelScope.launch { depot.ajouterDepense(depense) }
    fun modifierDepense(depense: Depense) = viewModelScope.launch { depot.modifierDepense(depense) }
    fun supprimerDepense(depense: Depense) = viewModelScope.launch { depot.supprimerDepense(depense) }

    fun ajouterDette(dette: Dette) = viewModelScope.launch { depot.ajouterDette(dette) }
    fun modifierDette(dette: Dette) = viewModelScope.launch { depot.modifierDette(dette) }
    fun supprimerDette(dette: Dette) = viewModelScope.launch { depot.supprimerDette(dette) }

    fun ajouterObjectif(objectif: Objectif) = viewModelScope.launch { depot.ajouterObjectif(objectif) }
    fun modifierObjectif(objectif: Objectif) = viewModelScope.launch { depot.modifierObjectif(objectif) }
    fun supprimerObjectif(objectif: Objectif) = viewModelScope.launch { depot.supprimerObjectif(objectif) }

    fun majSimulation(transformation: (Simulation) -> Simulation) {
        _simulation.value = transformation(_simulation.value)
    }

    fun reinitialiserSimulation() {
        _simulation.value = Simulation()
    }

    /** Fige la situation du mois pour alimenter le suivi de trajectoire. */
    fun enregistrerSnapshot(maintenant: Long) = viewModelScope.launch {
        etat.value.analyse?.let { depot.enregistrerSnapshot(it, maintenant) }
    }

    /**
     * À chaque retour au premier plan : recale le jour courant et tient le suivi
     * mensuel à jour. Le dernier passage du mois l'emporte, sans que personne ait
     * à penser au bouton des réglages.
     */
    fun reprendre() {
        aujourdhui.value = LocalDate.now()
        viewModelScope.launch {
            val courant = etat.first { it.pret }
            if (courant.profil.onboardingTermine) {
                courant.analyse?.let { depot.enregistrerSnapshot(it, System.currentTimeMillis()) }
            }
        }
    }

    fun toutReinitialiser() = viewModelScope.launch { depot.toutReinitialiser() }

    // -----------------------------------------------------------------------
    // Sauvegarde
    // -----------------------------------------------------------------------

    private val _sauvegarde = MutableStateFlow<EtatSauvegarde>(EtatSauvegarde.Repos)
    val sauvegarde: StateFlow<EtatSauvegarde> = _sauvegarde.asStateFlow()

    fun exporter(fichier: Uri) = viewModelScope.launch {
        _sauvegarde.value = EtatSauvegarde.Message(
            if (depot.exporter(fichier)) Cle.SAUV_EXPORT_OK else Cle.SAUV_EXPORT_ECHEC,
        )
    }

    /** Contrôle le fichier ; rien n'est remplacé avant [confirmerRestauration]. */
    fun ouvrirSauvegarde(fichier: Uri) = viewModelScope.launch {
        _sauvegarde.value = when (val lecture = depot.lireSauvegarde(fichier)) {
            is LectureSauvegarde.Lue -> EtatSauvegarde.AConfirmer(lecture.sauvegarde)
            LectureSauvegarde.Invalide -> EtatSauvegarde.Message(Cle.SAUV_INVALIDE)
            LectureSauvegarde.TropRecente -> EtatSauvegarde.Message(Cle.SAUV_TROP_RECENTE)
        }
    }

    fun confirmerRestauration() = viewModelScope.launch {
        val attente = _sauvegarde.value as? EtatSauvegarde.AConfirmer ?: return@launch
        depot.restaurer(attente.sauvegarde)
        _sauvegarde.value = EtatSauvegarde.Message(Cle.SAUV_IMPORT_OK)
    }

    /** Rare, mais certains appareils n'ont aucun sélecteur de fichiers. */
    fun signalerSelecteurAbsent() {
        _sauvegarde.value = EtatSauvegarde.Message(Cle.SAUV_SANS_SELECTEUR)
    }

    fun oublierSauvegarde() {
        _sauvegarde.value = EtatSauvegarde.Repos
    }

    companion object {
        val Fabrique: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    as Application
                BudgetViewModel(BudgetRepository.obtenir(application))
            }
        }
    }
}
