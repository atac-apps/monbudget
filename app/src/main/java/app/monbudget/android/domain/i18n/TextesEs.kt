package app.monbudget.android.domain.i18n

import java.util.Locale

/** Español. Fichier généré depuis la table de traduction. */
internal object TextesEs : Textes {

    override val locale: Locale = Locale.forLanguageTag("es")

    override fun gabarit(cle: Cle): String = gabarits.getValue(cle)

    private val gabarits: Map<Cle, String> = mapOf(
        Cle.DUREE_IMMEDIAT to
            "de inmediato",
        Cle.DUREE_MOIS to
            "%1\$d meses",
        Cle.DUREE_UN_MOIS to
            "1 mes",
        Cle.DUREE_ANS to
            "%1\$d años",
        Cle.DUREE_UN_AN to
            "1 año",
        Cle.DUREE_ANS_ET_MOIS to
            "%1\$s y %2\$s",
        Cle.MOIS_UNITE to
            "%1\$s meses",
        Cle.ANNEES_UNITE to
            "%1\$s año(s)",
        Cle.SOCLE_JUSTIFICATION to
            "El mínimo vital de tu hogar representa el %1\$s de tus ingresos, es decir %2\$s al mes %3\$s. %4\$s",
        Cle.SOCLE_FOYER_SEUL to
            "para una persona sola",
        Cle.SOCLE_FOYER_PLURIEL to
            "para un hogar de %1\$d personas",
        Cle.SOCLE_COMMENTAIRE_TRES_ELEVE to
            "Es muy alto: no queda casi nada para absorber el menor imprevisto.",
        Cle.SOCLE_COMMENTAIRE_ELEVE to
            "Está por encima de la zona cómoda, tu margen de maniobra es estrecho.",
        Cle.SOCLE_COMMENTAIRE_CONFORTABLE to
            "Conservas un verdadero margen para gobernar el resto de tu presupuesto.",
        Cle.IMPREVUS_BASE to
            "Este sobre absorbe lo que nadie prevé: una avería, la salud, un viaje urgente. Está calibrado en %1\$s al mes según tu situación.",
        Cle.IMPREVUS_AVEC_RECONSTITUTION to
            "%1\$s Se añaden %2\$s para llevar tu fondo de emergencia a %3\$s de gastos.",
        Cle.IMPREVUS_DEJA_COMPLET to
            "%1\$s Tu fondo de emergencia ya está en el nivel previsto, no hace falta ningún esfuerzo de recuperación.",
        Cle.EPARGNE_AUCUNE to
            "Este mes no se asigna ahorro de precaución: la prioridad es equilibrar tu presupuesto.",
        Cle.EPARGNE_SECURISATION to
            "Dinero disponible en 48 h, sin riesgo de pérdida. Es la pieza que te hace independiente del descubierto. Rendimiento de referencia local: %1\$s.",
        Cle.EPARGNE_LIQUIDITE to
            "Bolsa de liquidez para tus proyectos a menos de cinco años y para las oportunidades. Rendimiento de referencia local: %1\$s.",
        Cle.INVEST_PREMATURE to
            "Invertir no tiene sentido antes de tener un colchón: un mercado a la baja en el mal momento te obligaría a vender con pérdidas. Volveremos a ello cuando tu reserva cubra un mes de gastos.",
        Cle.INVEST_BRIDE_DETTE to
            "Limitado a propósito: tu deuda «%1\$s» cuesta un %2\$s anual. Amortizarla es una inversión garantizada a ese tipo, algo que ningún mercado ofrece sin riesgo.",
        Cle.INVEST_HORIZON_COURT to
            "Horizonte corto (%1\$s): la exposición al riesgo se reduce para evitar vender en el peor momento.",
        Cle.INVEST_LONG_TERME to
            "Capital orientado al largo plazo durante %1\$s, con un %2\$s de tu ahorro largo expuesto a los mercados, coherente con tu perfil %3\$s.",
        Cle.LIBRE_AVEC_ABONNEMENTS to
            "Puedes gastar %1\$s sin desequilibrar tu presupuesto, pero %2\$s ya se los llevan tus suscripciones. Lo que realmente te queda son %3\$s al día.",
        Cle.LIBRE_SIMPLE to
            "Puedes gastar %1\$s este mes, es decir %2\$s al día, sin comprometer tu seguridad ni tus objetivos. Esta cantidad está hecha para gastarse.",
        Cle.DECOUVERT_JUSTIFICATION to
            "Tus gastos incompresibles superan tus ingresos en %1\$s al mes, es decir %2\$s al año. No es posible ahorrar mientras no se cierre esa brecha.",
        Cle.LIGNE_REVENU_REFERENCE to
            "Ingresos de referencia",
        Cle.LIGNE_SOCLE_VITAL to
            "Mínimo vital",
        Cle.LIGNE_PROVISION_ALEAS to
            "Provisión para imprevistos y reparaciones",
        Cle.LIGNE_RECONSTITUTION to
            "Reconstitución del fondo de emergencia",
        Cle.LIGNE_CHARGES_LISSEES to
            "incluidos los gastos no mensuales ya prorrateados",
        Cle.LIGNE_ABONNEMENTS_ENGAGES to
            "Suscripciones y ocio ya comprometidos",
        Cle.LIGNE_DISPONIBLE_QUOTIDIEN to
            "Realmente disponible en el día a día",
        Cle.LIGNE_LOYER_MENSUALITE to
            "Alquiler / cuota",
        Cle.LIGNE_CHARGES_LOGEMENT to
            "Gastos de la vivienda",
        Cle.LIGNE_CHARGES_ESSENTIELLES to
            "Gastos fijos esenciales",
        Cle.LIGNE_VIE_COURANTE to
            "Vida diaria incompresible",
        Cle.LIGNE_REMBOURSEMENT_DETTES to
            "Amortización de deudas",
        Cle.IND_LOGEMENT_AUCUN to
            "No has declarado ningún coste de vivienda: tu estructura de presupuesto es atípicamente ligera.",
        Cle.IND_LOGEMENT_CRITIQUE to
            "Tu vivienda absorbe el %1\$s de tus ingresos. Por encima del 45 %%, ningún ajuste en el resto del presupuesto puede compensarlo: es la línea prioritaria.",
        Cle.IND_LOGEMENT_ALERTE to
            "Con un %1\$s, superas el umbral del 33 %% habitualmente aceptado. Cada punto por encima son %2\$s menos al mes para vivir.",
        Cle.IND_LOGEMENT_SAIN to
            "Con un %1\$s, tu vivienda se mantiene en una zona sana que deja respirar al resto del presupuesto.",
        Cle.IND_ENDETTEMENT_AUCUN to
            "No tienes ninguna cuota de crédito. Es una libertad poco común, consérvala.",
        Cle.IND_ENDETTEMENT_CRITIQUE to
            "El %1\$s de tus ingresos se va en amortizaciones. Estás en zona de sobreendeudamiento: cualquier incidente de ingresos se convertiría de inmediato en un impago.",
        Cle.IND_ENDETTEMENT_ALERTE to
            "%1\$s en amortizaciones, por encima del techo prudencial del 35 %%. Cualquier nuevo crédito te sería denegado, y con razón.",
        Cle.IND_ENDETTEMENT_SAIN to
            "%1\$s en amortizaciones: te mantienes por debajo del techo del 35 %%, con capacidad de endeudamiento disponible si un proyecto lo justifica.",
        Cle.IND_CHARGES_BASE to
            "Tus compromisos recurrentes movilizan el %1\$s de tus ingresos antes incluso de que hayas decidido nada. %2\$s",
        Cle.IND_CHARGES_RIGIDE to
            "Eso es lo que vuelve rígido tu presupuesto: ya no puedes adaptarte rápido ante un revés.",
        Cle.IND_CHARGES_SOUPLE to
            "Esa flexibilidad es tu mejor amortiguador ante un imprevisto.",
        Cle.IND_EPARGNE_AUCUNE_ATTENDUE to
            "No se espera que ahorres mientras tu presupuesto no esté equilibrado.",
        Cle.IND_EPARGNE_AU_NIVEAU to
            "Apartas el %1\$s de tus ingresos, justo en el objetivo del %2\$s para tu edad y tu nivel de vida local.",
        Cle.IND_EPARGNE_SOUS_CIBLE to
            "Ahorras un %1\$s frente al %2\$s previsto. La diferencia representa %3\$s de patrimonio no constituido en un año.",
        Cle.IND_AUTONOMIE_CRITIQUE to
            "Si tus ingresos se detuvieran mañana, aguantarías %1\$s. Es la vulnerabilidad más cara de tu presupuesto: sin reserva, cada imprevisto se paga a crédito.",
        Cle.IND_AUTONOMIE_PARTIELLE to
            "Aguantarías %1\$s sin ingresos. El objetivo para tu situación es %2\$s, es decir %3\$s de reserva.",
        Cle.IND_AUTONOMIE_COMPLETE to
            "Aguantarías %1\$s sin ningún ingreso. Tu fondo de emergencia está constituido: puedes negociar, rechazar, esperar.",
        Cle.IND_RESTE_A_VIVRE to
            "Una vez pagado todo lo necesario, te quedan %1\$s por unidad de consumo. La mediana en %2\$s es de %3\$s.",
        Cle.IND_RESILIENCE_TENDUE to
            "Tu presupuesto ya está tensionado: cualquier subida de precios agrava directamente el déficit.",
        Cle.IND_RESILIENCE_MARGE to
            "Tus gastos podrían subir un %1\$s antes de que tu presupuesto entre en déficit. Con una inflación local del %2\$s, eso te deja %3\$s antes de tener que actuar, a ingresos constantes.",
        Cle.IND_PATRIMOINE_NEGATIF to
            "Tu patrimonio neto es negativo: tus deudas superan lo que posees. Reducir la deuda debe primar sobre cualquier proyecto.",
        Cle.IND_PATRIMOINE_REPERE to
            "Tu patrimonio neto equivale a %1\$s de ingresos. La referencia a los %2\$d años es %3\$s.",
        Cle.PILIER_LIQUIDITE to
            "Liquidez",
        Cle.PILIER_LIQUIDITE_NOTE to
            "Tu capacidad para encajar un golpe sin endeudarte.",
        Cle.PILIER_EPARGNE to
            "Ahorro",
        Cle.PILIER_EPARGNE_NOTE to
            "Lo que conviertes en patrimonio cada mes.",
        Cle.PILIER_ENDETTEMENT to
            "Endeudamiento",
        Cle.PILIER_ENDETTEMENT_NOTE to
            "El peso de los compromisos pasados sobre tus ingresos presentes.",
        Cle.PILIER_LOGEMENT to
            "Vivienda",
        Cle.PILIER_LOGEMENT_NOTE to
            "La partida que estructura todo el resto del presupuesto.",
        Cle.PILIER_RESILIENCE to
            "Resiliencia",
        Cle.PILIER_RESILIENCE_NOTE to
            "Tu capacidad para absorber la subida de precios sin desequilibrarte.",
        Cle.PILIER_PATRIMOINE to
            "Patrimonio",
        Cle.PILIER_PATRIMOINE_NOTE to
            "La ventaja que has tomado sobre tu horizonte de vida.",
        Cle.MENTION_EXCELLENTE to
            "Excelente salud financiera",
        Cle.MENTION_SOLIDE to
            "Situación sólida",
        Cle.MENTION_CORRECTE to
            "Equilibrio correcto",
        Cle.MENTION_FRAGILE to
            "Equilibrio frágil",
        Cle.MENTION_TENDUE to
            "Situación tensa",
        Cle.MENTION_CRITIQUE to
            "Situación crítica",
        Cle.SCORE_RESUME to
            "Tu punto fuerte es %1\$s. La palanca más rentable hoy es %2\$s: ahí es donde el menor esfuerzo moverá tu puntuación más rápido.",
        Cle.ALERTE_DEFICIT_TITRE to
            "Presupuesto estructuralmente deficitario",
        Cle.ALERTE_DEFICIT_MSG to
            "Te faltan %1\$s cada mes para cubrir tus gastos incompresibles. No es un problema de disciplina: es un problema de ecuación. Hay que actuar sobre el alquiler, las deudas o los ingresos.",
        Cle.ALERTE_REVOLVING_TITRE to
            "Crédito revolving o descubierto activo",
        Cle.ALERTE_REVOLVING_MSG to
            "Estas deudas te cuestan %1\$s de intereses al mes, es decir %2\$s al año, sin amortizar nada de capital. Es la línea que hay que extinguir antes que ninguna otra.",
        Cle.ALERTE_SANS_MATELAS_TITRE to
            "Sin colchón de seguridad",
        Cle.ALERTE_SANS_MATELAS_MSG to
            "Tu reserva cubre %1\$s de gastos. Una avería del coche o un mes sin ingresos se convertiría de inmediato en deuda.",
        Cle.ALERTE_LOGEMENT_TITRE to
            "Vivienda por encima del umbral sostenible",
        Cle.ALERTE_LOGEMENT_MSG to
            "Pagas %1\$s más al mes que el umbral del 33 %%. En cinco años eso representa %2\$s que no construyen ningún patrimonio.",
        Cle.ALERTE_ENDETTEMENT_TITRE to
            "Ratio de endeudamiento por encima del 35 %",
        Cle.ALERTE_ENDETTEMENT_MSG to
            "Con un %1\$s estás por encima del techo que aplican los prestamistas. Una reunificación de créditos o una ampliación de plazo puede darte aire de inmediato.",
        Cle.ALERTE_DETTE_CHERE_TITRE to
            "Deuda cara: %1\$s",
        Cle.ALERTE_DETTE_CHERE_MSG to
            "A un %1\$s anual, cada unidad amortizada por anticipado te rinde más, y sin riesgo, que cualquier inversión. Coste actual: %2\$s al mes.",
        Cle.ALERTE_ABONNEMENTS_TITRE to
            "Suscripciones con sobrepeso",
        Cle.ALERTE_ABONNEMENTS_MSG to
            "Tus compromisos no esenciales pesan %1\$s al mes, es decir el %2\$s de tus ingresos. Es la bolsa de ahorro más rápida de movilizar.",
        Cle.ALERTE_INFLATION_TITRE to
            "Inflación elevada en %1\$s",
        Cle.ALERTE_INFLATION_MSG to
            "A un %1\$s anual, tu mínimo vital subirá %2\$s al mes de aquí a doce meses si nada cambia. Tus ingresos deben seguir, o tu margen se derrite.",
        Cle.ALERTE_DOUBLON_TITRE to
            "Riesgo de doble contabilización",
        Cle.ALERTE_DOUBLON_MSG to
            "Has indicado gastos de vivienda en tu perfil y gastos de energía o vivienda en tu lista. Comprueba que el mismo gasto no se cuente dos veces, o el análisis te creerá más limitado de lo que estás.",
        Cle.ALERTE_REVENUS_VARIABLES_TITRE to
            "Ingresos muy variables",
        Cle.ALERTE_REVENUS_VARIABLES_MSG to
            "Una parte importante de tus ingresos no está garantizada. El análisis solo retiene el %1\$s de esa parte variable para no construir tu presupuesto sobre arena.",
        Cle.ALERTE_FONDS_COMPLET_TITRE to
            "Fondo de emergencia completo",
        Cle.ALERTE_FONDS_COMPLET_MSG to
            "Cubres %1\$s de gastos. Ya puedes invertir con tranquilidad: es esta reserva la que te permitirá no vender nunca en el mal momento.",
        Cle.ALERTE_EPARGNE_CIBLE_TITRE to
            "Esfuerzo de ahorro en el nivel previsto",
        Cle.ALERTE_EPARGNE_CIBLE_MSG to
            "Conviertes el %1\$s de tus ingresos en patrimonio, es decir %2\$s al mes. Mantenido diez años, este esfuerzo cambia la naturaleza de tu situación.",
        Cle.ALERTE_NIVEAU_VIE_TITRE to
            "Nivel de vida cómodo para %1\$s",
        Cle.ALERTE_NIVEAU_VIE_MSG to
            "Tu renta disponible supera en un %1\$s la mediana local. Esa ventaja es justo lo que conviene convertir en patrimonio antes de que se convierta en tren de vida.",
        Cle.COMPARAISON_REVENU_BIEN_SUPERIEUR to
            "Ganas bastante más que la mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_SUPERIEUR to
            "Ganas algo más que la mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_MEDIAN to
            "Te sitúas en torno a la mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_INFERIEUR to
            "Ganas menos que la mediana de %1\$s. ",
        Cle.COMPARAISON_LOYER_CHER to
            "En cambio, tu vivienda cuesta bastante más que la media local: ahí es donde se va tu ventaja.",
        Cle.COMPARAISON_LOYER_BON_MARCHE to
            "Y tu vivienda te cuesta bastante menos que la media local, lo que supone una ventaja estructural considerable.",
        Cle.COMPARAISON_LOYER_ALIGNE to
            "Tu coste de vivienda está alineado con el mercado local.",
        Cle.SITUATION_ETUDIANT to
            "Estudiante",
        Cle.SITUATION_SALARIE to
            "Asalariado",
        Cle.SITUATION_FONCTIONNAIRE to
            "Funcionario público",
        Cle.SITUATION_INDEPENDANT to
            "Autónomo / freelance",
        Cle.SITUATION_ENTREPRENEUR to
            "Empresario",
        Cle.SITUATION_RETRAITE to
            "Jubilado",
        Cle.SITUATION_SANS_EMPLOI to
            "Sin empleo",
        Cle.STABILITE_TRES_STABLE to
            "Muy estable",
        Cle.STABILITE_TRES_STABLE_DETAIL to
            "Muy estable (contrato indefinido, sector público)",
        Cle.STABILITE_STABLE to
            "Estable",
        Cle.STABILITE_STABLE_DETAIL to
            "Estable (contrato indefinido con primas)",
        Cle.STABILITE_VARIABLE to
            "Variable",
        Cle.STABILITE_VARIABLE_DETAIL to
            "Variable (contrato temporal, ETT, comisiones)",
        Cle.STABILITE_TRES_VARIABLE to
            "Muy variable",
        Cle.STABILITE_TRES_VARIABLE_DETAIL to
            "Muy variable (freelance, temporada)",
        Cle.LOGEMENT_LOCATAIRE to
            "Alquiler",
        Cle.LOGEMENT_COLOCATION to
            "Piso compartido",
        Cle.LOGEMENT_PROPRIETAIRE_CREDIT to
            "Propietario con hipoteca",
        Cle.LOGEMENT_PROPRIETAIRE_SANS_CREDIT to
            "Propietario sin hipoteca",
        Cle.LOGEMENT_HEBERGE to
            "Alojado gratuitamente",
        Cle.RISQUE_PRUDENT to
            "Prudente",
        Cle.RISQUE_PRUDENT_DESC to
            "Ante todo, no quiero perder nada",
        Cle.RISQUE_EQUILIBRE to
            "Equilibrado",
        Cle.RISQUE_EQUILIBRE_DESC to
            "Acepto variaciones moderadas",
        Cle.RISQUE_DYNAMIQUE to
            "Dinámico",
        Cle.RISQUE_DYNAMIQUE_DESC to
            "Busco el rendimiento a largo plazo",
        Cle.RISQUE_OFFENSIF to
            "Ofensivo",
        Cle.RISQUE_OFFENSIF_DESC to
            "Soporto fuertes variaciones",
        Cle.PERIODICITE_MENSUELLE to
            "Mensual",
        Cle.PERIODICITE_BIMESTRIELLE to
            "Cada 2 meses",
        Cle.PERIODICITE_TRIMESTRIELLE to
            "Trimestral",
        Cle.PERIODICITE_SEMESTRIELLE to
            "Semestral",
        Cle.PERIODICITE_ANNUELLE to
            "Anual",
        Cle.CATEGORIE_LOGEMENT to
            "Vivienda",
        Cle.CATEGORIE_ENERGIE to
            "Energía y agua",
        Cle.CATEGORIE_ASSURANCE to
            "Seguros",
        Cle.CATEGORIE_SANTE to
            "Salud y seguro médico",
        Cle.CATEGORIE_TRANSPORT to
            "Transporte",
        Cle.CATEGORIE_TELECOM to
            "Teléfono e internet",
        Cle.CATEGORIE_ALIMENTATION to
            "Alimentación",
        Cle.CATEGORIE_IMPOTS to
            "Impuestos y tasas",
        Cle.CATEGORIE_EDUCATION to
            "Educación y guardería",
        Cle.CATEGORIE_CREDIT to
            "Créditos",
        Cle.CATEGORIE_ABONNEMENT to
            "Suscripciones y ocio",
        Cle.CATEGORIE_SPORT to
            "Deporte y bienestar",
        Cle.CATEGORIE_DONS to
            "Donaciones y apoyo familiar",
        Cle.CATEGORIE_AUTRE to
            "Otro",
        Cle.DETTE_IMMOBILIER to
            "Hipoteca",
        Cle.DETTE_CONSOMMATION to
            "Préstamo al consumo",
        Cle.DETTE_AUTO to
            "Préstamo de coche",
        Cle.DETTE_RENOUVELABLE to
            "Crédito revolving",
        Cle.DETTE_ETUDIANT to
            "Préstamo estudiantil",
        Cle.DETTE_DECOUVERT to
            "Descubierto bancario",
        Cle.DETTE_FAMILLE to
            "Deuda familiar o privada",
        Cle.DETTE_AUTRE to
            "Otra deuda",
        Cle.OBJECTIF_FONDS_URGENCE to
            "Fondo de emergencia",
        Cle.OBJECTIF_DETTE to
            "Amortización anticipada",
        Cle.OBJECTIF_IMMOBILIER to
            "Entrada de vivienda",
        Cle.OBJECTIF_PROJET to
            "Proyecto (viaje, equipamiento)",
        Cle.OBJECTIF_RETRAITE to
            "Jubilación",
        Cle.OBJECTIF_AUTRE to
            "Otro",
        Cle.ENVELOPPE_INTOUCHABLE to
            "Intocable",
        Cle.ENVELOPPE_INTOUCHABLE_SOUS to
            "Lo que no puedes dejar de pagar",
        Cle.ENVELOPPE_IMPREVUS to
            "Imprevistos",
        Cle.ENVELOPPE_IMPREVUS_SOUS to
            "El colchón que absorbe los golpes",
        Cle.ENVELOPPE_EPARGNE to
            "Para ahorrar",
        Cle.ENVELOPPE_EPARGNE_SOUS to
            "Seguro, disponible, sin riesgo",
        Cle.ENVELOPPE_INVESTISSEMENT to
            "Para invertir",
        Cle.ENVELOPPE_INVESTISSEMENT_SOUS to
            "Largo plazo, rendimiento, riesgo controlado",
        Cle.ENVELOPPE_LIBRE to
            "Libre para gastar",
        Cle.ENVELOPPE_LIBRE_SOUS to
            "Tu presupuesto de placer, sin culpa",
        Cle.ENVELOPPE_DECOUVERT to
            "Descubierto estructural",
        Cle.ENVELOPPE_DECOUVERT_SOUS to
            "El agujero que hay que tapar primero",
        Cle.PHASE_REDRESSEMENT to
            "Recuperación",
        Cle.PHASE_REDRESSEMENT_DESC to
            "Tus gastos superan tus ingresos. Prioridad absoluta: cerrar la brecha.",
        Cle.PHASE_STABILISATION to
            "Estabilización",
        Cle.PHASE_STABILISATION_DESC to
            "Sin colchón. Un imprevisto se convierte en deuda. Construimos el primer mes de reserva.",
        Cle.PHASE_SECURISATION to
            "Consolidación",
        Cle.PHASE_SECURISATION_DESC to
            "El colchón se llena. Lo llevamos al nivel que te protege de un contratiempo.",
        Cle.PHASE_CONSTRUCTION to
            "Construcción",
        Cle.PHASE_CONSTRUCTION_DESC to
            "Tu seguridad está asegurada. El dinero excedente se pone a trabajar a largo plazo.",
        Cle.PHASE_OPTIMISATION to
            "Optimización",
        Cle.PHASE_OPTIMISATION_DESC to
            "El patrimonio está montado. Ahora se arbitra entre rendimiento, fiscalidad y calidad de vida.",
        Cle.PHASE_LIBERTE to
            "Libertad financiera",
        Cle.PHASE_LIBERTE_DESC to
            "Tu patrimonio cubre de forma duradera tu tren de vida. Trabajar se vuelve una elección.",
        Cle.NIVEAU_CRITIQUE to
            "Crítico",
        Cle.NIVEAU_ALERTE to
            "A vigilar",
        Cle.NIVEAU_CORRECT to
            "Correcto",
        Cle.NIVEAU_EXCELLENT to
            "Excelente",
        Cle.GRAVITE_CRITIQUE to
            "Crítico",
        Cle.GRAVITE_IMPORTANTE to
            "Importante",
        Cle.GRAVITE_VIGILANCE to
            "Atención",
        Cle.GRAVITE_POSITIVE to
            "Buena noticia",
        Cle.INDICATEUR_TAUX_EFFORT_LOGEMENT to
            "Tasa de esfuerzo en vivienda",
        Cle.INDICATEUR_TAUX_ENDETTEMENT to
            "Ratio de endeudamiento",
        Cle.INDICATEUR_POIDS_CHARGES_FIXES to
            "Peso de los gastos fijos",
        Cle.INDICATEUR_TAUX_EPARGNE to
            "Tasa de ahorro",
        Cle.INDICATEUR_AUTONOMIE to
            "Autonomía financiera",
        Cle.INDICATEUR_RESTE_A_VIVRE to
            "Renta disponible por persona",
        Cle.INDICATEUR_RESILIENCE_INFLATION to
            "Resiliencia a la inflación",
        Cle.INDICATEUR_PATRIMOINE_RELATIF to
            "Patrimonio sobre ingresos anuales",
        Cle.CONSEIL_CAT_URGENCE to
            "Atender lo más urgente",
        Cle.CONSEIL_CAT_LOGEMENT to
            "Vivienda",
        Cle.CONSEIL_CAT_DETTE to
            "Deudas",
        Cle.CONSEIL_CAT_CHARGES to
            "Gastos fijos",
        Cle.CONSEIL_CAT_EPARGNE to
            "Ahorro",
        Cle.CONSEIL_CAT_INVESTISSEMENT to
            "Inversión",
        Cle.CONSEIL_CAT_REVENU to
            "Ingresos",
        Cle.CONSEIL_CAT_OPTIMISATION to
            "Optimización",
        Cle.THEME_SYSTEME to
            "Seguir el sistema",
        Cle.THEME_CLAIR to
            "Siempre claro",
        Cle.THEME_SOMBRE to
            "Siempre oscuro",
        Cle.PDF_TITRE to
            "Diagnóstico financiero",
        Cle.PDF_ENTETE to
            "%1\$s · %2\$s · hogar de %3\$d",
        Cle.PDF_SECTION_SYNTHESE to
            "Síntesis",
        Cle.PDF_SECTION_REPARTITION to
            "Reparto mensual recomendado",
        Cle.PDF_SECTION_FONDS to
            "Fondo de emergencia",
        Cle.PDF_SECTION_INDICATEURS to
            "Indicadores",
        Cle.PDF_SECTION_PLAN to
            "Plan de acción",
        Cle.PDF_SCORE to
            "Puntuación de salud financiera",
        Cle.PDF_SCORE_VALEUR to
            "%1\$d / 100 — %2\$s",
        Cle.PDF_PHASE to
            "Fase",
        Cle.PDF_PHASE_VALEUR to
            "%1\$d/6 — %2\$s",
        Cle.PDF_MARGE to
            "Margen de maniobra",
        Cle.PDF_RESERVE_ACTUELLE to
            "Reserva actual",
        Cle.PDF_CIBLE to
            "Objetivo",
        Cle.PDF_CIBLE_VALEUR to
            "%1\$s (%2\$s)",
        Cle.PDF_AUTONOMIE to
            "Autonomía constatada",
        Cle.PDF_CIBLE_ATTEINTE to
            "Objetivo alcanzado en",
        Cle.PDF_ENVELOPPE_LIGNE to
            "%1\$s (%2\$s)",
        Cle.PDF_INDICATEUR_LIGNE to
            "%1\$s — %2\$s",
        Cle.PDF_CONSEIL_TITRE to
            "%1\$d. %2\$s",
        Cle.PDF_CONSEIL_ACTION to
            "Por hacer: %1\$s",
        Cle.PDF_CONSEIL_GAIN to
            "Ganancia estimada: %1\$s al mes (%2\$s al año)",
        Cle.PDF_MENTIONS to
            "Documento generado por MonBudget a partir de la información que has introducido y del referencial de coste de vida incorporado para %1\$s. Es una ayuda a la decisión, no un asesoramiento de inversión.",
        Cle.PARTAGE_SUJET to
            "Mi diagnóstico financiero",
        Cle.PARTAGE_CHOISIR to
            "Compartir el informe",
        Cle.NAV_BORD to
            "Panel",
        Cle.NAV_ANALYSE to
            "Análisis",
        Cle.NAV_BUDGET to
            "Gastos",
        Cle.NAV_PROJETER to
            "Proyectar",
        Cle.NAV_PLAN to
            "Plan",
        Cle.ACTION_REDUIRE to
            "Contraer",
        Cle.ACTION_DEVELOPPER to
            "Expandir",
        Cle.ACTION_DIMINUER to
            "Disminuir",
        Cle.ACTION_AUGMENTER to
            "Aumentar",
        Cle.CHAMP_OBLIGATOIRE to
            "%1\$s *",
        Cle.MEDIANE_LOCALE to
            "Mediana local: %1\$s",
        Cle.BORD_SALUT to
            "Hola %1\$s",
        Cle.BORD_SANS_PRENOM to
            "Tu situación",
        Cle.BORD_LIEU_INFLATION to
            "%1\$s · inflación %2\$s",
        Cle.BORD_PHASE_PUCE to
            "Fase %1\$d/6 · %2\$s",
        Cle.BORD_REGLAGES to
            "Ajustes",
        Cle.BORD_REVENU_ENTETE to
            "Ingresos de referencia · %1\$s",
        Cle.BORD_IL_TE_MANQUE to
            "TE FALTAN",
        Cle.BORD_TU_PEUX_DEPENSER to
            "PUEDES GASTAR",
        Cle.BORD_PAR_JOUR to
            "es decir %1\$s al día",
        Cle.BORD_PART_REVENU to
            "%1\$s de los ingresos",
        Cle.BORD_ENVELOPPES_TITRE to
            "Tus cinco sobres",
        Cle.BORD_ENVELOPPES_SOUS to
            "Despliega un sobre para entender cómo se ha calculado su importe.",
        Cle.BORD_NOTE_REFERENTIEL to
            "Las referencias de coste de vida provienen del referencial incorporado para %1\$s. Puedes modificarlas en los ajustes.",
        Cle.FONDS_TITRE to
            "Fondo de emergencia",
        Cle.FONDS_SOUS_TITRE to
            "Lo que te separa del crédito al consumo el día en que todo se complica.",
        Cle.FONDS_COUVERTS_SUR to
            "cubiertos de %1\$s previstos",
        Cle.FONDS_RESERVE_ACTUELLE to
            "Reserva actual",
        Cle.FONDS_CIBLE_SITUATION to
            "Objetivo para tu situación",
        Cle.FONDS_EFFORT_ALLOUE to
            "Esfuerzo mensual asignado",
        Cle.FONDS_OBJECTIF_DANS to
            "Objetivo alcanzado en %1\$s",
        Cle.FONDS_OBJECTIF_MSG to
            "A este ritmo, tu reserva alcanzará %1\$s sin que tengas que pensarlo.",
        Cle.ALERTE_ENJEU to
            "En juego: %1\$s al mes",
        Cle.BORD_PROCHAINE_ACTION to
            "Tu próxima acción",
        Cle.BORD_PLAN_PESE to
            "Tu plan completo vale %1\$s al mes.",
        Cle.BORD_LEVIER_RENTABLE to
            "La palanca más rentable para ti hoy.",
        Cle.BORD_GAIN_PUCE to
            "+ %1\$s al mes",
        Cle.BORD_VOIR_PLAN to
            "Ver el plan completo",
        Cle.ANALYSE_SANTE to
            "Salud financiera",
        Cle.ANALYSE_SUR_100 to
            "sobre 100",
        Cle.ANALYSE_PHASE_PUCE to
            "Fase %1\$d/6",
        Cle.ANALYSE_PILIERS_TITRE to
            "Perfil en seis pilares",
        Cle.ANALYSE_PILIERS_SOUS to
            "La forma importa más que la superficie: un hueco marcado es un punto de ruptura.",
        Cle.ANALYSE_SCORE_SUR_100 to
            "%1\$d/100",
        Cle.ANALYSE_INDICATEURS_TITRE to
            "Indicadores detallados",
        Cle.ANALYSE_INDICATEURS_SOUS to
            "La marca vertical señala el umbral a partir del cual la situación cambia de naturaleza.",
        Cle.ANALYSE_CIBLE to
            "objetivo %1\$s",
        Cle.ANALYSE_REPERE_TITRE to
            "Lo que MonBudget ha detectado",
        Cle.ANALYSE_REPERE_SOUS_UN to
            "%1\$d señal detectada en tu situación.",
        Cle.ANALYSE_REPERE_SOUS to
            "%1\$d señales detectadas en tu situación.",
        Cle.ANALYSE_FACE_A to
            "Frente a %1\$s",
        Cle.ANALYSE_FACE_A_SOUS to
            "Todo se expresa por unidad de consumo, para comparar lo comparable.",
        Cle.ANALYSE_TON_REVENU to
            "Tus ingresos",
        Cle.ANALYSE_TON_LOGEMENT to
            "Tu vivienda",
        Cle.ANALYSE_TON_RESTE to
            "Tu renta disponible",
        Cle.ANALYSE_POSITION_REVENU to
            "Posición en ingresos",
        Cle.ANALYSE_POSITION_LOGEMENT to
            "Posición en vivienda",
        Cle.ANALYSE_POSITION_RESTE to
            "Posición en renta disponible",
        Cle.ANALYSE_FOIS_MEDIANE to
            "%1\$s × la mediana",
        Cle.PLAN_TITRE to
            "Tu plan de acción",
        Cle.PLAN_SOUS_TITRE_UN to
            "%1\$d palanca identificada en tu situación.",
        Cle.PLAN_SOUS_TITRE to
            "%1\$d palancas identificadas en tu situación, ordenadas por prioridad.",
        Cle.PLAN_GAIN_ANNUEL to
            "al mes, es decir %1\$s al año si aplicas todo el plan.",
        Cle.PLAN_SCORE_ACTUEL to
            "Puntuación actual",
        Cle.PLAN_SCORE_VALEUR to
            "%1\$d / 100",
        Cle.PLAN_PHASE to
            "Fase",
        Cle.PLAN_VIDE_TITRE to
            "Nada que corregir por ahora",
        Cle.PLAN_VIDE_MSG to
            "Tu situación no muestra ninguna palanca significativa. Sigue registrándola cada mes para vigilar la trayectoria.",
        Cle.PLAN_A_FAIRE to
            "POR HACER",
        Cle.PLAN_GAIN_ESTIME to
            "Ganancia estimada",
        Cle.PLAN_PAR_MOIS to
            "%1\$s / mes",
        Cle.PLAN_PAR_AN to
            "%1\$s / año",
        Cle.PLAN_EXPORTER_PDF to
            "Exportar el diagnóstico en PDF",
        Cle.PLAN_MENTION to
            "MonBudget es una ayuda a la decisión basada en la información que introduces. No es un asesoramiento de inversión personalizado.",
        Cle.PROJ_SERIE_PATRIMOINE to
            "Patrimonio neto",
        Cle.PROJ_SERIE_EPARGNE to
            "Ahorro líquido",
        Cle.PROJ_TITRE to
            "A dónde lleva tu trayectoria",
        Cle.PROJ_SOUS_TITRE to
            "Proyección a %1\$s, inflación del %2\$s e ingresos indexados parcialmente.",
        Cle.PROJ_PATRIMOINE_AUJOURDHUI to
            "Patrimonio neto hoy",
        Cle.PROJ_PATRIMOINE_DANS to
            "Patrimonio neto en %1\$s",
        Cle.PROJ_COUT_INFLATION to
            "Coste acumulado de la inflación",
        Cle.PROJ_SORTIE_DETTE to
            "Última deuda saldada en",
        Cle.PROJ_BASCULE_TITRE to
            "Punto de inflexión en %1\$s",
        Cle.PROJ_BASCULE_MSG to
            "Si nada cambia, la indexación de tus gastos superará el crecimiento de tus ingresos en el mes %1\$d. Ese es el plazo que tienes para actuar sin presión.",
        Cle.PROJ_HYPOTHESES_TITRE to
            "Hipótesis utilizadas",
        Cle.PROJ_HYPOTHESES_SOUS to
            "Una proyección vale lo que valen sus hipótesis. Esto es todo lo que la sustenta.",
        Cle.PROJ_INFLATION_ANNUELLE to
            "Inflación anual",
        Cle.PROJ_RENDEMENT_EPARGNE to
            "Rendimiento del ahorro líquido",
        Cle.PROJ_RENDEMENT_PLACEMENTS to
            "Rendimiento de las inversiones",
        Cle.PROJ_PROGRESSION_REVENUS to
            "Crecimiento de los ingresos",
        Cle.PROJ_EFFET_CARRIERE to
            "%1\$s + efecto de carrera",
        Cle.PROJ_NOTE_INDEXATION to
            "Se supone que los ingresos siguen el 70 % de la inflación: la indexación total es rara y suponer lo contrario daría una proyección demasiado favorable.",
        Cle.PROJ_AXE_AUJOURDHUI to
            "hoy",
        Cle.PROJ_AXE_UN_AN to
            "+1 año",
        Cle.PROJ_AXE_ANS to
            "+%1\$d años",
        Cle.SIM_TITRE to
            "¿Y si…?",
        Cle.SIM_SOUS_TITRE to
            "Cambia una hipótesis: todo se recalcula al instante, sin modificar tus datos.",
        Cle.SIM_REINITIALISER to
            "Restablecer",
        Cle.SIM_REVENU to
            "Mis ingresos varían un",
        Cle.SIM_REVENU_AIDE to
            "Un aumento, un cambio de puesto, pasar a tiempo parcial.",
        Cle.SIM_LOGEMENT to
            "Mi vivienda varía un",
        Cle.SIM_LOGEMENT_AIDE to
            "Mudanza, piso compartido, renegociación del préstamo.",
        Cle.SIM_CHARGES to
            "Mis gastos varían un",
        Cle.SIM_CHARGES_AIDE to
            "Cancelaciones, comparar ofertas, una nueva suscripción.",
        Cle.SIM_INFLATION to
            "Inflación simulada",
        Cle.SIM_INFLATION_AIDE to
            "Actualmente %1\$s donde vives. Prueba un choque de precios para medir tu resistencia real.",
        Cle.SIM_PERTE_REVENU to
            "Pierdo mi ingreso principal",
        Cle.SIM_PERTE_REVENU_AIDE to
            "La prueba de resistencia más útil: ¿cuánto aguantas?",
        Cle.SIM_ECART_TITRE to
            "Lo que cambia",
        Cle.SIM_ECART_SOUS to
            "Situación actual comparada con tu hipótesis.",
        Cle.SIM_MARGE to
            "Margen de maniobra",
        Cle.SIM_LIBRE to
            "Libre para gastar",
        Cle.SIM_MIS_DE_COTE to
            "Apartado cada mes",
        Cle.SIM_TOUT_VERS_URGENCE to
            "Todo va actualmente a reconstituir tu fondo de emergencia.",
        Cle.SIM_SCORE_SANTE to
            "Puntuación de salud",
        Cle.SIM_CHANGEMENT_PHASE to
            "Pasas a la fase «%1\$s»",
        Cle.SIM_ECART_DETAIL to
            "%1\$s al mes, es decir %2\$s al año",
        Cle.HISTO_SERIE_MARGE to
            "Margen real registrado",
        Cle.HISTO_TITRE to
            "Tu trayectoria real",
        Cle.HISTO_SOUS_TITRE to
            "%1\$d meses registrados. Es el único gráfico que no supone nada.",
        Cle.HISTO_SCORE_MOIS to
            "Puntuación %1\$s",
        Cle.BUDGET_ONGLET_CHARGES to
            "Gastos",
        Cle.BUDGET_ONGLET_DETTES to
            "Deudas",
        Cle.BUDGET_ONGLET_OBJECTIFS to
            "Objetivos",
        Cle.CHARGES_TITRE to
            "Gastos recurrentes",
        Cle.CHARGES_SOUS_TITRE to
            "El alquiler y los gastos de vivienda se introducen en tu perfil: no los repitas aquí.",
        Cle.CHARGES_ESSENTIELLES to
            "Esenciales",
        Cle.CHARGES_CONFORT to
            "Confort",
        Cle.CHARGES_CONFORT_LOISIRS to
            "Confort y ocio",
        Cle.CHARGES_TOTAL to
            "Total mensualizado",
        Cle.CHARGES_AJOUTER to
            "Añadir un gasto",
        Cle.CHARGES_VIDE_TITRE to
            "Ningún gasto registrado",
        Cle.CHARGES_VIDE_MSG to
            "Sin tus gastos recurrentes, el análisis sobrestima lo que puedes gastar. Empieza por los tres más pesados.",
        Cle.CHARGE_LIGNE_META to
            "%1\$s · %2\$s",
        Cle.CHARGE_LIGNE_PERIODIQUE to
            "%1\$s / %2\$s",
        Cle.CHARGE_NOUVELLE to
            "Nuevo gasto",
        Cle.CHARGE_MODIFIER to
            "Modificar el gasto",
        Cle.CHAMP_INTITULE to
            "Denominación",
        Cle.CHAMP_MONTANT to
            "Importe",
        Cle.CHAMP_CATEGORIE to
            "Categoría",
        Cle.CHAMP_PERIODICITE to
            "Periodicidad",
        Cle.CHARGE_INCOMPRESSIBLE to
            "Gasto incompresible",
        Cle.CHARGE_INCOMPRESSIBLE_AIDE to
            "Un gasto incompresible entra en tu mínimo vital. Si no, se financia con tu sobre libre.",
        Cle.DETTES_TITRE to
            "Deudas en curso",
        Cle.DETTES_SOUS_TITRE to
            "El tipo importa más que el importe: es él quien decide el orden de amortización.",
        Cle.DETTES_CAPITAL_TOTAL to
            "Capital pendiente",
        Cle.DETTES_MENSUALITES to
            "Cuotas totales",
        Cle.DETTES_INTERETS_MOIS to
            "De los cuales intereses este mes",
        Cle.DETTES_INTERETS_AN to
            "En doce meses, los intereses representan %1\$s que no amortizan nada.",
        Cle.DETTES_AJOUTER to
            "Añadir una deuda",
        Cle.DETTES_VIDE_TITRE to
            "Ninguna deuda registrada",
        Cle.DETTES_VIDE_MSG to
            "Mejor así. Si tienes un crédito, un descubierto o un préstamo familiar, añádelo: el análisis lo usa para dimensionar tu fondo de emergencia.",
        Cle.DETTE_CAPITAL_RESTANT to
            "Capital pendiente",
        Cle.DETTE_MENSUALITE to
            "Cuota",
        Cle.DETTE_DONT_INTERETS to
            "De los cuales intereses",
        Cle.DETTE_PART_CAPITAL to
            "La parte de tu cuota que amortiza realmente capital.",
        Cle.DETTE_NOUVELLE to
            "Nueva deuda",
        Cle.DETTE_MODIFIER to
            "Modificar la deuda",
        Cle.CHAMP_TYPE to
            "Tipo",
        Cle.CHAMP_TAUX_ANNUEL to
            "Tipo anual",
        Cle.CHAMP_TAUX_AIDE to
            "TAE. En caso de duda: alrededor del 20 % para un revolving, 5 % para un préstamo personal.",
        Cle.OBJECTIFS_TITRE to
            "Tus objetivos",
        Cle.OBJECTIFS_SOUS_TITRE to
            "Un importe, una fecha, un nombre: eso es lo que hace durar un esfuerzo de ahorro.",
        Cle.OBJECTIFS_CAPACITE to
            "Capacidad de ahorro mensual",
        Cle.OBJECTIFS_RESTE_FINANCER to
            "Queda por financiar en total",
        Cle.OBJECTIFS_AJOUTER to
            "Añadir un objetivo",
        Cle.OBJECTIFS_VIDE_TITRE to
            "Ningún objetivo definido",
        Cle.OBJECTIFS_VIDE_MSG to
            "Ahorrar sin destino no se sostiene: el primer arbitraje difícil se lo lleva todo.",
        Cle.OBJECTIF_AVANCEMENT to
            "Avance",
        Cle.OBJECTIF_SUR to
            "%1\$s de %2\$s",
        Cle.OBJECTIF_ATTEINT_DANS to
            "Al ritmo de tu ahorro actual, alcanzado en %1\$s si lo dedicas todo.",
        Cle.OBJECTIF_NOUVEAU to
            "Nuevo objetivo",
        Cle.OBJECTIF_MODIFIER to
            "Modificar el objetivo",
        Cle.CHAMP_MONTANT_VISE to
            "Importe objetivo",
        Cle.CHAMP_DEJA_REUNI to
            "Ya reunido",
        Cle.ACTION_ENREGISTRER to
            "Guardar",
        Cle.ACTION_SUPPRIMER to
            "Eliminar",
        Cle.ACTION_ANNULER to
            "Cancelar",
        Cle.ACTION_RETOUR to
            "Volver",
        Cle.POURCENT_ENTIER to
            "%1\$d %%",
        Cle.REGLAGES_TITRE to
            "Ajustes",
        Cle.REGLAGES_IDENTITE to
            "Identidad y hogar",
        Cle.CHAMP_PRENOM to
            "Nombre",
        Cle.CHAMP_AGE to
            "Edad",
        Cle.CHAMP_ADULTES to
            "Adultos",
        Cle.CHAMP_ENFANTS to
            "Hijos",
        Cle.CHAMP_SITUATION to
            "Situación",
        Cle.REGLAGES_VILLE_TITRE to
            "Ciudad de referencia",
        Cle.REGLAGES_VILLE_SOUS to
            "Actualmente %1\$s, inflación %2\$s.",
        Cle.REGLAGES_CHANGER_VILLE to
            "Cambiar de ciudad",
        Cle.REGLAGES_REVENUS to
            "Ingresos",
        Cle.CHAMP_REVENU_NET to
            "Ingreso neto regular",
        Cle.CHAMP_REVENUS_COMPLEMENTAIRES to
            "Ingresos complementarios",
        Cle.CHAMP_REVENUS_VARIABLES to
            "Ingresos variables",
        Cle.CHAMP_STABILITE to
            "Estabilidad",
        Cle.REGLAGES_LOGEMENT to
            "Vivienda",
        Cle.CHAMP_LOYER to
            "Alquiler o cuota",
        Cle.REGLAGES_PATRIMOINE to
            "Ahorro y patrimonio",
        Cle.CHAMP_EPARGNE_DISPONIBLE to
            "Ahorro disponible",
        Cle.CHAMP_PATRIMOINE_INVESTI to
            "Patrimonio invertido",
        Cle.CHAMP_PROFIL_RISQUE to
            "Perfil de riesgo",
        Cle.REGLAGES_RISQUE_DETAIL to
            "%1\$s. Rendimiento aplicado: %2\$s.",
        Cle.CHAMP_AGE_RETRAITE to
            "Edad de fin de actividad",
        Cle.REGLAGES_INFLATION_TITRE to
            "Inflación personalizada",
        Cle.REGLAGES_INFLATION_SOUS to
            "Déjalo vacío para usar el referencial local (%1\$s).",
        Cle.REGLAGES_INFLATION_AIDE to
            "Útil si tu cesta de consumo evoluciona de forma distinta a la media.",
        Cle.REGLAGES_APPARENCE to
            "Apariencia",
        Cle.REGLAGES_ENREGISTRER to
            "Guardar mis cambios",
        Cle.REGLAGES_ENREGISTRE to
            "Cambios guardados, tu análisis se ha recalculado.",
        Cle.REGLAGES_SUIVI_TITRE to
            "Seguimiento mensual",
        Cle.REGLAGES_SUIVI_SOUS to
            "Se guarda solo cada vez que abres la aplicación: tu curva real se construye mes a mes.",
        Cle.REGLAGES_SUIVI_BOUTON to
            "Actualizar este mes ahora",
        Cle.REGLAGES_RESET_TITRE to
            "Empezar de cero",
        Cle.REGLAGES_RESET_SOUS to
            "Borra el perfil, los gastos, las deudas, los objetivos, el día a día y el historial.",
        Cle.REGLAGES_RESET_BOUTON to
            "Restablecer todo",
        Cle.REGLAGES_RESET_CONFIRM_TITRE to
            "¿Borrar todo?",
        Cle.REGLAGES_RESET_CONFIRM_MSG to
            "Tu perfil, tus gastos, tus deudas, tus objetivos, tu día a día y tu historial se eliminarán definitivamente. Esta acción es irreversible.",
        Cle.REGLAGES_RESET_CONFIRM_BOUTON to
            "Eliminar definitivamente",
        Cle.REGLAGES_VERSION to
            "Versión",
        Cle.REGLAGES_DONNEES to
            "Datos",
        Cle.REGLAGES_DONNEES_VALEUR to
            "Almacenados únicamente en este dispositivo",
        Cle.REGLAGES_HORS_CONNEXION to
            "MonBudget funciona íntegramente sin conexión. Ningún dato financiero sale de tu teléfono.",
        Cle.ONB_ETAPE_SUR to
            "Paso %1\$d de %2\$d",
        Cle.ONB_COMMENCER to
            "Empezar",
        Cle.ONB_CONTINUER to
            "Continuar",
        Cle.ONB_LANCER to
            "Lanzar mi análisis",
        Cle.ONB_REVENU_REQUIS to
            "Introduce al menos tu ingreso neto mensual para continuar.",
        Cle.ONB_BIENVENUE_TITRE to
            "Tu dinero merece algo mejor que una hoja de cálculo",
        Cle.ONB_BIENVENUE_TEXTE to
            "MonBudget calcula lo que realmente puedes gastar, lo que no debes tocar, lo que hay que ahorrar y lo que hay que invertir, teniendo en cuenta tu ciudad, la inflación que se le aplica y la composición de tu hogar.",
        Cle.ONB_BIENVENUE_LISTE to
            "En ocho preguntas obtendrás:",
        Cle.ONB_PROMESSE_1 to
            "La cantidad exacta que puedes gastar este mes, sin culpa",
        Cle.ONB_PROMESSE_2 to
            "El colchón de seguridad que tu situación necesita, cuantificado",
        Cle.ONB_PROMESSE_3 to
            "Tu posición real frente al nivel de vida de tu ciudad",
        Cle.ONB_PROMESSE_4 to
            "Un plan de acción ordenado por ganancia mensual",
        Cle.ONB_PRENOM to
            "Tu nombre (opcional)",
        Cle.ONB_VILLE_TITRE to
            "¿Dónde vives?",
        Cle.ONB_VILLE_TEXTE to
            "El coste de la vida, los alquileres y la inflación no tienen nada en común entre dos ciudades. Eso permite compararte con la referencia correcta y no con una media nacional que no se te parece.",
        Cle.ONB_VILLE_RECHERCHE to
            "Buscar una ciudad o un país",
        Cle.ONB_VILLE_META to
            "%1\$s · índice %2\$d",
        Cle.ONB_VILLE_REPERES to
            "Referencias para %1\$s",
        Cle.ONB_VILLE_LOYER_MEDIAN to
            "Alquiler mediano (1 persona)",
        Cle.ONB_VILLE_PANIER to
            "Cesta vital mensual",
        Cle.ONB_VILLE_REVENU_MEDIAN to
            "Ingreso neto mediano",
        Cle.ONB_VILLE_INFLATION to
            "Inflación anual",
        Cle.ONB_VILLE_ESTIMATION to
            "Estimación a partir de estadísticas nacionales. Tus cifras reales tendrán prioridad.",
        Cle.ONB_FOYER_TITRE to
            "¿Quién vive de este presupuesto?",
        Cle.ONB_FOYER_TEXTE to
            "Un hogar de cuatro personas no gasta cuatro veces lo que gasta una sola. MonBudget aplica la escala de unidades de consumo para dimensionar tu mínimo vital con precisión.",
        Cle.ONB_TON_AGE to
            "Tu edad",
        Cle.ONB_ADULTES to
            "Adultos en el hogar",
        Cle.ONB_ENFANTS to
            "Hijos a cargo",
        Cle.ONB_SITUATION_PRO to
            "Tu situación profesional",
        Cle.ONB_UC_TITRE to
            "Unidades de consumo",
        Cle.ONB_UC_VALEUR to
            "%1\$s UC",
        Cle.ONB_UC_EXPLICATION to
            "El primer adulto cuenta como 1, cada adulto adicional como 0,5 y cada hijo como 0,3.",
        Cle.ONB_REVENUS_TITRE to
            "Lo que entra cada mes",
        Cle.ONB_REVENUS_TEXTE to
            "Separamos lo garantizado de lo que no lo está. Un presupuesto construido sobre primas inciertas se derrumba al primer trimestre flojo.",
        Cle.ONB_REVENU_NET_AIDE to
            "Salario, pensión: lo que llega todos los meses.",
        Cle.ONB_REVENU_COMPL_AIDE to
            "Prestaciones, pensión alimenticia, alquiler percibido.",
        Cle.ONB_REVENU_VARIABLE to
            "Ingresos variables (media)",
        Cle.ONB_REVENU_VARIABLE_AIDE to
            "Primas, encargos, comisiones: media mensualizada.",
        Cle.ONB_STABILITE_QUESTION to
            "¿Qué estabilidad tienen tus ingresos?",
        Cle.ONB_STABILITE_DETAIL to
            "Solo se retendrá el %1\$s de tus ingresos variables en el análisis, y tu fondo de emergencia apuntará a %2\$s de gastos.",
        Cle.ONB_LOGEMENT_TITRE to
            "Tu vivienda",
        Cle.ONB_LOGEMENT_TEXTE to
            "Es casi siempre la partida que decide todo lo demás. Por encima del 33 % de los ingresos, ningún ajuste en otras líneas logra compensar.",
        Cle.ONB_TA_SITUATION to
            "Tu situación",
        Cle.ONB_LOYER to
            "Alquiler o cuota del préstamo",
        Cle.ONB_CHARGES_LOGEMENT_AIDE to
            "Agua, energía, comunidad, impuesto sobre bienes inmuebles prorrateado. No los repitas en tus gastos detallados.",
        Cle.ONB_EPARGNE_TITRE to
            "Lo que ya tienes",
        Cle.ONB_EPARGNE_TEXTE to
            "Tu ahorro existente determina si primero debes protegerte o si ya puedes poner tu dinero a trabajar. Eso decide toda la estrategia.",
        Cle.ONB_EPARGNE_AIDE to
            "Lo que puedes movilizar en 48 h: cuentas, libretas.",
        Cle.ONB_PATRIMOINE_INVESTI to
            "Patrimonio ya invertido",
        Cle.ONB_PATRIMOINE_AIDE to
            "Inversiones a largo plazo: acciones, fondos, seguro de vida, inmuebles en alquiler neto.",
        Cle.ONB_RISQUE_TITRE to
            "Tu relación con el riesgo",
        Cle.ONB_RISQUE_TEXTE to
            "No se trata de valentía sino de horizonte. Cuanto más lejana sea la fecha en que necesitarás ese dinero, más indiferentes se vuelven las variaciones a corto plazo.",
        Cle.ONB_RISQUE_QUESTION to
            "Cuando piensas en tus inversiones",
        Cle.ONB_RISQUE_DETAIL to
            "%1\$s. Rendimiento anual aplicado a la proyección: %2\$s.",
        Cle.ONB_AGE_RETRAITE to
            "Edad prevista de fin de actividad",
        Cle.ONB_HORIZON_TITRE to
            "Horizonte de inversión",
        Cle.ONB_HORIZON_CONFORTABLE to
            "Horizonte cómodo: puedes aceptar variaciones del mercado sin verte nunca obligado a vender en el mal momento.",
        Cle.ONB_HORIZON_COURT to
            "Horizonte corto: la exposición al riesgo se reducirá deliberadamente en la asignación propuesta.",
        Cle.ONB_RECAP_TITRE to
            "Todo listo",
        Cle.ONB_RECAP_TEXTE to
            "Esto es lo que MonBudget ha retenido. Podrás ajustarlo todo en cualquier momento desde la pestaña Presupuesto.",
        Cle.ONB_RECAP_VILLE to
            "Ciudad de referencia",
        Cle.ONB_RECAP_FOYER to
            "Hogar",
        Cle.ONB_RECAP_FOYER_VALEUR to
            "%1\$d %2\$s · %3\$s UC",
        Cle.ONB_PERSONNE to
            "persona",
        Cle.ONB_PERSONNES to
            "personas",
        Cle.ONB_RECAP_INFLATION to
            "Inflación aplicada",
        Cle.ONB_PREREMPLIR_TITRE to
            "Rellenar mis gastos",
        Cle.ONB_PREREMPLIR_TEXTE to
            "MonBudget propone importes calibrados según %1\$s y el tamaño de tu hogar. Corregir una cifra es mucho más rápido que inventarla.",
        Cle.CONS_DEFICIT_TITRE to
            "Cerrar una brecha de %1\$s al mes",
        Cle.CONS_DEFICIT_EXPL to
            "Mientras tus gastos superen tus ingresos, ningún método de presupuesto puede funcionar. Solo tres palancas actúan a esa escala: la vivienda, las cuotas de crédito y los ingresos.",
        Cle.CONS_DEFICIT_ACTION to
            "Esta semana, pon cifras a lo que aportaría alargar el plazo de tus créditos, compartir piso o mudarte, y pedir una subida. Quédate con la combinación que cubra los %1\$s.",
        Cle.CONS_REVOLVING_TITRE to
            "Extinguir «%1\$s» como prioridad absoluta",
        Cle.CONS_REVOLVING_EXPL to
            "Al %1\$s, esta deuda te cuesta %2\$s al mes de intereses puros. Sobre el capital pendiente de %3\$s, son %4\$s al año que no amortizan nada.",
        Cle.CONS_REVOLVING_ACTION to
            "Solicita refinanciar esta línea con un préstamo personal clásico: el tipo es estructuralmente tres o cuatro veces más bajo.",
        Cle.CONS_PREMIER_MOIS_TITRE to
            "Constituir un primer mes de reserva",
        Cle.CONS_PREMIER_MOIS_EXPL to
            "Pasar de cero a un mes de gastos es la ganancia de seguridad más rentable de todo tu recorrido financiero: elimina el recurso automático al crédito al primer imprevisto.",
        Cle.CONS_PREMIER_MOIS_ACTION to
            "Abre una libreta dedicada y programa una transferencia automática de %1\$s al día siguiente de tu nómina. Objetivo: %2\$s.",
        Cle.CONS_DETTE_CHERE_TITRE to
            "Amortizar «%1\$s» anticipadamente",
        Cle.CONS_DETTE_CHERE_EXPL to
            "Amortizar una deuda al %1\$s equivale a una inversión garantizada al mismo tipo, libre de impuestos y sin riesgo. Tu cartera invertida apunta al %2\$s, con riesgo.",
        Cle.CONS_DETTE_CHERE_ACTION to
            "Redirige el sobre de inversión hacia la amortización anticipada mientras el tipo de esta deuda supere tu rendimiento esperado.",
        Cle.CONS_LOGEMENT_TITRE to
            "Bajar la vivienda por debajo del 33 % de tus ingresos",
        Cle.CONS_LOGEMENT_EXPL to
            "Tu vivienda pesa un %1\$s. El exceso de %2\$s al mes representa %3\$s al año enteramente consumidos, sin contrapartida patrimonial.",
        Cle.CONS_LOGEMENT_ACTION_PROPRIETAIRE to
            "Pide presupuesto para refinanciar o alargar el plazo: en una hipoteca, unos años más liberan liquidez de inmediato.",
        Cle.CONS_LOGEMENT_ACTION_LOCATAIRE to
            "Compara el mercado local: en %1\$s, el alquiler mediano por unidad de consumo es de %2\$s.",
        Cle.CONS_ABONNEMENTS_TITRE to
            "Auditar tus suscripciones",
        Cle.CONS_ABONNEMENTS_EXPL to
            "Tus compromisos no esenciales suponen %1\$s al mes. Una auditoría suele eliminar un tercio sin sensación de pérdida, porque una parte ya no se usa realmente.",
        Cle.CONS_ABONNEMENTS_ACTION to
            "Enumera cada suscripción y anota la fecha de tu último uso. Cancela todo lo que supere los dos meses: unos %1\$s al mes recuperados.",
        Cle.CONS_CONCURRENCE_TITRE to
            "Volver a licitar tus contratos",
        Cle.CONS_CONCURRENCE_EXPL to
            "Seguros, energía y telecomunicaciones suponen %1\$s al mes en tu caso. Son contratos poco diferenciados, donde la fidelidad se trata sistemáticamente peor que una nueva alta.",
        Cle.CONS_CONCURRENCE_ACTION_UN to
            "Pide tres presupuestos para este contrato. Ganancia media observada: %1\$s al mes, sin cambiar el nivel de servicio.",
        Cle.CONS_CONCURRENCE_ACTION to
            "Pide tres presupuestos para cada uno de estos %1\$d contratos. Ganancia media observada: %2\$s al mes, sin cambiar el nivel de servicio.",
        Cle.CONS_PROVISION_TITRE to
            "Provisionar tus gastos no mensuales",
        Cle.CONS_PROVISION_EXPL to
            "%1\$s al mes corresponden a vencimientos anuales o trimestrales. Sin provisionar, generan meses catastróficos que dan la impresión de un presupuesto fuera de control.",
        Cle.CONS_PROVISION_ACTION to
            "Abre una cuenta de provisión y transfiere %1\$s cada mes. Los grandes vencimientos se vuelven irrelevantes.",
        Cle.CONS_AUTOMATISER_TITRE to
            "Automatizar el ahorro el día de la nómina",
        Cle.CONS_AUTOMATISER_EXPL to
            "Te faltan %1\$s al mes para alcanzar tu tasa de ahorro objetivo. El ahorro a fin de mes casi siempre fracasa: lo que queda después de vivir es estructuralmente nulo.",
        Cle.CONS_AUTOMATISER_ACTION to
            "Programa una transferencia automática el día de tu nómina. Vivirás con lo que quede y a los dos meses no lo notarás.",
        Cle.CONS_LIQUIDITE_TITRE to
            "Poner a trabajar %1\$s que duermen",
        Cle.CONS_LIQUIDITE_EXPL to
            "Tu ahorro líquido supera con creces tu necesidad de seguridad. Colocado al %1\$s cuando tu perfil apunta al %2\$s, esa suma te cuesta %3\$s al mes de lucro cesante.",
        Cle.CONS_LIQUIDITE_ACTION to
            "Transfiere el excedente progresivamente a tu sobre de inversión, en aportaciones escalonadas para suavizar el punto de entrada.",
        Cle.CONS_PREMIER_INVEST_TITRE to
            "Abrir tu primer sobre de inversión",
        Cle.CONS_PREMIER_INVEST_EXPL to
            "Tu seguridad está asegurada y te quedan %1\$s de horizonte. Es la duración la que da el rendimiento, no el momento: cada año de espera es un año de capitalización perdido para siempre.",
        Cle.CONS_PREMIER_INVEST_ACTION to
            "Empieza con una aportación programada de %1\$s al mes en un producto diversificado de bajas comisiones.",
        Cle.CONS_REVALORISATION_TITRE to
            "Pedir una subida de al menos %1\$s",
        Cle.CONS_REVALORISATION_EXPL to
            "En %1\$s, la inflación encarece tu mínimo vital en %2\$s en doce meses. Un ingreso que no se revaloriza es un ingreso que baja.",
        Cle.CONS_REVALORISATION_ACTION to
            "Prepara tu solicitud con la cifra exacta: no pides un aumento, pides mantener tu remuneración real.",
        Cle.CONS_BASCULE_TITRE to
            "Tu presupuesto se inclina en %1\$s",
        Cle.CONS_BASCULE_EXPL to
            "Prolongando la tendencia actual — inflación del %1\$s, ingresos creciendo un %2\$s — tu margen se vuelve negativo en el mes %3\$d. Tienes pues %4\$s para actuar sin presión.",
        Cle.CONS_BASCULE_ACTION to
            "Aborda ya la partida más pesada de tu mínimo vital en vez de esperar a verte obligado.",
        Cle.CONS_RETRAITE_TITRE to
            "Acelerar la preparación de tu jubilación",
        Cle.CONS_RETRAITE_EXPL to
            "Te quedan %1\$s de capitalización. A tu edad, la ventana en que el tiempo hace el grueso del trabajo se cierra: el esfuerzo mensual pasa a ser el factor dominante.",
        Cle.CONS_RETRAITE_ACTION to
            "Apunta a %1\$s al mes de inversión adicional para alcanzar dos años de ingresos en capital invertido.",
        Cle.CONS_OBJECTIF_TITRE to
            "Dar un destino a tu ahorro",
        Cle.CONS_OBJECTIF_EXPL to
            "Ahorrar sin un objetivo con nombre no dura: el primer arbitraje difícil se lo lleva todo. Un importe, una fecha, un nombre.",
        Cle.CONS_OBJECTIF_ACTION to
            "Crea un primer objetivo en la pestaña Objetivos. A %1\$s al mes, reúnes %2\$s en un año.",
        Cle.CONS_TAMPON_TITRE to
            "Pagarte un salario fijo desde una cuenta colchón",
        Cle.CONS_TAMPON_EXPL to
            "Tus ingresos varían de un mes a otro. Pilotar un presupuesto sobre un flujo irregular es casi imposible: los buenos meses financian hábitos que los malos ya no pueden sostener.",
        Cle.CONS_TAMPON_ACTION to
            "Haz que tus cobros lleguen a una cuenta colchón y transfiérete cada mes un importe fijo de %1\$s a tu cuenta corriente.",
        Cle.VILLE_MOYENNE to
            "Ciudad mediana",
        Cle.ZONE_RURALE to
            "Zona rural",
        Cle.SUGG_ALIMENTATION to
            "Compra de alimentación",
        Cle.SUGG_TRANSPORT to
            "Transporte",
        Cle.SUGG_TELECOM to
            "Teléfono e internet",
        Cle.SUGG_ENERGIE to
            "Electricidad, gas y agua",
        Cle.SUGG_ASSURANCE to
            "Seguro de hogar",
        Cle.SUGG_SANTE to
            "Seguro médico",
        Cle.SUGG_ABONNEMENTS to
            "Suscripciones y ocio",
        Cle.REGLAGES_LANGUE_TITRE to
            "Idioma",
        Cle.REGLAGES_LANGUE_SOUS to
            "MonBudget habla cuatro idiomas. La elección se aplica a toda la aplicación, con independencia del idioma de tu teléfono.",
        Cle.LANGUE_SYSTEME to
            "Seguir el sistema",
        Cle.LANGUE_FRANCAIS to
            "Français",
        Cle.LANGUE_ANGLAIS to
            "English",
        Cle.LANGUE_ESPAGNOL to
            "Español",
        Cle.LANGUE_PORTUGAIS to
            "Português",
        Cle.REGLAGES_LICENCE to
            "Licencia",
        Cle.REGLAGES_LICENCE_VALEUR to
            "Libre y gratuita, GPL-3.0",
        Cle.REGLAGES_SOURCE to
            "Datos de los países",
        Cle.REGLAGES_SOURCE_VALEUR to
            "Banco Mundial, CC BY 4.0",
        Cle.SAUV_TITRE to
            "Copia de seguridad",
        Cle.SAUV_SOUS to
            "Guarda todos tus datos en un archivo, para cambiar de teléfono o reinstalar la aplicación.",
        Cle.SAUV_EXPORTER to
            "Guardar una copia",
        Cle.SAUV_IMPORTER to
            "Restaurar una copia",
        Cle.SAUV_DEJA to
            "Ya tengo una copia",
        Cle.SAUV_EN_CLAIR to
            "Este archivo contiene tus ingresos y gastos, sin contraseña. Guárdalo en un lugar seguro y no lo compartas.",
        Cle.SAUV_EXPORT_OK to
            "Copia guardada.",
        Cle.SAUV_EXPORT_ECHEC to
            "No se pudo guardar la copia. Prueba con otra carpeta.",
        Cle.SAUV_IMPORT_OK to
            "Tus datos se han restaurado.",
        Cle.SAUV_INVALIDE to
            "Este archivo no es una copia de MonBudget o está dañado. No se ha modificado nada.",
        Cle.SAUV_TROP_RECENTE to
            "Esta copia procede de una versión más reciente. Actualiza primero MonBudget.",
        Cle.SAUV_SANS_SELECTEUR to
            "Este teléfono no tiene una aplicación para elegir archivos.",
        Cle.SAUV_CONFIRM_TITRE to
            "¿Restaurar esta copia?",
        Cle.SAUV_CONFIRM_MSG to
            "Los datos actuales de la aplicación se reemplazarán. Esta acción es irreversible.",
        Cle.SAUV_CONFIRM_BOUTON to
            "Restaurar",
        Cle.SAUV_DATE to
            "Fecha",
        Cle.CATDEP_RESTAURANT to
            "Bares y restaurantes",
        Cle.CATDEP_SORTIES to
            "Salidas",
        Cle.CATDEP_ACHATS to
            "Compras",
        Cle.CATDEP_LOISIRS to
            "Ocio",
        Cle.CATDEP_TRAJETS to
            "Trayectos",
        Cle.CATDEP_CADEAUX to
            "Regalos",
        Cle.CATDEP_AUTRE to
            "Otro",
        Cle.JOUR_RESTE to
            "Te queda para hoy",
        Cle.JOUR_DEPASSE to
            "Hoy te has pasado en",
        Cle.JOUR_ENSUITE to
            "Desde mañana: %1\$s al día para no salirte del presupuesto.",
        Cle.JOUR_MOIS_SUR to
            "%1\$s gastados de %2\$s",
        Cle.JOUR_COMPTE_DEPUIS to
            "Contado desde el %1\$s, tu primer registro.",
        Cle.JOUR_BOUTON to
            "Anotar un gasto",
        Cle.JOUR_DETAIL to
            "Ver el detalle",
        Cle.RYTHME_VIDE to
            "Anota salidas, compras y ocio. El alquiler, la comida y las facturas ya están contados: no hace falta añadirlos.",
        Cle.RYTHME_OBSERVATION to
            "Unos días más de registros y MonBudget podrá prever tu fin de mes.",
        Cle.RYTHME_MAITRISE to
            "A este ritmo, terminas el mes con unos %1\$s de margen.",
        Cle.RYTHME_JUSTE to
            "A este ritmo, terminas el mes justo dentro del presupuesto.",
        Cle.RYTHME_RISQUE to
            "A este ritmo, tu presupuesto libre se agota hacia el %1\$s. No pases de %2\$s al día para aguantar.",
        Cle.RYTHME_DEPASSE to
            "Presupuesto libre superado en %1\$s. Lo que gastes ahora sale de tu ahorro.",
        Cle.RYTHME_DEFICIT to
            "Tus cargas ya superan tus ingresos: no hay presupuesto libre este mes. Anotar los gastos te ayuda a ver dónde actuar.",
        Cle.DEPENSE_NOUVELLE to
            "Nuevo gasto",
        Cle.DEPENSE_MODIFIER to
            "Editar el gasto",
        Cle.DEPENSE_NOTE to
            "Nota (opcional)",
        Cle.DEPENSE_QUAND to
            "Cuándo",
        Cle.DEPENSE_HABITUELLES to
            "Tus habituales",
        Cle.QUAND_AUJOURDHUI to
            "Hoy",
        Cle.QUAND_HIER to
            "Ayer",
        Cle.QUAND_AVANT_HIER to
            "Anteayer",
        Cle.BUDGET_ONGLET_DEPENSES to
            "Día a día",
        Cle.DEPENSES_TITRE to
            "Tu mes en curso",
        Cle.DEPENSES_BUDGET to
            "Presupuesto libre",
        Cle.DEPENSES_TOTAL to
            "Ya gastado",
        Cle.DEPENSES_PREVISION to
            "Previsión a fin de mes",
        Cle.DEPENSES_MOIS_PRECEDENT to
            "Mes pasado",
        Cle.DEPENSES_VIDE_TITRE to
            "Nada anotado este mes",
    )
}
