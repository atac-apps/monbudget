package app.monbudget.android.domain.model

import app.monbudget.android.domain.i18n.Cle

/** Rythme de prélèvement d'une charge, ramené à un équivalent mensuel. */
enum class Periodicite(val cleLibelle: Cle, val moisParOccurrence: Double) {
    MENSUELLE(Cle.PERIODICITE_MENSUELLE, 1.0),
    BIMESTRIELLE(Cle.PERIODICITE_BIMESTRIELLE, 2.0),
    TRIMESTRIELLE(Cle.PERIODICITE_TRIMESTRIELLE, 3.0),
    SEMESTRIELLE(Cle.PERIODICITE_SEMESTRIELLE, 6.0),
    ANNUELLE(Cle.PERIODICITE_ANNUELLE, 12.0),
}

/**
 * Catégorie de charge fixe. `essentielleParDefaut` distingue ce qui relève du socle
 * vital incompressible de ce qui constitue un choix de confort renégociable.
 */
enum class CategorieCharge(val cleLibelle: Cle, val essentielleParDefaut: Boolean) {
    LOGEMENT(Cle.CATEGORIE_LOGEMENT, true),
    ENERGIE(Cle.CATEGORIE_ENERGIE, true),
    ASSURANCE(Cle.CATEGORIE_ASSURANCE, true),
    SANTE(Cle.CATEGORIE_SANTE, true),
    TRANSPORT(Cle.CATEGORIE_TRANSPORT, true),
    TELECOM(Cle.CATEGORIE_TELECOM, true),
    ALIMENTATION(Cle.CATEGORIE_ALIMENTATION, true),
    IMPOTS(Cle.CATEGORIE_IMPOTS, true),
    EDUCATION(Cle.CATEGORIE_EDUCATION, true),
    CREDIT(Cle.CATEGORIE_CREDIT, true),
    ABONNEMENT(Cle.CATEGORIE_ABONNEMENT, false),
    SPORT(Cle.CATEGORIE_SPORT, false),
    DONS(Cle.CATEGORIE_DONS, false),
    AUTRE(Cle.CATEGORIE_AUTRE, false),
}

data class ChargeFixe(
    val id: Long = 0L,
    val libelle: String,
    val montant: Double,
    val categorie: CategorieCharge,
    val periodicite: Periodicite = Periodicite.MENSUELLE,
    val essentielle: Boolean = categorie.essentielleParDefaut,
    val active: Boolean = true,
    val jourPrelevement: Int? = null,
) {
    /** Équivalent mensuel lissé, seule grandeur utilisée par le moteur. */
    val montantMensualise: Double
        get() = if (!active) 0.0 else montant / periodicite.moisParOccurrence

    /** Part du montant qui ne tombe pas tous les mois et doit donc être provisionnée. */
    val provisionNonMensuelle: Double
        get() = if (periodicite == Periodicite.MENSUELLE) 0.0 else montantMensualise
}

enum class TypeDette(val cleLibelle: Cle, val critique: Boolean) {
    IMMOBILIER(Cle.DETTE_IMMOBILIER, false),
    CONSOMMATION(Cle.DETTE_CONSOMMATION, false),
    AUTO(Cle.DETTE_AUTO, false),
    RENOUVELABLE(Cle.DETTE_RENOUVELABLE, true),
    ETUDIANT(Cle.DETTE_ETUDIANT, false),
    DECOUVERT(Cle.DETTE_DECOUVERT, true),
    FAMILLE(Cle.DETTE_FAMILLE, false),
    AUTRE(Cle.DETTE_AUTRE, false),
}

data class Dette(
    val id: Long = 0L,
    val libelle: String,
    val capitalRestant: Double,
    val mensualite: Double,
    /** Taux annuel effectif global, en %. */
    val tauxAnnuel: Double,
    val type: TypeDette = TypeDette.CONSOMMATION,
    val moisRestants: Int = 0,
) {
    /** Coût des intérêts sur le mois en cours. */
    val interetsMensuels: Double get() = capitalRestant * (tauxAnnuel / 100.0) / 12.0

    /** Part de la mensualité qui rembourse effectivement du capital. */
    val amortissementMensuel: Double get() = (mensualite - interetsMensuels).coerceAtLeast(0.0)
}

enum class TypeObjectif(val cleLibelle: Cle, val prioriteBase: Int) {
    FONDS_URGENCE(Cle.OBJECTIF_FONDS_URGENCE, 1),
    DETTE(Cle.OBJECTIF_DETTE, 2),
    IMMOBILIER(Cle.OBJECTIF_IMMOBILIER, 3),
    PROJET(Cle.OBJECTIF_PROJET, 4),
    RETRAITE(Cle.OBJECTIF_RETRAITE, 5),
    AUTRE(Cle.OBJECTIF_AUTRE, 6),
}

data class Objectif(
    val id: Long = 0L,
    val libelle: String,
    val montantCible: Double,
    val montantActuel: Double = 0.0,
    val type: TypeObjectif = TypeObjectif.PROJET,
    /** Échéance souhaitée, en millisecondes epoch. `null` si sans date. */
    val echeance: Long? = null,
) {
    val restantAFinancer: Double get() = (montantCible - montantActuel).coerceAtLeast(0.0)

    val progression: Float
        get() = if (montantCible <= 0.0) 0f else (montantActuel / montantCible).toFloat().coerceIn(0f, 1f)

    val atteint: Boolean get() = montantCible > 0.0 && montantActuel >= montantCible
}
