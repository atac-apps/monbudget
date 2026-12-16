package app.monbudget.android.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.Snapshot
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.magasin: DataStore<Preferences> by preferencesDataStore(name = "collections")

/**
 * Persistance des collections de l'application.
 *
 * Le volume manipulé est celui d'un budget personnel : quelques dizaines de lignes,
 * toujours lues en entier, jamais interrogées de façon relationnelle. Un document
 * JSON par collection est donc suffisant, et évite d'imposer un moteur de base de
 * données et son traitement d'annotations à la chaîne de compilation.
 *
 * Les énumérations sont sérialisées par nom, et toute valeur inconnue retombe sur
 * une valeur par défaut : un document écrit par une version antérieure reste lisible.
 */
class MagasinCollections(private val context: Context) {

    private object Cles {
        val charges = stringPreferencesKey("charges")
        val dettes = stringPreferencesKey("dettes")
        val objectifs = stringPreferencesKey("objectifs")
        val historique = stringPreferencesKey("historique")
        val depenses = stringPreferencesKey("depenses")
    }

    val charges: Flow<List<ChargeFixe>> = flux(Cles.charges, ::lireCharge)
    val dettes: Flow<List<Dette>> = flux(Cles.dettes, ::lireDette)
    val objectifs: Flow<List<Objectif>> = flux(Cles.objectifs, ::lireObjectif)
    val historique: Flow<List<Snapshot>> = flux(Cles.historique, ::lireSnapshot)
    val depenses: Flow<List<Depense>> = flux(Cles.depenses, ::lireDepense)

    // -----------------------------------------------------------------------
    // Écritures
    // -----------------------------------------------------------------------

    suspend fun ajouterCharge(charge: ChargeFixe): Long =
        muter(Cles.charges, ::lireCharge, ::ecrireCharge) { liste ->
            val id = prochainId(liste.map { it.id })
            liste + charge.copy(id = id) to id
        }

    suspend fun modifierCharge(charge: ChargeFixe) =
        remplacer(Cles.charges, ::lireCharge, ::ecrireCharge, charge) { it.id == charge.id }

    suspend fun supprimerCharge(charge: ChargeFixe) =
        retirer(Cles.charges, ::lireCharge, ::ecrireCharge) { it.id == charge.id }

    suspend fun remplacerCharges(nouvelles: List<ChargeFixe>) {
        var prochain = 1L
        val avecId = nouvelles.map { it.copy(id = prochain++) }
        ecrireListe(Cles.charges, avecId, ::ecrireCharge)
    }

    suspend fun nombreCharges(): Int = charges.first().size

    suspend fun ajouterDette(dette: Dette): Long =
        muter(Cles.dettes, ::lireDette, ::ecrireDette) { liste ->
            val id = prochainId(liste.map { it.id })
            liste + dette.copy(id = id) to id
        }

    suspend fun modifierDette(dette: Dette) =
        remplacer(Cles.dettes, ::lireDette, ::ecrireDette, dette) { it.id == dette.id }

    suspend fun supprimerDette(dette: Dette) =
        retirer(Cles.dettes, ::lireDette, ::ecrireDette) { it.id == dette.id }

    suspend fun ajouterObjectif(objectif: Objectif): Long =
        muter(Cles.objectifs, ::lireObjectif, ::ecrireObjectif) { liste ->
            val id = prochainId(liste.map { it.id })
            liste + objectif.copy(id = id) to id
        }

    suspend fun modifierObjectif(objectif: Objectif) =
        remplacer(Cles.objectifs, ::lireObjectif, ::ecrireObjectif, objectif) { it.id == objectif.id }

    suspend fun supprimerObjectif(objectif: Objectif) =
        retirer(Cles.objectifs, ::lireObjectif, ::ecrireObjectif) { it.id == objectif.id }

    suspend fun ajouterDepense(depense: Depense): Long =
        muter(Cles.depenses, ::lireDepense, ::ecrireDepense) { liste ->
            val id = prochainId(liste.map { it.id })
            liste + depense.copy(id = id) to id
        }

    suspend fun modifierDepense(depense: Depense) =
        remplacer(Cles.depenses, ::lireDepense, ::ecrireDepense, depense) { it.id == depense.id }

    suspend fun supprimerDepense(depense: Depense) =
        retirer(Cles.depenses, ::lireDepense, ::ecrireDepense) { it.id == depense.id }

    /** Un seul enregistrement par mois : rejouer le mois écrase la ligne existante. */
    suspend fun enregistrerSnapshot(snapshot: Snapshot) {
        context.magasin.edit { prefs ->
            val existants = decoder(prefs[Cles.historique], ::lireSnapshot)
                .filterNot { it.moisCle == snapshot.moisCle }
            val fusion = (existants + snapshot).sortedBy { it.moisCle }.takeLast(60)
            prefs[Cles.historique] = encoder(fusion, ::ecrireSnapshot)
        }
    }

    /** Remplace tout d'un seul geste : jamais la moitié d'une sauvegarde. */
    suspend fun restaurer(s: Sauvegarde) {
        context.magasin.edit { prefs ->
            prefs[Cles.charges] = encoder(s.charges, ::ecrireCharge)
            prefs[Cles.dettes] = encoder(s.dettes, ::ecrireDette)
            prefs[Cles.objectifs] = encoder(s.objectifs, ::ecrireObjectif)
            prefs[Cles.historique] = encoder(s.historique, ::ecrireSnapshot)
            prefs[Cles.depenses] = encoder(s.depenses, ::ecrireDepense)
        }
    }

    suspend fun toutEffacer() {
        context.magasin.edit { it.clear() }
    }

    // -----------------------------------------------------------------------
    // Mécanique commune
    // -----------------------------------------------------------------------

    private fun <T> flux(cle: Preferences.Key<String>, lecteur: (JSONObject) -> T): Flow<List<T>> =
        context.magasin.data.map { decoder(it[cle], lecteur) }

    private suspend fun <T> muter(
        cle: Preferences.Key<String>,
        lecteur: (JSONObject) -> T,
        ecrivain: (T) -> JSONObject,
        operation: (List<T>) -> Pair<List<T>, Long>,
    ): Long {
        var identifiant = 0L
        context.magasin.edit { prefs ->
            val (liste, id) = operation(decoder(prefs[cle], lecteur))
            identifiant = id
            prefs[cle] = encoder(liste, ecrivain)
        }
        return identifiant
    }

    private suspend fun <T> remplacer(
        cle: Preferences.Key<String>,
        lecteur: (JSONObject) -> T,
        ecrivain: (T) -> JSONObject,
        valeur: T,
        correspond: (T) -> Boolean,
    ) {
        context.magasin.edit { prefs ->
            val liste = decoder(prefs[cle], lecteur).map { if (correspond(it)) valeur else it }
            prefs[cle] = encoder(liste, ecrivain)
        }
    }

    private suspend fun <T> retirer(
        cle: Preferences.Key<String>,
        lecteur: (JSONObject) -> T,
        ecrivain: (T) -> JSONObject,
        correspond: (T) -> Boolean,
    ) {
        context.magasin.edit { prefs ->
            val liste = decoder(prefs[cle], lecteur).filterNot(correspond)
            prefs[cle] = encoder(liste, ecrivain)
        }
    }

    private suspend fun <T> ecrireListe(
        cle: Preferences.Key<String>,
        liste: List<T>,
        ecrivain: (T) -> JSONObject,
    ) {
        context.magasin.edit { it[cle] = encoder(liste, ecrivain) }
    }

    private fun <T> decoder(brut: String?, lecteur: (JSONObject) -> T): List<T> {
        if (brut.isNullOrBlank()) return emptyList()
        return runCatching {
            val tableau = JSONArray(brut)
            (0 until tableau.length()).mapNotNull { i ->
                runCatching { lecteur(tableau.getJSONObject(i)) }.getOrNull()
            }
        }.getOrDefault(emptyList())
    }

    private fun <T> encoder(liste: List<T>, ecrivain: (T) -> JSONObject): String {
        val tableau = JSONArray()
        liste.forEach { tableau.put(ecrivain(it)) }
        return tableau.toString()
    }

    private fun prochainId(existants: List<Long>): Long = (existants.maxOrNull() ?: 0L) + 1L
}
