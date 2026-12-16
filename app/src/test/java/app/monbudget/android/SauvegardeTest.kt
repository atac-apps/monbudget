package app.monbudget.android

import app.monbudget.android.data.local.FormatSauvegarde
import app.monbudget.android.data.local.LectureSauvegarde
import app.monbudget.android.data.local.Sauvegarde
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Depense
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Objectif
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.ProfilRisque
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Snapshot
import app.monbudget.android.domain.model.StatutLogement
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SauvegardeTest {

    private val complete = Sauvegarde(
        date = LocalDate.of(2026, 12, 16),
        profil = ProfilUtilisateur(
            prenom = "Zoé « l'été »",
            age = 41,
            revenuNetMensuel = 2345.67,
            revenusComplementaires = 12.0,
            villeId = "br-sao-paulo",
            nbAdultes = 2,
            nbEnfants = 3,
            statutLogement = StatutLogement.HEBERGE,
            loyer = 800.5,
            epargneDisponible = 1500.0,
            profilRisque = ProfilRisque.entries.last(),
            inflationPersonnalisee = 3.4,
            ageRetraite = 67,
            onboardingTermine = true,
        ),
        charges = listOf(
            ChargeFixe(1, "Électricité", 60.0, CategorieCharge.ENERGIE, jourPrelevement = 5),
            ChargeFixe(2, "Vidéo", 9.99, CategorieCharge.ABONNEMENT, essentielle = false, active = false),
        ),
        dettes = listOf(
            Dette(id = 1, libelle = "Auto", capitalRestant = 4000.0, mensualite = 150.0, tauxAnnuel = 4.2),
        ),
        objectifs = listOf(Objectif(id = 1, libelle = "Voyage", montantCible = 900.0, montantActuel = 30.0)),
        depenses = listOf(
            Depense(1, 2.5, CategorieDepense.RESTAURANT, LocalDate.of(2026, 12, 15), "café"),
            Depense(2, 30.0, CategorieDepense.CADEAUX, LocalDate.of(2026, 12, 16)),
        ),
        historique = listOf(
            Snapshot("2026-11", 1L, 2000.0, 1500.0, -50.0, 100.0, -900.0, 42, PhaseFinanciere.STABILISATION),
        ),
    )

    private fun lue(texte: String) = (FormatSauvegarde.lire(texte) as LectureSauvegarde.Lue).sauvegarde

    @Test
    fun `une sauvegarde relue rend exactement les memes donnees`() {
        assertEquals(complete, lue(FormatSauvegarde.ecrire(complete)))
    }

    @Test
    fun `un fichier etranger ou abime est refuse en entier`() {
        val bon = FormatSauvegarde.ecrire(complete)
        listOf(
            "", "bonjour", "[]", "{}",
            bon.take(bon.length / 2),
            bon.replace("MonBudget", "AutreAppli"),
            bon.replace("2026-12-15", "hier"),
            bon.replace("2026-11", "2026-19"),
            bon.replace("2345.67", "\"NaN\""),
            bon.replace("9.99", "1e999"),
        ).forEach { assertEquals(it.take(60), LectureSauvegarde.Invalide, FormatSauvegarde.lire(it)) }
    }

    @Test
    fun `une sauvegarde plus recente que l application est signalee`() {
        val futur = FormatSauvegarde.ecrire(complete).replace("\"format\": 1", "\"format\": 2")
        assertEquals(LectureSauvegarde.TropRecente, FormatSauvegarde.lire(futur))
    }

    @Test
    fun `les valeurs hors bornes et les identifiants en double sont assainis`() {
        val sale = complete.copy(
            profil = complete.profil.copy(nbAdultes = 0, age = 400),
            depenses = complete.depenses.map { it.copy(id = 7, montant = -it.montant, note = "x".repeat(5000)) },
        )
        val lue = lue(FormatSauvegarde.ecrire(sale))
        assertEquals(1, lue.profil.nbAdultes)
        assertEquals(99, lue.profil.age)
        assertEquals(listOf(1L, 2L), lue.depenses.map { it.id })
        assertTrue(lue.depenses.all { it.montant >= 0.0 && it.note.length == 200 })
    }
}
