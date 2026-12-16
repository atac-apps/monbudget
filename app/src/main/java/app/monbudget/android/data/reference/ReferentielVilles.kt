package app.monbudget.android.data.reference

import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.nomVille
import app.monbudget.android.domain.i18n.pays
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Ville
import java.text.Normalizer
import java.util.Locale

/**
 * Référentiel géo-économique embarqué : l'application reste pleinement fonctionnelle
 * hors connexion. Les montants sont des médianes indicatives par unité de consommation,
 * exprimées en devise locale, et servent uniquement à calibrer le socle vital et les
 * comparaisons de niveau de vie. Tout est surchargeable par l'utilisateur.
 */
object ReferentielVilles {

    private fun v(
        id: String, nom: String, code: String, devise: Devise,
        indice: Double, loyer: Double, panier: Double, revenu: Double,
        inflation: Double, rendement: Double, cleNom: Cle? = null,
    ) = Ville(id, nom, cleNom, code, devise, indice, loyer, panier, revenu, inflation, rendement)

    private val releves: List<Ville> = listOf(
        // ---------------- France ----------------
        v("fr-paris", "Paris/Paris/París/Paris", "FR", Devise.EUR, 100.0, 1150.0, 690.0, 2450.0, 2.1, 2.4),
        v("fr-lyon", "Lyon", "FR", Devise.EUR, 82.0, 780.0, 610.0, 2180.0, 2.1, 2.4),
        v("fr-marseille", "Marseille/Marseille/Marsella/Marselha", "FR", Devise.EUR, 74.0, 660.0, 580.0, 1960.0, 2.1, 2.4),
        v("fr-bordeaux", "Bordeaux", "FR", Devise.EUR, 80.0, 750.0, 595.0, 2050.0, 2.1, 2.4),
        v("fr-toulouse", "Toulouse", "FR", Devise.EUR, 76.0, 680.0, 585.0, 2020.0, 2.1, 2.4),
        v("fr-nantes", "Nantes", "FR", Devise.EUR, 76.0, 690.0, 580.0, 2040.0, 2.1, 2.4),
        v("fr-lille", "Lille", "FR", Devise.EUR, 74.0, 650.0, 575.0, 1980.0, 2.1, 2.4),
        v("fr-strasbourg", "Strasbourg", "FR", Devise.EUR, 74.0, 640.0, 575.0, 2010.0, 2.1, 2.4),
        v("fr-rennes", "Rennes", "FR", Devise.EUR, 73.0, 640.0, 570.0, 1990.0, 2.1, 2.4),
        v("fr-montpellier", "Montpellier", "FR", Devise.EUR, 72.0, 640.0, 565.0, 1890.0, 2.1, 2.4),
        v("fr-nice", "Nice/Nice/Niza/Nice", "FR", Devise.EUR, 84.0, 800.0, 615.0, 1980.0, 2.1, 2.4),
        v("fr-moyenne", "", "FR", Devise.EUR, 66.0, 540.0, 545.0, 1900.0, 2.1, 2.4, Cle.VILLE_MOYENNE),
        v("fr-rural", "", "FR", Devise.EUR, 60.0, 450.0, 530.0, 1780.0, 2.1, 2.4, Cle.ZONE_RURALE),

        // ---------------- Belgique / Luxembourg / Suisse ----------------
        v("be-bruxelles", "Bruxelles/Brussels/Bruselas/Bruxelas", "BE", Devise.EUR, 79.0, 780.0, 610.0, 2200.0, 2.4, 2.0),
        v("be-anvers", "Anvers/Antwerp/Amberes/Antuérpia", "BE", Devise.EUR, 74.0, 700.0, 590.0, 2150.0, 2.4, 2.0),
        v("be-liege", "Liège/Liège/Lieja/Liège", "BE", Devise.EUR, 68.0, 590.0, 565.0, 1980.0, 2.4, 2.0),
        v("lu-luxembourg", "Luxembourg/Luxembourg/Luxemburgo/Luxemburgo", "LU", Devise.EUR, 108.0, 1400.0, 720.0, 3350.0, 2.0, 1.8),
        v("ch-geneve", "Genève/Geneva/Ginebra/Genebra", "CH", Devise.CHF, 148.0, 1850.0, 1180.0, 5200.0, 1.1, 0.9),
        v("ch-lausanne", "Lausanne/Lausanne/Lausana/Lausana", "CH", Devise.CHF, 138.0, 1620.0, 1120.0, 4900.0, 1.1, 0.9),
        v("ch-zurich", "Zurich/Zurich/Zúrich/Zurique", "CH", Devise.CHF, 152.0, 1900.0, 1200.0, 5500.0, 1.1, 0.9),

        // ---------------- Amérique du Nord ----------------
        v("ca-montreal", "Montréal/Montreal/Montreal/Montreal", "CA", Devise.CAD, 82.0, 1250.0, 880.0, 3200.0, 2.3, 3.0),
        v("ca-quebec", "Québec/Quebec City/Quebec/Quebeque", "CA", Devise.CAD, 74.0, 1020.0, 830.0, 3050.0, 2.3, 3.0),
        v("ca-toronto", "Toronto", "CA", Devise.CAD, 99.0, 1850.0, 950.0, 3600.0, 2.3, 3.0),
        v("ca-ottawa", "Ottawa", "CA", Devise.CAD, 86.0, 1450.0, 890.0, 3500.0, 2.3, 3.0),
        v("us-newyork", "New York/New York/Nueva York/Nova Iorque", "US", Devise.USD, 132.0, 2400.0, 1150.0, 4300.0, 2.6, 4.0),
        v("us-austin", "Austin", "US", Devise.USD, 92.0, 1450.0, 950.0, 3800.0, 2.6, 4.0),
        v("us-chicago", "Chicago", "US", Devise.USD, 96.0, 1550.0, 970.0, 3700.0, 2.6, 4.0),

        // ---------------- Afrique de l'Ouest (zone XOF) ----------------
        v("bj-cotonou", "Cotonou", "BJ", Devise.XOF, 34.0, 45_000.0, 65_000.0, 150_000.0, 3.2, 3.5),
        v("bj-porto-novo", "Porto-Novo", "BJ", Devise.XOF, 29.0, 32_000.0, 58_000.0, 125_000.0, 3.2, 3.5),
        v("bj-parakou", "Parakou", "BJ", Devise.XOF, 26.0, 25_000.0, 52_000.0, 110_000.0, 3.2, 3.5),
        v("tg-lome", "Lomé", "TG", Devise.XOF, 31.0, 38_000.0, 60_000.0, 135_000.0, 2.8, 3.5),
        v("ci-abidjan", "Abidjan", "CI", Devise.XOF, 41.0, 70_000.0, 82_000.0, 210_000.0, 3.5, 3.5),
        v("ci-yamoussoukro", "Yamoussoukro", "CI", Devise.XOF, 31.0, 40_000.0, 65_000.0, 150_000.0, 3.5, 3.5),
        v("sn-dakar", "Dakar/Dakar/Dakar/Dacar", "SN", Devise.XOF, 40.0, 68_000.0, 80_000.0, 200_000.0, 3.0, 3.5),
        v("ml-bamako", "Bamako", "ML", Devise.XOF, 28.0, 32_000.0, 55_000.0, 120_000.0, 3.4, 3.5),
        v("bf-ouagadougou", "Ouagadougou", "BF", Devise.XOF, 27.0, 30_000.0, 53_000.0, 115_000.0, 3.6, 3.5),

        // ---------------- Afrique centrale (zone XAF) ----------------
        v("cm-douala", "Douala", "CM", Devise.XAF, 35.0, 50_000.0, 68_000.0, 165_000.0, 4.0, 3.5),
        v("cm-yaounde", "Yaoundé", "CM", Devise.XAF, 33.0, 45_000.0, 65_000.0, 160_000.0, 4.0, 3.5),
        v("ga-libreville", "Libreville", "GA", Devise.XAF, 47.0, 95_000.0, 105_000.0, 280_000.0, 2.5, 3.5),

        // ---------------- Maghreb ----------------
        v("ma-casablanca", "Casablanca", "MA", Devise.MAD, 38.0, 1_900.0, 1_900.0, 5_800.0, 2.2, 2.8),
        v("ma-rabat", "Rabat", "MA", Devise.MAD, 37.0, 1_850.0, 1_850.0, 5_900.0, 2.2, 2.8),
        v("ma-marrakech", "Marrakech/Marrakesh/Marrakech/Marraquexe", "MA", Devise.MAD, 34.0, 1_500.0, 1_700.0, 5_000.0, 2.2, 2.8),
        v("tn-tunis", "Tunis/Tunis/Túnez/Tunes", "TN", Devise.TND, 30.0, 420.0, 480.0, 1_450.0, 6.5, 6.0),

        // ---------------- Europe du Sud / Ouest ----------------
        v("es-madrid", "Madrid", "ES", Devise.EUR, 74.0, 780.0, 545.0, 1_780.0, 2.5, 2.0),
        v("es-barcelone", "Barcelone/Barcelona/Barcelona/Barcelona", "ES", Devise.EUR, 76.0, 830.0, 555.0, 1_800.0, 2.5, 2.0),
        v("pt-lisbonne", "Lisbonne/Lisbon/Lisboa/Lisboa", "PT", Devise.EUR, 70.0, 720.0, 490.0, 1_550.0, 2.4, 2.0),
        v("pt-porto", "Porto/Porto/Oporto/Porto", "PT", Devise.EUR, 64.0, 580.0, 465.0, 1_420.0, 2.4, 2.0),
        v("it-milan", "Milan/Milan/Milán/Milão", "IT", Devise.EUR, 84.0, 900.0, 605.0, 2_000.0, 2.0, 2.0),
        v("it-rome", "Rome/Rome/Roma/Roma", "IT", Devise.EUR, 76.0, 760.0, 580.0, 1_850.0, 2.0, 2.0),
        v("de-berlin", "Berlin/Berlin/Berlín/Berlim", "DE", Devise.EUR, 78.0, 780.0, 590.0, 2_250.0, 2.2, 2.2),
        v("de-munich", "Munich/Munich/Múnich/Munique", "DE", Devise.EUR, 92.0, 1_100.0, 640.0, 2_600.0, 2.2, 2.2),
        v("uk-londres", "Londres/London/Londres/Londres", "GB", Devise.GBP, 118.0, 1_550.0, 780.0, 3_100.0, 2.8, 4.2),
        v("uk-manchester", "Manchester", "GB", Devise.GBP, 82.0, 950.0, 660.0, 2_450.0, 2.8, 4.2),
    )

    /**
     * Autres villes des pays relevés ci-dessus. Leur loyer est un multiple de la
     * moyenne des villes connues du pays : moins précis, donc signalé comme tel.
     */
    private val complements: List<Ville> = listOf(
        "FR" to "Grenoble:0.95|Dijon:0.85|Toulon|Reims:0.85|Saint-Étienne:0.7|Clermont-Ferrand:0.8|Le Havre:0.8|Tours:0.85|Saint-Denis (La Réunion):0.95|Pointe-à-Pitre:0.95|Fort-de-France:0.95|Cayenne|Mamoudzou:0.9",
        "BE" to "Gand/Ghent/Gante/Gante:1.05|Charleroi:0.8|Namur:0.95",
        "CH" to "Berne/Bern/Berna/Berna:0.8|Bâle/Basel/Basilea/Basileia:0.85",
        "LU" to "Esch-sur-Alzette:0.8",
        "CA" to "Vancouver:1.35|Calgary:1.1|Edmonton:0.9|Winnipeg:0.85|Halifax:1.1",
        "US" to "Los Angeles:1.3|San Francisco/San Francisco/San Francisco/São Francisco:1.5|Miami:1.35|Houston:0.85|Boston:1.5|Seattle:1.25|Atlanta:1|Washington:1.35|Philadelphie/Philadelphia/Filadelfia/Filadélfia:0.95",
        "BJ" to "Abomey-Calavi:0.9|Bohicon:0.7|Natitingou:0.65",
        "TG" to "Kara:0.6|Sokodé:0.55|Kpalimé:0.6",
        "CI" to "Bouaké:0.6|San-Pédro:0.7|Korhogo:0.5",
        "SN" to "Thiès:0.55|Saint-Louis:0.55|Touba:0.5",
        "ML" to "Sikasso:0.65|Ségou:0.65",
        "BF" to "Bobo-Dioulasso:0.75|Koudougou:0.6",
        "CM" to "Bafoussam:0.65|Garoua:0.6|Bamenda:0.6",
        "GA" to "Port-Gentil:1.05|Franceville:0.6",
        "MA" to "Fès/Fez/Fez/Fez:0.7|Tanger/Tangier/Tánger/Tânger:0.95|Agadir:0.9",
        "TN" to "Sfax:0.75|Sousse/Sousse/Susa/Sousse:0.85",
        "ES" to "Valence/Valencia/Valencia/Valência:0.85|Séville/Seville/Sevilla/Sevilha:0.75|Malaga/Málaga/Málaga/Málaga:0.9|Bilbao:0.9|Saragosse/Zaragoza/Zaragoza/Saragoça:0.7",
        "PT" to "Braga:0.8|Coimbra:0.8|Faro:0.9",
        "IT" to "Naples/Naples/Nápoles/Nápoles:0.7|Turin/Turin/Turín/Turim:0.65|Florence/Florence/Florencia/Florença:0.95|Palerme/Palermo/Palermo/Palermo:0.55",
        "DE" to "Hambourg/Hamburg/Hamburgo/Hamburgo:0.95|Francfort/Frankfurt/Fráncfort/Frankfurt:1|Cologne/Cologne/Colonia/Colónia:0.85|Leipzig:0.6",
        "GB" to "Birmingham:0.75|Édimbourg/Edinburgh/Edimburgo/Edimburgo:0.85|Glasgow:0.7|Bristol:0.95|Leeds:0.7",
    ).flatMap { (code, noms) -> completer(code, noms) }

    private fun completer(code: String, noms: String): List<Ville> {
        val connues = releves.filter { it.paysCode == code && it.cleNom == null }
        fun moyenne(valeur: (Ville) -> Double) = connues.map(valeur).average()
        val repere = connues.first().copy(
            indiceCoutVie = moyenne { it.indiceCoutVie },
            loyerMedianParUC = moyenne { it.loyerMedianParUC },
            panierVitalParUC = moyenne { it.panierVitalParUC },
            revenuMedianParUC = moyenne { it.revenuMedianParUC },
            estimation = true,
        )
        val villes = noms.split('|').map { entree ->
            val nom = entree.substringBefore(':')
            val facteur = entree.substringAfter(':', "1").toDouble()
            // Salaires et prix suivent le loyer, mais de loin.
            val attenue = 1.0 + (facteur - 1.0) * 0.4
            repere.decliner(nom, attenue, facteur, 1.0 + (facteur - 1.0) * 0.25, attenue)
        }
        val existantes = releves.filter { it.paysCode == code }.map { it.id }.toSet()
        return villes + repere.zonesGeneriques().filter { it.id !in existantes }
    }

    /** Toutes les villes : relevés d'abord, puis estimations du monde entier. */
    val villes: List<Ville> = releves + complements + ReferentielMonde.villes

    val parDefaut: Ville = villes.first { it.id == "fr-paris" }

    private val index: Map<String, Ville> = villes.associateBy { it.id }

    fun parId(id: String?): Ville = id?.let { index[it] } ?: parDefaut

    /**
     * Ville proposée d'emblée à quelqu'un dont le téléphone est réglé sur ce pays.
     */
    fun parPays(code: String): Ville? = villes.firstOrNull { it.paysCode == code.uppercase(Locale.ROOT) }

    /**
     * Recherche sur la ville et sur le pays, tels qu'ils s'écrivent dans la langue
     * de lecture et sans exiger les accents : « cote d'ivoire » doit suffire. Les
     * noms qui commencent par la requête passent devant, et le pays du téléphone
     * ouvre la liste quand rien n'est encore tapé.
     */
    fun rechercher(requete: String, textes: Textes, paysProche: String = ""): List<Ville> {
        val q = simplifier(requete.trim())
        if (q.isEmpty()) return villes.sortedBy { it.paysCode != paysProche.uppercase(Locale.ROOT) }
        val pays = villes.distinctBy { it.paysCode }.associate { it.paysCode to simplifier(textes.pays(it)) }
        return villes.mapNotNull { ville ->
            val nom = simplifier(textes.nomVille(ville))
            val nomPays = pays.getValue(ville.paysCode)
            val rang = when {
                nom.startsWith(q) -> 0
                nomPays.startsWith(q) -> 1
                nom.contains(q) || nomPays.contains(q) -> 2
                // Le nom local ou français reste trouvable depuis une autre langue.
                simplifier(ville.nom).contains(q) -> 3
                else -> null
            }
            rang?.let { it to ville }
        }.sortedBy { it.first }.map { it.second }
    }

    private val accents = Regex("\\p{Mn}+")

    private fun simplifier(texte: String): String =
        Normalizer.normalize(texte, Normalizer.Form.NFD).replace(accents, "")
            .replace('’', '\'').replace('-', ' ').lowercase(Locale.ROOT)
}
