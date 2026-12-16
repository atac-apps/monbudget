package app.monbudget.android

import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.engine.AnalyseurFinancier
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.TypeDette
import java.util.Locale
import org.junit.Assert.assertFalse
import org.junit.Test

/**
 * Le moteur divise beaucoup : par le revenu, par les unités de consommation,
 * par le socle vital, par la cible d'épargne. Chacune de ces grandeurs peut
 * valoir zéro dans une situation réelle — un revenu non encore saisi, un
 * patrimoine nul, un foyer au socle vital introuvable.
 *
 * Une division par zéro ne lève rien en virgule flottante : elle produit `NaN`
 * ou l'infini, qui se propagent silencieusement jusqu'à l'écran et s'affichent
 * en toutes lettres. C'est le genre de défaut qu'aucun test de calcul ne voit,
 * parce qu'il ne fausse pas un résultat : il en fabrique un qui n'existe pas.
 *
 * Ces tests parcourent l'analyse entière — montants bruts comme phrases
 * générées — et refusent la moindre trace.
 */
class RobustesseTest {

    private val textes = Textes.pour(Locale.FRENCH)

    private fun situations(): List<Pair<String, ProfilUtilisateur>> = listOf(
        "profil vierge" to ProfilUtilisateur(),

        "revenu nul, charges reelles" to ProfilUtilisateur(
            revenuNetMensuel = 0.0,
            loyer = 700.0,
            chargesLogement = 120.0,
        ),

        "tout a zero" to ProfilUtilisateur(
            revenuNetMensuel = 0.0,
            loyer = 0.0,
            chargesLogement = 0.0,
            epargneDisponible = 0.0,
            patrimoineInvesti = 0.0,
        ),

        "revenu d'un centime" to ProfilUtilisateur(revenuNetMensuel = 0.01),

        "foyer nombreux sans revenu" to ProfilUtilisateur(
            revenuNetMensuel = 0.0,
            nbAdultes = 2,
            nbEnfants = 6,
        ),

        "revenu tres eleve" to ProfilUtilisateur(
            revenuNetMensuel = 500_000.0,
            epargneDisponible = 10_000_000.0,
            patrimoineInvesti = 50_000_000.0,
        ),

        "loyer superieur au revenu" to ProfilUtilisateur(
            revenuNetMensuel = 900.0,
            loyer = 1_400.0,
            chargesLogement = 300.0,
        ),

        "revenus uniquement variables" to ProfilUtilisateur(
            revenuNetMensuel = 0.0,
            revenusVariables = 2_000.0,
            stabiliteRevenu = StabiliteRevenu.TRES_VARIABLE,
        ),

        "heberge, sans logement a payer" to ProfilUtilisateur(
            revenuNetMensuel = 1_500.0,
            statutLogement = StatutLogement.HEBERGE,
        ),

        "age limite de la retraite" to ProfilUtilisateur(
            revenuNetMensuel = 2_000.0,
            age = 64,
            ageRetraite = 64,
        ),

        "inflation nulle imposee" to ProfilUtilisateur(
            revenuNetMensuel = 2_000.0,
            inflationPersonnalisee = 0.0,
        ),
    )

    private val dettes = listOf(
        Dette(
            id = 1,
            libelle = "Credit sans taux",
            capitalRestant = 5_000.0,
            mensualite = 0.0,
            tauxAnnuel = 0.0,
            type = TypeDette.CONSOMMATION,
        ),
    )

    private val charges = listOf(
        ChargeFixe(
            id = 1,
            libelle = "Abonnement a zero",
            montant = 0.0,
            categorie = CategorieCharge.ABONNEMENT,
            periodicite = Periodicite.MENSUELLE,
        ),
        // Une charge de confort non nulle : elle franchit le seuil d'alerte des
        // abonnements meme quand le revenu vaut zero, et le message affiche
        // alors une part de revenu. C'est la seule facon d'atteindre cette
        // division-la.
        ChargeFixe(
            id = 2,
            libelle = "Streaming",
            montant = 24.0,
            categorie = CategorieCharge.ABONNEMENT,
            periodicite = Periodicite.MENSUELLE,
        ),
        ChargeFixe(
            id = 3,
            libelle = "Salle de sport",
            montant = 39.0,
            categorie = CategorieCharge.SPORT,
            periodicite = Periodicite.MENSUELLE,
        ),
    )

    /** Toute valeur non finie finit par s'écrire ainsi, quelle que soit la locale. */
    private val traces = listOf("NaN", "Infinity", "-Infinity", "∞")

    private fun verifier(etiquette: String, rendu: String) {
        traces.forEach { trace ->
            assertFalse(
                "$etiquette : l'analyse contient « $trace »",
                rendu.contains(trace),
            )
        }
    }

    @Test
    fun `aucune situation extreme ne produit de valeur non finie`() {
        situations().forEach { (etiquette, profil) ->
            val analyse = AnalyseurFinancier.analyser(profil, textes = textes)
            verifier(etiquette, analyse.toString())
        }
    }

    @Test
    fun `les dettes et charges degenerees ne cassent rien`() {
        situations().forEach { (etiquette, profil) ->
            val analyse = AnalyseurFinancier.analyser(
                profil,
                charges = charges,
                dettes = dettes,
                textes = textes,
            )
            verifier("$etiquette + dettes", analyse.toString())
        }
    }

    /**
     * Le référentiel couvre neuf devises et des revenus médians très
     * différents ; une ville mal calibrée pourrait produire un ratio infini
     * là où Paris n'en produit aucun.
     */
    @Test
    fun `aucune ville de reference ne produit de valeur non finie`() {
        val depouille = ProfilUtilisateur(revenuNetMensuel = 0.0)
        ReferentielVilles.villes.forEach { ville ->
            val analyse = AnalyseurFinancier.analyser(
                depouille.copy(villeId = ville.id),
                textes = textes,
            )
            verifier("ville ${ville.id}", analyse.toString())
        }
    }
}
