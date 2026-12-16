package app.monbudget.android.data.reference

import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.Ville
import kotlin.math.roundToInt

/**
 * Amorce de budget proposée à la fin de l'onboarding.
 *
 * Demander à quelqu'un de lister ses charges depuis une page blanche est le meilleur
 * moyen de le voir abandonner. On part donc du panier vital local, calibré sur la
 * taille du foyer, et l'utilisateur corrige — corriger un chiffre est infiniment
 * plus facile que d'en inventer un.
 */
object ChargesSuggerees {

    private data class Modele(
        val cleLibelle: Cle,
        val categorie: CategorieCharge,
        val fractionPanier: Double,
        val periodicite: Periodicite = Periodicite.MENSUELLE,
        val essentielle: Boolean = true,
    )

    // Les trois premiers postes font partie du panier vital du référentiel : les
    // détailler ici évite au moteur de les compter deux fois.
    private val modeles = listOf(
        Modele(Cle.SUGG_ALIMENTATION, CategorieCharge.ALIMENTATION, 0.45),
        Modele(Cle.SUGG_TRANSPORT, CategorieCharge.TRANSPORT, 0.18),
        Modele(Cle.SUGG_TELECOM, CategorieCharge.TELECOM, 0.08),
        Modele(Cle.SUGG_ENERGIE, CategorieCharge.ENERGIE, 0.16),
        Modele(Cle.SUGG_ASSURANCE, CategorieCharge.ASSURANCE, 0.06, Periodicite.ANNUELLE),
        Modele(Cle.SUGG_SANTE, CategorieCharge.SANTE, 0.10),
        Modele(Cle.SUGG_ABONNEMENTS, CategorieCharge.ABONNEMENT, 0.06, essentielle = false),
    )

    fun pour(
        profil: ProfilUtilisateur,
        ville: Ville,
        textes: Textes = Textes.parDefaut(),
    ): List<ChargeFixe> {
        val base = ville.panierVitalParUC * profil.unitesConsommation
        val arrondi = arrondiDevise(ville)

        return modeles
            .filter { modele ->
                // Un foyer hébergé gratuitement ne supporte en général ni énergie ni assurance habitation.
                profil.statutLogement != StatutLogement.HEBERGE ||
                    (modele.categorie != CategorieCharge.ENERGIE && modele.categorie != CategorieCharge.ASSURANCE)
            }
            .map { modele ->
                val mensuel = base * modele.fractionPanier
                val montant = mensuel * modele.periodicite.moisParOccurrence
                ChargeFixe(
                    libelle = textes.t(modele.cleLibelle),
                    montant = arrondir(montant, arrondi),
                    categorie = modele.categorie,
                    periodicite = modele.periodicite,
                    essentielle = modele.essentielle,
                )
            }
            .filter { it.montant > 0.0 }
    }

    /** Pas d'arrondi adapté à l'ordre de grandeur de la devise. */
    private fun arrondiDevise(ville: Ville): Double =
        when {
            ville.panierVitalParUC > 1_000_000 -> 10_000.0
            ville.panierVitalParUC > 10_000 -> 500.0
            else -> 5.0
        }

    private fun arrondir(valeur: Double, pas: Double): Double =
        ((valeur / pas).roundToInt() * pas)
}
