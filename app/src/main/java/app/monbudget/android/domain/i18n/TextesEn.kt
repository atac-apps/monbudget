package app.monbudget.android.domain.i18n

import java.util.Locale

/** English. Fichier généré depuis la table de traduction. */
internal object TextesEn : Textes {

    override val locale: Locale = Locale.forLanguageTag("en")

    override fun gabarit(cle: Cle): String = gabarits.getValue(cle)

    private val gabarits: Map<Cle, String> = mapOf(
        Cle.DUREE_IMMEDIAT to
            "immediately",
        Cle.DUREE_MOIS to
            "%1\$d months",
        Cle.DUREE_UN_MOIS to
            "1 month",
        Cle.DUREE_ANS to
            "%1\$d years",
        Cle.DUREE_UN_AN to
            "1 year",
        Cle.DUREE_ANS_ET_MOIS to
            "%1\$s and %2\$s",
        Cle.MOIS_UNITE to
            "%1\$s months",
        Cle.ANNEES_UNITE to
            "%1\$s year(s)",
        Cle.SOCLE_JUSTIFICATION to
            "Your household's bare minimum takes up %1\$s of your income, or %2\$s a month %3\$s. %4\$s",
        Cle.SOCLE_FOYER_SEUL to
            "for one person",
        Cle.SOCLE_FOYER_PLURIEL to
            "for a household of %1\$d",
        Cle.SOCLE_COMMENTAIRE_TRES_ELEVE to
            "That is very high: almost nothing is left to absorb the slightest surprise.",
        Cle.SOCLE_COMMENTAIRE_ELEVE to
            "That is above the comfortable range; your room for manoeuvre is narrow.",
        Cle.SOCLE_COMMENTAIRE_CONFORTABLE to
            "You keep real latitude to steer the rest of your budget.",
        Cle.IMPREVUS_BASE to
            "This envelope absorbs what nobody plans for: a breakdown, a health issue, an urgent trip. It is set at %1\$s a month given your situation.",
        Cle.IMPREVUS_AVEC_RECONSTITUTION to
            "%1\$s We add %2\$s on top to bring your emergency fund up to %3\$s of expenses.",
        Cle.IMPREVUS_DEJA_COMPLET to
            "%1\$s Your emergency fund is already at target; no catching up is needed.",
        Cle.EPARGNE_AUCUNE to
            "No precautionary savings are allocated this month: balancing your budget comes first.",
        Cle.EPARGNE_SECURISATION to
            "Money available within 48 hours, with no risk of loss. This is what makes you independent from your overdraft. Local reference yield: %1\$s.",
        Cle.EPARGNE_LIQUIDITE to
            "A liquidity pocket for projects under five years away, and for opportunities. Local reference yield: %1\$s.",
        Cle.INVEST_PREMATURE to
            "Investing makes no sense before you have a cushion: a falling market at the wrong moment would force you to sell at a loss. We come back to this as soon as your reserve covers one month of expenses.",
        Cle.INVEST_BRIDE_DETTE to
            "Deliberately held back: your debt \"%1\$s\" costs %2\$s a year. Paying it off is a guaranteed return at that rate, which no market offers without risk.",
        Cle.INVEST_HORIZON_COURT to
            "Short horizon (%1\$s): risk exposure is reduced so you never have to sell at the bottom.",
        Cle.INVEST_LONG_TERME to
            "Capital aimed at the long run over %1\$s, with %2\$s of your long-term savings exposed to the markets — consistent with your %3\$s profile.",
        Cle.LIBRE_AVEC_ABONNEMENTS to
            "You can spend %1\$s without unbalancing your budget, but %2\$s is already taken by your subscriptions. What you really have left is %3\$s a day.",
        Cle.LIBRE_SIMPLE to
            "You can spend %1\$s this month, that is %2\$s a day, without compromising your safety or your goals. This amount is meant to be spent.",
        Cle.DECOUVERT_JUSTIFICATION to
            "Your unavoidable expenses exceed your income by %1\$s a month, or %2\$s a year. No saving is possible until that gap is closed.",
        Cle.LIGNE_REVENU_REFERENCE to
            "Reference income",
        Cle.LIGNE_SOCLE_VITAL to
            "Bare minimum",
        Cle.LIGNE_PROVISION_ALEAS to
            "Provision for mishaps and repairs",
        Cle.LIGNE_RECONSTITUTION to
            "Rebuilding the emergency fund",
        Cle.LIGNE_CHARGES_LISSEES to
            "including non-monthly charges already smoothed",
        Cle.LIGNE_ABONNEMENTS_ENGAGES to
            "Subscriptions and leisure already committed",
        Cle.LIGNE_DISPONIBLE_QUOTIDIEN to
            "Actually available day to day",
        Cle.LIGNE_LOYER_MENSUALITE to
            "Rent / loan payment",
        Cle.LIGNE_CHARGES_LOGEMENT to
            "Housing charges",
        Cle.LIGNE_CHARGES_ESSENTIELLES to
            "Essential fixed charges",
        Cle.LIGNE_VIE_COURANTE to
            "Unavoidable day-to-day living",
        Cle.LIGNE_REMBOURSEMENT_DETTES to
            "Debt repayment",
        Cle.IND_LOGEMENT_AUCUN to
            "No housing cost declared: your budget structure is unusually light.",
        Cle.IND_LOGEMENT_CRITIQUE to
            "Your housing takes %1\$s of your income. Beyond 45%%, no trade-off elsewhere in the budget can make up for it: this is the line to tackle first.",
        Cle.IND_LOGEMENT_ALERTE to
            "At %1\$s, you exceed the commonly used 33%% threshold. Every point above that is %2\$s less each month to live on.",
        Cle.IND_LOGEMENT_SAIN to
            "At %1\$s, your housing stays in a healthy range that lets the rest of the budget breathe.",
        Cle.IND_ENDETTEMENT_AUCUN to
            "You have no loan payments at all. That is a rare freedom — protect it.",
        Cle.IND_ENDETTEMENT_CRITIQUE to
            "%1\$s of your income goes to repayments. You are in over-indebtedness territory: any income setback would immediately become a default.",
        Cle.IND_ENDETTEMENT_ALERTE to
            "%1\$s in repayments, above the prudential ceiling of 35%%. Any new loan would be refused, and rightly so.",
        Cle.IND_ENDETTEMENT_SAIN to
            "%1\$s in repayments: you stay under the 35%% ceiling, with borrowing capacity available should a project justify it.",
        Cle.IND_CHARGES_BASE to
            "Your recurring commitments tie up %1\$s of your income before you have decided anything at all. %2\$s",
        Cle.IND_CHARGES_RIGIDE to
            "That is what makes your budget rigid: you can no longer adapt quickly when trouble hits.",
        Cle.IND_CHARGES_SOUPLE to
            "That flexibility is your best shock absorber when the unexpected happens.",
        Cle.IND_EPARGNE_AUCUNE_ATTENDUE to
            "No saving is expected from you until your budget is balanced.",
        Cle.IND_EPARGNE_AU_NIVEAU to
            "You set aside %1\$s of your income, right at the %2\$s target for your age and local standard of living.",
        Cle.IND_EPARGNE_SOUS_CIBLE to
            "You save %1\$s against a %2\$s target. The gap amounts to %3\$s of wealth not built over a year.",
        Cle.IND_AUTONOMIE_CRITIQUE to
            "If your income stopped tomorrow, you would last %1\$s. This is the costliest weakness in your budget: with no reserve, every surprise is paid for on credit.",
        Cle.IND_AUTONOMIE_PARTIELLE to
            "You would last %1\$s with no income. The target for your situation is %2\$s, that is %3\$s in reserve.",
        Cle.IND_AUTONOMIE_COMPLETE to
            "You would last %1\$s without a single payment coming in. Your emergency fund is built: you can negotiate, decline, wait.",
        Cle.IND_RESTE_A_VIVRE to
            "Once everything essential is paid, you have %1\$s left per consumption unit. The median in %2\$s is %3\$s.",
        Cle.IND_RESILIENCE_TENDUE to
            "Your budget is already stretched: any price rise deepens the deficit directly.",
        Cle.IND_RESILIENCE_MARGE to
            "Your expenses could rise by %1\$s before your budget tips into deficit. With local inflation at %2\$s, that leaves you %3\$s before you have to act, at constant income.",
        Cle.IND_PATRIMOINE_NEGATIF to
            "Your net worth is negative: your debts exceed what you own. Paying down debt must come before any project.",
        Cle.IND_PATRIMOINE_REPERE to
            "Your net worth is worth %1\$s of income. The benchmark at %2\$d is %3\$s.",
        Cle.PILIER_LIQUIDITE to
            "Liquidity",
        Cle.PILIER_LIQUIDITE_NOTE to
            "Your ability to absorb a shock without borrowing.",
        Cle.PILIER_EPARGNE to
            "Saving",
        Cle.PILIER_EPARGNE_NOTE to
            "What you turn into wealth each month.",
        Cle.PILIER_ENDETTEMENT to
            "Debt",
        Cle.PILIER_ENDETTEMENT_NOTE to
            "The weight of past commitments on your present income.",
        Cle.PILIER_LOGEMENT to
            "Housing",
        Cle.PILIER_LOGEMENT_NOTE to
            "The line item that shapes everything else in the budget.",
        Cle.PILIER_RESILIENCE to
            "Resilience",
        Cle.PILIER_RESILIENCE_NOTE to
            "Your ability to absorb rising prices without tipping over.",
        Cle.PILIER_PATRIMOINE to
            "Net worth",
        Cle.PILIER_PATRIMOINE_NOTE to
            "The head start you have built against your life horizon.",
        Cle.MENTION_EXCELLENTE to
            "Excellent financial health",
        Cle.MENTION_SOLIDE to
            "Solid position",
        Cle.MENTION_CORRECTE to
            "Sound balance",
        Cle.MENTION_FRAGILE to
            "Fragile balance",
        Cle.MENTION_TENDUE to
            "Strained position",
        Cle.MENTION_CRITIQUE to
            "Critical position",
        Cle.SCORE_RESUME to
            "Your strength is %1\$s. The most rewarding lever today is %2\$s: that is where the smallest effort moves your score fastest.",
        Cle.ALERTE_DEFICIT_TITRE to
            "Structurally loss-making budget",
        Cle.ALERTE_DEFICIT_MSG to
            "You are %1\$s short every month of covering your unavoidable expenses. This is not a discipline problem, it is an arithmetic one. Rent, debt or income has to move.",
        Cle.ALERTE_REVOLVING_TITRE to
            "Active revolving credit or overdraft",
        Cle.ALERTE_REVOLVING_MSG to
            "These debts cost you %1\$s in interest each month, or %2\$s a year, without repaying any principal. This is the line to extinguish before any other.",
        Cle.ALERTE_SANS_MATELAS_TITRE to
            "No safety cushion",
        Cle.ALERTE_SANS_MATELAS_MSG to
            "Your reserve covers %1\$s of expenses. A car breakdown or a month without income would turn straight into debt.",
        Cle.ALERTE_LOGEMENT_TITRE to
            "Housing above the sustainable threshold",
        Cle.ALERTE_LOGEMENT_MSG to
            "You pay %1\$s a month more than the 33%% threshold. Over five years that is %2\$s building no wealth at all.",
        Cle.ALERTE_ENDETTEMENT_TITRE to
            "Debt ratio above 35%",
        Cle.ALERTE_ENDETTEMENT_MSG to
            "At %1\$s you are beyond the ceiling lenders apply. Consolidating your loans or extending their term can give you breathing room right away.",
        Cle.ALERTE_DETTE_CHERE_TITRE to
            "Expensive debt: %1\$s",
        Cle.ALERTE_DETTE_CHERE_MSG to
            "At %1\$s a year, every unit repaid early earns you more, risk-free, than any investment. Current cost: %2\$s a month.",
        Cle.ALERTE_ABONNEMENTS_TITRE to
            "Subscriptions weighing too much",
        Cle.ALERTE_ABONNEMENTS_MSG to
            "Your non-essential commitments weigh %1\$s a month, that is %2\$s of your income. This is the fastest pool of savings to tap.",
        Cle.ALERTE_INFLATION_TITRE to
            "High inflation in %1\$s",
        Cle.ALERTE_INFLATION_MSG to
            "At %1\$s a year, your bare minimum will rise by %2\$s a month within twelve months if nothing changes. Your income has to follow, or your margin melts.",
        Cle.ALERTE_DOUBLON_TITRE to
            "Risk of double counting",
        Cle.ALERTE_DOUBLON_MSG to
            "You entered housing charges in your profile and energy or housing charges in your list. Check that the same expense is not counted twice, otherwise the analysis believes you are more constrained than you are.",
        Cle.ALERTE_REVENUS_VARIABLES_TITRE to
            "Highly variable income",
        Cle.ALERTE_REVENUS_VARIABLES_MSG to
            "A large share of your income is not guaranteed. The analysis keeps only %1\$s of that variable share, so your budget is not built on sand.",
        Cle.ALERTE_FONDS_COMPLET_TITRE to
            "Emergency fund fully built",
        Cle.ALERTE_FONDS_COMPLET_MSG to
            "You cover %1\$s of expenses. You can now invest calmly: it is this reserve that will keep you from ever selling at the wrong moment.",
        Cle.ALERTE_EPARGNE_CIBLE_TITRE to
            "Saving effort on target",
        Cle.ALERTE_EPARGNE_CIBLE_MSG to
            "You turn %1\$s of your income into wealth, that is %2\$s a month. Kept up for ten years, this effort changes the nature of your situation.",
        Cle.ALERTE_NIVEAU_VIE_TITRE to
            "Comfortable standard of living for %1\$s",
        Cle.ALERTE_NIVEAU_VIE_MSG to
            "Your disposable income exceeds the local median by %1\$s. That head start is exactly what should become wealth before it becomes lifestyle.",
        Cle.COMPARAISON_REVENU_BIEN_SUPERIEUR to
            "You earn well above the median in %1\$s. ",
        Cle.COMPARAISON_REVENU_SUPERIEUR to
            "You earn slightly above the median in %1\$s. ",
        Cle.COMPARAISON_REVENU_MEDIAN to
            "You sit around the median in %1\$s. ",
        Cle.COMPARAISON_REVENU_INFERIEUR to
            "You earn below the median in %1\$s. ",
        Cle.COMPARAISON_LOYER_CHER to
            "Your housing, however, costs well above the local average: that is where your advantage goes.",
        Cle.COMPARAISON_LOYER_BON_MARCHE to
            "And your housing costs far less than the local average, which is a considerable structural advantage.",
        Cle.COMPARAISON_LOYER_ALIGNE to
            "Your housing cost is in line with the local market.",
        Cle.SITUATION_ETUDIANT to
            "Student",
        Cle.SITUATION_SALARIE to
            "Employee",
        Cle.SITUATION_FONCTIONNAIRE to
            "Public sector",
        Cle.SITUATION_INDEPENDANT to
            "Self-employed / freelance",
        Cle.SITUATION_ENTREPRENEUR to
            "Business owner",
        Cle.SITUATION_RETRAITE to
            "Retired",
        Cle.SITUATION_SANS_EMPLOI to
            "Not employed",
        Cle.STABILITE_TRES_STABLE to
            "Very stable",
        Cle.STABILITE_TRES_STABLE_DETAIL to
            "Very stable (permanent contract, public sector)",
        Cle.STABILITE_STABLE to
            "Stable",
        Cle.STABILITE_STABLE_DETAIL to
            "Stable (permanent contract with bonuses)",
        Cle.STABILITE_VARIABLE to
            "Variable",
        Cle.STABILITE_VARIABLE_DETAIL to
            "Variable (fixed-term, temping, commission)",
        Cle.STABILITE_TRES_VARIABLE to
            "Highly variable",
        Cle.STABILITE_TRES_VARIABLE_DETAIL to
            "Highly variable (freelance, seasonal)",
        Cle.LOGEMENT_LOCATAIRE to
            "Renting",
        Cle.LOGEMENT_COLOCATION to
            "House share",
        Cle.LOGEMENT_PROPRIETAIRE_CREDIT to
            "Owner with mortgage",
        Cle.LOGEMENT_PROPRIETAIRE_SANS_CREDIT to
            "Owner outright",
        Cle.LOGEMENT_HEBERGE to
            "Housed free of charge",
        Cle.RISQUE_PRUDENT to
            "Cautious",
        Cle.RISQUE_PRUDENT_DESC to
            "Above all, I want to lose nothing",
        Cle.RISQUE_EQUILIBRE to
            "Balanced",
        Cle.RISQUE_EQUILIBRE_DESC to
            "I accept moderate swings",
        Cle.RISQUE_DYNAMIQUE to
            "Growth",
        Cle.RISQUE_DYNAMIQUE_DESC to
            "I am after long-term performance",
        Cle.RISQUE_OFFENSIF to
            "Aggressive",
        Cle.RISQUE_OFFENSIF_DESC to
            "I can live with sharp swings",
        Cle.PERIODICITE_MENSUELLE to
            "Monthly",
        Cle.PERIODICITE_BIMESTRIELLE to
            "Every 2 months",
        Cle.PERIODICITE_TRIMESTRIELLE to
            "Quarterly",
        Cle.PERIODICITE_SEMESTRIELLE to
            "Twice a year",
        Cle.PERIODICITE_ANNUELLE to
            "Yearly",
        Cle.CATEGORIE_LOGEMENT to
            "Housing",
        Cle.CATEGORIE_ENERGIE to
            "Energy & water",
        Cle.CATEGORIE_ASSURANCE to
            "Insurance",
        Cle.CATEGORIE_SANTE to
            "Health & cover",
        Cle.CATEGORIE_TRANSPORT to
            "Transport",
        Cle.CATEGORIE_TELECOM to
            "Phone & internet",
        Cle.CATEGORIE_ALIMENTATION to
            "Food",
        Cle.CATEGORIE_IMPOTS to
            "Taxes",
        Cle.CATEGORIE_EDUCATION to
            "Education & childcare",
        Cle.CATEGORIE_CREDIT to
            "Loans",
        Cle.CATEGORIE_ABONNEMENT to
            "Subscriptions & leisure",
        Cle.CATEGORIE_SPORT to
            "Sport & wellbeing",
        Cle.CATEGORIE_DONS to
            "Giving & family support",
        Cle.CATEGORIE_AUTRE to
            "Other",
        Cle.DETTE_IMMOBILIER to
            "Mortgage",
        Cle.DETTE_CONSOMMATION to
            "Consumer loan",
        Cle.DETTE_AUTO to
            "Car loan",
        Cle.DETTE_RENOUVELABLE to
            "Revolving credit",
        Cle.DETTE_ETUDIANT to
            "Student loan",
        Cle.DETTE_DECOUVERT to
            "Overdraft",
        Cle.DETTE_FAMILLE to
            "Family or private debt",
        Cle.DETTE_AUTRE to
            "Other debt",
        Cle.OBJECTIF_FONDS_URGENCE to
            "Emergency fund",
        Cle.OBJECTIF_DETTE to
            "Early repayment",
        Cle.OBJECTIF_IMMOBILIER to
            "Property deposit",
        Cle.OBJECTIF_PROJET to
            "Project (travel, equipment)",
        Cle.OBJECTIF_RETRAITE to
            "Retirement",
        Cle.OBJECTIF_AUTRE to
            "Other",
        Cle.ENVELOPPE_INTOUCHABLE to
            "Untouchable",
        Cle.ENVELOPPE_INTOUCHABLE_SOUS to
            "What you cannot not pay",
        Cle.ENVELOPPE_IMPREVUS to
            "Unexpected",
        Cle.ENVELOPPE_IMPREVUS_SOUS to
            "The cushion that absorbs shocks",
        Cle.ENVELOPPE_EPARGNE to
            "To save",
        Cle.ENVELOPPE_EPARGNE_SOUS to
            "Safe, available, risk-free",
        Cle.ENVELOPPE_INVESTISSEMENT to
            "To invest",
        Cle.ENVELOPPE_INVESTISSEMENT_SOUS to
            "Long term, return, controlled risk",
        Cle.ENVELOPPE_LIBRE to
            "Free to spend",
        Cle.ENVELOPPE_LIBRE_SOUS to
            "Your guilt-free spending budget",
        Cle.ENVELOPPE_DECOUVERT to
            "Structural shortfall",
        Cle.ENVELOPPE_DECOUVERT_SOUS to
            "The gap to close first",
        Cle.PHASE_REDRESSEMENT to
            "Recovery",
        Cle.PHASE_REDRESSEMENT_DESC to
            "Your expenses exceed your income. Absolute priority: close the gap.",
        Cle.PHASE_STABILISATION to
            "Stabilisation",
        Cle.PHASE_STABILISATION_DESC to
            "No cushion. Any surprise turns into debt. We build the first month of reserve.",
        Cle.PHASE_SECURISATION to
            "Securing",
        Cle.PHASE_SECURISATION_DESC to
            "The cushion is filling. We take it to the level that shields you from a setback.",
        Cle.PHASE_CONSTRUCTION to
            "Building",
        Cle.PHASE_CONSTRUCTION_DESC to
            "Your safety is secured. Surplus money goes to work for the long run.",
        Cle.PHASE_OPTIMISATION to
            "Optimisation",
        Cle.PHASE_OPTIMISATION_DESC to
            "The wealth is in place. Now you arbitrate between performance, tax and quality of life.",
        Cle.PHASE_LIBERTE to
            "Financial freedom",
        Cle.PHASE_LIBERTE_DESC to
            "Your wealth sustainably covers your lifestyle. Work becomes a choice.",
        Cle.NIVEAU_CRITIQUE to
            "Critical",
        Cle.NIVEAU_ALERTE to
            "Watch closely",
        Cle.NIVEAU_CORRECT to
            "Sound",
        Cle.NIVEAU_EXCELLENT to
            "Excellent",
        Cle.GRAVITE_CRITIQUE to
            "Critical",
        Cle.GRAVITE_IMPORTANTE to
            "Important",
        Cle.GRAVITE_VIGILANCE to
            "Watch",
        Cle.GRAVITE_POSITIVE to
            "Good news",
        Cle.INDICATEUR_TAUX_EFFORT_LOGEMENT to
            "Housing cost ratio",
        Cle.INDICATEUR_TAUX_ENDETTEMENT to
            "Debt ratio",
        Cle.INDICATEUR_POIDS_CHARGES_FIXES to
            "Weight of fixed charges",
        Cle.INDICATEUR_TAUX_EPARGNE to
            "Savings rate",
        Cle.INDICATEUR_AUTONOMIE to
            "Financial runway",
        Cle.INDICATEUR_RESTE_A_VIVRE to
            "Disposable income per person",
        Cle.INDICATEUR_RESILIENCE_INFLATION to
            "Inflation resilience",
        Cle.INDICATEUR_PATRIMOINE_RELATIF to
            "Net worth to annual income",
        Cle.CONSEIL_CAT_URGENCE to
            "Deal with the urgent",
        Cle.CONSEIL_CAT_LOGEMENT to
            "Housing",
        Cle.CONSEIL_CAT_DETTE to
            "Debt",
        Cle.CONSEIL_CAT_CHARGES to
            "Fixed charges",
        Cle.CONSEIL_CAT_EPARGNE to
            "Saving",
        Cle.CONSEIL_CAT_INVESTISSEMENT to
            "Investing",
        Cle.CONSEIL_CAT_REVENU to
            "Income",
        Cle.CONSEIL_CAT_OPTIMISATION to
            "Optimisation",
        Cle.THEME_SYSTEME to
            "Follow the system",
        Cle.THEME_CLAIR to
            "Always light",
        Cle.THEME_SOMBRE to
            "Always dark",
        Cle.PDF_TITRE to
            "Financial diagnosis",
        Cle.PDF_ENTETE to
            "%1\$s · %2\$s · household of %3\$d",
        Cle.PDF_SECTION_SYNTHESE to
            "Summary",
        Cle.PDF_SECTION_REPARTITION to
            "Recommended monthly split",
        Cle.PDF_SECTION_FONDS to
            "Emergency fund",
        Cle.PDF_SECTION_INDICATEURS to
            "Indicators",
        Cle.PDF_SECTION_PLAN to
            "Action plan",
        Cle.PDF_SCORE to
            "Financial health score",
        Cle.PDF_SCORE_VALEUR to
            "%1\$d / 100 — %2\$s",
        Cle.PDF_PHASE to
            "Phase",
        Cle.PDF_PHASE_VALEUR to
            "%1\$d/6 — %2\$s",
        Cle.PDF_MARGE to
            "Room for manoeuvre",
        Cle.PDF_RESERVE_ACTUELLE to
            "Current reserve",
        Cle.PDF_CIBLE to
            "Target",
        Cle.PDF_CIBLE_VALEUR to
            "%1\$s (%2\$s)",
        Cle.PDF_AUTONOMIE to
            "Observed runway",
        Cle.PDF_CIBLE_ATTEINTE to
            "Target reached in",
        Cle.PDF_ENVELOPPE_LIGNE to
            "%1\$s (%2\$s)",
        Cle.PDF_INDICATEUR_LIGNE to
            "%1\$s — %2\$s",
        Cle.PDF_CONSEIL_TITRE to
            "%1\$d. %2\$s",
        Cle.PDF_CONSEIL_ACTION to
            "To do: %1\$s",
        Cle.PDF_CONSEIL_GAIN to
            "Estimated gain: %1\$s a month (%2\$s a year)",
        Cle.PDF_MENTIONS to
            "Document produced by MonBudget from the information you entered and the built-in cost of living reference for %1\$s. It is a decision aid, not investment advice.",
        Cle.PARTAGE_SUJET to
            "My financial diagnosis",
        Cle.PARTAGE_CHOISIR to
            "Share the report",
        Cle.NAV_BORD to
            "Board",
        Cle.NAV_ANALYSE to
            "Analysis",
        Cle.NAV_BUDGET to
            "Budget",
        Cle.NAV_PROJETER to
            "Project",
        Cle.NAV_PLAN to
            "Plan",
        Cle.ACTION_REDUIRE to
            "Collapse",
        Cle.ACTION_DEVELOPPER to
            "Expand",
        Cle.ACTION_DIMINUER to
            "Decrease",
        Cle.ACTION_AUGMENTER to
            "Increase",
        Cle.CHAMP_OBLIGATOIRE to
            "%1\$s *",
        Cle.MEDIANE_LOCALE to
            "Local median: %1\$s",
        Cle.BORD_SALUT to
            "Hello %1\$s",
        Cle.BORD_SANS_PRENOM to
            "Your situation",
        Cle.BORD_LIEU_INFLATION to
            "%1\$s · inflation %2\$s",
        Cle.BORD_PHASE_PUCE to
            "Phase %1\$d/6 · %2\$s",
        Cle.BORD_REGLAGES to
            "Settings",
        Cle.BORD_REVENU_ENTETE to
            "Reference income · %1\$s",
        Cle.BORD_IL_TE_MANQUE to
            "YOU ARE SHORT",
        Cle.BORD_TU_PEUX_DEPENSER to
            "YOU CAN SPEND",
        Cle.BORD_PAR_JOUR to
            "that is %1\$s a day",
        Cle.BORD_PART_REVENU to
            "%1\$s of income",
        Cle.BORD_ENVELOPPES_TITRE to
            "Your five envelopes",
        Cle.BORD_ENVELOPPES_SOUS to
            "Open an envelope to see how its amount was worked out.",
        Cle.BORD_NOTE_REFERENTIEL to
            "Cost-of-living benchmarks come from the built-in reference for %1\$s. You can override them in the settings.",
        Cle.FONDS_TITRE to
            "Emergency fund",
        Cle.FONDS_SOUS_TITRE to
            "What stands between you and consumer credit the day things go wrong.",
        Cle.FONDS_COUVERTS_SUR to
            "covered out of %1\$s targeted",
        Cle.FONDS_RESERVE_ACTUELLE to
            "Current reserve",
        Cle.FONDS_CIBLE_SITUATION to
            "Target for your situation",
        Cle.FONDS_EFFORT_ALLOUE to
            "Monthly effort allocated",
        Cle.FONDS_OBJECTIF_DANS to
            "Target reached in %1\$s",
        Cle.FONDS_OBJECTIF_MSG to
            "At this pace, your reserve will reach %1\$s without you having to think about it.",
        Cle.ALERTE_ENJEU to
            "At stake: %1\$s a month",
        Cle.BORD_PROCHAINE_ACTION to
            "Your next move",
        Cle.BORD_PLAN_PESE to
            "Your full plan is worth %1\$s a month.",
        Cle.BORD_LEVIER_RENTABLE to
            "The most rewarding lever for you today.",
        Cle.BORD_GAIN_PUCE to
            "+ %1\$s a month",
        Cle.BORD_VOIR_PLAN to
            "See the full plan",
        Cle.ANALYSE_SANTE to
            "Financial health",
        Cle.ANALYSE_SUR_100 to
            "out of 100",
        Cle.ANALYSE_PHASE_PUCE to
            "Phase %1\$d/6",
        Cle.ANALYSE_PILIERS_TITRE to
            "Profile across six pillars",
        Cle.ANALYSE_PILIERS_SOUS to
            "The shape matters more than the area: a deep dip is a breaking point.",
        Cle.ANALYSE_SCORE_SUR_100 to
            "%1\$d/100",
        Cle.ANALYSE_INDICATEURS_TITRE to
            "Detailed indicators",
        Cle.ANALYSE_INDICATEURS_SOUS to
            "The vertical mark shows the threshold beyond which the situation changes in kind.",
        Cle.ANALYSE_CIBLE to
            "target %1\$s",
        Cle.ANALYSE_REPERE_TITRE to
            "What MonBudget spotted",
        Cle.ANALYSE_REPERE_SOUS_UN to
            "%1\$d signal detected in your situation.",
        Cle.ANALYSE_REPERE_SOUS to
            "%1\$d signals detected in your situation.",
        Cle.ANALYSE_FACE_A to
            "Compared with %1\$s",
        Cle.ANALYSE_FACE_A_SOUS to
            "Everything is expressed per consumption unit, so the comparison is fair.",
        Cle.ANALYSE_TON_REVENU to
            "Your income",
        Cle.ANALYSE_TON_LOGEMENT to
            "Your housing",
        Cle.ANALYSE_TON_RESTE to
            "Your disposable income",
        Cle.ANALYSE_POSITION_REVENU to
            "Position on income",
        Cle.ANALYSE_POSITION_LOGEMENT to
            "Position on housing",
        Cle.ANALYSE_POSITION_RESTE to
            "Position on disposable income",
        Cle.ANALYSE_FOIS_MEDIANE to
            "%1\$s × the median",
        Cle.PLAN_TITRE to
            "Your action plan",
        Cle.PLAN_SOUS_TITRE_UN to
            "%1\$d lever identified in your situation.",
        Cle.PLAN_SOUS_TITRE to
            "%1\$d levers identified in your situation, ranked by priority.",
        Cle.PLAN_GAIN_ANNUEL to
            "a month, that is %1\$s a year if you apply the whole plan.",
        Cle.PLAN_SCORE_ACTUEL to
            "Current score",
        Cle.PLAN_SCORE_VALEUR to
            "%1\$d / 100",
        Cle.PLAN_PHASE to
            "Phase",
        Cle.PLAN_VIDE_TITRE to
            "Nothing to fix right now",
        Cle.PLAN_VIDE_MSG to
            "Your situation shows no significant lever. Keep recording it each month to watch the trajectory.",
        Cle.PLAN_A_FAIRE to
            "TO DO",
        Cle.PLAN_GAIN_ESTIME to
            "Estimated gain",
        Cle.PLAN_PAR_MOIS to
            "%1\$s / month",
        Cle.PLAN_PAR_AN to
            "%1\$s / year",
        Cle.PLAN_EXPORTER_PDF to
            "Export the diagnosis as PDF",
        Cle.PLAN_MENTION to
            "MonBudget is a decision aid based on the information you enter. It is not personalised investment advice.",
        Cle.PROJ_SERIE_PATRIMOINE to
            "Net worth",
        Cle.PROJ_SERIE_EPARGNE to
            "Liquid savings",
        Cle.PROJ_TITRE to
            "Where your path leads",
        Cle.PROJ_SOUS_TITRE to
            "Projection over %1\$s, inflation at %2\$s and income only partly indexed.",
        Cle.PROJ_PATRIMOINE_AUJOURDHUI to
            "Net worth today",
        Cle.PROJ_PATRIMOINE_DANS to
            "Net worth in %1\$s",
        Cle.PROJ_COUT_INFLATION to
            "Cumulative cost of inflation",
        Cle.PROJ_SORTIE_DETTE to
            "Last debt cleared in",
        Cle.PROJ_BASCULE_TITRE to
            "Tipping point in %1\$s",
        Cle.PROJ_BASCULE_MSG to
            "If nothing changes, the indexation of your expenses will overtake your income growth at month %1\$d. That is how long you have to act without pressure.",
        Cle.PROJ_HYPOTHESES_TITRE to
            "Assumptions used",
        Cle.PROJ_HYPOTHESES_SOUS to
            "A projection is only as good as its assumptions. Here is everything it rests on.",
        Cle.PROJ_INFLATION_ANNUELLE to
            "Annual inflation",
        Cle.PROJ_RENDEMENT_EPARGNE to
            "Liquid savings yield",
        Cle.PROJ_RENDEMENT_PLACEMENTS to
            "Investment return",
        Cle.PROJ_PROGRESSION_REVENUS to
            "Income growth",
        Cle.PROJ_EFFET_CARRIERE to
            "%1\$s + career effect",
        Cle.PROJ_NOTE_INDEXATION to
            "Income is assumed to follow 70% of inflation: full indexation is rare, and assuming otherwise would produce a flattering projection.",
        Cle.PROJ_AXE_AUJOURDHUI to
            "now",
        Cle.PROJ_AXE_UN_AN to
            "+1 yr",
        Cle.PROJ_AXE_ANS to
            "+%1\$d yrs",
        Cle.SIM_TITRE to
            "What if…?",
        Cle.SIM_SOUS_TITRE to
            "Change one assumption: everything recalculates instantly, without touching your data.",
        Cle.SIM_REINITIALISER to
            "Reset",
        Cle.SIM_REVENU to
            "My income changes by",
        Cle.SIM_REVENU_AIDE to
            "A raise, a new role, going part-time.",
        Cle.SIM_LOGEMENT to
            "My housing changes by",
        Cle.SIM_LOGEMENT_AIDE to
            "Moving, house sharing, renegotiating a loan.",
        Cle.SIM_CHARGES to
            "My expenses change by",
        Cle.SIM_CHARGES_AIDE to
            "Cancellations, shopping around, a new subscription.",
        Cle.SIM_INFLATION to
            "Simulated inflation",
        Cle.SIM_INFLATION_AIDE to
            "Currently %1\$s where you live. Test a price shock to measure your real resilience.",
        Cle.SIM_PERTE_REVENU to
            "I lose my main income",
        Cle.SIM_PERTE_REVENU_AIDE to
            "The most useful stress test: how long do you last?",
        Cle.SIM_ECART_TITRE to
            "What it changes",
        Cle.SIM_ECART_SOUS to
            "Current situation compared with your assumption.",
        Cle.SIM_MARGE to
            "Room for manoeuvre",
        Cle.SIM_LIBRE to
            "Free to spend",
        Cle.SIM_MIS_DE_COTE to
            "Set aside each month",
        Cle.SIM_TOUT_VERS_URGENCE to
            "Everything currently goes into rebuilding your emergency fund.",
        Cle.SIM_SCORE_SANTE to
            "Health score",
        Cle.SIM_CHANGEMENT_PHASE to
            "You move into the \"%1\$s\" phase",
        Cle.SIM_ECART_DETAIL to
            "%1\$s a month, that is %2\$s a year",
        Cle.HISTO_SERIE_MARGE to
            "Actual margin recorded",
        Cle.HISTO_TITRE to
            "Your actual path",
        Cle.HISTO_SOUS_TITRE to
            "%1\$d months recorded. This is the only chart that assumes nothing.",
        Cle.HISTO_SCORE_MOIS to
            "Score %1\$s",
        Cle.BUDGET_ONGLET_CHARGES to
            "Expenses",
        Cle.BUDGET_ONGLET_DETTES to
            "Debts",
        Cle.BUDGET_ONGLET_OBJECTIFS to
            "Goals",
        Cle.CHARGES_TITRE to
            "Recurring expenses",
        Cle.CHARGES_SOUS_TITRE to
            "Rent and housing charges are entered in your profile: do not repeat them here.",
        Cle.CHARGES_ESSENTIELLES to
            "Essential",
        Cle.CHARGES_CONFORT to
            "Comfort",
        Cle.CHARGES_CONFORT_LOISIRS to
            "Comfort and leisure",
        Cle.CHARGES_TOTAL to
            "Monthly equivalent total",
        Cle.CHARGES_AJOUTER to
            "Add an expense",
        Cle.CHARGES_VIDE_TITRE to
            "No expense recorded",
        Cle.CHARGES_VIDE_MSG to
            "Without your recurring expenses, the analysis overestimates what you can spend. Start with the three heaviest.",
        Cle.CHARGE_LIGNE_META to
            "%1\$s · %2\$s",
        Cle.CHARGE_LIGNE_PERIODIQUE to
            "%1\$s / %2\$s",
        Cle.CHARGE_NOUVELLE to
            "New expense",
        Cle.CHARGE_MODIFIER to
            "Edit expense",
        Cle.CHAMP_INTITULE to
            "Label",
        Cle.CHAMP_MONTANT to
            "Amount",
        Cle.CHAMP_CATEGORIE to
            "Category",
        Cle.CHAMP_PERIODICITE to
            "Frequency",
        Cle.CHARGE_INCOMPRESSIBLE to
            "Unavoidable expense",
        Cle.CHARGE_INCOMPRESSIBLE_AIDE to
            "An unavoidable expense goes into your bare minimum. Otherwise it is funded from your free envelope.",
        Cle.DETTES_TITRE to
            "Outstanding debts",
        Cle.DETTES_SOUS_TITRE to
            "The rate matters more than the amount: it decides the order of repayment.",
        Cle.DETTES_CAPITAL_TOTAL to
            "Outstanding principal",
        Cle.DETTES_MENSUALITES to
            "Total monthly payments",
        Cle.DETTES_INTERETS_MOIS to
            "Of which interest this month",
        Cle.DETTES_INTERETS_AN to
            "Over twelve months, interest amounts to %1\$s that repays nothing.",
        Cle.DETTES_AJOUTER to
            "Add a debt",
        Cle.DETTES_VIDE_TITRE to
            "No debt recorded",
        Cle.DETTES_VIDE_MSG to
            "Good. If you have a loan, an overdraft or family borrowing, add it: the analysis uses it to size your emergency fund.",
        Cle.DETTE_CAPITAL_RESTANT to
            "Remaining principal",
        Cle.DETTE_MENSUALITE to
            "Monthly payment",
        Cle.DETTE_DONT_INTERETS to
            "Of which interest",
        Cle.DETTE_PART_CAPITAL to
            "The share of your payment that actually repays principal.",
        Cle.DETTE_NOUVELLE to
            "New debt",
        Cle.DETTE_MODIFIER to
            "Edit debt",
        Cle.CHAMP_TYPE to
            "Type",
        Cle.CHAMP_TAUX_ANNUEL to
            "Annual rate",
        Cle.CHAMP_TAUX_AIDE to
            "APR. If unsure: around 20% for revolving credit, 5% for a personal loan.",
        Cle.OBJECTIFS_TITRE to
            "Your goals",
        Cle.OBJECTIFS_SOUS_TITRE to
            "An amount, a date, a name: that is what makes a saving effort last.",
        Cle.OBJECTIFS_CAPACITE to
            "Monthly saving capacity",
        Cle.OBJECTIFS_RESTE_FINANCER to
            "Total left to fund",
        Cle.OBJECTIFS_AJOUTER to
            "Add a goal",
        Cle.OBJECTIFS_VIDE_TITRE to
            "No goal set",
        Cle.OBJECTIFS_VIDE_MSG to
            "Saving without a destination does not last: the first hard trade-off wins.",
        Cle.OBJECTIF_AVANCEMENT to
            "Progress",
        Cle.OBJECTIF_SUR to
            "%1\$s of %2\$s",
        Cle.OBJECTIF_ATTEINT_DANS to
            "At your current saving pace, reached in %1\$s if you put everything into it.",
        Cle.OBJECTIF_NOUVEAU to
            "New goal",
        Cle.OBJECTIF_MODIFIER to
            "Edit goal",
        Cle.CHAMP_MONTANT_VISE to
            "Target amount",
        Cle.CHAMP_DEJA_REUNI to
            "Already saved",
        Cle.ACTION_ENREGISTRER to
            "Save",
        Cle.ACTION_SUPPRIMER to
            "Delete",
        Cle.ACTION_ANNULER to
            "Cancel",
        Cle.ACTION_RETOUR to
            "Back",
        Cle.POURCENT_ENTIER to
            "%1\$d%%",
        Cle.REGLAGES_TITRE to
            "Settings",
        Cle.REGLAGES_IDENTITE to
            "Identity and household",
        Cle.CHAMP_PRENOM to
            "First name",
        Cle.CHAMP_AGE to
            "Age",
        Cle.CHAMP_ADULTES to
            "Adults",
        Cle.CHAMP_ENFANTS to
            "Children",
        Cle.CHAMP_SITUATION to
            "Status",
        Cle.REGLAGES_VILLE_TITRE to
            "Reference city",
        Cle.REGLAGES_VILLE_SOUS to
            "Currently %1\$s, inflation %2\$s.",
        Cle.REGLAGES_CHANGER_VILLE to
            "Change city",
        Cle.REGLAGES_REVENUS to
            "Income",
        Cle.CHAMP_REVENU_NET to
            "Regular net income",
        Cle.CHAMP_REVENUS_COMPLEMENTAIRES to
            "Additional income",
        Cle.CHAMP_REVENUS_VARIABLES to
            "Variable income",
        Cle.CHAMP_STABILITE to
            "Stability",
        Cle.REGLAGES_LOGEMENT to
            "Housing",
        Cle.CHAMP_LOYER to
            "Rent or loan payment",
        Cle.REGLAGES_PATRIMOINE to
            "Savings and net worth",
        Cle.CHAMP_EPARGNE_DISPONIBLE to
            "Available savings",
        Cle.CHAMP_PATRIMOINE_INVESTI to
            "Invested wealth",
        Cle.CHAMP_PROFIL_RISQUE to
            "Risk profile",
        Cle.REGLAGES_RISQUE_DETAIL to
            "%1\$s. Return used: %2\$s.",
        Cle.CHAMP_AGE_RETRAITE to
            "Age at end of working life",
        Cle.REGLAGES_INFLATION_TITRE to
            "Custom inflation",
        Cle.REGLAGES_INFLATION_SOUS to
            "Leave empty to use the local reference (%1\$s).",
        Cle.REGLAGES_INFLATION_AIDE to
            "Useful if your consumption basket moves differently from the average.",
        Cle.REGLAGES_APPARENCE to
            "Appearance",
        Cle.REGLAGES_ENREGISTRER to
            "Save my changes",
        Cle.REGLAGES_ENREGISTRE to
            "Changes saved, your analysis has been recalculated.",
        Cle.REGLAGES_SUIVI_TITRE to
            "Monthly tracking",
        Cle.REGLAGES_SUIVI_SOUS to
            "Saved automatically each time you open the app: your real curve builds month after month.",
        Cle.REGLAGES_SUIVI_BOUTON to
            "Update this month now",
        Cle.REGLAGES_RESET_TITRE to
            "Start over",
        Cle.REGLAGES_RESET_SOUS to
            "Erases the profile, bills, spending, debts, goals and history.",
        Cle.REGLAGES_RESET_BOUTON to
            "Reset everything",
        Cle.REGLAGES_RESET_CONFIRM_TITRE to
            "Erase everything?",
        Cle.REGLAGES_RESET_CONFIRM_MSG to
            "Your profile, bills, spending, debts, goals and history will be permanently deleted. This action cannot be undone.",
        Cle.REGLAGES_RESET_CONFIRM_BOUTON to
            "Delete permanently",
        Cle.REGLAGES_VERSION to
            "Version",
        Cle.REGLAGES_DONNEES to
            "Data",
        Cle.REGLAGES_DONNEES_VALEUR to
            "Stored on this device only",
        Cle.REGLAGES_HORS_CONNEXION to
            "MonBudget works entirely offline. No financial data ever leaves your phone.",
        Cle.ONB_ETAPE_SUR to
            "Step %1\$d of %2\$d",
        Cle.ONB_COMMENCER to
            "Get started",
        Cle.ONB_CONTINUER to
            "Continue",
        Cle.ONB_LANCER to
            "Run my analysis",
        Cle.ONB_REVENU_REQUIS to
            "Enter at least your monthly net income to continue.",
        Cle.ONB_BIENVENUE_TITRE to
            "Your money deserves better than a spreadsheet",
        Cle.ONB_BIENVENUE_TEXTE to
            "MonBudget works out what you can actually spend, what you must not touch, what to save and what to invest — taking into account your city, the inflation that applies there and the make-up of your household.",
        Cle.ONB_BIENVENUE_LISTE to
            "In eight questions, you will get:",
        Cle.ONB_PROMESSE_1 to
            "The exact amount you can spend this month, guilt-free",
        Cle.ONB_PROMESSE_2 to
            "The safety cushion your situation needs, quantified",
        Cle.ONB_PROMESSE_3 to
            "Where you really stand against your city's standard of living",
        Cle.ONB_PROMESSE_4 to
            "An action plan ranked by monthly gain",
        Cle.ONB_PRENOM to
            "Your first name (optional)",
        Cle.ONB_VILLE_TITRE to
            "Where do you live?",
        Cle.ONB_VILLE_TEXTE to
            "Cost of living, rents and inflation have nothing in common between two cities. This is what lets us compare you against the right benchmark rather than a national average that looks nothing like you.",
        Cle.ONB_VILLE_RECHERCHE to
            "Search for a city or country",
        Cle.ONB_VILLE_META to
            "%1\$s · index %2\$d",
        Cle.ONB_VILLE_REPERES to
            "Benchmarks for %1\$s",
        Cle.ONB_VILLE_LOYER_MEDIAN to
            "Median rent (1 person)",
        Cle.ONB_VILLE_PANIER to
            "Monthly vital basket",
        Cle.ONB_VILLE_REVENU_MEDIAN to
            "Median net income",
        Cle.ONB_VILLE_INFLATION to
            "Annual inflation",
        Cle.ONB_VILLE_ESTIMATION to
            "Estimated from national statistics. Your real figures will take over.",
        Cle.ONB_FOYER_TITRE to
            "Who lives on this budget?",
        Cle.ONB_FOYER_TEXTE to
            "A household of four does not spend four times what one person spends. MonBudget applies the consumption-unit scale to size your bare minimum accurately.",
        Cle.ONB_TON_AGE to
            "Your age",
        Cle.ONB_ADULTES to
            "Adults in the household",
        Cle.ONB_ENFANTS to
            "Dependent children",
        Cle.ONB_SITUATION_PRO to
            "Your working status",
        Cle.ONB_UC_TITRE to
            "Consumption units",
        Cle.ONB_UC_VALEUR to
            "%1\$s CU",
        Cle.ONB_UC_EXPLICATION to
            "The first adult counts as 1, each further adult as 0.5 and each child as 0.3.",
        Cle.ONB_REVENUS_TITRE to
            "What comes in each month",
        Cle.ONB_REVENUS_TEXTE to
            "We separate what is guaranteed from what is not. A budget built on uncertain bonuses collapses at the first lean quarter.",
        Cle.ONB_REVENU_NET_AIDE to
            "Salary, pension: what arrives every month.",
        Cle.ONB_REVENU_COMPL_AIDE to
            "Benefits, maintenance, rent received.",
        Cle.ONB_REVENU_VARIABLE to
            "Variable income (average)",
        Cle.ONB_REVENU_VARIABLE_AIDE to
            "Bonuses, contracts, commission: monthly average.",
        Cle.ONB_STABILITE_QUESTION to
            "How stable is your income?",
        Cle.ONB_STABILITE_DETAIL to
            "Only %1\$s of your variable income will be kept in the analysis, and your emergency fund will target %2\$s of expenses.",
        Cle.ONB_LOGEMENT_TITRE to
            "Your housing",
        Cle.ONB_LOGEMENT_TEXTE to
            "It is almost always the line that decides everything else. Beyond 33% of income, no trade-off elsewhere manages to compensate.",
        Cle.ONB_TA_SITUATION to
            "Your situation",
        Cle.ONB_LOYER to
            "Rent or loan payment",
        Cle.ONB_CHARGES_LOGEMENT_AIDE to
            "Water, energy, service charges, property tax spread monthly. Do not repeat them in your itemised expenses.",
        Cle.ONB_EPARGNE_TITRE to
            "What you already have",
        Cle.ONB_EPARGNE_TEXTE to
            "Your existing savings decide whether you must protect yourself first or can already put your money to work. That determines the whole strategy.",
        Cle.ONB_EPARGNE_AIDE to
            "What you can free up within 48 hours: accounts, savings books.",
        Cle.ONB_PATRIMOINE_INVESTI to
            "Wealth already invested",
        Cle.ONB_PATRIMOINE_AIDE to
            "Long-term holdings: shares, funds, life insurance, net rental property.",
        Cle.ONB_RISQUE_TITRE to
            "Your relationship with risk",
        Cle.ONB_RISQUE_TEXTE to
            "This is not about courage but about horizon. The further away the date you will need this money, the more short-term swings stop mattering.",
        Cle.ONB_RISQUE_QUESTION to
            "When you think about your investments",
        Cle.ONB_RISQUE_DETAIL to
            "%1\$s. Annual return used for the projection: %2\$s.",
        Cle.ONB_AGE_RETRAITE to
            "Target age to stop working",
        Cle.ONB_HORIZON_TITRE to
            "Investment horizon",
        Cle.ONB_HORIZON_CONFORTABLE to
            "Comfortable horizon: you can accept market swings without ever being forced to sell at the wrong time.",
        Cle.ONB_HORIZON_COURT to
            "Short horizon: risk exposure will be deliberately reduced in the proposed allocation.",
        Cle.ONB_RECAP_TITRE to
            "All set",
        Cle.ONB_RECAP_TEXTE to
            "Here is what MonBudget kept. You can adjust everything at any time from the Budget tab.",
        Cle.ONB_RECAP_VILLE to
            "Reference city",
        Cle.ONB_RECAP_FOYER to
            "Household",
        Cle.ONB_RECAP_FOYER_VALEUR to
            "%1\$d %2\$s · %3\$s CU",
        Cle.ONB_PERSONNE to
            "person",
        Cle.ONB_PERSONNES to
            "people",
        Cle.ONB_RECAP_INFLATION to
            "Inflation used",
        Cle.ONB_PREREMPLIR_TITRE to
            "Pre-fill my expenses",
        Cle.ONB_PREREMPLIR_TEXTE to
            "MonBudget suggests amounts calibrated on %1\$s and the size of your household. Correcting a figure is far quicker than inventing one.",
        Cle.CONS_DEFICIT_TITRE to
            "Close a %1\$s monthly gap",
        Cle.CONS_DEFICIT_EXPL to
            "As long as your expenses exceed your income, no budgeting method can work. Only three levers act at that scale: housing, loan payments, and income.",
        Cle.CONS_DEFICIT_ACTION to
            "This week, put numbers on what extending your loan terms, house sharing or moving, and a pay rise request would each free up. Keep the combination that covers the %1\$s.",
        Cle.CONS_REVOLVING_TITRE to
            "Clear \"%1\$s\" as absolute priority",
        Cle.CONS_REVOLVING_EXPL to
            "At %1\$s, this debt costs you %2\$s a month in pure interest. On the %3\$s still outstanding, that is %4\$s a year repaying nothing.",
        Cle.CONS_REVOLVING_ACTION to
            "Ask to refinance this line with a plain personal loan: the rate is structurally three to four times lower.",
        Cle.CONS_PREMIER_MOIS_TITRE to
            "Build a first month of reserve",
        Cle.CONS_PREMIER_MOIS_EXPL to
            "Going from zero to one month of expenses is the most rewarding safety gain of your whole financial life: it removes the automatic recourse to credit at the first surprise.",
        Cle.CONS_PREMIER_MOIS_ACTION to
            "Open a dedicated savings account and set up an automatic transfer of %1\$s the day after you are paid. Target: %2\$s.",
        Cle.CONS_DETTE_CHERE_TITRE to
            "Repay \"%1\$s\" early",
        Cle.CONS_DETTE_CHERE_EXPL to
            "Repaying a debt at %1\$s is equivalent to a guaranteed investment at the same rate, tax free and risk free. Your invested portfolio targets %2\$s, with risk.",
        Cle.CONS_DETTE_CHERE_ACTION to
            "Redirect the investment envelope into early repayment for as long as this debt's rate exceeds your expected return.",
        Cle.CONS_LOGEMENT_TITRE to
            "Bring housing under 33% of your income",
        Cle.CONS_LOGEMENT_EXPL to
            "Your housing weighs %1\$s. The %2\$s monthly excess amounts to %3\$s a year entirely consumed, building no wealth.",
        Cle.CONS_LOGEMENT_ACTION_PROPRIETAIRE to
            "Get quotes for refinancing or extending the term: on a mortgage, a few extra years free up cash immediately.",
        Cle.CONS_LOGEMENT_ACTION_LOCATAIRE to
            "Compare the local market: in %1\$s, the median rent per consumption unit is %2\$s.",
        Cle.CONS_ABONNEMENTS_TITRE to
            "Audit your subscriptions",
        Cle.CONS_ABONNEMENTS_EXPL to
            "Your non-essential commitments come to %1\$s a month. An audit typically removes a third of them without any felt loss, because part of it is no longer really used.",
        Cle.CONS_ABONNEMENTS_ACTION to
            "List every subscription and note when you last used it. Cancel anything older than two months: around %1\$s a month recovered.",
        Cle.CONS_CONCURRENCE_TITRE to
            "Put your contracts out to tender",
        Cle.CONS_CONCURRENCE_EXPL to
            "Insurance, energy and telecom come to %1\$s a month for you. These are barely differentiated contracts, where loyalty is systematically treated worse than a new sign-up.",
        Cle.CONS_CONCURRENCE_ACTION_UN to
            "Get three quotes for this contract. Typical gain: %1\$s a month, with no change in service level.",
        Cle.CONS_CONCURRENCE_ACTION to
            "Get three quotes on each of these %1\$d contracts. Typical gain: %2\$s a month, with no change in service level.",
        Cle.CONS_PROVISION_TITRE to
            "Set aside for your non-monthly charges",
        Cle.CONS_PROVISION_EXPL to
            "%1\$s a month corresponds to yearly or quarterly bills. Left unprovisioned, they create disaster months that make the budget feel out of control.",
        Cle.CONS_PROVISION_ACTION to
            "Open a provision account and transfer %1\$s every month. Big bills become non-events.",
        Cle.CONS_AUTOMATISER_TITRE to
            "Automate saving on payday",
        Cle.CONS_AUTOMATISER_EXPL to
            "You are %1\$s a month short of your target saving rate. End-of-month saving almost always fails: what is left after living is structurally nil.",
        Cle.CONS_AUTOMATISER_ACTION to
            "Set up an automatic transfer on payday. You will live on what is left, and after two months you will not notice.",
        Cle.CONS_LIQUIDITE_TITRE to
            "Put %1\$s of idle cash to work",
        Cle.CONS_LIQUIDITE_EXPL to
            "Your liquid savings far exceed your safety needs. Parked at %1\$s while your profile targets %2\$s, that money costs you %3\$s a month in forgone return.",
        Cle.CONS_LIQUIDITE_ACTION to
            "Move the surplus gradually into your investment envelope, in staggered instalments to smooth the entry point.",
        Cle.CONS_PREMIER_INVEST_TITRE to
            "Open your first investment envelope",
        Cle.CONS_PREMIER_INVEST_EXPL to
            "Your safety is secured and you have %1\$s of horizon left. Duration drives performance, not timing: every year of waiting is a year of compounding lost for good.",
        Cle.CONS_PREMIER_INVEST_ACTION to
            "Start with a scheduled %1\$s a month into a diversified, low-fee vehicle.",
        Cle.CONS_REVALORISATION_TITRE to
            "Ask for a rise of at least %1\$s",
        Cle.CONS_REVALORISATION_EXPL to
            "In %1\$s, inflation raises your bare minimum by %2\$s over twelve months. Income that is not adjusted is income that falls.",
        Cle.CONS_REVALORISATION_ACTION to
            "Prepare your case with the exact figure: you are not asking for a raise, you are asking to keep your real pay.",
        Cle.CONS_BASCULE_TITRE to
            "Your budget tips in %1\$s",
        Cle.CONS_BASCULE_EXPL to
            "Extending the current trend — inflation at %1\$s, income growing %2\$s — your margin turns negative at month %3\$d. So you have %4\$s to act without pressure.",
        Cle.CONS_BASCULE_ACTION to
            "Tackle the heaviest line of your bare minimum now rather than waiting until you are forced to.",
        Cle.CONS_RETRAITE_TITRE to
            "Speed up your retirement preparation",
        Cle.CONS_RETRAITE_EXPL to
            "You have %1\$s of compounding left. At your age, the window where time does most of the work is closing: monthly effort becomes the dominant factor.",
        Cle.CONS_RETRAITE_ACTION to
            "Aim for %1\$s a month of extra investment to reach two years of income in invested capital.",
        Cle.CONS_OBJECTIF_TITRE to
            "Give your saving a destination",
        Cle.CONS_OBJECTIF_EXPL to
            "Saving without a named goal does not last: the first hard trade-off takes it all. An amount, a date, a name.",
        Cle.CONS_OBJECTIF_ACTION to
            "Create a first goal in the Goals tab. At %1\$s a month, you gather %2\$s in a year.",
        Cle.CONS_TAMPON_TITRE to
            "Pay yourself a fixed salary from a buffer account",
        Cle.CONS_TAMPON_EXPL to
            "Your income varies from month to month. Steering a budget on an irregular flow is nearly impossible: good months fund habits that bad months can no longer sustain.",
        Cle.CONS_TAMPON_ACTION to
            "Land your receipts in a buffer account and transfer yourself a fixed %1\$s each month to your current account.",
        Cle.VILLE_MOYENNE to
            "Mid-sized town",
        Cle.ZONE_RURALE to
            "Rural area",
        Cle.SUGG_ALIMENTATION to
            "Grocery shopping",
        Cle.SUGG_TRANSPORT to
            "Transport",
        Cle.SUGG_TELECOM to
            "Phone and internet",
        Cle.SUGG_ENERGIE to
            "Electricity, gas and water",
        Cle.SUGG_ASSURANCE to
            "Home insurance",
        Cle.SUGG_SANTE to
            "Health cover",
        Cle.SUGG_ABONNEMENTS to
            "Subscriptions and leisure",
        Cle.REGLAGES_LANGUE_TITRE to
            "Language",
        Cle.REGLAGES_LANGUE_SOUS to
            "MonBudget speaks four languages. The choice applies to the whole app, independently of your phone's language.",
        Cle.LANGUE_SYSTEME to
            "Follow the system",
        Cle.LANGUE_FRANCAIS to
            "Français",
        Cle.LANGUE_ANGLAIS to
            "English",
        Cle.LANGUE_ESPAGNOL to
            "Español",
        Cle.LANGUE_PORTUGAIS to
            "Português",
        Cle.REGLAGES_LICENCE to
            "License",
        Cle.REGLAGES_LICENCE_VALEUR to
            "Free and open source, GPL-3.0",
        Cle.REGLAGES_SOURCE to
            "Country data",
        Cle.REGLAGES_SOURCE_VALEUR to
            "World Bank, CC BY 4.0",
        Cle.SAUV_TITRE to
            "Backup",
        Cle.SAUV_SOUS to
            "Save all your data to a file, to change phones or reinstall the app.",
        Cle.SAUV_EXPORTER to
            "Save a backup",
        Cle.SAUV_IMPORTER to
            "Restore a backup",
        Cle.SAUV_DEJA to
            "I already have a backup",
        Cle.SAUV_EN_CLAIR to
            "This file contains your income and spending, without a password. Keep it somewhere safe and do not share it.",
        Cle.SAUV_EXPORT_OK to
            "Backup saved.",
        Cle.SAUV_EXPORT_ECHEC to
            "The backup could not be saved. Try another folder.",
        Cle.SAUV_IMPORT_OK to
            "Your data has been restored.",
        Cle.SAUV_INVALIDE to
            "This file is not a MonBudget backup, or it is damaged. Nothing was changed.",
        Cle.SAUV_TROP_RECENTE to
            "This backup comes from a newer version. Update MonBudget first.",
        Cle.SAUV_SANS_SELECTEUR to
            "This phone has no app to choose a file.",
        Cle.SAUV_CONFIRM_TITRE to
            "Restore this backup?",
        Cle.SAUV_CONFIRM_MSG to
            "The app's current data will be replaced. This cannot be undone.",
        Cle.SAUV_CONFIRM_BOUTON to
            "Restore",
        Cle.SAUV_DATE to
            "Date",
        Cle.CATDEP_RESTAURANT to
            "Eating out",
        Cle.CATDEP_SORTIES to
            "Going out",
        Cle.CATDEP_ACHATS to
            "Shopping",
        Cle.CATDEP_LOISIRS to
            "Leisure",
        Cle.CATDEP_TRAJETS to
            "Getting around",
        Cle.CATDEP_CADEAUX to
            "Gifts",
        Cle.CATDEP_AUTRE to
            "Other",
        Cle.JOUR_RESTE to
            "Left for today",
        Cle.JOUR_DEPASSE to
            "Over today by",
        Cle.JOUR_ENSUITE to
            "From tomorrow: %1\$s a day to stay within your budget.",
        Cle.JOUR_MOIS_SUR to
            "%1\$s spent out of %2\$s",
        Cle.JOUR_COMPTE_DEPUIS to
            "Counted from %1\$s, your first entry.",
        Cle.JOUR_BOUTON to
            "Log an expense",
        Cle.JOUR_DETAIL to
            "See details",
        Cle.RYTHME_VIDE to
            "Log outings, shopping and leisure. Rent, groceries and bills are already counted: no need to add them.",
        Cle.RYTHME_OBSERVATION to
            "A few more days of entries and MonBudget can forecast your month end.",
        Cle.RYTHME_MAITRISE to
            "At this pace, you end the month with about %1\$s to spare.",
        Cle.RYTHME_JUSTE to
            "At this pace, you end the month right on budget.",
        Cle.RYTHME_RISQUE to
            "At this pace, your free budget runs out around %1\$s. Stay under %2\$s a day to make it last.",
        Cle.RYTHME_DEPASSE to
            "Free budget exceeded by %1\$s. What you spend now comes out of your savings.",
        Cle.RYTHME_DEFICIT to
            "Your bills already exceed your income: no free budget this month. Logging expenses helps you see where to act.",
        Cle.DEPENSE_NOUVELLE to
            "New expense",
        Cle.DEPENSE_MODIFIER to
            "Edit expense",
        Cle.DEPENSE_NOTE to
            "Note (optional)",
        Cle.DEPENSE_QUAND to
            "When",
        Cle.DEPENSE_HABITUELLES to
            "Your usuals",
        Cle.QUAND_AUJOURDHUI to
            "Today",
        Cle.QUAND_HIER to
            "Yesterday",
        Cle.QUAND_AVANT_HIER to
            "Two days ago",
        Cle.BUDGET_ONGLET_DEPENSES to
            "Spending",
        Cle.DEPENSES_TITRE to
            "Your month so far",
        Cle.DEPENSES_BUDGET to
            "Free budget",
        Cle.DEPENSES_TOTAL to
            "Already spent",
        Cle.DEPENSES_PREVISION to
            "Month-end forecast",
        Cle.DEPENSES_MOIS_PRECEDENT to
            "Last month",
        Cle.DEPENSES_VIDE_TITRE to
            "Nothing logged this month",
    )
}
