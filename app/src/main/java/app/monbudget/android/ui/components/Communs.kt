package app.monbudget.android.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.NiveauIndicateur
import app.monbudget.android.domain.model.TypeEnveloppe
import app.monbudget.android.ui.theme.financeCouleurs
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.ui.i18n.texte

/** Carte de section, brique de base de tous les écrans. */
@Composable
fun Carte(
    modifier: Modifier = Modifier,
    couleurAccent: Color? = null,
    contenu: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            couleurAccent?.copy(alpha = 0.35f) ?: MaterialTheme.colorScheme.outlineVariant,
        ),
    ) {
        Column(Modifier.padding(18.dp), content = contenu)
    }
}

@Composable
fun TitreSection(
    titre: String,
    sousTitre: String? = null,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(titre, style = MaterialTheme.typography.titleLarge)
            if (sousTitre != null) {
                Text(
                    sousTitre,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        action?.invoke()
    }
}

/** Grand chiffre mis en avant, avec libellé au-dessus et commentaire en dessous. */
@Composable
fun MontantVedette(
    libelle: String,
    montant: String,
    modifier: Modifier = Modifier,
    couleur: Color = MaterialTheme.colorScheme.onSurface,
    commentaire: String? = null,
    alignement: Alignment.Horizontal = Alignment.Start,
) {
    Column(modifier, horizontalAlignment = alignement) {
        Text(
            libelle.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            montant,
            style = MaterialTheme.typography.displaySmall,
            color = couleur,
            textAlign = if (alignement == Alignment.CenterHorizontally) TextAlign.Center else TextAlign.Start,
        )
        if (commentaire != null) {
            Spacer(Modifier.height(4.dp))
            Text(
                commentaire,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = if (alignement == Alignment.CenterHorizontally) TextAlign.Center else TextAlign.Start,
            )
        }
    }
}

/** Ligne « libellé … valeur », alignée à droite sur la valeur. */
@Composable
fun LigneValeur(
    libelle: String,
    valeur: String,
    modifier: Modifier = Modifier,
    couleurValeur: Color = MaterialTheme.colorScheme.onSurface,
    accent: Color? = null,
    gras: Boolean = false,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (accent != null) {
            Box(
                Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(accent),
            )
            Spacer(Modifier.width(9.dp))
        }
        Text(
            libelle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(12.dp))
        Text(
            valeur,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (gras) FontWeight.SemiBold else FontWeight.Medium,
            color = couleurValeur,
        )
    }
}

/** Étiquette colorée compacte. */
@Composable
fun Puce(
    texte: String,
    couleur: Color,
    modifier: Modifier = Modifier,
    icone: ImageVector? = null,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(couleur.copy(alpha = 0.14f))
            .border(1.dp, couleur.copy(alpha = 0.28f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icone != null) {
            Icon(icone, null, tint = couleur, modifier = Modifier.size(13.dp))
            Spacer(Modifier.width(5.dp))
        }
        Text(texte, style = MaterialTheme.typography.labelMedium, color = couleur)
    }
}

/** Bloc dépliable : le titre reste visible, le détail se révèle à la demande. */
@Composable
fun BlocDepliable(
    entete: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    ouvertParDefaut: Boolean = false,
    detail: @Composable () -> Unit,
) {
    var ouvert by remember { mutableStateOf(ouvertParDefaut) }
    val rotation by animateFloatAsState(if (ouvert) 180f else 0f, tween(220), label = "chevron")

    Column(modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.small)
                .clickable { ouvert = !ouvert }
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.weight(1f)) { entete() }
            Icon(
                Icons.Default.KeyboardArrowDown,
                contentDescription = texte(if (ouvert) Cle.ACTION_REDUIRE else Cle.ACTION_DEVELOPPER),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .size(20.dp)
                    .rotate(rotation),
            )
        }
        AnimatedVisibility(
            visible = ouvert,
            enter = fadeIn(tween(180)) + expandVertically(tween(220)),
            exit = fadeOut(tween(120)) + shrinkVertically(tween(180)),
        ) {
            Column(Modifier.padding(top = 6.dp)) { detail() }
        }
    }
}

/** Encart d'information ou d'alerte, coloré selon la gravité. */
@Composable
fun Encart(
    titre: String,
    message: String,
    couleur: Color,
    modifier: Modifier = Modifier,
    icone: ImageVector? = null,
    pied: String? = null,
) {
    val fond by animateColorAsState(couleur.copy(alpha = 0.10f), label = "fondEncart")
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(fond)
            .border(1.dp, couleur.copy(alpha = 0.25f), MaterialTheme.shapes.medium)
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icone != null) {
                Icon(icone, null, tint = couleur, modifier = Modifier.size(17.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text(
                titre,
                style = MaterialTheme.typography.titleMedium,
                color = couleur,
                modifier = Modifier.weight(1f),
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        if (pied != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                pied,
                style = MaterialTheme.typography.labelLarge,
                color = couleur,
            )
        }
    }
}

/** État vide explicite : on dit quoi faire, pas seulement qu'il n'y a rien. */
@Composable
fun EtatVide(
    titre: String,
    message: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(titre, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        Text(
            message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp),
        )
        action?.let {
            Spacer(Modifier.height(4.dp))
            it()
        }
    }
}

/** Séparateur discret entre deux blocs d'une même carte. */
@Composable
fun SeparateurLeger(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.colorScheme.outlineVariant),
    )
}

// ---------------------------------------------------------------------------
// Correspondances couleur
// ---------------------------------------------------------------------------

@Composable
fun couleurNiveau(niveau: NiveauIndicateur): Color = with(financeCouleurs) {
    when (niveau) {
        NiveauIndicateur.CRITIQUE -> critique
        NiveauIndicateur.ALERTE -> alerte
        NiveauIndicateur.CORRECT -> correct
        NiveauIndicateur.EXCELLENT -> excellent
    }
}

@Composable
fun couleurEnveloppe(type: TypeEnveloppe): Color = with(financeCouleurs) {
    when (type) {
        TypeEnveloppe.INTOUCHABLE -> intouchable
        TypeEnveloppe.IMPREVUS -> imprevus
        TypeEnveloppe.EPARGNE -> epargne
        TypeEnveloppe.INVESTISSEMENT -> investissement
        TypeEnveloppe.LIBRE -> libre
        TypeEnveloppe.DECOUVERT -> decouvert
    }
}

@Composable
fun couleurGravite(gravite: GraviteAlerte): Color = with(financeCouleurs) {
    when (gravite) {
        GraviteAlerte.CRITIQUE -> critique
        GraviteAlerte.IMPORTANTE -> alerte
        GraviteAlerte.VIGILANCE -> neutre
        GraviteAlerte.POSITIVE -> positif
    }
}
