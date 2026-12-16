package app.monbudget.android.domain.model

import app.monbudget.android.domain.i18n.Cle
import java.util.Locale

/** Devise d'un territoire, avec les règles de mise en forme associées. */
data class Devise(
    val code: String,
    val symbole: String,
    val symboleAvant: Boolean = false,
    val decimales: Int = 2,
) {
    companion object {
        val EUR = Devise("EUR", "€")
        val CHF = Devise("CHF", "CHF", symboleAvant = true)
        val CAD = Devise("CAD", "$", symboleAvant = true)
        val USD = Devise("USD", "$", symboleAvant = true)
        val GBP = Devise("GBP", "£", symboleAvant = true)
        val XOF = Devise("XOF", "FCFA", decimales = 0)
        val XAF = Devise("XAF", "FCFA", decimales = 0)
        val MAD = Devise("MAD", "DH", decimales = 0)
        val TND = Devise("TND", "DT", decimales = 1)

        val toutes = listOf(
            EUR, CHF, CAD, USD, GBP, XOF, XAF, MAD, TND,
            Devise("AED", "AED"),
            Devise("AFN", "AFN"),
            Devise("ALL", "ALL", decimales = 0),
            Devise("AMD", "AMD", decimales = 0),
            Devise("AOA", "Kz", decimales = 0),
            Devise("ARS", "\$", symboleAvant = true),
            Devise("AUD", "\$", symboleAvant = true),
            Devise("AWG", "AWG"),
            Devise("AZN", "AZN"),
            Devise("BAM", "BAM"),
            Devise("BBD", "BBD"),
            Devise("BDT", "BDT"),
            Devise("BHD", "BHD"),
            Devise("BIF", "FBu", decimales = 0),
            Devise("BMD", "BMD"),
            Devise("BND", "BND"),
            Devise("BOB", "Bs", symboleAvant = true),
            Devise("BRL", "R\$", symboleAvant = true),
            Devise("BSD", "BSD"),
            Devise("BTN", "BTN"),
            Devise("BWP", "BWP"),
            Devise("BYN", "BYN"),
            Devise("BZD", "BZD"),
            Devise("CDF", "FC", decimales = 0),
            Devise("CLP", "\$", symboleAvant = true, decimales = 0),
            Devise("CNY", "¥", symboleAvant = true),
            Devise("COP", "\$", symboleAvant = true, decimales = 0),
            Devise("CRC", "₡", symboleAvant = true, decimales = 0),
            Devise("CVE", "Esc"),
            Devise("CZK", "Kč"),
            Devise("DJF", "Fdj", decimales = 0),
            Devise("DKK", "kr"),
            Devise("DOP", "RD\$", symboleAvant = true),
            Devise("DZD", "DA", decimales = 0),
            Devise("EGP", "LE"),
            Devise("ETB", "ETB"),
            Devise("FJD", "FJD"),
            Devise("GEL", "₾"),
            Devise("GHS", "GH₵", symboleAvant = true),
            Devise("GMD", "GMD"),
            Devise("GNF", "FG", decimales = 0),
            Devise("GTQ", "Q", symboleAvant = true),
            Devise("GYD", "GYD", decimales = 0),
            Devise("HKD", "HK\$", symboleAvant = true),
            Devise("HNL", "L", symboleAvant = true),
            Devise("HTG", "G"),
            Devise("HUF", "Ft", decimales = 0),
            Devise("IDR", "Rp", symboleAvant = true, decimales = 0),
            Devise("ILS", "₪", symboleAvant = true),
            Devise("INR", "₹", symboleAvant = true),
            Devise("IQD", "IQD", decimales = 0),
            Devise("IRR", "IRR", decimales = 0),
            Devise("ISK", "ISK", decimales = 0),
            Devise("JMD", "JMD", decimales = 0),
            Devise("JOD", "JOD"),
            Devise("JPY", "¥", symboleAvant = true, decimales = 0),
            Devise("KES", "KSh", symboleAvant = true),
            Devise("KGS", "KGS"),
            Devise("KHR", "KHR", decimales = 0),
            Devise("KMF", "FC", decimales = 0),
            Devise("KRW", "₩", symboleAvant = true, decimales = 0),
            Devise("KWD", "KWD"),
            Devise("KYD", "KYD"),
            Devise("KZT", "₸", decimales = 0),
            Devise("LAK", "LAK", decimales = 0),
            Devise("LBP", "LBP", decimales = 0),
            Devise("LKR", "LKR", decimales = 0),
            Devise("LRD", "LRD"),
            Devise("LSL", "LSL"),
            Devise("LYD", "LYD"),
            Devise("MDL", "MDL"),
            Devise("MGA", "Ar", decimales = 0),
            Devise("MKD", "MKD"),
            Devise("MMK", "MMK", decimales = 0),
            Devise("MNT", "MNT", decimales = 0),
            Devise("MOP", "MOP"),
            Devise("MRU", "UM"),
            Devise("MUR", "MUR"),
            Devise("MVR", "MVR"),
            Devise("MWK", "MWK"),
            Devise("MXN", "\$", symboleAvant = true),
            Devise("MYR", "RM", symboleAvant = true),
            Devise("MZN", "MT"),
            Devise("NAD", "NAD"),
            Devise("NGN", "₦", symboleAvant = true, decimales = 0),
            Devise("NIO", "C\$", symboleAvant = true),
            Devise("NOK", "kr"),
            Devise("NPR", "NPR", decimales = 0),
            Devise("NZD", "\$", symboleAvant = true),
            Devise("OMR", "OMR"),
            Devise("PAB", "B/.", symboleAvant = true),
            Devise("PEN", "S/", symboleAvant = true),
            Devise("PGK", "PGK"),
            Devise("PHP", "₱", symboleAvant = true),
            Devise("PKR", "PKR", decimales = 0),
            Devise("PLN", "zł"),
            Devise("PYG", "₲", symboleAvant = true, decimales = 0),
            Devise("QAR", "QAR"),
            Devise("RON", "lei"),
            Devise("RSD", "RSD", decimales = 0),
            Devise("RUB", "₽"),
            Devise("RWF", "FRw", decimales = 0),
            Devise("SAR", "SAR"),
            Devise("SBD", "SBD"),
            Devise("SCR", "SCR"),
            Devise("SEK", "kr"),
            Devise("SGD", "S\$", symboleAvant = true),
            Devise("SLE", "SLE"),
            Devise("SRD", "SRD"),
            Devise("STN", "Db"),
            Devise("SZL", "SZL"),
            Devise("THB", "฿", symboleAvant = true),
            Devise("TJS", "TJS"),
            Devise("TMT", "TMT"),
            Devise("TOP", "TOP"),
            Devise("TRY", "₺", symboleAvant = true),
            Devise("TTD", "TTD"),
            Devise("TZS", "TSh", symboleAvant = true, decimales = 0),
            Devise("UAH", "₴"),
            Devise("UGX", "USh", symboleAvant = true, decimales = 0),
            Devise("UYU", "\$U", symboleAvant = true),
            Devise("UZS", "UZS", decimales = 0),
            Devise("VND", "₫", decimales = 0),
            Devise("VUV", "VUV", decimales = 0),
            Devise("WST", "WST"),
            Devise("XCD", "XCD"),
            Devise("XCG", "XCG"),
            Devise("XPF", "F", decimales = 0),
            Devise("ZAR", "R", symboleAvant = true),
            Devise("ZMW", "ZMW"),
        )
        fun parCode(code: String): Devise = toutes.firstOrNull { it.code == code } ?: EUR
    }
}

/**
 * Repère économique local. Toutes les valeurs monétaires sont exprimées dans la devise
 * de la ville et ramenées à une unité de consommation (UC), ce qui les rend comparables
 * quelle que soit la composition du foyer.
 *
 * Ce sont des ordres de grandeur destinés au calibrage du moteur : l'utilisateur peut
 * surcharger l'inflation et n'importe quel montant depuis les réglages.
 */
data class Ville(
    val id: String,
    /**
     * Nom propre. Quand il change d'une langue à l'autre, les quatre formes sont
     * séparées par « / », dans l'ordre français, anglais, espagnol, portugais.
     */
    val nom: String,
    /** Renseigné pour les zones génériques (« Ville moyenne »), qui se traduisent. */
    val cleNom: Cle? = null,
    /** Code ISO 3166 du pays : le système sait le nommer dans chaque langue. */
    val paysCode: String,
    val devise: Devise,
    /** Indice global du coût de la vie, base 100 = Paris intra-muros. */
    val indiceCoutVie: Double,
    /** Loyer + charges de logement médians pour 1 UC. */
    val loyerMedianParUC: Double,
    /** Panier vital mensuel hors logement pour 1 UC : alimentation, hygiène, transport, télécom. */
    val panierVitalParUC: Double,
    /** Revenu net mensuel médian ramené à 1 UC. */
    val revenuMedianParUC: Double,
    /** Inflation annuelle constatée, en %. */
    val inflationAnnuelle: Double,
    /** Rendement annuel de l'épargne liquide sans risque disponible localement, en %. */
    val rendementSansRisque: Double,
    /** Vrai quand les montants sont déduits de statistiques nationales, pas relevés sur place. */
    val estimation: Boolean = false,
) {
    fun nomDans(locale: Locale): String {
        val formes = nom.split('/')
        val rang = when (locale.language) {
            "en" -> 1
            "es" -> 2
            "pt" -> 3
            else -> 0
        }
        return formes.getOrElse(rang) { formes.first() }
    }
}
