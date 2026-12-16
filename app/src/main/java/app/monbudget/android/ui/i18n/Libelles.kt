package app.monbudget.android.ui.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import app.monbudget.android.data.prefs.ThemePreference
import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.pluriel
import app.monbudget.android.domain.i18n.t
import app.monbudget.android.domain.model.CategorieCharge
import app.monbudget.android.domain.model.CategorieConseil
import app.monbudget.android.domain.model.CategorieDepense
import app.monbudget.android.domain.model.CleIndicateur
import app.monbudget.android.domain.model.GraviteAlerte
import app.monbudget.android.domain.model.Indicateur
import app.monbudget.android.domain.model.NiveauIndicateur
import app.monbudget.android.domain.model.Periodicite
import app.monbudget.android.domain.model.PhaseFinanciere
import app.monbudget.android.domain.model.ProfilRisque
import app.monbudget.android.domain.model.SituationPro
import app.monbudget.android.domain.model.StabiliteRevenu
import app.monbudget.android.domain.model.StatutLogement
import app.monbudget.android.domain.model.TypeDette
import app.monbudget.android.domain.model.TypeEnveloppe
import app.monbudget.android.domain.model.TypeObjectif

/**
 * Catalogue de la langue courante, fourni par le thème.
 *
 * Le passer par un CompositionLocal évite de le faire descendre en paramètre à
 * travers toute la hiérarchie, et garantit que tout l'écran parle la même langue.
 */
val LocalTextes = staticCompositionLocalOf { Textes.parDefaut() }

/** Raccourci de lecture depuis n'importe quel composable. */
@Composable
fun texte(cle: Cle, vararg args: Any?): String = LocalTextes.current.t(cle, *args)

/** Phrase accordée avec [quantite], qui en est aussi le premier paramètre. */
@Composable
fun textePluriel(quantite: Int, singulier: Cle, pluriel: Cle): String =
    LocalTextes.current.pluriel(quantite, singulier, pluriel, quantite)

// ---------------------------------------------------------------------------
// Libellés des énumérations
//
// Exposés en propriétés d'extension composables : les écrans continuent d'écrire
// `situation.libelle` sans se soucier de la langue.
// ---------------------------------------------------------------------------

val SituationPro.libelle: String
    @Composable get() = texte(cleLibelle)

val StabiliteRevenu.libelle: String
    @Composable get() = texte(cleLibelle)

val StabiliteRevenu.libelleDetaille: String
    @Composable get() = texte(cleDetail)

val StatutLogement.libelle: String
    @Composable get() = texte(cleLibelle)

val ProfilRisque.libelle: String
    @Composable get() = texte(cleLibelle)

val ProfilRisque.description: String
    @Composable get() = texte(cleDescription)

val Periodicite.libelle: String
    @Composable get() = texte(cleLibelle)

val CategorieCharge.libelle: String
    @Composable get() = texte(cleLibelle)

val CategorieDepense.libelle: String
    @Composable get() = texte(cleLibelle)

val TypeDette.libelle: String
    @Composable get() = texte(cleLibelle)

val TypeObjectif.libelle: String
    @Composable get() = texte(cleLibelle)

val TypeEnveloppe.libelle: String
    @Composable get() = texte(cleLibelle)

val TypeEnveloppe.sousTitre: String
    @Composable get() = texte(cleSousTitre)

val PhaseFinanciere.titre: String
    @Composable get() = texte(cleTitre)

val PhaseFinanciere.description: String
    @Composable get() = texte(cleDescription)

val NiveauIndicateur.libelle: String
    @Composable get() = texte(cleLibelle)

val GraviteAlerte.libelle: String
    @Composable get() = texte(cleLibelle)

val CleIndicateur.libelle: String
    @Composable get() = texte(cleLibelle)

val Indicateur.libelle: String
    @Composable get() = texte(cleLibelle)

val CategorieConseil.libelle: String
    @Composable get() = texte(cleLibelle)

val ThemePreference.libelle: String
    @Composable get() = texte(cleLibelle)
