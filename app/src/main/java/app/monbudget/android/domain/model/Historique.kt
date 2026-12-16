package app.monbudget.android.domain.model

/**
 * Photographie mensuelle de la situation réelle, conservée pour mesurer la
 * trajectoire effective — à ne pas confondre avec la projection, qui n'est
 * qu'une hypothèse. Une entrée par mois, remplacée si le mois est rejoué.
 */
data class Snapshot(
    val moisCle: String,
    val horodatage: Long,
    val revenu: Double,
    val socleVital: Double,
    val margeManoeuvre: Double,
    val epargneDisponible: Double,
    val patrimoineNet: Double,
    val scoreGlobal: Int,
    val phase: PhaseFinanciere,
) {
    /** « 03/2026 » — libellé court pour les axes de graphique. */
    val libelleCourt: String
        get() = moisCle.split("-").let { if (it.size == 2) "${it[1]}/${it[0].takeLast(2)}" else moisCle }
}
