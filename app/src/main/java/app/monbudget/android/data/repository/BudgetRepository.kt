package app.monbudget.android.data.repository

import android.content.Context
import android.net.Uri
import app.monbudget.android.data.local.FormatSauvegarde
import app.monbudget.android.data.local.LectureSauvegarde
import app.monbudget.android.data.local.MagasinCollections
import app.monbudget.android.data.local.Sauvegarde
import app.monbudget.android.data.prefs.ProfilStore
import app.monbudget.android.data.prefs.ThemePreference
import app.monbudget.android.data.reference.ChargesSuggerees
import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.engine.AnalyseurFinancier
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Simulation
import app.monbudget.android.domain.model.Snapshot
import java.util.Calendar
import java.io.ByteArrayOutputStream
import java.time.LocalDate
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import app.monbudget.android.data.prefs.LanguePreference

/**
 * Source de vérité unique de l'application. Elle assemble le profil et les
 * collections persistées, puis expose l'analyse recalculée à chaque changement :
 * l'interface n'a jamais à déclencher un calcul elle-même.
 */
class BudgetRepository(private val context: Context) {

    private val magasin = MagasinCollections(context)
    private val profilStore = ProfilStore(context)

    val profil: Flow<ProfilUtilisateur> = profilStore.profil
    val theme: Flow<ThemePreference> = profilStore.theme
    val langue: Flow<LanguePreference> = profilStore.langue

    val charges: Flow<List<ChargeFixe>> = magasin.charges
    val dettes: Flow<List<Dette>> = magasin.dettes
    val objectifs: Flow<List<Objectif>> = magasin.objectifs
    val historique: Flow<List<Snapshot>> = magasin.historique
    val depenses: Flow<List<Depense>> = magasin.depenses

    /** L'analyse complète, recalculée dès qu'une des sources change. */
    val analyse: Flow<AnalyseFinanciere> =
        combine(profil, charges, dettes, objectifs) { p, c, d, o ->
            AnalyseurFinancier.analyser(p, c, d, o)
        }

    /**
     * Couple (référence, simulation) pour l'écran « et si… ». La situation réelle
     * reste calculée en parallèle afin d'afficher systématiquement l'écart.
     */
    fun analyseSimulee(simulation: Flow<Simulation>): Flow<Pair<AnalyseFinanciere, AnalyseFinanciere>> =
        combine(profil, charges, dettes, objectifs, simulation) { p, c, d, o, sim ->
            AnalyseurFinancier.analyser(p, c, d, o) to AnalyseurFinancier.analyser(p, c, d, o, sim)
        }

    // -----------------------------------------------------------------------
    // Profil
    // -----------------------------------------------------------------------

    suspend fun enregistrerProfil(profil: ProfilUtilisateur) = profilStore.enregistrer(profil)

    suspend fun enregistrerTheme(theme: ThemePreference) = profilStore.enregistrerTheme(theme)

    suspend fun enregistrerLangue(langue: LanguePreference) = profilStore.enregistrerLangue(langue)

    suspend fun profilActuel(): ProfilUtilisateur = profil.first()

    /**
     * Amorce le budget avec des charges calibrées sur la ville et le foyer.
     * N'écrase jamais une liste existante : on ne pré-remplit que sur liste vide.
     */
    suspend fun preremplirCharges(
        profil: ProfilUtilisateur,
        textes: Textes = Textes.parDefaut(),
    ): Boolean {
        if (magasin.nombreCharges() > 0) return false
        val ville = ReferentielVilles.parId(profil.villeId)
        val suggestions = ChargesSuggerees.pour(profil, ville, textes)
        if (suggestions.isEmpty()) return false
        magasin.remplacerCharges(suggestions)
        return true
    }

    // -----------------------------------------------------------------------
    // Collections
    // -----------------------------------------------------------------------

    suspend fun ajouterCharge(charge: ChargeFixe): Long = magasin.ajouterCharge(charge)
    suspend fun modifierCharge(charge: ChargeFixe) = magasin.modifierCharge(charge)
    suspend fun supprimerCharge(charge: ChargeFixe) = magasin.supprimerCharge(charge)

    suspend fun ajouterDepense(depense: Depense): Long = magasin.ajouterDepense(depense)
    suspend fun modifierDepense(depense: Depense) = magasin.modifierDepense(depense)
    suspend fun supprimerDepense(depense: Depense) = magasin.supprimerDepense(depense)

    suspend fun ajouterDette(dette: Dette): Long = magasin.ajouterDette(dette)
    suspend fun modifierDette(dette: Dette) = magasin.modifierDette(dette)
    suspend fun supprimerDette(dette: Dette) = magasin.supprimerDette(dette)

    suspend fun ajouterObjectif(objectif: Objectif): Long = magasin.ajouterObjectif(objectif)
    suspend fun modifierObjectif(objectif: Objectif) = magasin.modifierObjectif(objectif)
    suspend fun supprimerObjectif(objectif: Objectif) = magasin.supprimerObjectif(objectif)

    // -----------------------------------------------------------------------
    // Historique
    // -----------------------------------------------------------------------

    /** Fige la situation du mois courant pour pouvoir mesurer la trajectoire réelle. */
    suspend fun enregistrerSnapshot(analyse: AnalyseFinanciere, maintenant: Long) {
        val calendrier = Calendar.getInstance().apply { timeInMillis = maintenant }
        val cle = String.format(
            Locale.ROOT,
            "%04d-%02d",
            calendrier.get(Calendar.YEAR),
            calendrier.get(Calendar.MONTH) + 1,
        )
        magasin.enregistrerSnapshot(
            Snapshot(
                moisCle = cle,
                horodatage = maintenant,
                revenu = analyse.allocation.revenuReference,
                socleVital = analyse.allocation.socle.total,
                margeManoeuvre = analyse.allocation.margeManoeuvre,
                epargneDisponible = analyse.profil.epargneDisponible,
                patrimoineNet = analyse.projection.patrimoineNetInitial,
                scoreGlobal = analyse.score.global,
                phase = analyse.allocation.phase,
            ),
        )
    }

    // -----------------------------------------------------------------------
    // Sauvegarde
    // -----------------------------------------------------------------------

    /** Écrit toutes les données dans le fichier choisi. Rend faux si l'écriture échoue. */
    suspend fun exporter(fichier: Uri): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            val contenu = FormatSauvegarde.ecrire(
                Sauvegarde(
                    date = LocalDate.now(),
                    profil = profil.first(),
                    charges = charges.first(),
                    dettes = dettes.first(),
                    objectifs = objectifs.first(),
                    depenses = depenses.first(),
                    historique = historique.first(),
                ),
            )
            // « wt » : sans troncature, écraser un fichier plus long laisserait sa fin.
            checkNotNull(context.contentResolver.openOutputStream(fichier, "wt"))
                .use { it.write(contenu.toByteArray()) }
        }.isSuccess
    }

    /** Lit et contrôle un fichier, sans encore toucher aux données. */
    suspend fun lireSauvegarde(fichier: Uri): LectureSauvegarde = withContext(Dispatchers.IO) {
        runCatching {
            val octets = checkNotNull(context.contentResolver.openInputStream(fichier)).use { flux ->
                val tampon = ByteArrayOutputStream()
                val bloc = ByteArray(64 * 1024)
                while (true) {
                    val lus = flux.read(bloc)
                    if (lus < 0) break
                    tampon.write(bloc, 0, lus)
                    // Un fichier choisi par erreur — une vidéo — ne doit pas saturer la mémoire.
                    check(tampon.size() <= FormatSauvegarde.TAILLE_MAXIMALE)
                }
                tampon.toByteArray()
            }
            FormatSauvegarde.lire(octets.decodeToString())
        }.getOrDefault(LectureSauvegarde.Invalide)
    }

    suspend fun restaurer(sauvegarde: Sauvegarde) {
        magasin.restaurer(sauvegarde)
        profilStore.enregistrer(sauvegarde.profil)
    }

    suspend fun toutReinitialiser() {
        magasin.toutEffacer()
        profilStore.reinitialiser()
    }

    companion object {
        @Volatile
        private var instance: BudgetRepository? = null

        fun obtenir(context: Context): BudgetRepository =
            instance ?: synchronized(this) {
                instance ?: BudgetRepository(context.applicationContext).also { instance = it }
            }
    }
}
