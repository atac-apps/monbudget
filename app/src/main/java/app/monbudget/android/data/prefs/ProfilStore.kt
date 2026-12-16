package app.monbudget.android.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.model.ProfilUtilisateur
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "profil")

/** Persistance du profil utilisateur. Léger, plat, lisible : DataStore suffit. */
class ProfilStore(private val context: Context) {

    private object Cles {
        val prenom = stringPreferencesKey("prenom")
        val age = intPreferencesKey("age")
        val situation = stringPreferencesKey("situation")
        val stabilite = stringPreferencesKey("stabilite")
        val revenuNet = doublePreferencesKey("revenu_net")
        val revenusComplementaires = doublePreferencesKey("revenus_complementaires")
        val revenusVariables = doublePreferencesKey("revenus_variables")
        val villeId = stringPreferencesKey("ville_id")
        val nbAdultes = intPreferencesKey("nb_adultes")
        val nbEnfants = intPreferencesKey("nb_enfants")
        val statutLogement = stringPreferencesKey("statut_logement")
        val loyer = doublePreferencesKey("loyer")
        val chargesLogement = doublePreferencesKey("charges_logement")
        val epargneDisponible = doublePreferencesKey("epargne_disponible")
        val patrimoineInvesti = doublePreferencesKey("patrimoine_investi")
        val profilRisque = stringPreferencesKey("profil_risque")
        val inflationPerso = doublePreferencesKey("inflation_perso")
        val ageRetraite = intPreferencesKey("age_retraite")
        val onboarding = booleanPreferencesKey("onboarding_termine")
        val theme = stringPreferencesKey("theme")
        val langue = stringPreferencesKey("langue")
    }

    val profil: Flow<ProfilUtilisateur> = context.dataStore.data.map { p ->
        val defaut = ProfilUtilisateur()
        ProfilUtilisateur(
            prenom = p[Cles.prenom] ?: defaut.prenom,
            age = p[Cles.age] ?: defaut.age,
            situation = enumOu(p[Cles.situation], defaut.situation),
            stabiliteRevenu = enumOu(p[Cles.stabilite], defaut.stabiliteRevenu),
            revenuNetMensuel = p[Cles.revenuNet] ?: defaut.revenuNetMensuel,
            revenusComplementaires = p[Cles.revenusComplementaires] ?: defaut.revenusComplementaires,
            revenusVariables = p[Cles.revenusVariables] ?: defaut.revenusVariables,
            villeId = p[Cles.villeId] ?: defaut.villeId,
            nbAdultes = p[Cles.nbAdultes] ?: defaut.nbAdultes,
            nbEnfants = p[Cles.nbEnfants] ?: defaut.nbEnfants,
            statutLogement = enumOu(p[Cles.statutLogement], defaut.statutLogement),
            loyer = p[Cles.loyer] ?: defaut.loyer,
            chargesLogement = p[Cles.chargesLogement] ?: defaut.chargesLogement,
            epargneDisponible = p[Cles.epargneDisponible] ?: defaut.epargneDisponible,
            patrimoineInvesti = p[Cles.patrimoineInvesti] ?: defaut.patrimoineInvesti,
            profilRisque = enumOu(p[Cles.profilRisque], defaut.profilRisque),
            // Une valeur négative sert de marqueur « pas de surcharge ».
            inflationPersonnalisee = p[Cles.inflationPerso]?.takeIf { it >= 0.0 },
            ageRetraite = p[Cles.ageRetraite] ?: defaut.ageRetraite,
            onboardingTermine = p[Cles.onboarding] ?: false,
        )
    }

    val theme: Flow<ThemePreference> = context.dataStore.data.map { p ->
        enumOu(p[Cles.theme], ThemePreference.SYSTEME)
    }

    val langue: Flow<LanguePreference> = context.dataStore.data.map { p ->
        enumOu(p[Cles.langue], LanguePreference.SYSTEME)
    }

    suspend fun enregistrer(profil: ProfilUtilisateur) {
        context.dataStore.edit { p ->
            p[Cles.prenom] = profil.prenom
            p[Cles.age] = profil.age
            p[Cles.situation] = profil.situation.name
            p[Cles.stabilite] = profil.stabiliteRevenu.name
            p[Cles.revenuNet] = profil.revenuNetMensuel
            p[Cles.revenusComplementaires] = profil.revenusComplementaires
            p[Cles.revenusVariables] = profil.revenusVariables
            p[Cles.villeId] = profil.villeId
            p[Cles.nbAdultes] = profil.nbAdultes
            p[Cles.nbEnfants] = profil.nbEnfants
            p[Cles.statutLogement] = profil.statutLogement.name
            p[Cles.loyer] = profil.loyer
            p[Cles.chargesLogement] = profil.chargesLogement
            p[Cles.epargneDisponible] = profil.epargneDisponible
            p[Cles.patrimoineInvesti] = profil.patrimoineInvesti
            p[Cles.profilRisque] = profil.profilRisque.name
            p[Cles.inflationPerso] = profil.inflationPersonnalisee ?: -1.0
            p[Cles.ageRetraite] = profil.ageRetraite
            p[Cles.onboarding] = profil.onboardingTermine
        }
    }

    suspend fun enregistrerTheme(theme: ThemePreference) {
        context.dataStore.edit { it[Cles.theme] = theme.name }
    }

    suspend fun enregistrerLangue(langue: LanguePreference) {
        context.dataStore.edit { it[Cles.langue] = langue.name }
    }

    /** Efface toutes les préférences : profil, thème et langue. */
    suspend fun reinitialiser() {
        context.dataStore.edit { it.clear() }
    }

    private inline fun <reified T : Enum<T>> enumOu(nom: String?, defaut: T): T =
        nom?.let { runCatching { enumValueOf<T>(it) }.getOrNull() } ?: defaut
}

enum class ThemePreference(val cleLibelle: Cle) {
    SYSTEME(Cle.THEME_SYSTEME),
    CLAIR(Cle.THEME_CLAIR),
    SOMBRE(Cle.THEME_SOMBRE),
}
