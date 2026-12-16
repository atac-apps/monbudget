package app.monbudget.android.data.reference

import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.model.Devise
import app.monbudget.android.domain.model.Ville
import java.text.Normalizer
import java.util.Locale
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.round

/**
 * Repères du reste du monde, embarqués comme les autres.
 *
 * Il n'existe pas de relevé mondial, libre et homogène des loyers par ville. Plutôt
 * que d'en inventer un, chaque pays part de ses statistiques officielles (Banque
 * mondiale, Indicateurs du développement dans le monde, CC BY 4.0, données 2023 à
 * 2025) : revenu national par habitant, niveau des prix, inflation, taux des dépôts.
 * Le revenu médian, le loyer et le panier vital en sont déduits par les rapports
 * observés dans les pays que l'application connaît déjà, à niveau de vie comparable.
 *
 * Ce sont donc des estimations : l'écran le dit, et tout reste corrigeable. Les pays
 * sans statistique récente ou en hyperinflation sont absents, un repère faux étant
 * pire que pas de repère.
 */
internal object ReferentielMonde {

    /** Montants pour la ville principale ; les suivantes en sont déclinées. */
    private fun p(
        code: String, devise: String, revenu: Double, loyer: Double, panier: Double,
        inflation: Double, rendement: Double, indice: Double, noms: String,
    ): List<Ville> {
        val principale = Ville(
            id = "", nom = "", paysCode = code, devise = Devise.parCode(devise),
            indiceCoutVie = indice, loyerMedianParUC = loyer, panierVitalParUC = panier,
            revenuMedianParUC = revenu, inflationAnnuelle = inflation,
            rendementSansRisque = rendement, estimation = true,
        )
        val villes = noms.split('|').mapIndexed { rang, nom ->
            when (rang) {
                0 -> principale.decliner(nom, 1.0, 1.0, 1.0, 1.0)
                1 -> principale.decliner(nom, 0.93, 0.80, 0.95, 0.92)
                else -> principale.decliner(nom, 0.88, 0.70, 0.92, 0.88)
            }
        }
        // Une ville-État n'a ni ville moyenne ni campagne.
        return if (villes.size > 1) villes + principale.zonesGeneriques() else villes
    }

    val villes: List<Ville> = listOf(
        p("AD", "EUR", 2100.0, 880.0, 540.0, 2.6, 2.2, 75.0, "Andorre-la-Vieille/Andorra la Vella/Andorra la Vieja/Andorra-a-Velha"),
        p("AE", "AED", 8300.0, 3500.0, 2100.0, 1.3, 1.1, 72.0, "Dubaï/Dubai/Dubái/Dubai|Abou Dabi/Abu Dhabi/Abu Dabi/Abu Dhabi|Charjah/Sharjah/Sharjah/Sharjah"),
        p("AF", "AFN", 4100.0, 1200.0, 1800.0, 0.5, 0.5, 20.0, "Kaboul/Kabul/Kabul/Cabul|Hérat/Herat/Herat/Herat|Kandahar"),
        p("AG", "XCD", 4100.0, 1600.0, 1300.0, 1.4, 1.3, 78.0, "Saint John's"),
        p("AL", "ALL", 74_000.0, 28_000.0, 24_000.0, 2.1, 1.9, 49.0, "Tirana|Durrës|Vlorë"),
        p("AM", "AMD", 270_000.0, 97_000.0, 88_000.0, 3.3, 8.0, 43.0, "Erevan/Yerevan/Ereván/Erevan|Gyumri"),
        p("AO", "AOA", 430_000.0, 130_000.0, 150_000.0, 20.2, 8.0, 33.0, "Luanda|Huambo|Lobito|Benguela"),
        p("AR", "ARS", 1_700_000.0, 650_000.0, 540_000.0, 39.1, 12.0, 52.0, "Buenos Aires|Córdoba|Rosario|Mendoza"),
        p("AT", "EUR", 2400.0, 1000.0, 640.0, 3.5, 3.0, 89.0, "Vienne/Vienna/Viena/Viena|Graz|Linz|Salzbourg/Salzburg/Salzburgo/Salzburgo"),
        p("AU", "AUD", 4700.0, 2000.0, 1300.0, 2.9, 2.4, 104.0, "Sydney|Melbourne|Brisbane|Perth|Adélaïde/Adelaide/Adelaida/Adelaide"),
        p("AW", "AWG", 3700.0, 1600.0, 1100.0, 4.1, 2.8, 82.0, "Oranjestad"),
        p("AZ", "AZN", 960.0, 350.0, 310.0, 5.6, 9.4, 33.0, "Bakou/Baku/Bakú/Baku|Gandja/Ganja/Ganyá/Ganja"),
        p("BA", "BAM", 1300.0, 480.0, 420.0, 4.0, 1.9, 44.0, "Sarajevo|Banja Luka|Mostar"),
        p("BB", "BBD", 4000.0, 1500.0, 1300.0, 0.8, 0.2, 124.0, "Bridgetown"),
        p("BD", "BDT", 42_000.0, 13_000.0, 15_000.0, 8.8, 9.4, 30.0, "Dacca/Dhaka/Daca/Daca|Chittagong|Khulna"),
        p("BG", "EUR", 960.0, 400.0, 300.0, 4.6, 0.2, 48.0, "Sofia/Sofia/Sofía/Sófia|Plovdiv|Varna"),
        p("BH", "BHD", 510.0, 220.0, 150.0, 0.5, 0.5, 50.0, "Manama"),
        p("BI", "BIF", 250_000.0, 75_000.0, 110_000.0, 34.1, 8.0, 22.0, "Bujumbura|Gitega"),
        p("BM", "BMD", 5600.0, 2400.0, 1200.0, 4.9, 4.2, 129.0, "Hamilton"),
        p("BN", "BND", 1900.0, 780.0, 430.0, 0.5, 0.3, 41.0, "Bandar Seri Begawan"),
        p("BO", "BOB", 3800.0, 1200.0, 1300.0, 19.5, 3.9, 40.0, "Santa Cruz de la Sierra|La Paz|Cochabamba"),
        p("BR", "BRL", 4700.0, 1700.0, 1500.0, 5.0, 7.7, 53.0, "São Paulo|Rio de Janeiro|Brasília|Salvador|Fortaleza|Belo Horizonte|Recife|Porto Alegre"),
        p("BS", "BSD", 2300.0, 930.0, 720.0, 1.1, 0.6, 106.0, "Nassau"),
        p("BT", "BTN", 32_000.0, 11_000.0, 11_000.0, 3.6, 4.5, 26.0, "Thimphou/Thimphu/Timbu/Thimphu"),
        p("BW", "BWP", 8100.0, 2800.0, 2700.0, 2.7, 2.4, 42.0, "Gaborone|Francistown"),
        p("BY", "BYN", 1900.0, 760.0, 610.0, 6.6, 6.8, 30.0, "Minsk|Gomel"),
        p("BZ", "BZD", 1500.0, 470.0, 510.0, 1.1, 2.0, 60.0, "Belize City|Belmopan"),
        p("CD", "CDF", 300_000.0, 91_000.0, 130_000.0, 7.8, 7.9, 44.0, "Kinshasa|Lubumbashi|Goma|Mbuji-Mayi|Kisangani"),
        p("CF", "XAF", 48_000.0, 14_000.0, 21_000.0, 1.0, 0.9, 46.0, "Bangui|Berbérati"),
        p("CG", "XAF", 180_000.0, 54_000.0, 70_000.0, 2.4, 2.0, 40.0, "Brazzaville|Pointe-Noire"),
        p("CL", "CLP", 1_100_000.0, 420_000.0, 340_000.0, 4.2, 6.1, 54.0, "Santiago|Valparaíso|Concepción"),
        p("CN", "CNY", 7000.0, 2700.0, 2300.0, 0.5, 1.5, 56.0, "Shanghai|Pékin/Beijing/Pekín/Pequim|Canton/Guangzhou/Cantón/Cantão|Shenzhen|Chengdu"),
        p("CO", "COP", 2_600_000.0, 910_000.0, 850_000.0, 5.1, 9.0, 40.0, "Bogota/Bogotá/Bogotá/Bogotá|Medellín|Cali|Barranquilla"),
        p("CR", "CRC", 610_000.0, 230_000.0, 200_000.0, 0.5, 3.4, 66.0, "San José|Alajuela"),
        p("CV", "CVE", 60_000.0, 19_000.0, 21_000.0, 2.3, 1.5, 53.0, "Praia|Mindelo"),
        p("CW", "XCG", 2800.0, 1100.0, 890.0, 3.3, 2.8, 77.0, "Willemstad"),
        p("CY", "EUR", 1600.0, 700.0, 480.0, 1.8, 1.5, 72.0, "Nicosie/Nicosia/Nicosia/Nicósia|Limassol"),
        p("CZ", "CZK", 37_000.0, 16_000.0, 11_000.0, 2.5, 1.6, 65.0, "Prague/Prague/Praga/Praga|Brno|Ostrava"),
        p("DJ", "DJF", 86_000.0, 27_000.0, 31_000.0, 1.1, 0.9, 52.0, "Djibouti/Djibouti/Yibuti/Djibuti"),
        p("DK", "DKK", 22_000.0, 9300.0, 5500.0, 1.9, 1.6, 103.0, "Copenhague/Copenhagen/Copenhague/Copenhaga|Aarhus|Odense"),
        p("DM", "XCD", 2300.0, 800.0, 750.0, 2.5, 1.5, 55.0, "Roseau"),
        p("DO", "DOP", 48_000.0, 18_000.0, 16_000.0, 3.9, 9.8, 45.0, "Saint-Domingue/Santo Domingo/Santo Domingo/São Domingos|Santiago de los Caballeros|Punta Cana"),
        p("DZ", "DZD", 66_000.0, 22_000.0, 22_000.0, 1.4, 1.8, 37.0, "Alger/Algiers/Argel/Argel|Oran/Oran/Orán/Orão|Constantine/Constantine/Constantina/Constantina|Annaba"),
        p("EC", "USD", 630.0, 210.0, 210.0, 0.7, 5.3, 48.0, "Quito|Guayaquil|Cuenca"),
        p("EE", "EUR", 1600.0, 680.0, 490.0, 4.8, 4.1, 72.0, "Tallinn|Tartu"),
        p("EG", "EGP", 15_000.0, 5100.0, 5000.0, 14.1, 12.0, 19.0, "Le Caire/Cairo/El Cairo/Cairo|Alexandrie/Alexandria/Alejandría/Alexandria|Gizeh/Giza/Guiza/Gizé"),
        p("ET", "ETB", 22_000.0, 6600.0, 9600.0, 13.2, 8.0, 35.0, "Addis-Abeba/Addis Ababa/Adís Abeba/Adis Abeba|Dire Dawa"),
        p("FI", "EUR", 2400.0, 1000.0, 670.0, 2.7, 2.3, 95.0, "Helsinki|Tampere|Turku"),
        p("FJ", "FJD", 1400.0, 440.0, 460.0, 1.8, 1.7, 46.0, "Suva|Nadi"),
        p("FM", "USD", 680.0, 210.0, 280.0, 3.2, 2.7, 107.0, "Palikir"),
        p("FO", "DKK", 22_000.0, 9400.0, 5700.0, 2.0, 1.7, 100.0, "Tórshavn"),
        p("GD", "XCD", 2500.0, 870.0, 830.0, 0.6, 1.0, 66.0, "Saint-Georges/St. George's/Saint George/São Jorge"),
        p("GE", "GEL", 1800.0, 670.0, 580.0, 3.9, 10.6, 37.0, "Tbilissi/Tbilisi/Tiflis/Tbilisi|Batoumi/Batumi/Batumi/Batumi"),
        p("GH", "GHS", 4700.0, 1400.0, 1700.0, 14.2, 10.5, 37.0, "Accra/Accra/Acra/Acra|Kumasi|Tamale"),
        p("GL", "DKK", 25_000.0, 10_000.0, 8000.0, 1.9, 1.6, 150.0, "Nuuk"),
        p("GM", "GMD", 11_000.0, 3300.0, 4800.0, 11.6, 6.5, 29.0, "Banjul|Serekunda"),
        p("GN", "GNF", 2_200_000.0, 660_000.0, 920_000.0, 3.6, 3.0, 42.0, "Conakry|Nzérékoré|Kankan"),
        p("GQ", "XAF", 340_000.0, 110_000.0, 120_000.0, 2.9, 2.5, 46.0, "Malabo|Bata"),
        p("GR", "EUR", 1300.0, 550.0, 410.0, 2.5, 2.1, 65.0, "Athènes/Athens/Atenas/Atenas|Thessalonique/Thessaloniki/Tesalónica/Salónica|Patras"),
        p("GT", "GTQ", 4700.0, 1500.0, 1600.0, 1.5, 5.1, 48.0, "Guatemala/Guatemala City/Ciudad de Guatemala/Cidade da Guatemala|Quetzaltenango"),
        p("GW", "XOF", 93_000.0, 28_000.0, 41_000.0, 0.9, 0.7, 37.0, "Bissau|Bafatá"),
        p("GY", "GYD", 260_000.0, 110_000.0, 69_000.0, 3.3, 0.8, 40.0, "Georgetown|Linden"),
        p("HK", "HKD", 21_000.0, 8700.0, 5100.0, 1.4, 0.2, 80.0, "Hong Kong"),
        p("HN", "HNL", 11_000.0, 3500.0, 4300.0, 4.6, 12.0, 51.0, "Tegucigalpa|San Pedro Sula"),
        p("HR", "EUR", 1200.0, 530.0, 380.0, 3.7, 3.1, 57.0, "Zagreb|Split|Rijeka"),
        p("HT", "HTG", 49_000.0, 15_000.0, 22_000.0, 28.6, 4.3, 73.0, "Port-au-Prince/Port-au-Prince/Puerto Príncipe/Porto Príncipe|Cap-Haïtien"),
        p("HU", "HUF", 480_000.0, 200_000.0, 150_000.0, 4.4, 5.7, 56.0, "Budapest|Debrecen|Szeged"),
        p("ID", "IDR", 7_500_000.0, 2_500_000.0, 2_500_000.0, 1.9, 5.4, 34.0, "Jakarta|Surabaya|Bandung|Denpasar"),
        p("IE", "EUR", 3100.0, 1300.0, 680.0, 2.2, 1.9, 94.0, "Dublin/Dublin/Dublín/Dublin|Cork|Galway"),
        p("IL", "ILS", 9900.0, 4200.0, 2900.0, 3.0, 0.4, 109.0, "Tel-Aviv/Tel Aviv/Tel Aviv/Tel Aviv|Jérusalem/Jerusalem/Jerusalén/Jerusalém|Haïfa/Haifa/Haifa/Haifa"),
        p("IN", "INR", 27_000.0, 8500.0, 9300.0, 2.4, 2.0, 27.0, "Mumbai|Delhi/Delhi/Delhi/Deli|Bangalore|Chennai|Hyderabad|Calcutta/Kolkata/Calcuta/Calcutá"),
        p("IQ", "IQD", 740_000.0, 240_000.0, 250_000.0, 2.4, 2.1, 45.0, "Bagdad/Baghdad/Bagdad/Bagdade|Bassora/Basra/Basora/Baçorá|Erbil"),
        p("IR", "IRR", 390_000_000.0, 140_000_000.0, 130_000_000.0, 42.2, 8.0, 27.0, "Téhéran/Tehran/Teherán/Teerão|Mashhad|Ispahan/Isfahan/Isfahán/Isfahan"),
        p("IS", "ISK", 510_000.0, 220_000.0, 130_000.0, 4.1, 3.5, 122.0, "Reykjavik/Reykjavik/Reikiavik/Reiquiavique|Akureyri"),
        p("JM", "JMD", 130_000.0, 42_000.0, 45_000.0, 4.0, 5.2, 68.0, "Kingston|Montego Bay"),
        p("JO", "JOD", 400.0, 130.0, 140.0, 1.8, 5.5, 48.0, "Amman/Amman/Amán/Amã|Irbid"),
        p("JP", "JPY", 290_000.0, 130_000.0, 86_000.0, 3.2, 2.7, 74.0, "Tokyo/Tokyo/Tokio/Tóquio|Osaka|Nagoya|Fukuoka|Sapporo"),
        p("KE", "KES", 38_000.0, 12_000.0, 15_000.0, 4.1, 12.0, 36.0, "Nairobi|Mombasa|Kisumu"),
        p("KG", "KGS", 32_000.0, 9900.0, 11_000.0, 8.2, 1.7, 35.0, "Bichkek/Bishkek/Biskek/Bisqueque|Och/Osh/Osh/Osh"),
        p("KH", "KHR", 1_400_000.0, 430_000.0, 510_000.0, 2.4, 1.3, 37.0, "Phnom Penh|Siem Reap"),
        p("KI", "AUD", 730.0, 220.0, 290.0, 6.5, 5.5, 62.0, "Tarawa"),
        p("KM", "KMF", 130_000.0, 38_000.0, 55_000.0, 3.2, 2.1, 52.0, "Moroni|Mutsamudu"),
        p("KN", "XCD", 4200.0, 1700.0, 1300.0, 2.7, 2.1, 77.0, "Basseterre"),
        p("KR", "KRW", 2_600_000.0, 1_100_000.0, 750_000.0, 2.1, 2.7, 67.0, "Séoul/Seoul/Seúl/Seul|Busan|Incheon|Daegu"),
        p("KW", "KWD", 480.0, 210.0, 140.0, 2.4, 2.6, 57.0, "Koweït/Kuwait City/Kuwait/Cidade do Kuwait"),
        p("KY", "KYD", 3200.0, 1300.0, 860.0, 2.4, 2.0, 125.0, "George Town"),
        p("KZ", "KZT", 470_000.0, 190_000.0, 150_000.0, 11.4, 8.0, 38.0, "Almaty|Astana|Chymkent/Shymkent/Shymkent/Shymkent"),
        p("LA", "LAK", 5_600_000.0, 1_700_000.0, 2_000_000.0, 7.7, 6.6, 25.0, "Vientiane|Luang Prabang"),
        p("LB", "LBP", 45_000_000.0, 14_000_000.0, 16_000_000.0, 14.6, 8.0, 34.0, "Beyrouth/Beirut/Beirut/Beirute|Tripoli/Tripoli/Trípoli/Trípoli"),
        p("LC", "XCD", 2600.0, 980.0, 860.0, 2.0, 1.2, 58.0, "Castries"),
        p("LI", "CHF", 5200.0, 2200.0, 1100.0, 0.5, 0.5, 148.0, "Vaduz"),
        p("LK", "LKR", 130_000.0, 43_000.0, 44_000.0, 3.8, 3.2, 32.0, "Colombo|Kandy"),
        p("LR", "LRD", 21_000.0, 6400.0, 9300.0, 8.3, 3.8, 51.0, "Monrovia/Monrovia/Monrovia/Monróvia"),
        p("LS", "LSL", 3500.0, 1000.0, 1500.0, 4.3, 2.5, 37.0, "Maseru|Maputsoe"),
        p("LT", "EUR", 1400.0, 610.0, 430.0, 3.8, 3.2, 63.0, "Vilnius/Vilnius/Vilna/Vilnius|Kaunas"),
        p("LV", "EUR", 1300.0, 540.0, 400.0, 3.7, 3.2, 62.0, "Riga|Daugavpils"),
        p("LY", "LYD", 3400.0, 1100.0, 1200.0, 1.8, 1.6, 48.0, "Tripoli/Tripoli/Trípoli/Trípoli|Benghazi|Misrata"),
        p("MC", "EUR", 5700.0, 2400.0, 1200.0, 2.4, 2.0, 148.0, "Monaco/Monaco/Mónaco/Mónaco"),
        p("MD", "MDL", 12_000.0, 4100.0, 4000.0, 7.8, 4.8, 46.0, "Chisinau/Chisinau/Chisináu/Chisinau|Bălți"),
        p("ME", "EUR", 820.0, 330.0, 260.0, 3.9, 0.3, 45.0, "Podgorica|Nikšić"),
        p("MG", "MGA", 400_000.0, 120_000.0, 180_000.0, 8.1, 12.0, 33.0, "Antananarivo|Toamasina|Antsirabe"),
        p("MH", "USD", 1200.0, 370.0, 410.0, 5.7, 4.8, 104.0, "Majuro"),
        p("MK", "MKD", 38_000.0, 14_000.0, 12_000.0, 4.1, 2.7, 40.0, "Skopje|Bitola"),
        p("MM", "MMK", 420_000.0, 130_000.0, 170_000.0, 12.5, 8.0, 26.0, "Yangon|Mandalay"),
        p("MN", "MNT", 2_000_000.0, 680_000.0, 670_000.0, 8.6, 7.3, 38.0, "Oulan-Bator/Ulaanbaatar/Ulán Bator/Ulan Bator|Erdenet"),
        p("MO", "MOP", 22_000.0, 9200.0, 4800.0, 0.5, 0.3, 69.0, "Macao/Macau/Macao/Macau"),
        p("MR", "MRU", 11_000.0, 3500.0, 4200.0, 1.5, 1.3, 33.0, "Nouakchott|Nouadhibou"),
        p("MT", "EUR", 1800.0, 760.0, 510.0, 2.4, 2.0, 73.0, "La Valette/Valletta/La Valeta/Valeta"),
        p("MU", "MUR", 41_000.0, 17_000.0, 13_000.0, 3.7, 4.5, 43.0, "Port-Louis/Port Louis/Port Louis/Port Louis|Curepipe"),
        p("MV", "MVR", 15_000.0, 5500.0, 4900.0, 4.0, 3.6, 58.0, "Malé"),
        p("MW", "MWK", 200_000.0, 59_000.0, 87_000.0, 28.4, 8.0, 36.0, "Lilongwe|Blantyre"),
        p("MX", "MXN", 20_000.0, 7300.0, 6500.0, 3.8, 2.5, 62.0, "Mexico/Mexico City/Ciudad de México/Cidade do México|Guadalajara|Monterrey|Puebla|Tijuana|Cancún"),
        p("MY", "MYR", 3200.0, 1300.0, 1000.0, 1.4, 2.4, 35.0, "Kuala Lumpur|George Town|Johor Bahru"),
        p("MZ", "MZN", 5600.0, 1700.0, 2400.0, 4.4, 5.8, 42.0, "Maputo|Beira|Nampula"),
        p("NA", "NAD", 8900.0, 2800.0, 3100.0, 3.5, 5.4, 44.0, "Windhoek|Walvis Bay"),
        p("NC", "XPF", 210_000.0, 84_000.0, 66_000.0, 1.1, 1.0, 91.0, "Nouméa"),
        p("NE", "XOF", 65_000.0, 20_000.0, 29_000.0, 2.8, 2.4, 40.0, "Niamey|Zinder|Maradi"),
        p("NG", "NGN", 300_000.0, 95_000.0, 110_000.0, 23.0, 11.3, 18.0, "Lagos|Abuja|Kano|Ibadan|Port Harcourt"),
        p("NI", "NIO", 13_000.0, 4000.0, 4700.0, 2.1, 2.3, 37.0, "Managua|León"),
        p("NL", "EUR", 2600.0, 1100.0, 660.0, 3.2, 2.7, 91.0, "Amsterdam/Amsterdam/Ámsterdam/Amesterdão|Rotterdam/Rotterdam/Róterdam/Roterdão|La Haye/The Hague/La Haya/Haia|Utrecht"),
        p("NO", "NOK", 41_000.0, 17_000.0, 9000.0, 3.0, 3.2, 103.0, "Oslo|Bergen|Trondheim"),
        p("NP", "NPR", 29_000.0, 8900.0, 11_000.0, 2.7, 2.3, 29.0, "Katmandou/Kathmandu/Katmandú/Catmandu|Pokhara"),
        p("NR", "AUD", 2400.0, 840.0, 800.0, 4.0, 3.4, 107.0, "Yaren"),
        p("NZ", "NZD", 4200.0, 1800.0, 1300.0, 2.8, 3.9, 99.0, "Auckland|Wellington|Christchurch"),
        p("OM", "OMR", 470.0, 190.0, 150.0, 1.0, 0.8, 58.0, "Mascate/Muscat/Mascate/Mascate|Salalah"),
        p("PA", "PAB", 1100.0, 470.0, 350.0, 0.7, 0.6, 52.0, "Panama/Panama City/Ciudad de Panamá/Cidade do Panamá|David"),
        p("PE", "PEN", 2600.0, 880.0, 890.0, 1.5, 4.8, 55.0, "Lima|Arequipa|Trujillo"),
        p("PF", "XPF", 190_000.0, 72_000.0, 60_000.0, 1.8, 1.6, 91.0, "Papeete"),
        p("PG", "PGK", 1700.0, 530.0, 730.0, 4.4, 0.3, 68.0, "Port Moresby|Lae"),
        p("PH", "PHP", 27_000.0, 8800.0, 9300.0, 1.7, 1.4, 38.0, "Manille/Manila/Manila/Manila|Cebu|Davao"),
        p("PK", "PKR", 57_000.0, 17_000.0, 22_000.0, 3.5, 3.0, 27.0, "Karachi|Lahore|Islamabad"),
        p("PL", "PLN", 5200.0, 2200.0, 1600.0, 3.8, 3.2, 56.0, "Varsovie/Warsaw/Varsovia/Varsóvia|Cracovie/Krakow/Cracovia/Cracóvia|Wrocław|Gdańsk"),
        p("PR", "USD", 1800.0, 700.0, 560.0, 2.3, 2.0, 88.0, "San Juan|Ponce"),
        p("PS", "ILS", 1700.0, 500.0, 680.0, 9.8, 8.0, 70.0, "Ramallah|Gaza|Hébron/Hebron/Hebrón/Hebron"),
        p("PW", "USD", 1600.0, 560.0, 510.0, 4.9, 4.1, 96.0, "Koror"),
        p("PY", "PYG", 4_300_000.0, 1_500_000.0, 1_400_000.0, 4.0, 3.4, 40.0, "Asuncion/Asunción/Asunción/Assunção|Ciudad del Este"),
        p("QA", "QAR", 9800.0, 4100.0, 2100.0, 1.3, 4.7, 67.0, "Doha"),
        p("RO", "RON", 5200.0, 2200.0, 1600.0, 7.2, 5.2, 46.0, "Bucarest/Bucharest/Bucarest/Bucareste|Cluj-Napoca|Timișoara"),
        p("RS", "RSD", 96_000.0, 37_000.0, 31_000.0, 3.9, 3.3, 48.0, "Belgrade/Belgrade/Belgrado/Belgrado|Novi Sad|Niš"),
        p("RU", "RUB", 78_000.0, 33_000.0, 24_000.0, 8.7, 12.0, 37.0, "Moscou/Moscow/Moscú/Moscovo|Saint-Pétersbourg/Saint Petersburg/San Petersburgo/São Petersburgo|Kazan/Kazan/Kazán/Kazan|Novossibirsk/Novosibirsk/Novosibirsk/Novosibirsk"),
        p("RW", "RWF", 250_000.0, 76_000.0, 110_000.0, 5.9, 10.3, 32.0, "Kigali|Huye"),
        p("SA", "SAR", 6100.0, 2600.0, 1700.0, 2.0, 1.7, 55.0, "Riyad/Riyadh/Riad/Riade|Djeddah/Jeddah/Yeda/Jidá|Dammam"),
        p("SB", "SBD", 2500.0, 760.0, 1100.0, 3.4, 0.4, 82.0, "Honiara"),
        p("SC", "SCR", 18_000.0, 7200.0, 5700.0, 0.5, 2.5, 63.0, "Victoria"),
        p("SE", "SEK", 27_000.0, 12_000.0, 7300.0, 0.7, 0.6, 94.0, "Stockholm/Stockholm/Estocolmo/Estocolmo|Göteborg/Gothenburg/Gotemburgo/Gotemburgo|Malmö"),
        p("SG", "SGD", 3600.0, 1500.0, 790.0, 0.9, 0.8, 69.0, "Singapour/Singapore/Singapur/Singapura"),
        p("SI", "EUR", 1600.0, 680.0, 470.0, 2.4, 2.0, 69.0, "Ljubljana/Ljubljana/Liubliana/Liubliana|Maribor"),
        p("SK", "EUR", 1300.0, 560.0, 410.0, 4.0, 3.4, 63.0, "Bratislava|Košice"),
        p("SL", "SLE", 2900.0, 880.0, 1300.0, 7.5, 7.0, 26.0, "Freetown|Bo"),
        p("SM", "EUR", 2400.0, 1000.0, 660.0, 2.3, 1.5, 85.0, "Saint-Marin/San Marino/San Marino/São Marinho"),
        p("SO", "USD", 110.0, 32.0, 46.0, 12.9, 8.0, 44.0, "Mogadiscio/Mogadishu/Mogadiscio/Mogadíscio|Hargeisa"),
        p("SR", "SRD", 19_000.0, 6800.0, 6400.0, 9.2, 6.7, 33.0, "Paramaribo|Nieuw Nickerie"),
        p("ST", "STN", 12_000.0, 3600.0, 4500.0, 11.0, 2.4, 62.0, "São Tomé"),
        p("SV", "USD", 560.0, 180.0, 190.0, 1.7, 1.5, 47.0, "San Salvador|Santa Ana"),
        p("SX", "XCG", 4100.0, 1800.0, 1300.0, 1.5, 1.3, 94.0, "Philipsburg"),
        p("SZ", "SZL", 7400.0, 2300.0, 2500.0, 0.5, 3.9, 37.0, "Mbabane|Manzini"),
        p("TD", "XAF", 87_000.0, 26_000.0, 38_000.0, 5.3, 4.5, 40.0, "N'Djamena|Moundou"),
        p("TH", "THB", 18_000.0, 6800.0, 6000.0, 0.5, 1.2, 34.0, "Bangkok|Chiang Mai|Phuket"),
        p("TJ", "TJS", 2600.0, 820.0, 980.0, 3.4, 2.9, 29.0, "Douchanbé/Dushanbe/Dusambé/Duxambé|Khodjent/Khujand/Juyand/Khujand"),
        p("TL", "USD", 220.0, 66.0, 90.0, 3.6, 0.5, 34.0, "Dili|Baucau"),
        p("TM", "TMT", 2800.0, 990.0, 910.0, 6.0, 5.1, 32.0, "Achgabat/Ashgabat/Asjabad/Asgabate|Turkmenabat"),
        p("TO", "TOP", 2100.0, 640.0, 740.0, 5.6, 1.5, 84.0, "Nuku'alofa"),
        p("TR", "TRY", 49_000.0, 21_000.0, 15_000.0, 34.9, 12.0, 42.0, "Istanbul/Istanbul/Estambul/Istambul|Ankara|Izmir/Izmir/Esmirna/Esmirna|Antalya"),
        p("TT", "TTD", 7900.0, 3200.0, 2500.0, 1.0, 1.5, 59.0, "Port-d'Espagne/Port of Spain/Puerto España/Porto de Espanha|San Fernando"),
        p("TV", "AUD", 1400.0, 440.0, 480.0, 1.8, 1.5, 81.0, "Funafuti"),
        p("TZ", "TZS", 480_000.0, 140_000.0, 210_000.0, 3.3, 2.8, 33.0, "Dar es Salam/Dar es Salaam/Dar es Salaam/Dar es Salaam|Dodoma|Arusha|Zanzibar/Zanzibar/Zanzíbar/Zanzibar"),
        p("UA", "UAH", 21_000.0, 7300.0, 7200.0, 12.7, 10.0, 33.0, "Kiev/Kyiv/Kiev/Kiev|Lviv|Odessa/Odesa/Odesa/Odessa|Kharkiv/Kharkiv/Járkov/Carcóvia"),
        p("UG", "UGX", 620_000.0, 190_000.0, 270_000.0, 3.6, 3.0, 37.0, "Kampala|Entebbe|Gulu"),
        p("UY", "UYU", 65_000.0, 26_000.0, 21_000.0, 4.7, 7.3, 75.0, "Montevideo/Montevideo/Montevideo/Montevideu|Salto"),
        p("UZ", "UZS", 5_000_000.0, 1_600_000.0, 1_700_000.0, 8.8, 12.0, 31.0, "Tachkent/Tashkent/Taskent/Tashkent|Samarcande/Samarkand/Samarcanda/Samarcanda"),
        p("VC", "XCD", 2500.0, 890.0, 820.0, 0.8, 1.2, 61.0, "Kingstown"),
        p("VN", "VND", 11_000_000.0, 3_700_000.0, 3_700_000.0, 3.3, 4.8, 32.0, "Hô Chi Minh-Ville/Ho Chi Minh City/Ciudad Ho Chi Minh/Cidade de Ho Chi Minh|Hanoï/Hanoi/Hanói/Hanói|Da Nang"),
        p("VU", "VUV", 74_000.0, 23_000.0, 31_000.0, 0.7, 0.3, 101.0, "Port-Vila/Port Vila/Port Vila/Port Vila"),
        p("WS", "WST", 1900.0, 600.0, 680.0, 2.2, 1.6, 69.0, "Apia"),
        p("XK", "EUR", 570.0, 200.0, 190.0, 3.9, 3.3, 45.0, "Pristina/Pristina/Pristina/Pristina|Prizren"),
        p("ZA", "ZAR", 11_000.0, 3500.0, 3600.0, 3.2, 7.5, 46.0, "Johannesburg/Johannesburg/Johannesburgo/Joanesburgo|Le Cap/Cape Town/Ciudad del Cabo/Cidade do Cabo|Durban|Pretoria/Pretoria/Pretoria/Pretória"),
        p("ZM", "ZMW", 5000.0, 1500.0, 2200.0, 13.9, 8.0, 34.0, "Lusaka|Ndola|Livingstone"),
    ).flatten()
}

internal fun Ville.decliner(
    nom: String, revenu: Double, loyer: Double, panier: Double, indice: Double,
): Ville = copy(
    id = "${paysCode.lowercase(Locale.ROOT)}-${identifiant(nom.substringBefore('/'))}",
    nom = nom,
    cleNom = null,
    indiceCoutVie = round(indiceCoutVie * indice),
    loyerMedianParUC = deuxChiffres(loyerMedianParUC * loyer),
    panierVitalParUC = deuxChiffres(panierVitalParUC * panier),
    revenuMedianParUC = deuxChiffres(revenuMedianParUC * revenu),
)

internal fun Ville.zonesGeneriques(): List<Ville> = listOf(
    decliner("moyenne", 0.80, 0.55, 0.85, 0.77).copy(nom = "", cleNom = Cle.VILLE_MOYENNE),
    decliner("rural", 0.70, 0.42, 0.80, 0.70).copy(nom = "", cleNom = Cle.ZONE_RURALE),
)

private fun identifiant(nom: String): String =
    Normalizer.normalize(nom.lowercase(Locale.ROOT), Normalizer.Form.NFD)
        .replace(Regex("\\p{Mn}+"), "").replace(Regex("[^a-z0-9]+"), "-").trim('-')

/** Deux chiffres significatifs : une estimation ne doit pas afficher une fausse précision. */
private fun deuxChiffres(valeur: Double): Double {
    val pas = 10.0.pow(floor(log10(valeur)) - 1)
    return round(valeur / pas) * pas
}
