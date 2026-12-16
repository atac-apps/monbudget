package app.monbudget.android

import app.monbudget.android.domain.engine.AnalyseurFinancier
import app.monbudget.android.domain.engine.MoteurRythme
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.CleIndicateur
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.EtatRythme
import app.monbudget.android.domain.model.NiveauIndicateur
import app.monbudget.android.domain.model.ProfilUtilisateur
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MoteurRythmeTest {

    private fun jour(mois: Int, jour: Int) = LocalDate.of(2026, mois, jour)

    private fun depense(
        montant: Double,
        date: LocalDate,
        categorie: CategorieDepense = CategorieDepense.RESTAURANT,
    ) = Depense(montant = montant, categorie = categorie, date = date)

    /** Novembre suivi en entier, `parJour` chaque jour. */
    private fun novembre(parJour: Double) = (1..30).map { depense(parJour, jour(11, it)) }

    @Test
    fun `sans saisie le budget du jour est la part quotidienne du mois`() {
        val suivi = MoteurRythme.calculer(emptyList(), 310.0, jour(12, 16))
        assertEquals(EtatRythme.VIDE, suivi.etat)
        assertEquals(10.0, suivi.resteAujourdhui, 0.001)
        assertNull(suivi.prevision)
    }

    @Test
    fun `commencer en cours de mois n'offre pas les jours deja passes`() {
        val suivi = MoteurRythme.calculer(listOf(depense(4.0, jour(12, 16))), 310.0, jour(12, 16))
        assertEquals(160.0, suivi.budget, 0.001)
        assertEquals(6.0, suivi.resteAujourdhui, 0.001)
        assertEquals(EtatRythme.OBSERVATION, suivi.etat)
    }

    @Test
    fun `une economie d'hier profite aux jours suivants`() {
        val suivi = MoteurRythme.calculer(novembre(10.0), 310.0, jour(12, 2))
        assertEquals(310.0 / 30, suivi.budgetDuJour, 0.001)
    }

    @Test
    fun `un rythme trop rapide annonce la date d'epuisement`() {
        val depenses = novembre(20.0) + (1..10).map { depense(20.0, jour(12, it)) }
        val suivi = MoteurRythme.calculer(depenses, 310.0, jour(12, 10))
        assertEquals(EtatRythme.RISQUE, suivi.etat)
        assertEquals(620.0, suivi.prevision!!, 0.001)
        // Il reste 110 pour 20 par jour : le sixième jour n'est plus couvert.
        assertEquals(jour(12, 16), suivi.epuisement)
        assertEquals(110.0 / 21, suivi.parJourEnsuite, 0.001)
    }

    @Test
    fun `un gros achat isole n'est pas extrapole`() {
        val depenses = novembre(5.0) + depense(150.0, jour(12, 2))
        val suivi = MoteurRythme.calculer(depenses, 310.0, jour(12, 3))
        assertEquals(EtatRythme.MAITRISE, suivi.etat)
        assertTrue("prévision ${suivi.prevision}", suivi.prevision!! < 300.0)
    }

    @Test
    fun `depasser le budget est dit sans detour`() {
        val depenses = novembre(5.0) + depense(400.0, jour(12, 2))
        val suivi = MoteurRythme.calculer(depenses, 310.0, jour(12, 3))
        assertEquals(EtatRythme.DEPASSE, suivi.etat)
        assertEquals(0.0, suivi.budgetDuJour, 0.0)
        assertNull(suivi.epuisement)
    }

    @Test
    fun `le dernier jour et un budget nul ne font rien deborder`() {
        val fin = MoteurRythme.calculer(novembre(5.0), 310.0, jour(12, 31))
        assertEquals(310.0, fin.budgetDuJour, 0.001)
        assertEquals(0.0, fin.parJourEnsuite, 0.0)

        val nul = MoteurRythme.calculer(listOf(depense(5.0, jour(12, 1))), 0.0, jour(12, 31))
        assertEquals(EtatRythme.DEPASSE, nul.etat)
        assertTrue(nul.prevision!!.isFinite())
        assertEquals(1f, nul.progression)
        assertTrue(MoteurRythme.calculer(emptyList(), Double.NaN, jour(12, 1)).budget == 0.0)
    }

    @Test
    fun `le mois precedent n'est compare que s'il a ete suivi en entier`() {
        assertEquals(300.0, MoteurRythme.calculer(novembre(10.0), 310.0, jour(12, 3)).moisPrecedent!!, 0.001)
        val partiel = novembre(10.0).filter { it.date.dayOfMonth > 20 }
        assertNull(MoteurRythme.calculer(partiel, 310.0, jour(12, 3)).moisPrecedent)
    }

    @Test
    fun `une date future est ignoree`() {
        val suivi = MoteurRythme.calculer(listOf(depense(9.0, jour(12, 20))), 310.0, jour(12, 16))
        assertEquals(0.0, suivi.depense, 0.0)
    }

    @Test
    fun `seules les depenses repetees deviennent des habitudes`() {
        val depenses = List(3) { depense(2.5, jour(12, 1 + it)) } +
            List(2) { depense(8.0, jour(12, 5 + it), CategorieDepense.LOISIRS) } +
            depense(60.0, jour(12, 8))
        assertEquals(
            listOf(2.5, 8.0),
            MoteurRythme.habituelles(depenses, jour(12, 16)).map { it.montant },
        )
    }

    @Test
    fun `les abonnements engages ne sont pas disponibles au quotidien`() {
        val profil = ProfilUtilisateur(revenuNetMensuel = 4000.0, loyer = 800.0)
        val abonnement = ChargeFixe(
            libelle = "Salle", montant = 40.0, categorie = CategorieCharge.SPORT,
        )
        val allocation = AnalyseurFinancier.analyser(profil, listOf(abonnement)).allocation
        assertFalse(allocation.enDeficit)
        assertEquals(allocation.montantLibre - 40.0, allocation.disponibleQuotidien, 0.001)
    }

    @Test
    fun `ne rien epargner en plein deficit n'est pas correct`() {
        val analyse = AnalyseurFinancier.analyser(
            ProfilUtilisateur(revenuNetMensuel = 900.0, loyer = 1100.0),
        )
        assertTrue(analyse.allocation.enDeficit)
        val epargne = analyse.indicateurs.firstOrNull { it.cle == CleIndicateur.TAUX_EPARGNE }
        assertNotNull(epargne)
        assertEquals(NiveauIndicateur.CRITIQUE, epargne!!.niveau)
    }
}
