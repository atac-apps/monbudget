package app.monbudget.android.data.local

import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.Snapshot
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.model.TypeObjectif
import java.time.LocalDate
import org.json.JSONObject

/*
 * Passage des modèles au JSON et retour, partagé par le stockage et la sauvegarde :
 * un seul format à faire évoluer.
 */

internal fun lireCharge(o: JSONObject) = ChargeFixe(
    id = o.optLong("id"),
    libelle = o.optString("libelle"),
    montant = o.optDouble("montant", 0.0),
    categorie = enumOu(o.optString("categorie"), CategorieCharge.AUTRE),
    periodicite = enumOu(o.optString("periodicite"), Periodicite.MENSUELLE),
    essentielle = o.optBoolean("essentielle", true),
    active = o.optBoolean("active", true),
    jourPrelevement = if (o.has("jour") && !o.isNull("jour")) o.optInt("jour") else null,
)

internal fun ecrireCharge(c: ChargeFixe) = JSONObject().apply {
    put("id", c.id)
    put("libelle", c.libelle)
    put("montant", c.montant)
    put("categorie", c.categorie.name)
    put("periodicite", c.periodicite.name)
    put("essentielle", c.essentielle)
    put("active", c.active)
    put("jour", c.jourPrelevement ?: JSONObject.NULL)
}

internal fun lireDette(o: JSONObject) = Dette(
    id = o.optLong("id"),
    libelle = o.optString("libelle"),
    capitalRestant = o.optDouble("capital", 0.0),
    mensualite = o.optDouble("mensualite", 0.0),
    tauxAnnuel = o.optDouble("taux", 0.0),
    type = enumOu(o.optString("type"), TypeDette.AUTRE),
    moisRestants = o.optInt("moisRestants", 0),
)

internal fun ecrireDette(d: Dette) = JSONObject().apply {
    put("id", d.id)
    put("libelle", d.libelle)
    put("capital", d.capitalRestant)
    put("mensualite", d.mensualite)
    put("taux", d.tauxAnnuel)
    put("type", d.type.name)
    put("moisRestants", d.moisRestants)
}

internal fun lireObjectif(o: JSONObject) = Objectif(
    id = o.optLong("id"),
    libelle = o.optString("libelle"),
    montantCible = o.optDouble("cible", 0.0),
    montantActuel = o.optDouble("actuel", 0.0),
    type = enumOu(o.optString("type"), TypeObjectif.AUTRE),
    echeance = if (o.has("echeance") && !o.isNull("echeance")) o.optLong("echeance") else null,
)

internal fun ecrireObjectif(ob: Objectif) = JSONObject().apply {
    put("id", ob.id)
    put("libelle", ob.libelle)
    put("cible", ob.montantCible)
    put("actuel", ob.montantActuel)
    put("type", ob.type.name)
    put("echeance", ob.echeance ?: JSONObject.NULL)
}

internal fun lireDepense(o: JSONObject) = Depense(
    id = o.optLong("id"),
    montant = o.optDouble("montant", 0.0),
    categorie = enumOu(o.optString("categorie"), CategorieDepense.AUTRE),
    date = LocalDate.parse(o.getString("date")),
    note = o.optString("note"),
)

internal fun ecrireDepense(d: Depense) = JSONObject().apply {
    put("id", d.id)
    put("montant", d.montant)
    put("categorie", d.categorie.name)
    put("date", d.date.toString())
    put("note", d.note)
}

internal fun lireSnapshot(o: JSONObject) = Snapshot(
    moisCle = o.optString("mois"),
    horodatage = o.optLong("horodatage"),
    revenu = o.optDouble("revenu", 0.0),
    socleVital = o.optDouble("socle", 0.0),
    margeManoeuvre = o.optDouble("marge", 0.0),
    epargneDisponible = o.optDouble("epargne", 0.0),
    patrimoineNet = o.optDouble("patrimoine", 0.0),
    scoreGlobal = o.optInt("score", 0),
    phase = enumOu(o.optString("phase"), PhaseFinanciere.STABILISATION),
)

internal fun ecrireSnapshot(s: Snapshot) = JSONObject().apply {
    put("mois", s.moisCle)
    put("horodatage", s.horodatage)
    put("revenu", s.revenu)
    put("socle", s.socleVital)
    put("marge", s.margeManoeuvre)
    put("epargne", s.epargneDisponible)
    put("patrimoine", s.patrimoineNet)
    put("score", s.scoreGlobal)
    put("phase", s.phase.name)
}

internal inline fun <reified T : Enum<T>> enumOu(nom: String?, defaut: T): T =
    nom?.takeIf { it.isNotBlank() }
        ?.let { runCatching { enumValueOf<T>(it) }.getOrNull() }
        ?: defaut
