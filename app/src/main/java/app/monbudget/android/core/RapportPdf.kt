package app.monbudget.android.core

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.dureeTexte
import app.monbudget.android.domain.i18n.moisTexte
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.AnalyseFinanciere
import app.monbudget.android.domain.model.TypeEnveloppe
import app.monbudget.android.domain.model.UniteIndicateur
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import app.monbudget.android.domain.i18n.villeComplete

/**
 * Export du diagnostic en PDF. Le rapport reprend l'ordre de lecture de
 * l'application : d'abord ce qu'on peut dépenser, ensuite pourquoi, enfin quoi faire.
 */
object RapportPdf {

    private const val LARGEUR = 595 // A4 à 72 dpi
    private const val HAUTEUR = 842
    private const val MARGE = 44f

    private val encre = Color.rgb(16, 24, 40)
    private val gris = Color.rgb(102, 112, 133)
    private val accent = Color.rgb(18, 97, 92)
    private val trait = Color.rgb(220, 226, 234)

    fun generer(
        context: Context,
        analyse: AnalyseFinanciere,
        textes: Textes = Textes.parDefaut(),
    ): File {
        val document = PdfDocument()
        val dossier = File(context.cacheDir, "rapports").apply { mkdirs() }
        val fichier = File(dossier, "monbudget-diagnostic.pdf")

        var page = document.startPage(PdfDocument.PageInfo.Builder(LARGEUR, HAUTEUR, 1).create())
        var canvas = page.canvas
        var y = MARGE + 12f
        var numeroPage = 1

        val titre = paint(20f, encre, gras = true)
        val soustitre = paint(11f, gris)
        val section = paint(13f, accent, gras = true)
        val corps = paint(10.5f, encre)
        val corpsGris = paint(10.5f, gris)
        val valeur = paint(10.5f, encre, gras = true)
        val ligne = Paint().apply { color = trait; strokeWidth = 1f }

        fun nouvellePage() {
            document.finishPage(page)
            numeroPage++
            page = document.startPage(
                PdfDocument.PageInfo.Builder(LARGEUR, HAUTEUR, numeroPage).create(),
            )
            canvas = page.canvas
            y = MARGE
        }

        fun place(hauteur: Float) {
            if (y + hauteur > HAUTEUR - MARGE) nouvellePage()
        }

        fun texte(contenu: String, style: Paint, indentation: Float = 0f, interligne: Float = 15f) {
            val largeurUtile = LARGEUR - 2 * MARGE - indentation
            decouper(contenu, style, largeurUtile).forEach { fragment ->
                place(interligne)
                canvas.drawText(fragment, MARGE + indentation, y, style)
                y += interligne
            }
        }

        fun ligneValeur(libelle: String, montant: String) {
            place(16f)
            canvas.drawText(libelle, MARGE, y, corpsGris)
            val largeur = valeur.measureText(montant)
            canvas.drawText(montant, LARGEUR - MARGE - largeur, y, valeur)
            y += 16f
        }

        fun separateur() {
            place(14f)
            canvas.drawLine(MARGE, y, LARGEUR - MARGE, y, ligne)
            y += 14f
        }

        fun titreSection(libelle: String) {
            place(30f)
            y += 10f
            canvas.drawText(libelle.uppercase(textes.locale), MARGE, y, section)
            y += 16f
        }

        val devise = analyse.devise
        val locale = textes.locale
        val allocation = analyse.allocation
        val date = SimpleDateFormat("d MMMM yyyy", locale).format(Date())

        // --- En-tête ---------------------------------------------------------
        canvas.drawText(textes.t(Cle.PDF_TITRE), MARGE, y, titre)
        y += 20f
        texte(
            textes.t(
                Cle.PDF_ENTETE,
                textes.villeComplete(analyse.ville),
                date,
                analyse.profil.tailleFoyer,
            ),
            soustitre,
        )
        separateur()

        // --- Synthèse --------------------------------------------------------
        titreSection(textes.t(Cle.PDF_SECTION_SYNTHESE))
        ligneValeur(
            textes.t(Cle.PDF_SCORE),
            textes.t(Cle.PDF_SCORE_VALEUR, analyse.score.global, analyse.score.mention),
        )
        ligneValeur(
            textes.t(Cle.PDF_PHASE),
            textes.t(Cle.PDF_PHASE_VALEUR, allocation.phase.rang, textes.t(allocation.phase.cleTitre)),
        )
        ligneValeur(
            textes.t(Cle.LIGNE_REVENU_REFERENCE),
            Formats.montant(allocation.revenuReference, devise, locale = locale),
        )
        ligneValeur(
            textes.t(Cle.LIGNE_SOCLE_VITAL),
            Formats.montant(allocation.socle.total, devise, locale = locale),
        )
        ligneValeur(
            textes.t(Cle.PDF_MARGE),
            Formats.montant(allocation.margeManoeuvre, devise, locale = locale),
        )
        y += 6f
        texte(analyse.score.resume, corpsGris)

        // --- Allocation ------------------------------------------------------
        titreSection(textes.t(Cle.PDF_SECTION_REPARTITION))
        allocation.enveloppes.forEach { enveloppe ->
            ligneValeur(
                textes.t(
                    Cle.PDF_ENVELOPPE_LIGNE,
                    textes.t(enveloppe.type.cleLibelle),
                    Formats.pourcentage(enveloppe.partRevenu, 0, locale),
                ),
                Formats.montant(enveloppe.montant, devise, locale = locale),
            )
        }
        y += 6f
        allocation.enveloppe(TypeEnveloppe.LIBRE)?.let { texte(it.justification, corps) }

        // --- Fonds d'urgence -------------------------------------------------
        titreSection(textes.t(Cle.PDF_SECTION_FONDS))
        val fu = allocation.fondsUrgence
        ligneValeur(
            textes.t(Cle.PDF_RESERVE_ACTUELLE),
            Formats.montant(fu.actuel, devise, locale = locale),
        )
        ligneValeur(
            textes.t(Cle.PDF_CIBLE),
            textes.t(
                Cle.PDF_CIBLE_VALEUR,
                Formats.montant(fu.cible, devise, locale = locale),
                textes.moisTexte(fu.moisCible),
            ),
        )
        ligneValeur(textes.t(Cle.PDF_AUTONOMIE), textes.moisTexte(fu.moisCouverts))
        fu.moisPourAtteindre?.let {
            ligneValeur(textes.t(Cle.PDF_CIBLE_ATTEINTE), textes.dureeTexte(it))
        }

        // --- Indicateurs -----------------------------------------------------
        titreSection(textes.t(Cle.PDF_SECTION_INDICATEURS))
        analyse.indicateurs.forEach { indicateur ->
            val rendu = when (indicateur.unite) {
                UniteIndicateur.POURCENTAGE -> Formats.pourcentage(indicateur.valeur, 0, locale)
                UniteIndicateur.MOIS -> textes.moisTexte(indicateur.valeur)
                UniteIndicateur.MONNAIE -> Formats.montant(indicateur.valeur, devise, locale = locale)
                UniteIndicateur.ANNEES -> textes.t(Cle.ANNEES_UNITE, Formats.decimal(indicateur.valeur, 1, locale))
                UniteIndicateur.RATIO -> Formats.decimal(indicateur.valeur, 2, locale)
            }
            ligneValeur(
                textes.t(
                    Cle.PDF_INDICATEUR_LIGNE,
                    textes.t(indicateur.cleLibelle),
                    textes.t(indicateur.niveau.cleLibelle),
                ),
                rendu,
            )
        }

        // --- Plan d'action ---------------------------------------------------
        titreSection(textes.t(Cle.PDF_SECTION_PLAN))
        analyse.conseils.forEachIndexed { index, conseil ->
            place(50f)
            texte(
                textes.t(Cle.PDF_CONSEIL_TITRE, index + 1, conseil.titre),
                paint(11.5f, encre, gras = true),
            )
            texte(conseil.explication, corpsGris, indentation = 14f, interligne = 14f)
            texte(
                textes.t(Cle.PDF_CONSEIL_ACTION, conseil.action),
                corps,
                indentation = 14f,
                interligne = 14f,
            )
            if (conseil.chiffre) {
                texte(
                    textes.t(
                        Cle.PDF_CONSEIL_GAIN,
                        Formats.montant(conseil.gainMensuel, devise, locale = locale),
                        Formats.montant(conseil.gainAnnuel, devise, locale = locale),
                    ),
                    paint(10.5f, accent, gras = true),
                    indentation = 14f,
                    interligne = 15f,
                )
            }
            y += 6f
        }

        // --- Mentions --------------------------------------------------------
        separateur()
        texte(
            textes.t(Cle.PDF_MENTIONS, textes.villeComplete(analyse.ville)),
            paint(9f, gris),
            interligne = 12f,
        )

        document.finishPage(page)
        fichier.outputStream().use { document.writeTo(it) }
        document.close()
        return fichier
    }

    /** Ouvre le sélecteur de partage sur le rapport généré. */
    fun partager(context: Context, fichier: File, textes: Textes = Textes.parDefaut()) {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fichiers", fichier)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, textes.t(Cle.PARTAGE_SUJET))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, textes.t(Cle.PARTAGE_CHOISIR)))
    }

    private fun paint(taille: Float, couleur: Int, gras: Boolean = false) = Paint().apply {
        this.color = couleur
        textSize = taille
        isAntiAlias = true
        typeface = Typeface.create(Typeface.SANS_SERIF, if (gras) Typeface.BOLD else Typeface.NORMAL)
    }

    /** Découpe un paragraphe en lignes tenant dans la largeur utile. */
    private fun decouper(contenu: String, style: Paint, largeur: Float): List<String> {
        val lignes = mutableListOf<String>()
        var courante = StringBuilder()
        contenu.split(' ').forEach { mot ->
            val essai = if (courante.isEmpty()) mot else "$courante $mot"
            if (style.measureText(essai) <= largeur) {
                courante = StringBuilder(essai)
            } else {
                if (courante.isNotEmpty()) lignes += courante.toString()
                courante = StringBuilder(mot)
            }
        }
        if (courante.isNotEmpty()) lignes += courante.toString()
        return lignes
    }
}
