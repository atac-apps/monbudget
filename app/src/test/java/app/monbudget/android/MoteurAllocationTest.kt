package app.monbudget.android

import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.engine.ContexteFinancier
import app.monbudget.android.domain.engine.MoteurAllocation
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.ProfilRisque
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.model.TypeEnveloppe
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class MoteurAllocationTest {

    /**
     * Le moteur choisit son catalogue selon la locale par defaut : on la fixe pour
     * que la suite produise les memes phrases sur n'importe quelle machine.
     */
    @Before
    fun figerLaLocale() {
        Locale.setDefault(Locale.FRENCH)
    }

    private fun profil(
        revenu: Double = 2600.0,
        loyer: Double = 800.0,
        chargesLogement: Double = 150.0,
        epargne: Double = 6000.0,
        adultes: Int = 1,
        enfants: Int = 0,
        stabilite: StabiliteRevenu = StabiliteRevenu.TRES_STABLE,
        villeId: String = "fr-lyon",
    ) = ProfilUtilisateur(
        prenom = "Test",
        age = 32,
        stabiliteRevenu = stabilite,
        revenuNetMensuel = revenu,
        villeId = villeId,
        nbAdultes = adultes,
        nbEnfants = enfants,
        loyer = loyer,
        chargesLogement = chargesLogement,
        epargneDisponible = epargne,
        profilRisque = ProfilRisque.EQUILIBRE,
    )

    private fun contexte(
        p: ProfilUtilisateur,
        charges: List<ChargeFixe> = emptyList(),
        dettes: List<Dette> = emptyList(),
    ) = ContexteFinancier.construire(
        profil = p,
        ville = ReferentielVilles.parId(p.villeId),
        charges = charges,
        dettes = dettes,
        objectifs = emptyList(),
    )

    // -----------------------------------------------------------------------
    // Unités de consommation et revenu de référence
    // -----------------------------------------------------------------------

    @Test
    fun `l'echelle OCDE pondere adultes et enfants`() {
        assertEquals(1.0, profil(adultes = 1, enfants = 0).unitesConsommation, 0.001)
        assertEquals(1.5, profil(adultes = 2, enfants = 0).unitesConsommation, 0.001)
        assertEquals(2.1, profil(adultes = 2, enfants = 2).unitesConsommation, 0.001)
    }

    @Test
    fun `les revenus variables sont ponderes par la prudence`() {
        val p = profil(revenu = 2000.0, stabilite = StabiliteRevenu.TRES_VARIABLE)
            .copy(revenusVariables = 1000.0)
        // 2000 + 1000 * 0,55
        assertEquals(2550.0, p.revenuReference, 0.01)
        assertEquals(3000.0, p.revenuOptimiste, 0.01)
    }

    // -----------------------------------------------------------------------
    // Socle vital
    // -----------------------------------------------------------------------

    @Test
    fun `detailler l'alimentation ne double pas le panier vital`() {
        val p = profil()
        val sans = contexte(p)
        val avec = contexte(
            p,
            charges = listOf(
                ChargeFixe(
                    libelle = "Courses",
                    montant = 300.0,
                    categorie = CategorieCharge.ALIMENTATION,
                ),
            ),
        )
        // Le socle augmente de moins que les 300 € saisis, puisque le panier
        // théorique est réduit d'autant.
        val ecart = avec.socle.total - sans.socle.total
        assertTrue("Le socle a augmenté de $ecart au lieu de rester quasi stable", ecart < 300.0)
        assertTrue(avec.vieCourante < sans.vieCourante)
    }

    @Test
    fun `une charge annuelle est mensualisee`() {
        val charge = ChargeFixe(
            libelle = "Assurance",
            montant = 240.0,
            categorie = CategorieCharge.ASSURANCE,
            periodicite = Periodicite.ANNUELLE,
        )
        assertEquals(20.0, charge.montantMensualise, 0.001)
        assertEquals(20.0, charge.provisionNonMensuelle, 0.001)
    }

    @Test
    fun `une charge desactivee ne pese rien`() {
        val charge = ChargeFixe(
            libelle = "Salle de sport",
            montant = 40.0,
            categorie = CategorieCharge.SPORT,
            active = false,
        )
        assertEquals(0.0, charge.montantMensualise, 0.001)
    }

    // -----------------------------------------------------------------------
    // Conservation du revenu
    // -----------------------------------------------------------------------

    @Test
    fun `les enveloppes epuisent exactement le revenu`() {
        val allocation = MoteurAllocation.calculer(contexte(profil()))
        val total = allocation.enveloppes
            .filter { it.type != TypeEnveloppe.DECOUVERT }
            .sumOf { it.montant }
        assertEquals(allocation.revenuReference, total, 0.01)
    }

    @Test
    fun `un budget deficitaire expose le trou et n'alloue rien`() {
        val allocation = MoteurAllocation.calculer(
            contexte(profil(revenu = 1200.0, loyer = 1100.0, chargesLogement = 200.0)),
        )
        assertTrue(allocation.enDeficit)
        assertEquals(PhaseFinanciere.REDRESSEMENT, allocation.phase)
        assertEquals(0.0, allocation.montantLibre, 0.001)
        assertEquals(0.0, allocation.montantInvestissement, 0.001)
        assertNotNull(allocation.enveloppe(TypeEnveloppe.DECOUVERT))
        assertEquals(
            -allocation.margeManoeuvre,
            allocation.enveloppe(TypeEnveloppe.DECOUVERT)!!.montant,
            0.01,
        )
    }

    // -----------------------------------------------------------------------
    // Phases
    // -----------------------------------------------------------------------

    @Test
    fun `sans reserve on est en stabilisation`() {
        val allocation = MoteurAllocation.calculer(contexte(profil(epargne = 0.0)))
        assertEquals(PhaseFinanciere.STABILISATION, allocation.phase)
    }

    @Test
    fun `une reserve partielle place en securisation`() {
        val ctx = contexte(profil(epargne = 0.0))
        // Deux mois de socle : au-dessus du seuil d'un mois, sous la cible.
        val allocation = MoteurAllocation.calculer(
            contexte(profil(epargne = ctx.socle.total * 2)),
        )
        assertEquals(PhaseFinanciere.SECURISATION, allocation.phase)
    }

    @Test
    fun `une reserve complete debloque la construction`() {
        val ctx = contexte(profil(epargne = 0.0))
        val allocation = MoteurAllocation.calculer(
            contexte(profil(epargne = ctx.socle.total * 12)),
        )
        assertEquals(PhaseFinanciere.CONSTRUCTION, allocation.phase)
    }

    // -----------------------------------------------------------------------
    // Fonds d'urgence
    // -----------------------------------------------------------------------

    @Test
    fun `l'instabilite des revenus augmente la cible de reserve`() {
        val stable = MoteurAllocation.calculer(
            contexte(profil(stabilite = StabiliteRevenu.TRES_STABLE)),
        ).fondsUrgence
        val instable = MoteurAllocation.calculer(
            contexte(profil(stabilite = StabiliteRevenu.TRES_VARIABLE)),
        ).fondsUrgence
        assertTrue(instable.moisCible > stable.moisCible)
        assertTrue(instable.cible > stable.cible)
    }

    @Test
    fun `les enfants et la propriete augmentent la cible de reserve`() {
        val seul = MoteurAllocation.calculer(contexte(profil())).fondsUrgence.moisCible
        val famille = MoteurAllocation.calculer(
            contexte(
                profil(enfants = 2).copy(statutLogement = StatutLogement.PROPRIETAIRE_AVEC_PRET),
            ),
        ).fondsUrgence.moisCible
        assertTrue("$famille devrait dépasser $seul", famille > seul)
    }

    @Test
    fun `une reserve complete supprime l'effort de reconstitution`() {
        val ctx = contexte(profil(epargne = 0.0))
        val allocation = MoteurAllocation.calculer(
            contexte(profil(epargne = ctx.socle.total * 12)),
        )
        assertTrue(allocation.fondsUrgence.complet)
        assertEquals(0, allocation.fondsUrgence.moisPourAtteindre)
    }

    // -----------------------------------------------------------------------
    // Investissement
    // -----------------------------------------------------------------------

    @Test
    fun `on n'investit pas tant que la reserve est vide`() {
        val allocation = MoteurAllocation.calculer(contexte(profil(epargne = 0.0)))
        assertEquals(PhaseFinanciere.STABILISATION, allocation.phase)
        assertEquals(0.0, allocation.montantInvestissement, 0.001)
    }

    @Test
    fun `une dette chere bride l'investissement`() {
        val ctx = contexte(profil(epargne = 0.0))
        val reserve = ctx.socle.total * 12
        val sansDette = MoteurAllocation.calculer(contexte(profil(epargne = reserve)))
        val avecDette = MoteurAllocation.calculer(
            contexte(
                profil(epargne = reserve),
                dettes = listOf(
                    Dette(
                        libelle = "Crédit renouvelable",
                        capitalRestant = 3000.0,
                        mensualite = 120.0,
                        tauxAnnuel = 19.0,
                        type = TypeDette.RENOUVELABLE,
                    ),
                ),
            ),
        )
        val partSans = sansDette.montantInvestissement /
            (sansDette.montantInvestissement + sansDette.montantEpargne).coerceAtLeast(0.01)
        val partAvec = avecDette.montantInvestissement /
            (avecDette.montantInvestissement + avecDette.montantEpargne).coerceAtLeast(0.01)
        assertTrue("La part investie devrait chuter : $partSans vs $partAvec", partAvec < partSans)
    }

    @Test
    fun `un horizon court reduit l'exposition au risque`() {
        val ctx = contexte(profil(epargne = 0.0))
        val reserve = ctx.socle.total * 12
        val jeune = MoteurAllocation.calculer(contexte(profil(epargne = reserve).copy(age = 30)))
        val proche = MoteurAllocation.calculer(
            contexte(profil(epargne = reserve).copy(age = 62, ageRetraite = 64)),
        )
        assertTrue(proche.montantInvestissement < jeune.montantInvestissement)
    }

    // -----------------------------------------------------------------------
    // Taux d'épargne cible
    // -----------------------------------------------------------------------

    @Test
    fun `un revenu tres superieur au marche local releve la cible d'epargne`() {
        val modeste = MoteurAllocation.calculer(contexte(profil(revenu = 1700.0)))
        val aise = MoteurAllocation.calculer(contexte(profil(revenu = 7000.0)))
        assertTrue(
            "${aise.tauxEpargneCible} devrait dépasser ${modeste.tauxEpargneCible}",
            aise.tauxEpargneCible > modeste.tauxEpargneCible,
        )
    }

    @Test
    fun `aucune cible d'epargne n'est exigee en redressement`() {
        val allocation = MoteurAllocation.calculer(
            contexte(profil(revenu = 1200.0, loyer = 1100.0, chargesLogement = 200.0)),
        )
        assertEquals(0.0, allocation.tauxEpargneCible, 0.001)
    }
}
