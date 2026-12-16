package app.monbudget.android.domain.i18n

import java.util.Locale

/** Français — langue de référence de l'application. Fichier généré depuis la table de traduction. */
internal object TextesFr : Textes {

    override val locale: Locale = Locale.forLanguageTag("fr")

    override fun gabarit(cle: Cle): String = gabarits.getValue(cle)

    private val gabarits: Map<Cle, String> = mapOf(
        Cle.DUREE_IMMEDIAT to
            "immédiat",
        Cle.DUREE_MOIS to
            "%1\$d mois",
        Cle.DUREE_UN_MOIS to
            "1 mois",
        Cle.DUREE_ANS to
            "%1\$d ans",
        Cle.DUREE_UN_AN to
            "1 an",
        Cle.DUREE_ANS_ET_MOIS to
            "%1\$s et %2\$s",
        Cle.MOIS_UNITE to
            "%1\$s mois",
        Cle.ANNEES_UNITE to
            "%1\$s an(s)",
        Cle.SOCLE_JUSTIFICATION to
            "Le minimum vital de ton foyer représente %1\$s de ton revenu, soit %2\$s par mois %3\$s. %4\$s",
        Cle.SOCLE_FOYER_SEUL to
            "pour une personne seule",
        Cle.SOCLE_FOYER_PLURIEL to
            "pour un foyer de %1\$d personnes",
        Cle.SOCLE_COMMENTAIRE_TRES_ELEVE to
            "C'est très élevé : il ne reste presque rien pour absorber le moindre imprévu.",
        Cle.SOCLE_COMMENTAIRE_ELEVE to
            "C'est au-dessus de la zone confortable, ta marge de manœuvre est étroite.",
        Cle.SOCLE_COMMENTAIRE_CONFORTABLE to
            "Tu gardes une vraie latitude pour piloter le reste de ton budget.",
        Cle.IMPREVUS_BASE to
            "Cette enveloppe absorbe ce que personne ne prévoit : panne, santé, déplacement d'urgence. Elle est calibrée à %1\$s par mois compte tenu de ta situation.",
        Cle.IMPREVUS_AVEC_RECONSTITUTION to
            "%1\$s On y ajoute %2\$s pour porter ton fonds d'urgence à %3\$s de charges.",
        Cle.IMPREVUS_DEJA_COMPLET to
            "%1\$s Ton fonds d'urgence est déjà au niveau visé, aucun effort de rattrapage n'est nécessaire.",
        Cle.EPARGNE_AUCUNE to
            "Aucune épargne de précaution n'est allouée ce mois-ci : la priorité va d'abord à l'équilibre de ton budget.",
        Cle.EPARGNE_SECURISATION to
            "Argent disponible sous 48 h, sans risque de perte. C'est la brique qui te rend indépendant du découvert. Rendement de référence local : %1\$s.",
        Cle.EPARGNE_LIQUIDITE to
            "Poche de liquidité pour tes projets à moins de cinq ans et les opportunités. Rendement de référence local : %1\$s.",
        Cle.INVEST_PREMATURE to
            "Investir n'a pas de sens avant d'avoir un matelas : un marché baissier au mauvais moment t'obligerait à vendre à perte. On y reviendra dès que ta réserve couvrira un mois de charges.",
        Cle.INVEST_BRIDE_DETTE to
            "Volontairement bridé : ta dette « %1\$s » coûte %2\$s par an. La rembourser est un placement garanti à ce taux, ce qu'aucun marché n'offre sans risque.",
        Cle.INVEST_HORIZON_COURT to
            "Horizon court (%1\$s) : l'exposition au risque est réduite pour éviter d'avoir à vendre au plus bas.",
        Cle.INVEST_LONG_TERME to
            "Capital orienté long terme sur %1\$s, avec %2\$s de ton épargne longue exposée aux marchés — cohérent avec ton profil %3\$s.",
        Cle.LIBRE_AVEC_ABONNEMENTS to
            "Tu peux dépenser %1\$s sans déséquilibrer ton budget, mais %2\$s sont déjà captés par tes abonnements. Il te reste réellement %3\$s par jour.",
        Cle.LIBRE_SIMPLE to
            "Tu peux dépenser %1\$s ce mois-ci, soit %2\$s par jour, sans compromettre ta sécurité ni tes objectifs. Ce montant est fait pour être dépensé.",
        Cle.DECOUVERT_JUSTIFICATION to
            "Tes charges incompressibles dépassent ton revenu de %1\$s par mois, soit %2\$s par an. Aucune épargne n'est possible tant que cet écart n'est pas refermé.",
        Cle.LIGNE_REVENU_REFERENCE to
            "Revenu de référence",
        Cle.LIGNE_SOCLE_VITAL to
            "Socle vital",
        Cle.LIGNE_PROVISION_ALEAS to
            "Provision aléas et réparations",
        Cle.LIGNE_RECONSTITUTION to
            "Reconstitution du fonds d'urgence",
        Cle.LIGNE_CHARGES_LISSEES to
            "dont charges non mensuelles déjà lissées",
        Cle.LIGNE_ABONNEMENTS_ENGAGES to
            "Abonnements et loisirs déjà engagés",
        Cle.LIGNE_DISPONIBLE_QUOTIDIEN to
            "Réellement disponible au quotidien",
        Cle.LIGNE_LOYER_MENSUALITE to
            "Loyer / mensualité",
        Cle.LIGNE_CHARGES_LOGEMENT to
            "Charges du logement",
        Cle.LIGNE_CHARGES_ESSENTIELLES to
            "Charges fixes essentielles",
        Cle.LIGNE_VIE_COURANTE to
            "Vie courante incompressible",
        Cle.LIGNE_REMBOURSEMENT_DETTES to
            "Remboursement de dettes",
        Cle.IND_LOGEMENT_AUCUN to
            "Aucun coût de logement déclaré : ta structure de budget est atypiquement légère.",
        Cle.IND_LOGEMENT_CRITIQUE to
            "Ton logement absorbe %1\$s de tes revenus. Au-delà de 45 %%, aucun arbitrage sur le reste du budget ne peut compenser : c'est la ligne à traiter en priorité.",
        Cle.IND_LOGEMENT_ALERTE to
            "À %1\$s, tu dépasses le seuil de 33 %% communément retenu. Chaque point au-dessus, c'est %2\$s de moins par mois pour vivre.",
        Cle.IND_LOGEMENT_SAIN to
            "À %1\$s, ton logement reste dans une zone saine qui laisse respirer le reste du budget.",
        Cle.IND_ENDETTEMENT_AUCUN to
            "Tu n'as aucune mensualité de crédit. C'est une liberté rare, préserve-la.",
        Cle.IND_ENDETTEMENT_CRITIQUE to
            "%1\$s de tes revenus partent en remboursements. Tu es en zone de surendettement : un incident de revenu deviendrait immédiatement un défaut.",
        Cle.IND_ENDETTEMENT_ALERTE to
            "%1\$s de remboursements, au-dessus du plafond prudentiel de 35 %%. Tout nouveau crédit te serait refusé, et à raison.",
        Cle.IND_ENDETTEMENT_SAIN to
            "%1\$s de remboursements : tu restes sous le plafond de 35 %%, avec de la capacité d'emprunt disponible si un projet le justifie.",
        Cle.IND_CHARGES_BASE to
            "Tes engagements récurrents mobilisent %1\$s de ton revenu avant même que tu aies décidé quoi que ce soit. %2\$s",
        Cle.IND_CHARGES_RIGIDE to
            "C'est ce qui rend ton budget rigide : tu ne peux plus t'adapter vite en cas de coup dur.",
        Cle.IND_CHARGES_SOUPLE to
            "Cette souplesse est ton meilleur amortisseur en cas d'imprévu.",
        Cle.IND_EPARGNE_AUCUNE_ATTENDUE to
            "Aucune épargne n'est attendue de toi tant que ton budget n'est pas à l'équilibre.",
        Cle.IND_EPARGNE_AU_NIVEAU to
            "Tu mets de côté %1\$s de tes revenus, au niveau visé de %2\$s pour ton âge et ton niveau de vie local.",
        Cle.IND_EPARGNE_SOUS_CIBLE to
            "Tu épargnes %1\$s contre %2\$s visés. L'écart représente %3\$s de patrimoine non constitué sur une année.",
        Cle.IND_AUTONOMIE_CRITIQUE to
            "Si tes revenus s'arrêtaient demain, tu tiendrais %1\$s. C'est la vulnérabilité la plus coûteuse de ton budget : sans réserve, chaque imprévu se paie à crédit.",
        Cle.IND_AUTONOMIE_PARTIELLE to
            "Tu tiendrais %1\$s sans revenu. La cible pour ta situation est %2\$s, soit %3\$s de réserve.",
        Cle.IND_AUTONOMIE_COMPLETE to
            "Tu tiendrais %1\$s sans le moindre revenu. Ton fonds d'urgence est constitué : tu peux négocier, refuser, attendre.",
        Cle.IND_RESTE_A_VIVRE to
            "Une fois tout le nécessaire payé, il te reste %1\$s par unité de consommation. La médiane à %2\$s est de %3\$s.",
        Cle.IND_RESILIENCE_TENDUE to
            "Ton budget est déjà en tension : toute hausse de prix creuse directement le déficit.",
        Cle.IND_RESILIENCE_MARGE to
            "Tes charges pourraient augmenter de %1\$s avant que ton budget ne bascule en déficit. Avec une inflation locale de %2\$s, cela te laisse %3\$s avant de devoir agir, à revenu constant.",
        Cle.IND_PATRIMOINE_NEGATIF to
            "Ton patrimoine net est négatif : tes dettes dépassent ce que tu possèdes. Le désendettement doit primer sur tout projet.",
        Cle.IND_PATRIMOINE_REPERE to
            "Ton patrimoine net vaut %1\$s de revenu. Le repère pour %2\$d ans est de %3\$s.",
        Cle.PILIER_LIQUIDITE to
            "Liquidité",
        Cle.PILIER_LIQUIDITE_NOTE to
            "Ta capacité à encaisser un coup dur sans emprunter.",
        Cle.PILIER_EPARGNE to
            "Épargne",
        Cle.PILIER_EPARGNE_NOTE to
            "Ce que tu transformes chaque mois en patrimoine.",
        Cle.PILIER_ENDETTEMENT to
            "Endettement",
        Cle.PILIER_ENDETTEMENT_NOTE to
            "Le poids des engagements passés sur tes revenus présents.",
        Cle.PILIER_LOGEMENT to
            "Logement",
        Cle.PILIER_LOGEMENT_NOTE to
            "Le poste qui structure tout le reste du budget.",
        Cle.PILIER_RESILIENCE to
            "Résilience",
        Cle.PILIER_RESILIENCE_NOTE to
            "Ta capacité à absorber la hausse des prix sans basculer.",
        Cle.PILIER_PATRIMOINE to
            "Patrimoine",
        Cle.PILIER_PATRIMOINE_NOTE to
            "L'avance que tu as prise sur ton horizon de vie.",
        Cle.MENTION_EXCELLENTE to
            "Excellente santé financière",
        Cle.MENTION_SOLIDE to
            "Situation solide",
        Cle.MENTION_CORRECTE to
            "Équilibre correct",
        Cle.MENTION_FRAGILE to
            "Équilibre fragile",
        Cle.MENTION_TENDUE to
            "Situation tendue",
        Cle.MENTION_CRITIQUE to
            "Situation critique",
        Cle.SCORE_RESUME to
            "Ton point fort est %1\$s. Le levier le plus rentable aujourd'hui est %2\$s : c'est là que le moindre effort fera bouger ton score le plus vite.",
        Cle.ALERTE_DEFICIT_TITRE to
            "Budget structurellement déficitaire",
        Cle.ALERTE_DEFICIT_MSG to
            "Il te manque %1\$s chaque mois pour couvrir tes charges incompressibles. Ce n'est pas un problème de discipline : c'est un problème d'équation. Il faut agir sur le loyer, les dettes ou les revenus.",
        Cle.ALERTE_REVOLVING_TITRE to
            "Crédit renouvelable ou découvert actif",
        Cle.ALERTE_REVOLVING_MSG to
            "Ces dettes te coûtent %1\$s d'intérêts par mois, soit %2\$s par an, sans rien rembourser du capital. C'est la ligne à éteindre avant toute autre.",
        Cle.ALERTE_SANS_MATELAS_TITRE to
            "Aucun matelas de sécurité",
        Cle.ALERTE_SANS_MATELAS_MSG to
            "Ta réserve couvre %1\$s de charges. Une panne de voiture ou un mois sans revenu se transformerait immédiatement en dette.",
        Cle.ALERTE_LOGEMENT_TITRE to
            "Logement au-dessus du seuil de soutenabilité",
        Cle.ALERTE_LOGEMENT_MSG to
            "Tu paies %1\$s de plus par mois que le seuil de 33 %%. Sur cinq ans, cela représente %2\$s qui ne construisent aucun patrimoine.",
        Cle.ALERTE_ENDETTEMENT_TITRE to
            "Taux d'endettement au-dessus de 35 %",
        Cle.ALERTE_ENDETTEMENT_MSG to
            "À %1\$s, tu es au-delà du plafond retenu par les prêteurs. Un rachat de crédits ou un allongement de durée peut te redonner de l'air immédiatement.",
        Cle.ALERTE_DETTE_CHERE_TITRE to
            "Dette coûteuse : %1\$s",
        Cle.ALERTE_DETTE_CHERE_MSG to
            "À %1\$s par an, chaque unité remboursée par anticipation te rapporte plus, et sans risque, que n'importe quel placement. Coût actuel : %2\$s par mois.",
        Cle.ALERTE_ABONNEMENTS_TITRE to
            "Abonnements en surpoids",
        Cle.ALERTE_ABONNEMENTS_MSG to
            "Tes engagements non essentiels pèsent %1\$s par mois, soit %2\$s de tes revenus. C'est le gisement d'économies le plus rapide à mobiliser.",
        Cle.ALERTE_INFLATION_TITRE to
            "Inflation élevée à %1\$s",
        Cle.ALERTE_INFLATION_MSG to
            "À %1\$s par an, ton socle vital augmentera de %2\$s par mois d'ici douze mois si rien ne bouge. Ton revenu doit suivre, sinon ta marge fond.",
        Cle.ALERTE_DOUBLON_TITRE to
            "Risque de double comptage",
        Cle.ALERTE_DOUBLON_MSG to
            "Tu as renseigné des charges de logement dans ton profil et des charges d'énergie ou de logement dans ta liste. Vérifie que la même dépense n'est pas comptée deux fois, sinon l'analyse te croit plus contraint que tu ne l'es.",
        Cle.ALERTE_REVENUS_VARIABLES_TITRE to
            "Revenus fortement variables",
        Cle.ALERTE_REVENUS_VARIABLES_MSG to
            "Une part importante de tes revenus n'est pas garantie. L'analyse ne retient que %1\$s de cette part variable pour éviter de bâtir ton budget sur du sable.",
        Cle.ALERTE_FONDS_COMPLET_TITRE to
            "Fonds d'urgence au complet",
        Cle.ALERTE_FONDS_COMPLET_MSG to
            "Tu couvres %1\$s de charges. Tu peux désormais investir sereinement : c'est cette réserve qui te permettra de ne jamais vendre au mauvais moment.",
        Cle.ALERTE_EPARGNE_CIBLE_TITRE to
            "Effort d'épargne au niveau visé",
        Cle.ALERTE_EPARGNE_CIBLE_MSG to
            "Tu transformes %1\$s de tes revenus en patrimoine, soit %2\$s par mois. Maintenu dix ans, cet effort change la nature de ta situation.",
        Cle.ALERTE_NIVEAU_VIE_TITRE to
            "Niveau de vie confortable pour %1\$s",
        Cle.ALERTE_NIVEAU_VIE_MSG to
            "Ton reste à vivre dépasse de %1\$s la médiane locale. Cette avance est exactement ce qu'il faut convertir en patrimoine avant qu'elle ne se transforme en train de vie.",
        Cle.COMPARAISON_REVENU_BIEN_SUPERIEUR to
            "Tu gagnes nettement plus que la médiane de %1\$s. ",
        Cle.COMPARAISON_REVENU_SUPERIEUR to
            "Tu gagnes un peu plus que la médiane de %1\$s. ",
        Cle.COMPARAISON_REVENU_MEDIAN to
            "Tu te situes autour de la médiane de %1\$s. ",
        Cle.COMPARAISON_REVENU_INFERIEUR to
            "Tu gagnes moins que la médiane de %1\$s. ",
        Cle.COMPARAISON_LOYER_CHER to
            "En revanche, ton logement coûte nettement plus cher que la moyenne locale : c'est là que part ton avantage.",
        Cle.COMPARAISON_LOYER_BON_MARCHE to
            "Et ton logement te coûte bien moins cher que la moyenne locale, ce qui est un avantage structurel considérable.",
        Cle.COMPARAISON_LOYER_ALIGNE to
            "Ton coût de logement est aligné sur le marché local.",
        Cle.SITUATION_ETUDIANT to
            "Étudiant",
        Cle.SITUATION_SALARIE to
            "Salarié",
        Cle.SITUATION_FONCTIONNAIRE to
            "Fonctionnaire",
        Cle.SITUATION_INDEPENDANT to
            "Indépendant / freelance",
        Cle.SITUATION_ENTREPRENEUR to
            "Entrepreneur",
        Cle.SITUATION_RETRAITE to
            "Retraité",
        Cle.SITUATION_SANS_EMPLOI to
            "Sans emploi",
        Cle.STABILITE_TRES_STABLE to
            "Très stable",
        Cle.STABILITE_TRES_STABLE_DETAIL to
            "Très stable (CDI, fonction publique)",
        Cle.STABILITE_STABLE to
            "Stable",
        Cle.STABILITE_STABLE_DETAIL to
            "Stable (CDI avec primes)",
        Cle.STABILITE_VARIABLE to
            "Variable",
        Cle.STABILITE_VARIABLE_DETAIL to
            "Variable (CDD, intérim, commissions)",
        Cle.STABILITE_TRES_VARIABLE to
            "Très variable",
        Cle.STABILITE_TRES_VARIABLE_DETAIL to
            "Très variable (freelance, saisonnier)",
        Cle.LOGEMENT_LOCATAIRE to
            "Locataire",
        Cle.LOGEMENT_COLOCATION to
            "Colocation",
        Cle.LOGEMENT_PROPRIETAIRE_CREDIT to
            "Propriétaire avec crédit",
        Cle.LOGEMENT_PROPRIETAIRE_SANS_CREDIT to
            "Propriétaire sans crédit",
        Cle.LOGEMENT_HEBERGE to
            "Hébergé à titre gratuit",
        Cle.RISQUE_PRUDENT to
            "Prudent",
        Cle.RISQUE_PRUDENT_DESC to
            "Je veux d'abord ne rien perdre",
        Cle.RISQUE_EQUILIBRE to
            "Équilibré",
        Cle.RISQUE_EQUILIBRE_DESC to
            "J'accepte des variations modérées",
        Cle.RISQUE_DYNAMIQUE to
            "Dynamique",
        Cle.RISQUE_DYNAMIQUE_DESC to
            "Je vise la performance long terme",
        Cle.RISQUE_OFFENSIF to
            "Offensif",
        Cle.RISQUE_OFFENSIF_DESC to
            "Je supporte de fortes variations",
        Cle.PERIODICITE_MENSUELLE to
            "Mensuelle",
        Cle.PERIODICITE_BIMESTRIELLE to
            "Tous les 2 mois",
        Cle.PERIODICITE_TRIMESTRIELLE to
            "Trimestrielle",
        Cle.PERIODICITE_SEMESTRIELLE to
            "Semestrielle",
        Cle.PERIODICITE_ANNUELLE to
            "Annuelle",
        Cle.CATEGORIE_LOGEMENT to
            "Logement",
        Cle.CATEGORIE_ENERGIE to
            "Énergie & eau",
        Cle.CATEGORIE_ASSURANCE to
            "Assurances",
        Cle.CATEGORIE_SANTE to
            "Santé & mutuelle",
        Cle.CATEGORIE_TRANSPORT to
            "Transport",
        Cle.CATEGORIE_TELECOM to
            "Téléphone & internet",
        Cle.CATEGORIE_ALIMENTATION to
            "Alimentation",
        Cle.CATEGORIE_IMPOTS to
            "Impôts & taxes",
        Cle.CATEGORIE_EDUCATION to
            "Éducation & garde",
        Cle.CATEGORIE_CREDIT to
            "Crédits",
        Cle.CATEGORIE_ABONNEMENT to
            "Abonnements & loisirs",
        Cle.CATEGORIE_SPORT to
            "Sport & bien-être",
        Cle.CATEGORIE_DONS to
            "Dons & soutien familial",
        Cle.CATEGORIE_AUTRE to
            "Autre",
        Cle.DETTE_IMMOBILIER to
            "Crédit immobilier",
        Cle.DETTE_CONSOMMATION to
            "Crédit consommation",
        Cle.DETTE_AUTO to
            "Crédit auto",
        Cle.DETTE_RENOUVELABLE to
            "Crédit renouvelable",
        Cle.DETTE_ETUDIANT to
            "Prêt étudiant",
        Cle.DETTE_DECOUVERT to
            "Découvert bancaire",
        Cle.DETTE_FAMILLE to
            "Dette familiale / privée",
        Cle.DETTE_AUTRE to
            "Autre dette",
        Cle.OBJECTIF_FONDS_URGENCE to
            "Fonds d'urgence",
        Cle.OBJECTIF_DETTE to
            "Remboursement anticipé",
        Cle.OBJECTIF_IMMOBILIER to
            "Apport immobilier",
        Cle.OBJECTIF_PROJET to
            "Projet (voyage, équipement)",
        Cle.OBJECTIF_RETRAITE to
            "Retraite",
        Cle.OBJECTIF_AUTRE to
            "Autre",
        Cle.ENVELOPPE_INTOUCHABLE to
            "Intouchable",
        Cle.ENVELOPPE_INTOUCHABLE_SOUS to
            "Ce que tu ne peux pas ne pas payer",
        Cle.ENVELOPPE_IMPREVUS to
            "Imprévus",
        Cle.ENVELOPPE_IMPREVUS_SOUS to
            "Le coussin qui absorbe les chocs",
        Cle.ENVELOPPE_EPARGNE to
            "À placer",
        Cle.ENVELOPPE_EPARGNE_SOUS to
            "Sécurisé, disponible, sans risque",
        Cle.ENVELOPPE_INVESTISSEMENT to
            "À investir",
        Cle.ENVELOPPE_INVESTISSEMENT_SOUS to
            "Long terme, rendement, risque maîtrisé",
        Cle.ENVELOPPE_LIBRE to
            "Libre de dépenser",
        Cle.ENVELOPPE_LIBRE_SOUS to
            "Ton budget plaisir, sans culpabilité",
        Cle.ENVELOPPE_DECOUVERT to
            "Découvert structurel",
        Cle.ENVELOPPE_DECOUVERT_SOUS to
            "Le trou à combler en priorité",
        Cle.PHASE_REDRESSEMENT to
            "Redressement",
        Cle.PHASE_REDRESSEMENT_DESC to
            "Tes charges dépassent tes revenus. Priorité absolue : refermer l'écart.",
        Cle.PHASE_STABILISATION to
            "Stabilisation",
        Cle.PHASE_STABILISATION_DESC to
            "Aucun matelas. Un imprévu se transforme en dette. On construit le premier mois de réserve.",
        Cle.PHASE_SECURISATION to
            "Sécurisation",
        Cle.PHASE_SECURISATION_DESC to
            "Le coussin se remplit. On le porte au niveau qui te met à l'abri d'un accident de parcours.",
        Cle.PHASE_CONSTRUCTION to
            "Construction",
        Cle.PHASE_CONSTRUCTION_DESC to
            "Ta sécurité est acquise. L'argent excédentaire part travailler sur le long terme.",
        Cle.PHASE_OPTIMISATION to
            "Optimisation",
        Cle.PHASE_OPTIMISATION_DESC to
            "Le patrimoine est en place. On arbitre entre performance, fiscalité et qualité de vie.",
        Cle.PHASE_LIBERTE to
            "Liberté financière",
        Cle.PHASE_LIBERTE_DESC to
            "Ton patrimoine couvre durablement ton train de vie. Le travail devient un choix.",
        Cle.NIVEAU_CRITIQUE to
            "Critique",
        Cle.NIVEAU_ALERTE to
            "À surveiller",
        Cle.NIVEAU_CORRECT to
            "Correct",
        Cle.NIVEAU_EXCELLENT to
            "Excellent",
        Cle.GRAVITE_CRITIQUE to
            "Critique",
        Cle.GRAVITE_IMPORTANTE to
            "Important",
        Cle.GRAVITE_VIGILANCE to
            "Vigilance",
        Cle.GRAVITE_POSITIVE to
            "Bonne nouvelle",
        Cle.INDICATEUR_TAUX_EFFORT_LOGEMENT to
            "Taux d'effort logement",
        Cle.INDICATEUR_TAUX_ENDETTEMENT to
            "Taux d'endettement",
        Cle.INDICATEUR_POIDS_CHARGES_FIXES to
            "Poids des charges fixes",
        Cle.INDICATEUR_TAUX_EPARGNE to
            "Taux d'épargne",
        Cle.INDICATEUR_AUTONOMIE to
            "Autonomie financière",
        Cle.INDICATEUR_RESTE_A_VIVRE to
            "Reste à vivre par personne",
        Cle.INDICATEUR_RESILIENCE_INFLATION to
            "Résilience à l'inflation",
        Cle.INDICATEUR_PATRIMOINE_RELATIF to
            "Patrimoine sur revenu annuel",
        Cle.CONSEIL_CAT_URGENCE to
            "Parer au plus pressé",
        Cle.CONSEIL_CAT_LOGEMENT to
            "Logement",
        Cle.CONSEIL_CAT_DETTE to
            "Dettes",
        Cle.CONSEIL_CAT_CHARGES to
            "Charges fixes",
        Cle.CONSEIL_CAT_EPARGNE to
            "Épargne",
        Cle.CONSEIL_CAT_INVESTISSEMENT to
            "Investissement",
        Cle.CONSEIL_CAT_REVENU to
            "Revenus",
        Cle.CONSEIL_CAT_OPTIMISATION to
            "Optimisation",
        Cle.THEME_SYSTEME to
            "Suivre le système",
        Cle.THEME_CLAIR to
            "Toujours clair",
        Cle.THEME_SOMBRE to
            "Toujours sombre",
        Cle.PDF_TITRE to
            "Diagnostic financier",
        Cle.PDF_ENTETE to
            "%1\$s · %2\$s · foyer de %3\$d",
        Cle.PDF_SECTION_SYNTHESE to
            "Synthèse",
        Cle.PDF_SECTION_REPARTITION to
            "Répartition mensuelle recommandée",
        Cle.PDF_SECTION_FONDS to
            "Fonds d'urgence",
        Cle.PDF_SECTION_INDICATEURS to
            "Indicateurs",
        Cle.PDF_SECTION_PLAN to
            "Plan d'action",
        Cle.PDF_SCORE to
            "Score de santé financière",
        Cle.PDF_SCORE_VALEUR to
            "%1\$d / 100 — %2\$s",
        Cle.PDF_PHASE to
            "Phase",
        Cle.PDF_PHASE_VALEUR to
            "%1\$d/6 — %2\$s",
        Cle.PDF_MARGE to
            "Marge de manœuvre",
        Cle.PDF_RESERVE_ACTUELLE to
            "Réserve actuelle",
        Cle.PDF_CIBLE to
            "Cible",
        Cle.PDF_CIBLE_VALEUR to
            "%1\$s (%2\$s)",
        Cle.PDF_AUTONOMIE to
            "Autonomie constatée",
        Cle.PDF_CIBLE_ATTEINTE to
            "Cible atteinte dans",
        Cle.PDF_ENVELOPPE_LIGNE to
            "%1\$s (%2\$s)",
        Cle.PDF_INDICATEUR_LIGNE to
            "%1\$s — %2\$s",
        Cle.PDF_CONSEIL_TITRE to
            "%1\$d. %2\$s",
        Cle.PDF_CONSEIL_ACTION to
            "À faire : %1\$s",
        Cle.PDF_CONSEIL_GAIN to
            "Gain estimé : %1\$s par mois (%2\$s par an)",
        Cle.PDF_MENTIONS to
            "Document produit par MonBudget à partir des informations que tu as saisies et du référentiel de coût de la vie embarqué pour %1\$s. Il s'agit d'une aide à la décision et non d'un conseil en investissement.",
        Cle.PARTAGE_SUJET to
            "Mon diagnostic financier",
        Cle.PARTAGE_CHOISIR to
            "Partager le rapport",
        Cle.NAV_BORD to
            "Bord",
        Cle.NAV_ANALYSE to
            "Analyse",
        Cle.NAV_BUDGET to
            "Budget",
        Cle.NAV_PROJETER to
            "Projeter",
        Cle.NAV_PLAN to
            "Plan",
        Cle.ACTION_REDUIRE to
            "Réduire",
        Cle.ACTION_DEVELOPPER to
            "Développer",
        Cle.ACTION_DIMINUER to
            "Diminuer",
        Cle.ACTION_AUGMENTER to
            "Augmenter",
        Cle.CHAMP_OBLIGATOIRE to
            "%1\$s *",
        Cle.MEDIANE_LOCALE to
            "Médiane locale : %1\$s",
        Cle.BORD_SALUT to
            "Bonjour %1\$s",
        Cle.BORD_SANS_PRENOM to
            "Ta situation",
        Cle.BORD_LIEU_INFLATION to
            "%1\$s · inflation %2\$s",
        Cle.BORD_PHASE_PUCE to
            "Phase %1\$d/6 · %2\$s",
        Cle.BORD_REGLAGES to
            "Réglages",
        Cle.BORD_REVENU_ENTETE to
            "Revenu de référence · %1\$s",
        Cle.BORD_IL_TE_MANQUE to
            "IL TE MANQUE",
        Cle.BORD_TU_PEUX_DEPENSER to
            "TU PEUX DÉPENSER",
        Cle.BORD_PAR_JOUR to
            "soit %1\$s par jour",
        Cle.BORD_PART_REVENU to
            "%1\$s du revenu",
        Cle.BORD_ENVELOPPES_TITRE to
            "Tes cinq enveloppes",
        Cle.BORD_ENVELOPPES_SOUS to
            "Déplie une enveloppe pour comprendre comment son montant a été calculé.",
        Cle.BORD_NOTE_REFERENTIEL to
            "Les repères de coût de la vie proviennent du référentiel embarqué pour %1\$s. Tu peux les surcharger dans les réglages.",
        Cle.FONDS_TITRE to
            "Fonds d'urgence",
        Cle.FONDS_SOUS_TITRE to
            "Ce qui te sépare du crédit à la consommation le jour où tout se complique.",
        Cle.FONDS_COUVERTS_SUR to
            "couverts sur %1\$s visés",
        Cle.FONDS_RESERVE_ACTUELLE to
            "Réserve actuelle",
        Cle.FONDS_CIBLE_SITUATION to
            "Cible pour ta situation",
        Cle.FONDS_EFFORT_ALLOUE to
            "Effort mensuel alloué",
        Cle.FONDS_OBJECTIF_DANS to
            "Objectif atteint dans %1\$s",
        Cle.FONDS_OBJECTIF_MSG to
            "À ce rythme, ta réserve atteindra %1\$s sans que tu aies à y penser.",
        Cle.ALERTE_ENJEU to
            "Enjeu : %1\$s par mois",
        Cle.BORD_PROCHAINE_ACTION to
            "Ta prochaine action",
        Cle.BORD_PLAN_PESE to
            "Ton plan complet pèse %1\$s par mois.",
        Cle.BORD_LEVIER_RENTABLE to
            "Le levier le plus rentable pour toi aujourd'hui.",
        Cle.BORD_GAIN_PUCE to
            "+ %1\$s par mois",
        Cle.BORD_VOIR_PLAN to
            "Voir le plan complet",
        Cle.ANALYSE_SANTE to
            "Santé financière",
        Cle.ANALYSE_SUR_100 to
            "sur 100",
        Cle.ANALYSE_PHASE_PUCE to
            "Phase %1\$d/6",
        Cle.ANALYSE_PILIERS_TITRE to
            "Profil sur six piliers",
        Cle.ANALYSE_PILIERS_SOUS to
            "La forme compte plus que la surface : un creux marqué est un point de rupture.",
        Cle.ANALYSE_SCORE_SUR_100 to
            "%1\$d/100",
        Cle.ANALYSE_INDICATEURS_TITRE to
            "Indicateurs détaillés",
        Cle.ANALYSE_INDICATEURS_SOUS to
            "Le trait vertical marque le seuil au-delà duquel la situation change de nature.",
        Cle.ANALYSE_CIBLE to
            "cible %1\$s",
        Cle.ANALYSE_REPERE_TITRE to
            "Ce que MonBudget a repéré",
        Cle.ANALYSE_REPERE_SOUS_UN to
            "%1\$d signal détecté dans ta situation.",
        Cle.ANALYSE_REPERE_SOUS to
            "%1\$d signaux détectés dans ta situation.",
        Cle.ANALYSE_FACE_A to
            "Face à %1\$s",
        Cle.ANALYSE_FACE_A_SOUS to
            "Tout est ramené à une unité de consommation, pour comparer ce qui est comparable.",
        Cle.ANALYSE_TON_REVENU to
            "Ton revenu",
        Cle.ANALYSE_TON_LOGEMENT to
            "Ton logement",
        Cle.ANALYSE_TON_RESTE to
            "Ton reste à vivre",
        Cle.ANALYSE_POSITION_REVENU to
            "Position sur le revenu",
        Cle.ANALYSE_POSITION_LOGEMENT to
            "Position sur le logement",
        Cle.ANALYSE_POSITION_RESTE to
            "Position sur le reste à vivre",
        Cle.ANALYSE_FOIS_MEDIANE to
            "%1\$s × la médiane",
        Cle.PLAN_TITRE to
            "Ton plan d'action",
        Cle.PLAN_SOUS_TITRE_UN to
            "%1\$d levier identifié dans ta situation.",
        Cle.PLAN_SOUS_TITRE to
            "%1\$d leviers identifiés dans ta situation, classés par priorité.",
        Cle.PLAN_GAIN_ANNUEL to
            "par mois, soit %1\$s par an si tu appliques l'ensemble du plan.",
        Cle.PLAN_SCORE_ACTUEL to
            "Score actuel",
        Cle.PLAN_SCORE_VALEUR to
            "%1\$d / 100",
        Cle.PLAN_PHASE to
            "Phase",
        Cle.PLAN_VIDE_TITRE to
            "Rien à corriger dans l'immédiat",
        Cle.PLAN_VIDE_MSG to
            "Ta situation ne fait apparaître aucun levier significatif. Continue à enregistrer ta situation chaque mois pour surveiller la trajectoire.",
        Cle.PLAN_A_FAIRE to
            "À FAIRE",
        Cle.PLAN_GAIN_ESTIME to
            "Gain estimé",
        Cle.PLAN_PAR_MOIS to
            "%1\$s / mois",
        Cle.PLAN_PAR_AN to
            "%1\$s / an",
        Cle.PLAN_EXPORTER_PDF to
            "Exporter le diagnostic en PDF",
        Cle.PLAN_MENTION to
            "MonBudget est une aide à la décision fondée sur les informations que tu saisis. Ce n'est pas un conseil en investissement personnalisé.",
        Cle.PROJ_SERIE_PATRIMOINE to
            "Patrimoine net",
        Cle.PROJ_SERIE_EPARGNE to
            "Épargne liquide",
        Cle.PROJ_TITRE to
            "Où mène ta trajectoire",
        Cle.PROJ_SOUS_TITRE to
            "Projection sur %1\$s, inflation à %2\$s et revenus indexés partiellement.",
        Cle.PROJ_PATRIMOINE_AUJOURDHUI to
            "Patrimoine net aujourd'hui",
        Cle.PROJ_PATRIMOINE_DANS to
            "Patrimoine net dans %1\$s",
        Cle.PROJ_COUT_INFLATION to
            "Coût cumulé de l'inflation",
        Cle.PROJ_SORTIE_DETTE to
            "Dernière dette soldée dans",
        Cle.PROJ_BASCULE_TITRE to
            "Bascule dans %1\$s",
        Cle.PROJ_BASCULE_MSG to
            "Si rien ne change, l'indexation de tes charges dépassera la progression de tes revenus au mois %1\$d. Tu as ce délai pour agir sans contrainte.",
        Cle.PROJ_HYPOTHESES_TITRE to
            "Hypothèses retenues",
        Cle.PROJ_HYPOTHESES_SOUS to
            "Une projection ne vaut que par ce qu'elle suppose. Voici tout ce qui la fonde.",
        Cle.PROJ_INFLATION_ANNUELLE to
            "Inflation annuelle",
        Cle.PROJ_RENDEMENT_EPARGNE to
            "Rendement de l'épargne liquide",
        Cle.PROJ_RENDEMENT_PLACEMENTS to
            "Rendement des placements",
        Cle.PROJ_PROGRESSION_REVENUS to
            "Progression des revenus",
        Cle.PROJ_EFFET_CARRIERE to
            "%1\$s + effet de carrière",
        Cle.PROJ_NOTE_INDEXATION to
            "Les revenus sont supposés suivre 70 % de l'inflation : l'indexation intégrale est rare, et supposer le contraire produirait une projection trop flatteuse.",
        Cle.PROJ_AXE_AUJOURDHUI to
            "auj.",
        Cle.PROJ_AXE_UN_AN to
            "+1 an",
        Cle.PROJ_AXE_ANS to
            "+%1\$d ans",
        Cle.SIM_TITRE to
            "Et si… ?",
        Cle.SIM_SOUS_TITRE to
            "Change une hypothèse : tout est recalculé instantanément, sans rien modifier de tes données.",
        Cle.SIM_REINITIALISER to
            "Réinitialiser",
        Cle.SIM_REVENU to
            "Mon revenu varie de",
        Cle.SIM_REVENU_AIDE to
            "Augmentation, changement de poste, passage à temps partiel.",
        Cle.SIM_LOGEMENT to
            "Mon logement varie de",
        Cle.SIM_LOGEMENT_AIDE to
            "Déménagement, colocation, renégociation de crédit.",
        Cle.SIM_CHARGES to
            "Mes charges varient de",
        Cle.SIM_CHARGES_AIDE to
            "Résiliations, mise en concurrence, nouvel abonnement.",
        Cle.SIM_INFLATION to
            "Inflation simulée",
        Cle.SIM_INFLATION_AIDE to
            "Actuellement %1\$s à cet endroit. Teste un choc de prix pour mesurer ta résistance réelle.",
        Cle.SIM_PERTE_REVENU to
            "Je perds mon revenu principal",
        Cle.SIM_PERTE_REVENU_AIDE to
            "Le test de résistance le plus utile : combien de temps tiens-tu ?",
        Cle.SIM_ECART_TITRE to
            "Ce que ça change",
        Cle.SIM_ECART_SOUS to
            "Situation actuelle comparée à ton hypothèse.",
        Cle.SIM_MARGE to
            "Marge de manœuvre",
        Cle.SIM_LIBRE to
            "Libre de dépenser",
        Cle.SIM_MIS_DE_COTE to
            "Mis de côté chaque mois",
        Cle.SIM_TOUT_VERS_URGENCE to
            "Tout part actuellement dans la reconstitution de ton fonds d'urgence.",
        Cle.SIM_SCORE_SANTE to
            "Score de santé",
        Cle.SIM_CHANGEMENT_PHASE to
            "Tu passes en phase « %1\$s »",
        Cle.SIM_ECART_DETAIL to
            "%1\$s par mois, soit %2\$s par an",
        Cle.HISTO_SERIE_MARGE to
            "Marge réelle constatée",
        Cle.HISTO_TITRE to
            "Ta trajectoire réelle",
        Cle.HISTO_SOUS_TITRE to
            "%1\$d mois enregistrés. C'est le seul graphique qui ne suppose rien.",
        Cle.HISTO_SCORE_MOIS to
            "Score %1\$s",
        Cle.BUDGET_ONGLET_CHARGES to
            "Charges",
        Cle.BUDGET_ONGLET_DETTES to
            "Dettes",
        Cle.BUDGET_ONGLET_OBJECTIFS to
            "Objectifs",
        Cle.CHARGES_TITRE to
            "Charges récurrentes",
        Cle.CHARGES_SOUS_TITRE to
            "Le loyer et les charges du logement se saisissent dans ton profil : ne les répète pas ici.",
        Cle.CHARGES_ESSENTIELLES to
            "Essentielles",
        Cle.CHARGES_CONFORT to
            "Confort",
        Cle.CHARGES_CONFORT_LOISIRS to
            "Confort et loisirs",
        Cle.CHARGES_TOTAL to
            "Total mensualisé",
        Cle.CHARGES_AJOUTER to
            "Ajouter une charge",
        Cle.CHARGES_VIDE_TITRE to
            "Aucune charge enregistrée",
        Cle.CHARGES_VIDE_MSG to
            "Sans tes charges récurrentes, l'analyse surestime ce que tu peux dépenser. Commence par les trois plus lourdes.",
        Cle.CHARGE_LIGNE_META to
            "%1\$s · %2\$s",
        Cle.CHARGE_LIGNE_PERIODIQUE to
            "%1\$s / %2\$s",
        Cle.CHARGE_NOUVELLE to
            "Nouvelle charge",
        Cle.CHARGE_MODIFIER to
            "Modifier la charge",
        Cle.CHAMP_INTITULE to
            "Intitulé",
        Cle.CHAMP_MONTANT to
            "Montant",
        Cle.CHAMP_CATEGORIE to
            "Catégorie",
        Cle.CHAMP_PERIODICITE to
            "Périodicité",
        Cle.CHARGE_INCOMPRESSIBLE to
            "Charge incompressible",
        Cle.CHARGE_INCOMPRESSIBLE_AIDE to
            "Une charge incompressible entre dans ton socle vital. Sinon elle est financée par ton enveloppe libre.",
        Cle.DETTES_TITRE to
            "Dettes en cours",
        Cle.DETTES_SOUS_TITRE to
            "Le taux compte davantage que le montant : c'est lui qui décide de l'ordre de remboursement.",
        Cle.DETTES_CAPITAL_TOTAL to
            "Capital restant dû",
        Cle.DETTES_MENSUALITES to
            "Mensualités totales",
        Cle.DETTES_INTERETS_MOIS to
            "Dont intérêts ce mois-ci",
        Cle.DETTES_INTERETS_AN to
            "Sur douze mois, les intérêts représentent %1\$s qui ne remboursent rien.",
        Cle.DETTES_AJOUTER to
            "Ajouter une dette",
        Cle.DETTES_VIDE_TITRE to
            "Aucune dette enregistrée",
        Cle.DETTES_VIDE_MSG to
            "Tant mieux. Si tu as un crédit, un découvert ou un prêt familial, ajoute-le : l'analyse en tient compte pour calibrer ton fonds d'urgence.",
        Cle.DETTE_CAPITAL_RESTANT to
            "Capital restant",
        Cle.DETTE_MENSUALITE to
            "Mensualité",
        Cle.DETTE_DONT_INTERETS to
            "Dont intérêts",
        Cle.DETTE_PART_CAPITAL to
            "Part de ta mensualité qui rembourse réellement du capital.",
        Cle.DETTE_NOUVELLE to
            "Nouvelle dette",
        Cle.DETTE_MODIFIER to
            "Modifier la dette",
        Cle.CHAMP_TYPE to
            "Type",
        Cle.CHAMP_TAUX_ANNUEL to
            "Taux annuel",
        Cle.CHAMP_TAUX_AIDE to
            "TAEG. En cas de doute : environ 20 % pour un crédit renouvelable, 5 % pour un prêt personnel.",
        Cle.OBJECTIFS_TITRE to
            "Tes objectifs",
        Cle.OBJECTIFS_SOUS_TITRE to
            "Un montant, une date, un nom : c'est ce qui fait tenir un effort d'épargne dans la durée.",
        Cle.OBJECTIFS_CAPACITE to
            "Capacité d'épargne mensuelle",
        Cle.OBJECTIFS_RESTE_FINANCER to
            "Reste à financer au total",
        Cle.OBJECTIFS_AJOUTER to
            "Ajouter un objectif",
        Cle.OBJECTIFS_VIDE_TITRE to
            "Aucun objectif défini",
        Cle.OBJECTIFS_VIDE_MSG to
            "Épargner sans destination ne tient pas : le premier arbitrage difficile emporte la mise.",
        Cle.OBJECTIF_AVANCEMENT to
            "Avancement",
        Cle.OBJECTIF_SUR to
            "%1\$s sur %2\$s",
        Cle.OBJECTIF_ATTEINT_DANS to
            "Au rythme de ton épargne actuelle, atteint dans %1\$s si tu y consacres tout.",
        Cle.OBJECTIF_NOUVEAU to
            "Nouvel objectif",
        Cle.OBJECTIF_MODIFIER to
            "Modifier l'objectif",
        Cle.CHAMP_MONTANT_VISE to
            "Montant visé",
        Cle.CHAMP_DEJA_REUNI to
            "Déjà réuni",
        Cle.ACTION_ENREGISTRER to
            "Enregistrer",
        Cle.ACTION_SUPPRIMER to
            "Supprimer",
        Cle.ACTION_ANNULER to
            "Annuler",
        Cle.ACTION_RETOUR to
            "Retour",
        Cle.POURCENT_ENTIER to
            "%1\$d %%",
        Cle.REGLAGES_TITRE to
            "Réglages",
        Cle.REGLAGES_IDENTITE to
            "Identité et foyer",
        Cle.CHAMP_PRENOM to
            "Prénom",
        Cle.CHAMP_AGE to
            "Âge",
        Cle.CHAMP_ADULTES to
            "Adultes",
        Cle.CHAMP_ENFANTS to
            "Enfants",
        Cle.CHAMP_SITUATION to
            "Situation",
        Cle.REGLAGES_VILLE_TITRE to
            "Ville de référence",
        Cle.REGLAGES_VILLE_SOUS to
            "Actuellement %1\$s, inflation %2\$s.",
        Cle.REGLAGES_CHANGER_VILLE to
            "Changer de ville",
        Cle.REGLAGES_REVENUS to
            "Revenus",
        Cle.CHAMP_REVENU_NET to
            "Revenu net régulier",
        Cle.CHAMP_REVENUS_COMPLEMENTAIRES to
            "Revenus complémentaires",
        Cle.CHAMP_REVENUS_VARIABLES to
            "Revenus variables",
        Cle.CHAMP_STABILITE to
            "Stabilité",
        Cle.REGLAGES_LOGEMENT to
            "Logement",
        Cle.CHAMP_LOYER to
            "Loyer ou mensualité",
        Cle.REGLAGES_PATRIMOINE to
            "Épargne et patrimoine",
        Cle.CHAMP_EPARGNE_DISPONIBLE to
            "Épargne disponible",
        Cle.CHAMP_PATRIMOINE_INVESTI to
            "Patrimoine investi",
        Cle.CHAMP_PROFIL_RISQUE to
            "Profil de risque",
        Cle.REGLAGES_RISQUE_DETAIL to
            "%1\$s. Rendement retenu : %2\$s.",
        Cle.CHAMP_AGE_RETRAITE to
            "Âge de fin d'activité",
        Cle.REGLAGES_INFLATION_TITRE to
            "Inflation personnalisée",
        Cle.REGLAGES_INFLATION_SOUS to
            "Laisse vide pour utiliser le référentiel local (%1\$s).",
        Cle.REGLAGES_INFLATION_AIDE to
            "Utile si ton panier de consommation évolue différemment de la moyenne.",
        Cle.REGLAGES_APPARENCE to
            "Apparence",
        Cle.REGLAGES_ENREGISTRER to
            "Enregistrer mes modifications",
        Cle.REGLAGES_ENREGISTRE to
            "Modifications enregistrées, ton analyse a été recalculée.",
        Cle.REGLAGES_SUIVI_TITRE to
            "Suivi mensuel",
        Cle.REGLAGES_SUIVI_SOUS to
            "Enregistré tout seul à chaque ouverture : ta courbe réelle se construit mois après mois.",
        Cle.REGLAGES_SUIVI_BOUTON to
            "Mettre à jour ce mois maintenant",
        Cle.REGLAGES_RESET_TITRE to
            "Repartir de zéro",
        Cle.REGLAGES_RESET_SOUS to
            "Efface le profil, les charges, les dettes, les objectifs, les dépenses et l'historique.",
        Cle.REGLAGES_RESET_BOUTON to
            "Tout réinitialiser",
        Cle.REGLAGES_RESET_CONFIRM_TITRE to
            "Tout effacer ?",
        Cle.REGLAGES_RESET_CONFIRM_MSG to
            "Ton profil, tes charges, tes dettes, tes objectifs, tes dépenses et ton historique seront définitivement supprimés. Cette action est irréversible.",
        Cle.REGLAGES_RESET_CONFIRM_BOUTON to
            "Effacer définitivement",
        Cle.REGLAGES_VERSION to
            "Version",
        Cle.REGLAGES_DONNEES to
            "Données",
        Cle.REGLAGES_DONNEES_VALEUR to
            "Stockées uniquement sur cet appareil",
        Cle.REGLAGES_HORS_CONNEXION to
            "MonBudget fonctionne intégralement hors connexion. Aucune donnée financière ne quitte ton téléphone.",
        Cle.ONB_ETAPE_SUR to
            "Étape %1\$d sur %2\$d",
        Cle.ONB_COMMENCER to
            "Commencer",
        Cle.ONB_CONTINUER to
            "Continuer",
        Cle.ONB_LANCER to
            "Lancer mon analyse",
        Cle.ONB_REVENU_REQUIS to
            "Renseigne au moins ton revenu net mensuel pour continuer.",
        Cle.ONB_BIENVENUE_TITRE to
            "Ton argent mérite mieux qu'un tableur",
        Cle.ONB_BIENVENUE_TEXTE to
            "MonBudget calcule ce que tu peux réellement dépenser, ce qu'il ne faut pas toucher, ce qu'il faut placer et ce qu'il faut investir — en tenant compte de ta ville, de l'inflation qui s'y applique et de la composition de ton foyer.",
        Cle.ONB_BIENVENUE_LISTE to
            "En huit questions, tu obtiendras :",
        Cle.ONB_PROMESSE_1 to
            "Le montant exact que tu peux dépenser ce mois-ci, sans culpabilité",
        Cle.ONB_PROMESSE_2 to
            "Le matelas de sécurité dont ta situation a besoin, chiffré",
        Cle.ONB_PROMESSE_3 to
            "Ta position réelle face au niveau de vie de ta ville",
        Cle.ONB_PROMESSE_4 to
            "Un plan d'action classé par gain mensuel",
        Cle.ONB_PRENOM to
            "Ton prénom (facultatif)",
        Cle.ONB_VILLE_TITRE to
            "Où vis-tu ?",
        Cle.ONB_VILLE_TEXTE to
            "Le coût de la vie, les loyers et l'inflation n'ont rien de commun entre deux villes. C'est ce qui permet de comparer ta situation à la bonne référence plutôt qu'à une moyenne nationale qui ne te ressemble pas.",
        Cle.ONB_VILLE_RECHERCHE to
            "Rechercher une ville ou un pays",
        Cle.ONB_VILLE_META to
            "%1\$s · indice %2\$d",
        Cle.ONB_VILLE_REPERES to
            "Repères pour %1\$s",
        Cle.ONB_VILLE_LOYER_MEDIAN to
            "Loyer médian (1 personne)",
        Cle.ONB_VILLE_PANIER to
            "Panier vital mensuel",
        Cle.ONB_VILLE_REVENU_MEDIAN to
            "Revenu net médian",
        Cle.ONB_VILLE_INFLATION to
            "Inflation annuelle",
        Cle.ONB_VILLE_ESTIMATION to
            "Estimation à partir des statistiques nationales. Tes vrais chiffres prendront le dessus.",
        Cle.ONB_FOYER_TITRE to
            "Qui vit de ce budget ?",
        Cle.ONB_FOYER_TEXTE to
            "Un foyer de quatre personnes ne dépense pas quatre fois plus qu'une personne seule. MonBudget applique l'échelle des unités de consommation pour calibrer ton socle vital au plus juste.",
        Cle.ONB_TON_AGE to
            "Ton âge",
        Cle.ONB_ADULTES to
            "Adultes dans le foyer",
        Cle.ONB_ENFANTS to
            "Enfants à charge",
        Cle.ONB_SITUATION_PRO to
            "Ta situation professionnelle",
        Cle.ONB_UC_TITRE to
            "Unités de consommation",
        Cle.ONB_UC_VALEUR to
            "%1\$s UC",
        Cle.ONB_UC_EXPLICATION to
            "Le premier adulte compte pour 1, chaque adulte supplémentaire pour 0,5 et chaque enfant pour 0,3.",
        Cle.ONB_REVENUS_TITRE to
            "Ce qui rentre chaque mois",
        Cle.ONB_REVENUS_TEXTE to
            "On sépare ce qui est garanti de ce qui ne l'est pas. Un budget bâti sur des primes incertaines s'effondre au premier trimestre creux.",
        Cle.ONB_REVENU_NET_AIDE to
            "Salaire, pension : ce qui tombe tous les mois.",
        Cle.ONB_REVENU_COMPL_AIDE to
            "Allocations, pension alimentaire, loyer perçu.",
        Cle.ONB_REVENU_VARIABLE to
            "Revenus variables (moyenne)",
        Cle.ONB_REVENU_VARIABLE_AIDE to
            "Primes, missions, commissions : moyenne mensualisée.",
        Cle.ONB_STABILITE_QUESTION to
            "Quelle est la stabilité de tes revenus ?",
        Cle.ONB_STABILITE_DETAIL to
            "Seuls %1\$s de tes revenus variables seront retenus dans l'analyse, et ton fonds d'urgence visera %2\$s de charges.",
        Cle.ONB_LOGEMENT_TITRE to
            "Ton logement",
        Cle.ONB_LOGEMENT_TEXTE to
            "C'est presque toujours le poste qui décide de tout le reste. Au-delà de 33 % des revenus, aucun arbitrage sur les autres lignes ne parvient à compenser.",
        Cle.ONB_TA_SITUATION to
            "Ta situation",
        Cle.ONB_LOYER to
            "Loyer ou mensualité de crédit",
        Cle.ONB_CHARGES_LOGEMENT_AIDE to
            "Eau, énergie, copropriété, taxe foncière mensualisée. Ne les répète pas dans tes charges détaillées.",
        Cle.ONB_EPARGNE_TITRE to
            "Ce que tu as déjà",
        Cle.ONB_EPARGNE_TEXTE to
            "Ton épargne existante détermine si tu dois d'abord te protéger ou si tu peux déjà faire travailler ton argent. C'est ce qui décide de toute la stratégie.",
        Cle.ONB_EPARGNE_AIDE to
            "Ce que tu peux mobiliser sous 48 h : comptes, livrets.",
        Cle.ONB_PATRIMOINE_INVESTI to
            "Patrimoine déjà investi",
        Cle.ONB_PATRIMOINE_AIDE to
            "Placements long terme : actions, fonds, assurance-vie, immobilier locatif net.",
        Cle.ONB_RISQUE_TITRE to
            "Ton rapport au risque",
        Cle.ONB_RISQUE_TEXTE to
            "Il ne s'agit pas de courage mais d'horizon. Plus la date où tu auras besoin de cet argent est lointaine, plus les variations de court terme deviennent indifférentes.",
        Cle.ONB_RISQUE_QUESTION to
            "Quand tu penses à tes placements",
        Cle.ONB_RISQUE_DETAIL to
            "%1\$s. Rendement annuel retenu pour la projection : %2\$s.",
        Cle.ONB_AGE_RETRAITE to
            "Âge visé de fin d'activité",
        Cle.ONB_HORIZON_TITRE to
            "Horizon d'investissement",
        Cle.ONB_HORIZON_CONFORTABLE to
            "Horizon confortable : tu peux accepter des variations de marché sans jamais être contraint de vendre au mauvais moment.",
        Cle.ONB_HORIZON_COURT to
            "Horizon court : l'exposition au risque sera volontairement réduite dans l'allocation proposée.",
        Cle.ONB_RECAP_TITRE to
            "Tout est prêt",
        Cle.ONB_RECAP_TEXTE to
            "Voici ce que MonBudget a retenu. Tu pourras tout ajuster à tout moment depuis l'onglet Budget.",
        Cle.ONB_RECAP_VILLE to
            "Ville de référence",
        Cle.ONB_RECAP_FOYER to
            "Foyer",
        Cle.ONB_RECAP_FOYER_VALEUR to
            "%1\$d %2\$s · %3\$s UC",
        Cle.ONB_PERSONNE to
            "personne",
        Cle.ONB_PERSONNES to
            "personnes",
        Cle.ONB_RECAP_INFLATION to
            "Inflation retenue",
        Cle.ONB_PREREMPLIR_TITRE to
            "Pré-remplir mes charges",
        Cle.ONB_PREREMPLIR_TEXTE to
            "MonBudget propose des montants calibrés sur %1\$s et la taille de ton foyer. Corriger un chiffre est bien plus rapide que d'en inventer un.",
        Cle.CONS_DEFICIT_TITRE to
            "Refermer un écart de %1\$s par mois",
        Cle.CONS_DEFICIT_EXPL to
            "Tant que tes charges dépassent tes revenus, aucune méthode de budget ne peut fonctionner. Trois leviers seulement produisent cet effet à cette échelle : le logement, les mensualités de crédit, et le revenu.",
        Cle.CONS_DEFICIT_ACTION to
            "Chiffre dès cette semaine ce que rapporterait un allongement de la durée de tes crédits, une colocation ou un déménagement, et une demande de revalorisation. Retiens la combinaison qui couvre les %1\$s.",
        Cle.CONS_REVOLVING_TITRE to
            "Éteindre « %1\$s » en priorité absolue",
        Cle.CONS_REVOLVING_EXPL to
            "À %1\$s, cette dette te coûte %2\$s par mois d'intérêts purs. Sur le capital restant de %3\$s, c'est %4\$s par an qui ne remboursent rien.",
        Cle.CONS_REVOLVING_ACTION to
            "Demande le rachat de cette ligne par un prêt personnel classique : le taux est structurellement trois à quatre fois plus bas.",
        Cle.CONS_PREMIER_MOIS_TITRE to
            "Constituer un premier mois de réserve",
        Cle.CONS_PREMIER_MOIS_EXPL to
            "Le passage de zéro à un mois de charges est le gain de sécurité le plus rentable de tout ton parcours financier : il supprime le recours automatique au crédit dès le premier imprévu.",
        Cle.CONS_PREMIER_MOIS_ACTION to
            "Ouvre un livret dédié, et programme un virement automatique de %1\$s le lendemain de ta paie. Objectif : %2\$s.",
        Cle.CONS_DETTE_CHERE_TITRE to
            "Rembourser « %1\$s » par anticipation",
        Cle.CONS_DETTE_CHERE_EXPL to
            "Rembourser une dette à %1\$s équivaut à un placement garanti au même taux, net d'impôt et sans aucun risque. Ton portefeuille investi vise %2\$s, avec du risque.",
        Cle.CONS_DETTE_CHERE_ACTION to
            "Redirige l'enveloppe d'investissement vers un remboursement anticipé tant que le taux de cette dette dépasse ton rendement attendu.",
        Cle.CONS_LOGEMENT_TITRE to
            "Ramener le logement sous 33 % de tes revenus",
        Cle.CONS_LOGEMENT_EXPL to
            "Ton logement pèse %1\$s. L'excédent de %2\$s par mois représente %3\$s par an entièrement consommés, sans contrepartie patrimoniale.",
        Cle.CONS_LOGEMENT_ACTION_PROPRIETAIRE to
            "Fais chiffrer un rachat de crédit ou un allongement de durée : sur un prêt immobilier, quelques années de plus libèrent immédiatement de la trésorerie.",
        Cle.CONS_LOGEMENT_ACTION_LOCATAIRE to
            "Compare le marché local : à %1\$s, le loyer médian par unité de consommation est de %2\$s.",
        Cle.CONS_ABONNEMENTS_TITRE to
            "Auditer tes abonnements",
        Cle.CONS_ABONNEMENTS_EXPL to
            "Tes engagements non essentiels représentent %1\$s par mois. Un audit permet typiquement d'en supprimer un tiers sans ressentir de perte, parce qu'une partie n'est plus réellement utilisée.",
        Cle.CONS_ABONNEMENTS_ACTION to
            "Liste chaque abonnement et note la date de ta dernière utilisation. Résilie tout ce qui date de plus de deux mois : environ %1\$s par mois récupérés.",
        Cle.CONS_CONCURRENCE_TITRE to
            "Remettre en concurrence tes contrats",
        Cle.CONS_CONCURRENCE_EXPL to
            "Assurances, énergie et télécom pèsent %1\$s par mois chez toi. Ce sont des contrats à faible différenciation, où la fidélité est systématiquement moins bien traitée que la nouvelle souscription.",
        Cle.CONS_CONCURRENCE_ACTION_UN to
            "Demande trois devis pour ce contrat. Gain moyen constaté : %1\$s par mois, sans changement de niveau de service.",
        Cle.CONS_CONCURRENCE_ACTION to
            "Demande trois devis sur chacun de ces %1\$d contrats. Gain moyen constaté : %2\$s par mois, sans changement de niveau de service.",
        Cle.CONS_PROVISION_TITRE to
            "Provisionner tes charges non mensuelles",
        Cle.CONS_PROVISION_EXPL to
            "%1\$s par mois correspondent à des échéances annuelles ou trimestrielles. Non provisionnées, elles créent des mois catastrophes qui donnent l'impression d'un budget hors de contrôle.",
        Cle.CONS_PROVISION_ACTION to
            "Ouvre un compte de provision et vire %1\$s chaque mois. Les grosses échéances deviennent des non-événements.",
        Cle.CONS_AUTOMATISER_TITRE to
            "Automatiser l'épargne le jour de la paie",
        Cle.CONS_AUTOMATISER_EXPL to
            "Il te manque %1\$s par mois pour atteindre ton taux d'épargne cible. L'épargne de fin de mois échoue presque toujours : ce qui reste après avoir vécu est structurellement nul.",
        Cle.CONS_AUTOMATISER_ACTION to
            "Programme un virement automatique le jour de ta paie. Tu vivras avec ce qui reste, et tu ne le remarqueras pas au bout de deux mois.",
        Cle.CONS_LIQUIDITE_TITRE to
            "Faire travailler %1\$s qui dorment",
        Cle.CONS_LIQUIDITE_EXPL to
            "Ton épargne liquide dépasse largement ton besoin de sécurité. Placée à %1\$s alors que ton profil vise %2\$s, cette somme te coûte %3\$s par mois de manque à gagner.",
        Cle.CONS_LIQUIDITE_ACTION to
            "Transfère progressivement l'excédent vers ton enveloppe d'investissement, par versements étalés pour lisser le point d'entrée.",
        Cle.CONS_PREMIER_INVEST_TITRE to
            "Ouvrir ta première enveloppe d'investissement",
        Cle.CONS_PREMIER_INVEST_EXPL to
            "Ta sécurité est acquise et il te reste %1\$s d'horizon. C'est la durée qui fait la performance, pas le timing : chaque année d'attente est une année de capitalisation définitivement perdue.",
        Cle.CONS_PREMIER_INVEST_ACTION to
            "Commence par un versement programmé de %1\$s par mois sur un support diversifié à frais réduits.",
        Cle.CONS_REVALORISATION_TITRE to
            "Demander une revalorisation d'au moins %1\$s",
        Cle.CONS_REVALORISATION_EXPL to
            "À %1\$s, l'inflation renchérit ton socle vital de %2\$s sur douze mois. Un revenu non revalorisé est un revenu qui baisse.",
        Cle.CONS_REVALORISATION_ACTION to
            "Prépare ta demande avec le chiffre exact : tu ne réclames pas une augmentation, tu demandes le maintien de ta rémunération réelle.",
        Cle.CONS_BASCULE_TITRE to
            "Ton budget bascule dans %1\$s",
        Cle.CONS_BASCULE_EXPL to
            "En prolongeant la tendance actuelle — inflation à %1\$s, revenus progressant de %2\$s — ta marge devient négative au mois %3\$d. Tu as donc %4\$s pour agir sans être sous contrainte.",
        Cle.CONS_BASCULE_ACTION to
            "Traite dès maintenant le poste le plus lourd de ton socle plutôt que d'attendre d'y être forcé.",
        Cle.CONS_RETRAITE_TITRE to
            "Accélérer la préparation de ta retraite",
        Cle.CONS_RETRAITE_EXPL to
            "Il te reste %1\$s de capitalisation. À ton âge, la fenêtre où le temps fait le gros du travail se referme : l'effort mensuel devient le facteur dominant.",
        Cle.CONS_RETRAITE_ACTION to
            "Vise %1\$s par mois d'investissement supplémentaire pour atteindre deux années de revenu de capital placé.",
        Cle.CONS_OBJECTIF_TITRE to
            "Donner une destination à ton épargne",
        Cle.CONS_OBJECTIF_EXPL to
            "Épargner sans objectif nommé ne tient pas dans la durée : le premier arbitrage difficile emporte la mise. Un montant, une date, un nom.",
        Cle.CONS_OBJECTIF_ACTION to
            "Crée un premier objectif dans l'onglet Objectifs. À %1\$s par mois, tu réunis %2\$s en un an.",
        Cle.CONS_TAMPON_TITRE to
            "Te verser un salaire fixe depuis un compte tampon",
        Cle.CONS_TAMPON_EXPL to
            "Tes revenus varient d'un mois sur l'autre. Piloter un budget sur un flux irrégulier est presque impossible : les bons mois financent des habitudes que les mauvais mois ne peuvent plus tenir.",
        Cle.CONS_TAMPON_ACTION to
            "Fais atterrir tes encaissements sur un compte tampon, et vire-toi chaque mois un montant fixe de %1\$s sur ton compte courant.",
        Cle.VILLE_MOYENNE to
            "Ville moyenne",
        Cle.ZONE_RURALE to
            "Zone rurale",
        Cle.SUGG_ALIMENTATION to
            "Courses alimentaires",
        Cle.SUGG_TRANSPORT to
            "Transport",
        Cle.SUGG_TELECOM to
            "Téléphone et internet",
        Cle.SUGG_ENERGIE to
            "Électricité, gaz et eau",
        Cle.SUGG_ASSURANCE to
            "Assurance habitation",
        Cle.SUGG_SANTE to
            "Mutuelle santé",
        Cle.SUGG_ABONNEMENTS to
            "Abonnements et loisirs",
        Cle.REGLAGES_LANGUE_TITRE to
            "Langue",
        Cle.REGLAGES_LANGUE_SOUS to
            "MonBudget parle quatre langues. Le choix vaut pour toute l'application, indépendamment de la langue de ton téléphone.",
        Cle.LANGUE_SYSTEME to
            "Suivre le système",
        Cle.LANGUE_FRANCAIS to
            "Français",
        Cle.LANGUE_ANGLAIS to
            "English",
        Cle.LANGUE_ESPAGNOL to
            "Español",
        Cle.LANGUE_PORTUGAIS to
            "Português",
        Cle.REGLAGES_LICENCE to
            "Licence",
        Cle.REGLAGES_LICENCE_VALEUR to
            "Libre et gratuite, GPL-3.0",
        Cle.REGLAGES_SOURCE to
            "Données des pays",
        Cle.REGLAGES_SOURCE_VALEUR to
            "Banque mondiale, CC BY 4.0",
        Cle.SAUV_TITRE to
            "Sauvegarde",
        Cle.SAUV_SOUS to
            "Enregistre toutes tes données dans un fichier, pour changer de téléphone ou réinstaller l'application.",
        Cle.SAUV_EXPORTER to
            "Enregistrer une sauvegarde",
        Cle.SAUV_IMPORTER to
            "Restaurer une sauvegarde",
        Cle.SAUV_DEJA to
            "J'ai déjà une sauvegarde",
        Cle.SAUV_EN_CLAIR to
            "Ce fichier contient tes revenus et tes dépenses, sans mot de passe. Range-le dans un endroit sûr et ne le partage pas.",
        Cle.SAUV_EXPORT_OK to
            "Sauvegarde enregistrée.",
        Cle.SAUV_EXPORT_ECHEC to
            "La sauvegarde n'a pas pu être enregistrée. Essaie un autre dossier.",
        Cle.SAUV_IMPORT_OK to
            "Tes données sont restaurées.",
        Cle.SAUV_INVALIDE to
            "Ce fichier n'est pas une sauvegarde MonBudget, ou il est abîmé. Rien n'a été modifié.",
        Cle.SAUV_TROP_RECENTE to
            "Cette sauvegarde vient d'une version plus récente. Mets d'abord MonBudget à jour.",
        Cle.SAUV_SANS_SELECTEUR to
            "Ce téléphone n'a pas d'application pour choisir un fichier.",
        Cle.SAUV_CONFIRM_TITRE to
            "Restaurer cette sauvegarde ?",
        Cle.SAUV_CONFIRM_MSG to
            "Les données actuelles de l'application seront remplacées. Cette action est irréversible.",
        Cle.SAUV_CONFIRM_BOUTON to
            "Restaurer",
        Cle.SAUV_DATE to
            "Date",
        Cle.CATDEP_RESTAURANT to
            "Resto et cafés",
        Cle.CATDEP_SORTIES to
            "Sorties",
        Cle.CATDEP_ACHATS to
            "Achats",
        Cle.CATDEP_LOISIRS to
            "Loisirs",
        Cle.CATDEP_TRAJETS to
            "Trajets",
        Cle.CATDEP_CADEAUX to
            "Cadeaux",
        Cle.CATDEP_AUTRE to
            "Autre",
        Cle.JOUR_RESTE to
            "Il te reste aujourd'hui",
        Cle.JOUR_DEPASSE to
            "Dépassé aujourd'hui de",
        Cle.JOUR_ENSUITE to
            "Dès demain : %1\$s par jour pour rester dans ton budget.",
        Cle.JOUR_MOIS_SUR to
            "%1\$s dépensés sur %2\$s",
        Cle.JOUR_COMPTE_DEPUIS to
            "Compté depuis le %1\$s, ta première saisie.",
        Cle.JOUR_BOUTON to
            "Noter une dépense",
        Cle.JOUR_DETAIL to
            "Voir le détail",
        Cle.RYTHME_VIDE to
            "Note tes sorties, achats et loisirs. Loyer, courses et factures sont déjà comptés : inutile de les ajouter.",
        Cle.RYTHME_OBSERVATION to
            "Encore quelques jours de saisie et MonBudget pourra prévoir ta fin de mois.",
        Cle.RYTHME_MAITRISE to
            "À ce rythme, tu finis le mois avec environ %1\$s d'avance.",
        Cle.RYTHME_JUSTE to
            "À ce rythme, tu finis le mois tout juste dans ton budget.",
        Cle.RYTHME_RISQUE to
            "À ce rythme, ton budget libre s'épuise vers le %1\$s. Reste sous %2\$s par jour pour tenir.",
        Cle.RYTHME_DEPASSE to
            "Budget libre dépassé de %1\$s. Ce que tu dépenses maintenant se prend sur ton épargne.",
        Cle.RYTHME_DEFICIT to
            "Tes charges dépassent déjà ton revenu : aucun budget libre ce mois-ci. Noter tes dépenses t'aide à voir où agir.",
        Cle.DEPENSE_NOUVELLE to
            "Nouvelle dépense",
        Cle.DEPENSE_MODIFIER to
            "Modifier la dépense",
        Cle.DEPENSE_NOTE to
            "Note (facultatif)",
        Cle.DEPENSE_QUAND to
            "Quand",
        Cle.DEPENSE_HABITUELLES to
            "Tes habituelles",
        Cle.QUAND_AUJOURDHUI to
            "Aujourd'hui",
        Cle.QUAND_HIER to
            "Hier",
        Cle.QUAND_AVANT_HIER to
            "Avant-hier",
        Cle.BUDGET_ONGLET_DEPENSES to
            "Dépenses",
        Cle.DEPENSES_TITRE to
            "Ton mois en cours",
        Cle.DEPENSES_BUDGET to
            "Budget libre",
        Cle.DEPENSES_TOTAL to
            "Déjà dépensé",
        Cle.DEPENSES_PREVISION to
            "Prévision fin de mois",
        Cle.DEPENSES_MOIS_PRECEDENT to
            "Mois dernier",
        Cle.DEPENSES_VIDE_TITRE to
            "Rien de noté ce mois-ci",
    )
}
