package app.monbudget.android.data.local

import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Snapshot
import java.time.LocalDate
import org.json.JSONArray
import org.json.JSONObject

/** Tout ce que l'application sait de son utilisateur, réuni dans un seul fichier. */
data class Sauvegarde(
    val date: LocalDate,
    val profil: ProfilUtilisateur,
    val charges: List<ChargeFixe> = emptyList(),
    val dettes: List<Dette> = emptyList(),
    val objectifs: List<Objectif> = emptyList(),
    val depenses: List<Depense> = emptyList(),
    val historique: List<Snapshot> = emptyList(),
)

sealed interface LectureSauvegarde {
    data class Lue(val sauvegarde: Sauvegarde) : LectureSauvegarde
    /** Pas une sauvegarde MonBudget, ou un fichier abîmé. */
    data object Invalide : LectureSauvegarde
    /** Écrite par une version plus récente, dont on ignorerait des données en silence. */
    data object TropRecente : LectureSauvegarde
}

/**
 * Format du fichier de sauvegarde : du JSON lisible, pour que chacun reste
 * propriétaire de ses données même sans l'application.
 *
 * À la lecture, le fichier vient de l'extérieur et rien n'est tenu pour acquis. Une
 * seule ligne illisible fait refuser l'ensemble : mieux vaut garder les données en
 * place que les remplacer par une partie de la sauvegarde.
 */
object FormatSauvegarde {

    const val TAILLE_MAXIMALE = 10 * 1024 * 1024

    private const val APPLICATION = "MonBudget"
    private const val FORMAT = 1
    private const val TEXTE_MAXIMAL = 200
    private const val MONTANT_MAXIMAL = 1e15
    private val MOIS = Regex("\\d{4}-(0[1-9]|1[0-2])")

    fun ecrire(s: Sauvegarde): String = JSONObject().apply {
        put("application", APPLICATION)
        put("format", FORMAT)
        put("date", s.date.toString())
        put("profil", ecrireProfil(s.profil))
        put("charges", tableau(s.charges, ::ecrireCharge))
        put("dettes", tableau(s.dettes, ::ecrireDette))
        put("objectifs", tableau(s.objectifs, ::ecrireObjectif))
        put("depenses", tableau(s.depenses, ::ecrireDepense))
        put("historique", tableau(s.historique, ::ecrireSnapshot))
    }.toString(2)

    fun lire(texte: String): LectureSauvegarde = runCatching {
        // Certains éditeurs posent une marque d'ordre des octets en tête de fichier.
        val o = JSONObject(texte.removePrefix("\uFEFF"))
        if (o.optString("application") != APPLICATION) return LectureSauvegarde.Invalide
        if (o.getInt("format") > FORMAT) return LectureSauvegarde.TropRecente
        LectureSauvegarde.Lue(
            Sauvegarde(
                date = LocalDate.parse(o.getString("date")),
                profil = lireProfil(o.getJSONObject("profil")),
                charges = liste(o, "charges", ::lireCharge).mapIndexed { i, c ->
                    c.copy(
                        id = i + 1L, libelle = court(c.libelle), montant = montant(c.montant),
                        jourPrelevement = c.jourPrelevement?.coerceIn(1, 31),
                    )
                },
                dettes = liste(o, "dettes", ::lireDette).mapIndexed { i, d ->
                    d.copy(
                        id = i + 1L, libelle = court(d.libelle),
                        capitalRestant = montant(d.capitalRestant), mensualite = montant(d.mensualite),
                        tauxAnnuel = montant(d.tauxAnnuel).coerceAtMost(1000.0),
                        moisRestants = d.moisRestants.coerceIn(0, 1200),
                    )
                },
                objectifs = liste(o, "objectifs", ::lireObjectif).mapIndexed { i, ob ->
                    ob.copy(
                        id = i + 1L, libelle = court(ob.libelle),
                        montantCible = montant(ob.montantCible), montantActuel = montant(ob.montantActuel),
                    )
                },
                depenses = liste(o, "depenses", ::lireDepense).mapIndexed { i, d ->
                    d.copy(id = i + 1L, montant = montant(d.montant), note = court(d.note))
                },
                historique = liste(o, "historique", ::lireSnapshot).map { s ->
                    require(MOIS.matches(s.moisCle))
                    listOf(
                        s.revenu, s.socleVital, s.margeManoeuvre, s.epargneDisponible, s.patrimoineNet,
                    ).forEach { require(it.isFinite()) }
                    s
                }.distinctBy { it.moisCle }.sortedBy { it.moisCle },
            ),
        )
    }.getOrDefault(LectureSauvegarde.Invalide)

    private fun <T> tableau(liste: List<T>, ecrivain: (T) -> JSONObject) =
        JSONArray().apply { liste.forEach { put(ecrivain(it)) } }

    private fun <T> liste(o: JSONObject, cle: String, lecteur: (JSONObject) -> T): List<T> {
        val tableau = o.getJSONArray(cle)
        return (0 until tableau.length()).map { lecteur(tableau.getJSONObject(it)) }
    }

    private fun court(texte: String) = texte.take(TEXTE_MAXIMAL)

    private fun montant(valeur: Double): Double {
        require(valeur.isFinite())
        return valeur.coerceIn(0.0, MONTANT_MAXIMAL)
    }

    private fun ecrireProfil(p: ProfilUtilisateur) = JSONObject().apply {
        put("prenom", p.prenom)
        put("age", p.age)
        put("situation", p.situation.name)
        put("stabilite", p.stabiliteRevenu.name)
        put("revenuNet", p.revenuNetMensuel)
        put("revenusComplementaires", p.revenusComplementaires)
        put("revenusVariables", p.revenusVariables)
        put("ville", p.villeId)
        put("adultes", p.nbAdultes)
        put("enfants", p.nbEnfants)
        put("logement", p.statutLogement.name)
        put("loyer", p.loyer)
        put("chargesLogement", p.chargesLogement)
        put("epargne", p.epargneDisponible)
        put("patrimoine", p.patrimoineInvesti)
        put("risque", p.profilRisque.name)
        put("inflation", p.inflationPersonnalisee ?: JSONObject.NULL)
        put("ageRetraite", p.ageRetraite)
    }

    private fun lireProfil(o: JSONObject): ProfilUtilisateur {
        val d = ProfilUtilisateur()
        return ProfilUtilisateur(
            prenom = court(o.optString("prenom")),
            age = o.optInt("age", d.age).coerceIn(16, 99),
            situation = enumOu(o.optString("situation"), d.situation),
            stabiliteRevenu = enumOu(o.optString("stabilite"), d.stabiliteRevenu),
            revenuNetMensuel = montant(o.getDouble("revenuNet")),
            revenusComplementaires = montant(o.optDouble("revenusComplementaires", 0.0)),
            revenusVariables = montant(o.optDouble("revenusVariables", 0.0)),
            villeId = o.getString("ville"),
            nbAdultes = o.optInt("adultes", d.nbAdultes).coerceIn(1, 20),
            nbEnfants = o.optInt("enfants", d.nbEnfants).coerceIn(0, 20),
            statutLogement = enumOu(o.optString("logement"), d.statutLogement),
            loyer = montant(o.optDouble("loyer", 0.0)),
            chargesLogement = montant(o.optDouble("chargesLogement", 0.0)),
            epargneDisponible = montant(o.optDouble("epargne", 0.0)),
            patrimoineInvesti = montant(o.optDouble("patrimoine", 0.0)),
            profilRisque = enumOu(o.optString("risque"), d.profilRisque),
            inflationPersonnalisee = if (o.isNull("inflation")) null
            else montant(o.getDouble("inflation")).coerceAtMost(1000.0),
            ageRetraite = o.optInt("ageRetraite", d.ageRetraite).coerceIn(16, 99),
            onboardingTermine = true,
        )
    }
}
