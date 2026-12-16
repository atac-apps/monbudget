package app.monbudget.android.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import app.monbudget.android.domain.model.Devise
import kotlin.math.roundToInt
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.core.Formats
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.ui.i18n.texte

/**
 * Champ de saisie monétaire. On garde volontairement le texte brut en état : forcer
 * un reformatage à chaque frappe rend la correction d'un chiffre pénible.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChampMontant(
    libelle: String,
    valeur: String,
    onValeurChange: (String) -> Unit,
    devise: Devise,
    modifier: Modifier = Modifier,
    aide: String? = null,
    obligatoire: Boolean = false,
    /** Pour ouvrir le clavier d'emblée quand le montant est la seule chose attendue. */
    focus: FocusRequester? = null,
    /** Action de la touche de validation du clavier ; par défaut, elle le replie. */
    onTermine: (() -> Unit)? = null,
) {
    Column(modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = valeur,
            onValueChange = { saisie ->
                val nettoye = saisie.replace(',', '.').filter { it.isDigit() || it == '.' }
                if (nettoye.count { it == '.' } <= 1) onValeurChange(nettoye)
            },
            label = { Text(if (obligatoire) texte(Cle.CHAMP_OBLIGATOIRE, libelle) else libelle) },
            suffix = { Text(devise.symbole, style = MaterialTheme.typography.bodyMedium) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = if (onTermine != null) ImeAction.Done else ImeAction.Unspecified,
            ),
            keyboardActions = KeyboardActions(onDone = onTermine?.let { { it() } }),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier
                .fillMaxWidth()
                .then(if (focus != null) Modifier.focusRequester(focus) else Modifier),
        )
        if (aide != null) {
            Text(
                aide,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChampTexte(
    libelle: String,
    valeur: String,
    onValeurChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    aide: String? = null,
) {
    Column(modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = valeur,
            onValueChange = onValeurChange,
            label = { Text(libelle) },
            singleLine = true,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth(),
        )
        if (aide != null) {
            Text(
                aide,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp),
            )
        }
    }
}

/** Choix unique parmi quelques options, présenté en puces sélectionnables. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> SelecteurOptions(
    titre: String?,
    options: List<T>,
    selection: T,
    libelle: @Composable (T) -> String,
    onSelection: (T) -> Unit,
    modifier: Modifier = Modifier,
    description: @Composable (T) -> String? = { null },
) {
    Column(modifier.fillMaxWidth()) {
        if (titre != null) {
            Text(
                titre,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
        }
        androidx.compose.foundation.layout.FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            options.forEach { option ->
                val choisi = option == selection
                FilterChip(
                    selected = choisi,
                    onClick = { onSelection(option) },
                    label = { Text(libelle(option)) },
                    leadingIcon = if (choisi) {
                        { Icon(Icons.Default.Check, null, Modifier.size(16.dp)) }
                    } else null,
                    shape = MaterialTheme.shapes.small,
                    colors = FilterChipDefaults.filterChipColors(),
                )
            }
        }
        val detail = description(selection)
        if (!detail.isNullOrBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(
                detail,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Compteur d'entiers, plus rapide qu'un clavier pour une valeur à un chiffre. */
@Composable
fun CompteurEntier(
    libelle: String,
    valeur: Int,
    onValeurChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    minimum: Int = 0,
    maximum: Int = 12,
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            libelle,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f),
        )
        FilledIconButton(
            onClick = { if (valeur > minimum) onValeurChange(valeur - 1) },
            enabled = valeur > minimum,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
            modifier = Modifier.size(36.dp),
        ) { Icon(Icons.Default.Remove, texte(Cle.ACTION_DIMINUER), Modifier.size(17.dp)) }

        Text(
            valeur.toString(),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .width(44.dp)
                .padding(horizontal = 4.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
        )

        FilledIconButton(
            onClick = { if (valeur < maximum) onValeurChange(valeur + 1) },
            enabled = valeur < maximum,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
            modifier = Modifier.size(36.dp),
        ) { Icon(Icons.Default.Add, texte(Cle.ACTION_AUGMENTER), Modifier.size(17.dp)) }
    }
}

/** Curseur du simulateur : intitulé, valeur courante et effet immédiat. */
@Composable
fun CurseurHypothese(
    libelle: String,
    valeur: Float,
    plage: ClosedFloatingPointRange<Float>,
    onValeurChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    suffixe: String = Formats.signePourcent(LocalTextes.current.locale),
    pas: Int = 0,
    aide: String? = null,
    /** Un écart se lit « +10 % » ; un taux absolu se lit « 2,1 % ». */
    signe: Boolean = true,
    decimales: Int = 0,
) {
    Column(modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                libelle,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f),
            )
            val rendu = if (decimales > 0) {
                String.format(LocalTextes.current.locale, "%.${decimales}f", valeur)
            } else {
                valeur.roundToInt().toString()
            }
            Text(
                (if (signe && valeur > 0) "+" else "") + rendu + suffixe,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        Slider(
            value = valeur,
            onValueChange = onValeurChange,
            valueRange = plage,
            steps = pas,
        )
        if (aide != null) {
            Text(
                aide,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Conversion tolérante d'une saisie utilisateur en montant. */
fun String.versMontant(): Double = replace(',', '.').trim().toDoubleOrNull() ?: 0.0

/** Représentation éditable d'un montant : entier si la partie décimale est nulle. */
fun Double.versSaisie(): String =
    if (this <= 0.0) "" else if (this % 1.0 == 0.0) toLong().toString() else toString()
