package app.monbudget.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalConfiguration
import androidx.core.view.WindowCompat
import app.monbudget.android.data.prefs.ThemePreference
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.ui.i18n.LocalTextes
import app.monbudget.android.data.prefs.LanguePreference
import java.util.Locale
import app.monbudget.android.ui.activiteHote

private val SchemaClair = lightColorScheme(
    primary = TealProfond,
    onPrimary = Blanc,
    primaryContainer = TealVoile,
    onPrimaryContainer = TealProfond,
    secondary = TealMoyen,
    onSecondary = Blanc,
    secondaryContainer = TealVoile,
    onSecondaryContainer = TealProfond,
    tertiary = VioletProfond,
    onTertiary = Blanc,
    tertiaryContainer = VioletClair,
    onTertiaryContainer = VioletProfond,
    background = Papier,
    onBackground = Encre,
    surface = Blanc,
    onSurface = Encre,
    surfaceVariant = Nuage,
    onSurfaceVariant = EncreDouce,
    outline = Brume,
    outlineVariant = Color(0xFFE4E7EC),
    error = Color(0xFFC62828),
    onError = Blanc,
    errorContainer = Color(0xFFFDECEC),
    onErrorContainer = Color(0xFF8C1D1D),
)

private val SchemaSombre = darkColorScheme(
    primary = TealClair,
    onPrimary = Color(0xFF00332F),
    primaryContainer = Color(0xFF17544F),
    onPrimaryContainer = TealVoile,
    secondary = TealClair,
    onSecondary = Color(0xFF00332F),
    secondaryContainer = Color(0xFF1D4B47),
    onSecondaryContainer = TealVoile,
    tertiary = VioletClair,
    onTertiary = Color(0xFF251C63),
    tertiaryContainer = Color(0xFF463C9E),
    onTertiaryContainer = VioletClair,
    background = NuitProfonde,
    onBackground = Color(0xFFE6EAF2),
    surface = NuitSurface,
    onSurface = Color(0xFFE6EAF2),
    surfaceVariant = NuitSurfaceHaute,
    onSurfaceVariant = Color(0xFFAAB6CC),
    outline = NuitContour,
    outlineVariant = Color(0xFF243049),
    error = Color(0xFFFF6B6B),
    onError = Color(0xFF3B0A0A),
    errorContainer = Color(0xFF5A1414),
    onErrorContainer = Color(0xFFFFD5D5),
)

@Composable
fun MonBudgetTheme(
    preference: ThemePreference = ThemePreference.SYSTEME,
    langue: LanguePreference = LanguePreference.SYSTEME,
    contenu: @Composable () -> Unit,
) {
    val sombre = when (preference) {
        ThemePreference.SYSTEME -> isSystemInDarkTheme()
        ThemePreference.CLAIR -> false
        ThemePreference.SOMBRE -> true
    }
    val schema = if (sombre) SchemaSombre else SchemaClair
    val couleurs = if (sombre) CouleursFinanceSombre else CouleursFinanceClair

    // L'utilisateur peut forcer un thème différent de celui du système : sans cela,
    // les icônes de la barre d'état resteraient claires sur un fond clair.
    val vue = LocalView.current
    if (!vue.isInEditMode) {
        SideEffect {
            vue.context.activiteHote()?.window?.let { fenetre ->
                WindowCompat.getInsetsController(fenetre, vue).apply {
                    isAppearanceLightStatusBars = !sombre
                    isAppearanceLightNavigationBars = !sombre
                }
            }
        }
    }

    // La langue vient de la configuration : elle suit donc la préférence de
    // langue par application aussi bien que celle du système.
    val configuration = LocalConfiguration.current
    val locale = remember(configuration, langue) { langue.resoudre(configuration.locales[0]) }
    val textes = remember(locale) { Textes.pour(locale) }

    // Les formats de nombre lisent la locale par defaut : on l'aligne sur la
    // langue choisie pour que separateurs et libelles ne se contredisent pas.
    SideEffect { Locale.setDefault(locale) }

    CompositionLocalProvider(
        LocalCouleursFinance provides couleurs,
        LocalTextes provides textes,
    ) {
        MaterialTheme(
            colorScheme = schema,
            typography = TypographieMonBudget,
            shapes = FormesMonBudget,
            content = contenu,
        )
    }
}

/** Raccourci d'accès aux couleurs sémantiques depuis n'importe quel composable. */
val financeCouleurs: CouleursFinance
    @Composable get() = LocalCouleursFinance.current
