package app.monbudget.android

import app.monbudget.android.core.Formats
import app.monbudget.android.data.reference.ChargesSuggerees
import app.monbudget.android.data.reference.ReferentielVilles
import app.monbudget.android.domain.engine.AnalyseurFinancier
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.ChargeFixe
import app.monbudget.android.domain.model.CleIndicateur
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Dette
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.NiveauIndicateur
import app.monbudget.android.domain.model.ProfilUtilisateur
import app.monbudget.android.domain.model.Simulation
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.domain.i18n.pays
import app.monbudget.android.domain.i18n.pluriel
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AnalyseFinanciereTest {

    /**
     * Le moteur choisit son catalogue selon la locale par defaut : on la fixe pour
     * que la suite produise les memes phrases sur n'importe quelle machine.
     */
    @Before
    fun figerLaLocale() {
        Locale.setDefault(Locale.FRENCH)
    }


    private val base = ProfilUtilisateur(
        prenom = "Ana",
        age = 34,
        stabiliteRevenu = StabiliteRevenu.STABLE,
        revenuNetMensuel = 2800.0,
        villeId = "fr-nantes",
        loyer = 850.0,
        chargesLogement = 160.0,
        epargneDisponible = 4000.0,
        onboardingTermine = true,
    )

    // -----------------------------------------------------------------------
    // Diagnostic
    // -----------------------------------------------------------------------

    @Test
    fun `un loyer excessif declenche l'alerte logement`() {
        val analyse = AnalyseurFinancier.analyser(base.copy(loyer = 1400.0))
        val indicateur = analyse.indicateur(CleIndicateur.TAUX_EFFORT_LOGEMENT)
        assertNotNull(indicateur)
        assertTrue(indicateur!!.valeur > 0.45)
        assertEquals(NiveauIndicateur.CRITIQUE, indicateur.niveau)
        assertTrue(analyse.alertes.any { it.titre.contains("Logement") })
    }

    @Test
    fun `un credit renouvelable remonte en alerte critique`() {
        val analyse = AnalyseurFinancier.analyser(
            base,
            dettes = listOf(
                Dette(
                    libelle = "Revolving",
                    capitalRestant = 2500.0,
                    mensualite = 90.0,
                    tauxAnnuel = 20.0,
                    type = TypeDette.RENOUVELABLE,
                ),
            ),
        )
        assertTrue(
            analyse.alertes.any {
                it.gravite == GraviteAlerte.CRITIQUE && it.titre.contains("renouvelable")
            },
        )
        assertTrue(analyse.conseils.any { it.priorite == 1 })
    }

    @Test
    fun `le score reste borne entre 0 et 100`() {
        listOf(
            base.copy(revenuNetMensuel = 900.0, loyer = 800.0),
            base,
            base.copy(revenuNetMensuel = 12000.0, epargneDisponible = 200000.0, patrimoineInvesti = 400000.0),
        ).forEach { profil ->
            val score = AnalyseurFinancier.analyser(profil).score
            assertTrue("Score hors bornes : ${score.global}", score.global in 0..100)
            score.piliers.forEach { assertTrue(it.score in 0..100) }
        }
    }

    @Test
    fun `la somme des ponderations du score vaut un`() {
        val piliers = AnalyseurFinancier.analyser(base).score.piliers
        assertEquals(1.0, piliers.sumOf { it.poids }, 0.0001)
    }

    @Test
    fun `un patrimoine considerable amene la liberte financiere`() {
        val analyse = AnalyseurFinancier.analyser(
            base.copy(epargneDisponible = 150_000.0, patrimoineInvesti = 900_000.0),
        )
        assertEquals(
            app.monbudget.android.domain.model.PhaseFinanciere.LIBERTE,
            analyse.allocation.phase,
        )
    }

    // -----------------------------------------------------------------------
    // Comparaison locale
    // -----------------------------------------------------------------------

    @Test
    fun `la comparaison se fait par unite de consommation`() {
        val seul = AnalyseurFinancier.analyser(base).comparaison
        val famille = AnalyseurFinancier.analyser(base.copy(nbAdultes = 2, nbEnfants = 2)).comparaison
        // À revenu égal, un foyer de quatre a un revenu par UC bien plus faible.
        assertTrue(famille.revenuParUC < seul.revenuParUC)
        assertEquals(seul.revenuMedianParUC, famille.revenuMedianParUC, 0.001)
    }

    // -----------------------------------------------------------------------
    // Projection
    // -----------------------------------------------------------------------

    @Test
    fun `la projection couvre tout l'horizon demande`() {
        val projection = AnalyseurFinancier.analyser(base, horizonProjection = 36).projection
        assertEquals(37, projection.points.size)
        assertEquals(0, projection.points.first().mois)
        assertEquals(36, projection.points.last().mois)
    }

    @Test
    fun `l'inflation erode le pouvoir d'achat a revenu constant`() {
        val analyse = AnalyseurFinancier.analyser(
            base.copy(inflationPersonnalisee = 8.0),
            horizonProjection = 60,
        )
        val debut = analyse.projection.points.first()
        val fin = analyse.projection.points.last()
        assertTrue(fin.socleIndexe > debut.socleIndexe)
        assertTrue(
            "La marge réelle devrait se dégrader : ${debut.margeReelle} -> ${fin.margeReelle}",
            fin.margeReelle < debut.margeReelle,
        )
        assertTrue(analyse.projection.coutInflationCumule > 0.0)
    }

    @Test
    fun `une dette finit par etre soldee et libere sa mensualite`() {
        val analyse = AnalyseurFinancier.analyser(
            base,
            dettes = listOf(
                Dette(
                    libelle = "Prêt auto",
                    capitalRestant = 3000.0,
                    mensualite = 300.0,
                    tauxAnnuel = 4.0,
                    type = TypeDette.AUTO,
                ),
            ),
            horizonProjection = 36,
        )
        val sortie = analyse.projection.moisSortieDette
        assertNotNull("La dette devrait être soldée dans l'horizon", sortie)
        assertTrue(sortie!! in 1..14)
        assertEquals(0.0, analyse.projection.points.last().detteRestante, 0.01)
    }

    // -----------------------------------------------------------------------
    // Simulation
    // -----------------------------------------------------------------------

    @Test
    fun `une simulation neutre laisse l'analyse inchangee`() {
        val reference = AnalyseurFinancier.analyser(base)
        val simulee = AnalyseurFinancier.analyser(base, simulation = Simulation())
        assertEquals(reference.allocation.margeManoeuvre, simulee.allocation.margeManoeuvre, 0.001)
        assertEquals(reference.score.global, simulee.score.global)
    }

    @Test
    fun `baisser le loyer augmente la marge du montant economise`() {
        val reference = AnalyseurFinancier.analyser(base)
        val simulee = AnalyseurFinancier.analyser(
            base,
            simulation = Simulation(deltaLoyerPct = -20.0),
        )
        val economie = (base.loyer + base.chargesLogement) * 0.20
        assertEquals(
            reference.allocation.margeManoeuvre + economie,
            simulee.allocation.margeManoeuvre,
            1.0,
        )
    }

    @Test
    fun `la perte du revenu principal bascule en redressement`() {
        val simulee = AnalyseurFinancier.analyser(
            base,
            simulation = Simulation(revenuSupprime = true),
        )
        assertTrue(simulee.allocation.enDeficit)
        assertEquals(
            app.monbudget.android.domain.model.PhaseFinanciere.REDRESSEMENT,
            simulee.allocation.phase,
        )
    }

    // -----------------------------------------------------------------------
    // Conseils
    // -----------------------------------------------------------------------

    @Test
    fun `les conseils sont ordonnes par priorite puis par gain`() {
        val conseils = AnalyseurFinancier.analyser(
            base.copy(loyer = 1300.0, epargneDisponible = 0.0),
            charges = listOf(
                ChargeFixe(
                    libelle = "Streaming",
                    montant = 60.0,
                    categorie = CategorieCharge.ABONNEMENT,
                    essentielle = false,
                ),
            ),
        ).conseils

        assertTrue(conseils.isNotEmpty())
        conseils.zipWithNext { a, b ->
            assertTrue(
                "Ordre rompu entre « ${a.titre} » et « ${b.titre} »",
                a.priorite < b.priorite || (a.priorite == b.priorite && a.gainMensuel >= b.gainMensuel),
            )
        }
        assertTrue("Le plan devrait rester lisible", conseils.size <= 8)
    }

    @Test
    fun `chaque conseil porte une action formulee`() {
        AnalyseurFinancier.analyser(base).conseils.forEach { conseil ->
            assertTrue(conseil.titre.isNotBlank())
            assertTrue(conseil.action.isNotBlank())
            assertTrue(conseil.explication.isNotBlank())
        }
    }

    // -----------------------------------------------------------------------
    // Référentiel et amorçage
    // -----------------------------------------------------------------------

    @Test
    fun `le referentiel de villes est structurellement valide`() {
        val villes = ReferentielVilles.villes
        assertEquals("Identifiants dupliqués", villes.size, villes.map { it.id }.distinct().size)
        villes.forEach { ville ->
            assertTrue("${ville.nom} : panier vital nul", ville.panierVitalParUC > 0)
            assertTrue("${ville.nom} : loyer médian nul", ville.loyerMedianParUC > 0)
            assertTrue("${ville.nom} : revenu médian nul", ville.revenuMedianParUC > 0)
            assertTrue("${ville.nom} : inflation aberrante", ville.inflationAnnuelle in 0.0..45.0)
            assertTrue("${ville.nom} : rendement aberrant", ville.rendementSansRisque in 0.0..15.0)
        }
    }

    @Test
    fun `chaque pays a un nom et une devise connus dans les quatre langues`() {
        val villes = ReferentielVilles.villes
        assertTrue("Couverture mondiale perdue", villes.map { it.paysCode }.distinct().size >= 190)
        val codes = Devise.toutes.map { it.code }
        assertEquals("Devises dupliquées", codes.size, codes.distinct().size)
        villes.forEach { ville ->
            assertTrue("${ville.id} : devise inconnue", ville.devise.code in codes)
            assertTrue("${ville.id} : ni un nom, ni quatre", ville.nom.count { it == '/' } in setOf(0, 3))
        }
        // Un code de devise mal saisi retomberait sans bruit sur l'euro.
        val euro = villes.filter { it.devise == Devise.EUR }.map { it.paysCode }.toSet()
        assertEquals(
            setOf(
                "FR", "BE", "LU", "ES", "PT", "IT", "DE", "AD", "AT", "BG", "CY", "EE", "FI", "GR",
                "HR", "IE", "LT", "LV", "MC", "ME", "MT", "NL", "SI", "SK", "SM", "XK",
            ),
            euro,
        )
        listOf("fr", "en", "es", "pt").forEach { langue ->
            villes.distinctBy { it.paysCode }.forEach { ville ->
                val nom = Textes.pour(Locale.forLanguageTag(langue)).pays(ville)
                assertTrue("${ville.paysCode} sans nom en $langue", nom.isNotBlank() && nom != ville.paysCode)
            }
        }
    }

    @Test
    fun `une ville se trouve sans accents et dans la langue de lecture`() {
        fun premier(requete: String, langue: String) =
            ReferentielVilles.rechercher(requete, Textes.pour(Locale.forLanguageTag(langue))).first().id
        assertEquals("jp-tokyo", premier("toquio", "pt"))
        assertEquals("uk-londres", premier("london", "en"))
        assertEquals("br-sao-paulo", premier("sao p", "fr"))
        assertEquals("ci-abidjan", premier("cote d'ivoire", "fr"))
        assertEquals("de-berlin", premier("alemania", "es"))
        assertEquals("BR", ReferentielVilles.rechercher("", Textes.pour(Locale.forLanguageTag("pt")), "br").first().paysCode)
    }

    /**
     * Contrôle de bout en bout du référentiel : un foyer au revenu médian local,
     * logé au loyer médian et équipé des charges suggérées, doit dégager une marge
     * positive. Si ce n'est pas le cas, les repères de la ville sont incohérents
     * entre eux et toute l'analyse produite pour cette ville serait faussée.
     */
    @Test
    fun `un foyer median reste solvable dans chaque ville du referentiel`() {
        ReferentielVilles.villes.forEach { ville ->
            listOf(1 to 0, 2 to 2).forEach { (adultes, enfants) ->
                val uc = ProfilUtilisateur(nbAdultes = adultes, nbEnfants = enfants).unitesConsommation
                val profil = base.copy(
                    villeId = ville.id,
                    nbAdultes = adultes,
                    nbEnfants = enfants,
                    revenuNetMensuel = ville.revenuMedianParUC * uc,
                    loyer = ville.loyerMedianParUC * uc,
                    chargesLogement = 0.0,
                    epargneDisponible = 0.0,
                )
                val analyse = AnalyseurFinancier.analyser(
                    profil,
                    charges = ChargesSuggerees.pour(profil, ville),
                )
                assertTrue(
                    "${ville.nom} ($adultes adulte(s), $enfants enfant(s)) : marge de " +
                        "${analyse.allocation.margeManoeuvre} pour un revenu médian",
                    analyse.allocation.margeManoeuvre > 0.0,
                )
            }
        }
    }

    @Test
    fun `une ville inconnue retombe sur la valeur par defaut`() {
        assertEquals(ReferentielVilles.parDefaut.id, ReferentielVilles.parId("ville-inexistante").id)
        assertEquals(ReferentielVilles.parDefaut.id, ReferentielVilles.parId(null).id)
    }

    // -----------------------------------------------------------------------
    // Mise en forme
    // -----------------------------------------------------------------------

    @Test
    fun `le formatage respecte la devise`() {
        assertTrue(Formats.montant(1240.0, Devise.EUR).endsWith("€"))
        assertTrue(Formats.montant(95000.0, Devise.XOF).endsWith("FCFA"))
        assertTrue(Formats.montant(3200.0, Devise.CHF).startsWith("CHF"))
        assertEquals("33,5 %", Formats.pourcentage(0.335))
    }

    /** Le pluriel et la composition des durees changent d'une langue a l'autre. */
    @Test
    fun `les durees se composent dans chaque langue`() {
        val fr = Textes.pour(Locale.FRENCH)
        assertEquals("2 ans et 6 mois", fr.dureeTexte(30))
        assertEquals("3 ans", fr.dureeTexte(36))
        assertEquals("1 an", fr.dureeTexte(12))
        assertEquals("1 mois", fr.dureeTexte(1))

        val en = Textes.pour(Locale.ENGLISH)
        assertEquals("2 years and 6 months", en.dureeTexte(30))
        assertEquals("1 year", en.dureeTexte(12))
        assertEquals("1 month", en.dureeTexte(1))
    }

    @Test
    fun `l anglais colle le symbole au montant`() {
        val en = Locale.ENGLISH
        assertEquals("£14", Formats.montant(14.0, Devise.GBP, locale = en))
        assertEquals("-£1,601", Formats.montant(-1601.0, Devise.GBP, locale = en))
        assertEquals("CHF 14", Formats.montant(14.0, Devise.CHF, locale = en))
        assertEquals("£75k", Formats.montantCompact(75_000.0, Devise.GBP, en))
        assertEquals("2.8%", Formats.points(2.8, locale = en))
        assertEquals("£ 14", Formats.montant(14.0, Devise.GBP, locale = Locale.FRENCH))
        assertEquals("2,8 %", Formats.points(2.8, locale = Locale.FRENCH))
    }

    @Test
    fun `une quantite de un se lit au singulier`() {
        for ((langue, un, zero) in listOf(
            Triple("fr", "1 levier identifié", "0 levier identifié"),
            Triple("en", "1 lever identified", "0 levers identified"),
            Triple("es", "1 palanca identificada", "0 palancas identificadas"),
            Triple("pt", "1 alavanca identificada", "0 alavancas identificadas"),
        )) {
            val textes = Textes.pour(Locale.forLanguageTag(langue))
            fun phrase(n: Int) = textes.pluriel(n, Cle.PLAN_SOUS_TITRE_UN, Cle.PLAN_SOUS_TITRE, n)
            assertTrue(phrase(1), phrase(1).startsWith(un))
            assertTrue(phrase(0), phrase(0).startsWith(zero))
        }
    }

    /**
     * Les separateurs suivent la langue de lecture, la devise reste celle de la
     * ville. On n'affirme pas quel caractere separateur le JDK choisit — le
     * francais utilise une espace fine insecable — mais qu'il differe bien d'une
     * langue a l'autre.
     */
    @Test
    fun `le formatage des nombres suit la locale`() {
        val enFrancais = Formats.montant(1240.0, Devise.EUR, locale = Locale.FRENCH)
        val enAnglais = Formats.montant(1240.0, Devise.EUR, locale = Locale.ENGLISH)

        assertTrue(enFrancais, enFrancais.startsWith("1") && enFrancais.contains("240"))
        assertEquals("1,240 €", enAnglais)
        assertNotEquals(enFrancais, enAnglais)

        // La devise ne depend pas de la langue : elle vient de la ville.
        assertTrue(Formats.montant(95000.0, Devise.XOF, locale = Locale.ENGLISH).endsWith("FCFA"))
    }

    @Test
    fun `un profil vierge ne fait pas exploser le moteur`() {
        val analyse = AnalyseurFinancier.analyser(ProfilUtilisateur())
        assertNotNull(analyse.allocation)
        assertFalse(analyse.score.mention.isBlank())
        assertTrue(analyse.projection.points.isNotEmpty())
    }
}
