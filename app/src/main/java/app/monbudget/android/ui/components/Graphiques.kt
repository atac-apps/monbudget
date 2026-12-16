package app.monbudget.android.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.monbudget.android.ui.theme.financeCouleurs
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.ui.i18n.texte

data class Segment(val libelle: String, val valeur: Double, val couleur: Color)

// ---------------------------------------------------------------------------
// Anneau d'allocation
// ---------------------------------------------------------------------------

/**
 * Anneau de répartition du revenu. Le centre reste libre pour le chiffre qui
 * compte vraiment — combien on peut dépenser — le reste de l'anneau n'étant là
 * que pour montrer d'où vient ce solde.
 */
@Composable
fun AnneauAllocation(
    segments: List<Segment>,
    modifier: Modifier = Modifier,
    epaisseur: Float = 26f,
    centre: @Composable () -> Unit = {},
) {
    val total = segments.sumOf { it.valeur }.toFloat()
    val progression by animateFloatAsState(
        targetValue = if (total > 0f) 1f else 0f,
        animationSpec = tween(900),
        label = "anneau",
    )
    val couleurVide = MaterialTheme.colorScheme.outlineVariant

    Box(modifier.aspectRatio(1f), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val trait = epaisseur.dp.toPx()
            val diametre = min(size.width, size.height) - trait
            val coin = Offset((size.width - diametre) / 2f, (size.height - diametre) / 2f)
            val taille = Size(diametre, diametre)

            drawArc(
                color = couleurVide,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = coin,
                size = taille,
                style = Stroke(width = trait, cap = StrokeCap.Butt),
            )
            if (total <= 0f) return@Canvas

            // Un léger interstice entre segments rend les parts lisibles sans légende.
            val interstice = if (segments.count { it.valeur > 0 } > 1) 1.6f else 0f
            var angle = -90f
            segments.filter { it.valeur > 0 }.forEach { segment ->
                val balayage = (segment.valeur.toFloat() / total) * 360f * progression
                drawArc(
                    color = segment.couleur,
                    startAngle = angle + interstice / 2f,
                    sweepAngle = (balayage - interstice).coerceAtLeast(0.6f),
                    useCenter = false,
                    topLeft = coin,
                    size = taille,
                    style = Stroke(width = trait, cap = StrokeCap.Round),
                )
                angle += balayage
            }
        }
        centre()
    }
}

/** Légende de l'anneau : libellé, montant, part. */
@Composable
fun LegendeSegments(
    segments: List<Segment>,
    formatter: (Double) -> String,
    modifier: Modifier = Modifier,
) {
    val total = segments.sumOf { it.valeur }
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(2.dp)) {
        segments.forEach { segment ->
            val part = if (total > 0) segment.valeur / total else 0.0
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(9.dp)
                        .clip(CircleShape)
                        .background(segment.couleur),
                )
                Spacer(Modifier.width(9.dp))
                Text(
                    segment.libelle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    formatter(segment.valeur),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    texte(Cle.POURCENT_ENTIER, (part * 100).toInt()),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(38.dp),
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Barre empilée
// ---------------------------------------------------------------------------

/** Répartition en une seule barre : utile quand la place manque pour un anneau. */
@Composable
fun BarreEmpilee(
    segments: List<Segment>,
    modifier: Modifier = Modifier,
    hauteur: Int = 14,
) {
    val total = segments.sumOf { it.valeur }.toFloat()
    val progression by animateFloatAsState(1f, tween(700), label = "barre")
    Canvas(
        modifier
            .fillMaxWidth()
            .height(hauteur.dp)
            .clip(RoundedCornerShape(50)),
    ) {
        if (total <= 0f) return@Canvas
        var x = 0f
        segments.filter { it.valeur > 0 }.forEach { segment ->
            val largeur = (segment.valeur.toFloat() / total) * size.width * progression
            drawRect(
                color = segment.couleur,
                topLeft = Offset(x, 0f),
                size = Size(largeur, size.height),
            )
            x += largeur
        }
    }
}

// ---------------------------------------------------------------------------
// Jauge d'indicateur
// ---------------------------------------------------------------------------

/**
 * Jauge avec repère de cible. Le repère est ce qui donne du sens à la valeur :
 * « 38 % » ne veut rien dire sans le seuil au-delà duquel cela devient un problème.
 */
@Composable
fun JaugeIndicateur(
    remplissage: Float,
    cible: Float,
    couleur: Color,
    modifier: Modifier = Modifier,
    hauteur: Int = 10,
) {
    val anime by animateFloatAsState(remplissage.coerceIn(0f, 1f), tween(700), label = "jauge")
    val fond = MaterialTheme.colorScheme.outlineVariant
    val repere = MaterialTheme.colorScheme.onSurfaceVariant

    Canvas(
        modifier
            .fillMaxWidth()
            .height((hauteur + 8).dp),
    ) {
        val h = hauteur.dp.toPx()
        val y = (size.height - h) / 2f
        val rayon = h / 2f

        drawRoundRect(
            color = fond,
            topLeft = Offset(0f, y),
            size = Size(size.width, h),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(rayon, rayon),
        )
        if (anime > 0f) {
            drawRoundRect(
                color = couleur,
                topLeft = Offset(0f, y),
                size = Size(size.width * anime, h),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(rayon, rayon),
            )
        }
        val x = size.width * cible.coerceIn(0f, 1f)
        drawLine(
            color = repere,
            start = Offset(x, y - 4.dp.toPx()),
            end = Offset(x, y + h + 4.dp.toPx()),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round,
        )
    }
}

// ---------------------------------------------------------------------------
// Radar de santé financière
// ---------------------------------------------------------------------------

data class AxeRadar(val libelle: String, val valeur: Float)

/** Profil de santé sur six axes : la forme du polygone se lit d'un coup d'œil. */
@Composable
fun RadarSante(
    axes: List<AxeRadar>,
    modifier: Modifier = Modifier,
    couleur: Color = MaterialTheme.colorScheme.primary,
) {
    if (axes.size < 3) return
    val mesureur = rememberTextMeasurer()
    val progression by animateFloatAsState(1f, tween(900), label = "radar")
    val grille = financeCouleurs.grille
    val couleurTexte = MaterialTheme.colorScheme.onSurfaceVariant
    val styleEtiquette = remember(couleurTexte) {
        TextStyle(fontSize = 10.sp, color = couleurTexte)
    }

    Canvas(
        modifier
            .fillMaxWidth()
            .aspectRatio(1.25f),
    ) {
        val centre = Offset(size.width / 2f, size.height / 2f)
        val rayon = min(size.width, size.height) / 2f - 34.dp.toPx()
        val pas = 2.0 * PI / axes.size

        fun point(index: Int, ratio: Float): Offset {
            val angle = -PI / 2.0 + pas * index
            return Offset(
                centre.x + (cos(angle) * rayon * ratio).toFloat(),
                centre.y + (sin(angle) * rayon * ratio).toFloat(),
            )
        }

        // Toile de fond : anneaux de repère et rayons.
        listOf(0.25f, 0.5f, 0.75f, 1f).forEach { niveau ->
            val chemin = Path()
            axes.indices.forEach { i ->
                val p = point(i, niveau)
                if (i == 0) chemin.moveTo(p.x, p.y) else chemin.lineTo(p.x, p.y)
            }
            chemin.close()
            drawPath(chemin, grille, style = Stroke(width = 1.dp.toPx()))
        }
        axes.indices.forEach { i ->
            drawLine(grille, centre, point(i, 1f), strokeWidth = 1.dp.toPx())
        }

        // Polygone de données.
        val donnees = Path()
        axes.forEachIndexed { i, axe ->
            val p = point(i, axe.valeur.coerceIn(0f, 1f) * progression)
            if (i == 0) donnees.moveTo(p.x, p.y) else donnees.lineTo(p.x, p.y)
        }
        donnees.close()
        drawPath(donnees, couleur.copy(alpha = 0.22f))
        drawPath(donnees, couleur, style = Stroke(width = 2.dp.toPx()))
        axes.forEachIndexed { i, axe ->
            drawCircle(couleur, radius = 3.dp.toPx(), center = point(i, axe.valeur.coerceIn(0f, 1f) * progression))
        }

        // Étiquettes, repoussées vers l'extérieur des sommets.
        axes.forEachIndexed { i, axe ->
            val ancre = point(i, 1.18f)
            val mesure = mesureur.measure(axe.libelle, styleEtiquette)
            val x = (ancre.x - mesure.size.width / 2f)
                .coerceIn(0f, size.width - mesure.size.width)
            val y = ancre.y - mesure.size.height / 2f
            drawText(mesure, topLeft = Offset(x, y))
        }
    }
}

// ---------------------------------------------------------------------------
// Courbe de projection
// ---------------------------------------------------------------------------

data class SerieCourbe(
    val libelle: String,
    val valeurs: List<Double>,
    val couleur: Color,
    val remplie: Boolean = false,
    val pointillee: Boolean = false,
)

/**
 * Courbe multi-séries avec grille horizontale et repère vertical optionnel
 * (utilisé pour marquer le mois où la trajectoire bascule).
 */
@Composable
fun CourbeTemporelle(
    series: List<SerieCourbe>,
    etiquettesX: List<String>,
    formatterY: (Double) -> String,
    modifier: Modifier = Modifier,
    repereX: Int? = null,
    couleurRepere: Color = MaterialTheme.colorScheme.error,
    inclureZero: Boolean = true,
) {
    val mesureur = rememberTextMeasurer()
    val progression by animateFloatAsState(1f, tween(900), label = "courbe")
    val grille = financeCouleurs.grille
    val couleurTexte = MaterialTheme.colorScheme.onSurfaceVariant
    val style = remember(couleurTexte) { TextStyle(fontSize = 10.sp, color = couleurTexte) }

    val toutes = series.flatMap { it.valeurs }
    if (toutes.isEmpty()) return
    val brut = toutes.max()
    val bas = if (inclureZero) min(0.0, toutes.min()) else toutes.min()
    val haut = if (brut == bas) bas + 1.0 else brut
    val amplitude = haut - bas

    Canvas(
        modifier
            .fillMaxWidth()
            .height(190.dp),
    ) {
        val margeGauche = 46.dp.toPx()
        val margeBas = 20.dp.toPx()
        val margeHaut = 8.dp.toPx()
        // La dernière étiquette reste centrée sous son point : repoussée vers la
        // gauche pour ne pas déborder, elle recouvrait l'avant-dernière.
        val mesuresX = etiquettesX.map { mesureur.measure(it, style) }
        val margeDroite = (mesuresX.lastOrNull()?.size?.width ?: 0) / 2f
        val largeur = size.width - margeGauche - margeDroite
        val hauteur = size.height - margeBas - margeHaut

        fun y(valeur: Double): Float =
            (margeHaut + hauteur * (1.0 - (valeur - bas) / amplitude)).toFloat()

        fun x(index: Int, total: Int): Float =
            margeGauche + if (total <= 1) 0f else largeur * index / (total - 1f)

        // Grille et graduations.
        val niveaux = 4
        repeat(niveaux + 1) { i ->
            val valeur = bas + amplitude * i / niveaux
            val py = y(valeur)
            drawLine(grille, Offset(margeGauche, py), Offset(margeGauche + largeur, py), 1.dp.toPx())
            val mesure = mesureur.measure(formatterY(valeur), style)
            drawText(
                mesure,
                topLeft = Offset(
                    (margeGauche - 6.dp.toPx() - mesure.size.width).coerceAtLeast(0f),
                    py - mesure.size.height / 2f,
                ),
            )
        }

        // Ligne du zéro, mise en évidence quand la courbe peut passer en négatif.
        if (bas < 0.0 && haut > 0.0) {
            drawLine(
                couleurTexte.copy(alpha = 0.5f),
                Offset(margeGauche, y(0.0)),
                Offset(margeGauche + largeur, y(0.0)),
                1.dp.toPx(),
            )
        }

        repereX?.let { index ->
            val total = series.firstOrNull()?.valeurs?.size ?: 0
            if (index in 0 until total) {
                val px = x(index, total)
                drawLine(
                    color = couleurRepere.copy(alpha = 0.7f),
                    start = Offset(px, margeHaut),
                    end = Offset(px, margeHaut + hauteur),
                    strokeWidth = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f)),
                )
            }
        }

        series.forEach { serie ->
            val total = serie.valeurs.size
            if (total < 2) return@forEach
            val visibles = max(2, (total * progression).toInt())
            val chemin = Path()
            serie.valeurs.take(visibles).forEachIndexed { i, valeur ->
                val px = x(i, total)
                val py = y(valeur)
                if (i == 0) chemin.moveTo(px, py) else chemin.lineTo(px, py)
            }
            if (serie.remplie) {
                val aire = Path().apply {
                    addPath(chemin)
                    lineTo(x(visibles - 1, total), y(max(bas, 0.0)))
                    lineTo(margeGauche, y(max(bas, 0.0)))
                    close()
                }
                drawPath(
                    aire,
                    Brush.verticalGradient(
                        listOf(serie.couleur.copy(alpha = 0.30f), serie.couleur.copy(alpha = 0.02f)),
                        startY = margeHaut,
                        endY = margeHaut + hauteur,
                    ),
                )
            }
            drawPath(
                chemin,
                serie.couleur,
                style = Stroke(
                    width = 2.4.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = if (serie.pointillee) {
                        PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                    } else null,
                ),
            )
        }

        // Étiquettes de l'axe des abscisses, aux extrémités et au milieu.
        val total = series.first().valeurs.size
        var finPrecedente = Float.NEGATIVE_INFINITY
        mesuresX.forEachIndexed { i, mesure ->
            val index = if (mesuresX.size == 1) 0 else (total - 1) * i / (mesuresX.size - 1)
            val px = (x(index, total) - mesure.size.width / 2f)
                .coerceIn(margeGauche - 8.dp.toPx(), size.width - mesure.size.width)
            // Avec une très grande police, mieux vaut un repère de moins qu'un chevauchement.
            if (px < finPrecedente + 2.dp.toPx()) return@forEachIndexed
            finPrecedente = px + mesure.size.width
            drawText(mesure, topLeft = Offset(px, size.height - margeBas + 4.dp.toPx()))
        }
    }
}

/** Légende horizontale d'une courbe. */
@Composable
fun LegendeCourbe(series: List<SerieCourbe>, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        series.forEach { serie ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(width = 14.dp, height = 3.dp)
                        .clip(RoundedCornerShape(50))
                        .background(serie.couleur),
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    serie.libelle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Comparaison à une référence
// ---------------------------------------------------------------------------

/** Deux barres superposées : ta valeur et la médiane locale, à la même échelle. */
@Composable
fun BarreComparaison(
    libelle: String,
    valeur: Double,
    reference: Double,
    formatter: (Double) -> String,
    couleur: Color,
    modifier: Modifier = Modifier,
) {
    val maximum = max(max(valeur, reference), 1.0)
    val partValeur by animateFloatAsState(
        (valeur / maximum).toFloat().coerceIn(0f, 1f), tween(700), label = "cmp1",
    )
    val partReference = (reference / maximum).toFloat().coerceIn(0f, 1f)
    val fond = MaterialTheme.colorScheme.outlineVariant
    val couleurReference = MaterialTheme.colorScheme.onSurfaceVariant

    Column(modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                libelle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            Text(
                formatter(valeur),
                style = MaterialTheme.typography.titleMedium,
                color = couleur,
            )
        }
        Spacer(Modifier.height(6.dp))
        Canvas(
            Modifier
                .fillMaxWidth()
                .height(22.dp),
        ) {
            val h = 9.dp.toPx()
            val rayon = androidx.compose.ui.geometry.CornerRadius(h / 2f, h / 2f)
            drawRoundRect(fond, Offset(0f, 0f), Size(size.width, h), rayon)
            drawRoundRect(couleur, Offset(0f, 0f), Size(size.width * partValeur, h), rayon)

            val yRef = h + 5.dp.toPx()
            drawRoundRect(fond, Offset(0f, yRef), Size(size.width, 4.dp.toPx()), rayon)
            drawRoundRect(
                couleurReference.copy(alpha = 0.65f),
                Offset(0f, yRef),
                Size(size.width * partReference, 4.dp.toPx()),
                rayon,
            )
        }
        Text(
            texte(Cle.MEDIANE_LOCALE, formatter(reference)),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Petit arc de score, utilisé dans l'en-tête du tableau de bord. */
@Composable
fun ArcScore(
    score: Int,
    couleur: Color,
    modifier: Modifier = Modifier,
    contenu: @Composable () -> Unit,
) {
    val anime by animateFloatAsState(score / 100f, tween(900), label = "score")
    val fond = MaterialTheme.colorScheme.outlineVariant
    Box(modifier.aspectRatio(1f), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val trait = 8.dp.toPx()
            val diametre = min(size.width, size.height) - trait
            val coin = Offset((size.width - diametre) / 2f, (size.height - diametre) / 2f)
            val taille = Size(diametre, diametre)
            drawArc(fond, 135f, 270f, false, coin, taille, style = Stroke(trait, cap = StrokeCap.Round))
            drawArc(
                couleur, 135f, 270f * anime, false, coin, taille,
                style = Stroke(trait, cap = StrokeCap.Round),
            )
        }
        contenu()
    }
}
