package app.monbudget.android

import app.monbudget.android.domain.i18n.Cle
import app.monbudget.android.domain.i18n.Textes
import app.monbudget.android.domain.i18n.t
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Garde-fou de l'internationalisation.
 *
 * Une clé oubliée dans une langue ne se verrait autrement qu'à l'exécution, sur
 * l'appareil d'un utilisateur qui parle cette langue. Ces tests rendent l'oubli
 * impossible à livrer.
 */
class TextesTest {

    private val catalogues = Textes.langues.map { Textes.pour(Locale.forLanguageTag(it)) }

    @Test
    fun `les quatre langues annoncees sont disponibles`() {
        assertEquals(setOf("fr", "en", "es", "pt"), Textes.langues)
    }

    @Test
    fun `chaque cle est traduite dans chaque langue`() {
        val manquantes = mutableListOf<String>()
        catalogues.forEach { textes ->
            Cle.entries.forEach { cle ->
                val gabarit = runCatching { textes.gabarit(cle) }.getOrNull()
                if (gabarit.isNullOrBlank()) {
                    manquantes += "${textes.locale.language}/$cle"
                }
            }
        }
        assertTrue("Traductions manquantes : $manquantes", manquantes.isEmpty())
    }

    /**
     * Un gabarit qui attend trois paramètres dans une langue et deux dans une
     * autre provoquerait une exception de formatage à l'exécution.
     */
    @Test
    fun `les parametres concordent entre les langues`() {
        val reference = Textes.pour(Locale.FRENCH)
        val motif = Regex("""%(\d+)\$[sd]""")
        val ecarts = mutableListOf<String>()

        Cle.entries.forEach { cle ->
            val attendus = motif.findAll(reference.gabarit(cle))
                .map { it.groupValues[1].toInt() }
                .toSortedSet()
            catalogues.forEach { textes ->
                val trouves = motif.findAll(textes.gabarit(cle))
                    .map { it.groupValues[1].toInt() }
                    .toSortedSet()
                if (trouves != attendus) {
                    ecarts += "$cle en ${textes.locale.language} : attendu $attendus, trouvé $trouves"
                }
            }
        }
        assertTrue("Paramètres discordants :\n" + ecarts.joinToString("\n"), ecarts.isEmpty())
    }

    /** Les indices de paramètres doivent former une suite continue depuis 1. */
    @Test
    fun `les indices de parametres sont continus`() {
        val motif = Regex("""%(\d+)\$[sd]""")
        val anomalies = Cle.entries.mapNotNull { cle ->
            val indices = motif.findAll(Textes.pour(Locale.FRENCH).gabarit(cle))
                .map { it.groupValues[1].toInt() }
                .toSortedSet()
            if (indices.isNotEmpty() && indices.toList() != (1..indices.size).toList()) {
                "$cle : $indices"
            } else {
                null
            }
        }
        assertTrue("Indices non continus : $anomalies", anomalies.isEmpty())
    }

    @Test
    fun `une langue inconnue retombe sur le francais`() {
        assertEquals("fr", Textes.pour(Locale.forLanguageTag("de")).locale.language)
        assertEquals("fr", Textes.pour(Locale.forLanguageTag("zz")).locale.language)
    }

    @Test
    fun `le formatage substitue reellement les parametres`() {
        val textes = Textes.pour(Locale.ENGLISH)
        val rendu = textes.t(Cle.SOCLE_FOYER_PLURIEL, 4)
        assertTrue(rendu.contains("4"))
        assertFalse(rendu.contains("%1"))
    }

    /**
     * Un gabarit sans paramètre ne passe jamais par `String.format` : son
     * pourcentage échappé resterait affiché tel quel. Le défaut s'était glissé
     * dans cinq messages, où l'utilisateur lisait « au-delà de 33 %% des
     * revenus ». Invisible à la relecture du code, évident à l'écran.
     */
    @Test
    fun `un pourcentage echappe ne survit pas dans un gabarit sans parametre`() {
        val specificateur = Regex("""%\d+\$[sd]""")
        val fautifs = mutableListOf<String>()

        catalogues.forEach { textes ->
            Cle.entries.forEach { cle ->
                val gabarit = textes.gabarit(cle)
                if (!specificateur.containsMatchIn(gabarit) && gabarit.contains("%%")) {
                    fautifs += "${textes.locale.language}/$cle"
                }
            }
        }
        assertTrue("Pourcentage jamais desechappe : $fautifs", fautifs.isEmpty())
    }

    /**
     * Le symétrique, plus grave : un `%` isolé dans un gabarit qui *est*
     * formaté fait lever `UnknownFormatConversionException` à l'exécution.
     */
    @Test
    fun `un pourcentage isole ne peut pas faire echouer le formatage`() {
        val specificateur = Regex("""%\d+\$[sd]""")
        val fautifs = mutableListOf<String>()

        catalogues.forEach { textes ->
            Cle.entries.forEach { cle ->
                val gabarit = textes.gabarit(cle)
                if (!specificateur.containsMatchIn(gabarit)) return@forEach
                val reste = specificateur.replace(gabarit, "").replace("%%", "")
                if (reste.contains('%')) fautifs += "${textes.locale.language}/$cle"
            }
        }
        assertTrue("Pourcentage non echappe : $fautifs", fautifs.isEmpty())
    }
}
