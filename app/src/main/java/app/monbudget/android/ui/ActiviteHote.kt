package app.monbudget.android.ui

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper

/**
 * Remonte à l'activité qui héberge ce contexte.
 *
 * Le contexte fourni par Compose est presque toujours un `ContextWrapper` — un
 * `ContextThemeWrapper` posé par le thème — et non l'activité elle-même. Le
 * transtypage direct `context as? Activity` rend donc silencieusement `null`,
 * ce qui se traduit par une fonctionnalité qui ne réagit pas, sans la moindre
 * trace dans les journaux. Le déroulement récursif est le seul moyen fiable.
 *
 * La barre système en dépend : elle a besoin de la fenêtre de l'activité.
 */
tailrec fun Context.activiteHote(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.activiteHote()
    else -> null
}
