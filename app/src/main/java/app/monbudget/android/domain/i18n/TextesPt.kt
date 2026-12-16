package app.monbudget.android.domain.i18n

import java.util.Locale

/** Português. Fichier généré depuis la table de traduction. */
internal object TextesPt : Textes {

    override val locale: Locale = Locale.forLanguageTag("pt")

    override fun gabarit(cle: Cle): String = gabarits.getValue(cle)

    private val gabarits: Map<Cle, String> = mapOf(
        Cle.DUREE_IMMEDIAT to
            "imediato",
        Cle.DUREE_MOIS to
            "%1\$d meses",
        Cle.DUREE_UN_MOIS to
            "1 mês",
        Cle.DUREE_ANS to
            "%1\$d anos",
        Cle.DUREE_UN_AN to
            "1 ano",
        Cle.DUREE_ANS_ET_MOIS to
            "%1\$s e %2\$s",
        Cle.MOIS_UNITE to
            "%1\$s meses",
        Cle.ANNEES_UNITE to
            "%1\$s ano(s)",
        Cle.SOCLE_JUSTIFICATION to
            "O mínimo vital do teu agregado representa %1\$s do teu rendimento, ou seja %2\$s por mês %3\$s. %4\$s",
        Cle.SOCLE_FOYER_SEUL to
            "para uma pessoa sozinha",
        Cle.SOCLE_FOYER_PLURIEL to
            "para um agregado de %1\$d pessoas",
        Cle.SOCLE_COMMENTAIRE_TRES_ELEVE to
            "É muito elevado: quase nada sobra para absorver o menor imprevisto.",
        Cle.SOCLE_COMMENTAIRE_ELEVE to
            "Está acima da zona confortável, a tua margem de manobra é estreita.",
        Cle.SOCLE_COMMENTAIRE_CONFORTABLE to
            "Mantens uma verdadeira margem para gerir o resto do teu orçamento.",
        Cle.IMPREVUS_BASE to
            "Este envelope absorve o que ninguém prevê: uma avaria, a saúde, uma deslocação urgente. Está calibrado em %1\$s por mês face à tua situação.",
        Cle.IMPREVUS_AVEC_RECONSTITUTION to
            "%1\$s Acrescentam-se %2\$s para levar o teu fundo de emergência a %3\$s de encargos.",
        Cle.IMPREVUS_DEJA_COMPLET to
            "%1\$s O teu fundo de emergência já está no nível previsto, não é necessário qualquer esforço de recuperação.",
        Cle.EPARGNE_AUCUNE to
            "Este mês não é alocada poupança de precaução: a prioridade é equilibrar o teu orçamento.",
        Cle.EPARGNE_SECURISATION to
            "Dinheiro disponível em 48 h, sem risco de perda. É a peça que te torna independente do descoberto. Rendimento de referência local: %1\$s.",
        Cle.EPARGNE_LIQUIDITE to
            "Bolsa de liquidez para os teus projetos a menos de cinco anos e para as oportunidades. Rendimento de referência local: %1\$s.",
        Cle.INVEST_PREMATURE to
            "Investir não faz sentido antes de teres um colchão: um mercado em queda no momento errado obrigar-te-ia a vender com prejuízo. Voltamos a isto assim que a tua reserva cobrir um mês de encargos.",
        Cle.INVEST_BRIDE_DETTE to
            "Deliberadamente travado: a tua dívida «%1\$s» custa %2\$s por ano. Amortizá-la é uma aplicação garantida a essa taxa, o que nenhum mercado oferece sem risco.",
        Cle.INVEST_HORIZON_COURT to
            "Horizonte curto (%1\$s): a exposição ao risco é reduzida para evitar ter de vender no pior momento.",
        Cle.INVEST_LONG_TERME to
            "Capital orientado ao longo prazo durante %1\$s, com %2\$s da tua poupança longa exposta aos mercados — coerente com o teu perfil %3\$s.",
        Cle.LIBRE_AVEC_ABONNEMENTS to
            "Podes gastar %1\$s sem desequilibrar o teu orçamento, mas %2\$s já são absorvidos pelas tuas subscrições. O que te resta realmente são %3\$s por dia.",
        Cle.LIBRE_SIMPLE to
            "Podes gastar %1\$s este mês, ou seja %2\$s por dia, sem comprometer a tua segurança nem os teus objetivos. Este montante existe para ser gasto.",
        Cle.DECOUVERT_JUSTIFICATION to
            "As tuas despesas incompressíveis excedem o teu rendimento em %1\$s por mês, ou seja %2\$s por ano. Nenhuma poupança é possível enquanto essa diferença não for fechada.",
        Cle.LIGNE_REVENU_REFERENCE to
            "Rendimento de referência",
        Cle.LIGNE_SOCLE_VITAL to
            "Mínimo vital",
        Cle.LIGNE_PROVISION_ALEAS to
            "Provisão para imprevistos e reparações",
        Cle.LIGNE_RECONSTITUTION to
            "Reconstituição do fundo de emergência",
        Cle.LIGNE_CHARGES_LISSEES to
            "incluindo encargos não mensais já diluídos",
        Cle.LIGNE_ABONNEMENTS_ENGAGES to
            "Subscrições e lazer já comprometidos",
        Cle.LIGNE_DISPONIBLE_QUOTIDIEN to
            "Realmente disponível no dia a dia",
        Cle.LIGNE_LOYER_MENSUALITE to
            "Renda / prestação",
        Cle.LIGNE_CHARGES_LOGEMENT to
            "Encargos da habitação",
        Cle.LIGNE_CHARGES_ESSENTIELLES to
            "Encargos fixos essenciais",
        Cle.LIGNE_VIE_COURANTE to
            "Vida corrente incompressível",
        Cle.LIGNE_REMBOURSEMENT_DETTES to
            "Reembolso de dívidas",
        Cle.IND_LOGEMENT_AUCUN to
            "Nenhum custo de habitação declarado: a tua estrutura de orçamento é atipicamente leve.",
        Cle.IND_LOGEMENT_CRITIQUE to
            "A tua habitação absorve %1\$s do teu rendimento. Acima de 45 %%, nenhum ajuste no resto do orçamento consegue compensar: é a linha a tratar primeiro.",
        Cle.IND_LOGEMENT_ALERTE to
            "Com %1\$s, ultrapassas o limiar de 33 %% habitualmente aceite. Cada ponto acima representa %2\$s a menos por mês para viver.",
        Cle.IND_LOGEMENT_SAIN to
            "Com %1\$s, a tua habitação mantém-se numa zona saudável que deixa respirar o resto do orçamento.",
        Cle.IND_ENDETTEMENT_AUCUN to
            "Não tens qualquer prestação de crédito. É uma liberdade rara, preserva-a.",
        Cle.IND_ENDETTEMENT_CRITIQUE to
            "%1\$s do teu rendimento vai para amortizações. Estás em zona de sobre-endividamento: qualquer incidente de rendimento tornar-se-ia imediatamente um incumprimento.",
        Cle.IND_ENDETTEMENT_ALERTE to
            "%1\$s em amortizações, acima do teto prudencial de 35 %%. Qualquer novo crédito ser-te-ia recusado, e com razão.",
        Cle.IND_ENDETTEMENT_SAIN to
            "%1\$s em amortizações: manténs-te abaixo do teto de 35 %%, com capacidade de endividamento disponível caso um projeto o justifique.",
        Cle.IND_CHARGES_BASE to
            "Os teus compromissos recorrentes mobilizam %1\$s do teu rendimento antes mesmo de teres decidido o que quer que seja. %2\$s",
        Cle.IND_CHARGES_RIGIDE to
            "É isso que torna o teu orçamento rígido: já não consegues adaptar-te depressa a um revés.",
        Cle.IND_CHARGES_SOUPLE to
            "Essa flexibilidade é o teu melhor amortecedor perante um imprevisto.",
        Cle.IND_EPARGNE_AUCUNE_ATTENDUE to
            "Não se espera que poupes enquanto o teu orçamento não estiver equilibrado.",
        Cle.IND_EPARGNE_AU_NIVEAU to
            "Pões de lado %1\$s do teu rendimento, no nível previsto de %2\$s para a tua idade e o teu nível de vida local.",
        Cle.IND_EPARGNE_SOUS_CIBLE to
            "Poupas %1\$s contra %2\$s previstos. A diferença representa %3\$s de património não constituído ao longo de um ano.",
        Cle.IND_AUTONOMIE_CRITIQUE to
            "Se os teus rendimentos parassem amanhã, aguentarias %1\$s. É a vulnerabilidade mais cara do teu orçamento: sem reserva, cada imprevisto paga-se a crédito.",
        Cle.IND_AUTONOMIE_PARTIELLE to
            "Aguentarias %1\$s sem rendimento. O objetivo para a tua situação é %2\$s, ou seja %3\$s de reserva.",
        Cle.IND_AUTONOMIE_COMPLETE to
            "Aguentarias %1\$s sem qualquer rendimento. O teu fundo de emergência está constituído: podes negociar, recusar, esperar.",
        Cle.IND_RESTE_A_VIVRE to
            "Depois de pago tudo o que é necessário, restam-te %1\$s por unidade de consumo. A mediana em %2\$s é de %3\$s.",
        Cle.IND_RESILIENCE_TENDUE to
            "O teu orçamento já está sob tensão: qualquer subida de preços agrava diretamente o défice.",
        Cle.IND_RESILIENCE_MARGE to
            "As tuas despesas poderiam subir %1\$s antes de o teu orçamento entrar em défice. Com uma inflação local de %2\$s, isso deixa-te %3\$s antes de teres de agir, a rendimento constante.",
        Cle.IND_PATRIMOINE_NEGATIF to
            "O teu património líquido é negativo: as tuas dívidas excedem o que possuis. Reduzir a dívida deve prevalecer sobre qualquer projeto.",
        Cle.IND_PATRIMOINE_REPERE to
            "O teu património líquido vale %1\$s de rendimento. A referência aos %2\$d anos é %3\$s.",
        Cle.PILIER_LIQUIDITE to
            "Liquidez",
        Cle.PILIER_LIQUIDITE_NOTE to
            "A tua capacidade de encaixar um golpe sem recorrer a crédito.",
        Cle.PILIER_EPARGNE to
            "Poupança",
        Cle.PILIER_EPARGNE_NOTE to
            "O que transformas em património todos os meses.",
        Cle.PILIER_ENDETTEMENT to
            "Endividamento",
        Cle.PILIER_ENDETTEMENT_NOTE to
            "O peso dos compromissos passados sobre os teus rendimentos presentes.",
        Cle.PILIER_LOGEMENT to
            "Habitação",
        Cle.PILIER_LOGEMENT_NOTE to
            "A rubrica que estrutura todo o resto do orçamento.",
        Cle.PILIER_RESILIENCE to
            "Resiliência",
        Cle.PILIER_RESILIENCE_NOTE to
            "A tua capacidade de absorver a subida de preços sem desequilibrar.",
        Cle.PILIER_PATRIMOINE to
            "Património",
        Cle.PILIER_PATRIMOINE_NOTE to
            "O avanço que ganhaste face ao teu horizonte de vida.",
        Cle.MENTION_EXCELLENTE to
            "Excelente saúde financeira",
        Cle.MENTION_SOLIDE to
            "Situação sólida",
        Cle.MENTION_CORRECTE to
            "Equilíbrio correto",
        Cle.MENTION_FRAGILE to
            "Equilíbrio frágil",
        Cle.MENTION_TENDUE to
            "Situação tensa",
        Cle.MENTION_CRITIQUE to
            "Situação crítica",
        Cle.SCORE_RESUME to
            "O teu ponto forte é %1\$s. A alavanca mais rentável hoje é %2\$s: é aí que o menor esforço fará mover a tua pontuação mais depressa.",
        Cle.ALERTE_DEFICIT_TITRE to
            "Orçamento estruturalmente deficitário",
        Cle.ALERTE_DEFICIT_MSG to
            "Faltam-te %1\$s todos os meses para cobrir as tuas despesas incompressíveis. Não é um problema de disciplina: é um problema de equação. É preciso agir sobre a renda, as dívidas ou os rendimentos.",
        Cle.ALERTE_REVOLVING_TITRE to
            "Crédito renovável ou descoberto ativo",
        Cle.ALERTE_REVOLVING_MSG to
            "Estas dívidas custam-te %1\$s de juros por mês, ou seja %2\$s por ano, sem amortizar qualquer capital. É a linha a extinguir antes de todas as outras.",
        Cle.ALERTE_SANS_MATELAS_TITRE to
            "Sem almofada de segurança",
        Cle.ALERTE_SANS_MATELAS_MSG to
            "A tua reserva cobre %1\$s de encargos. Uma avaria do carro ou um mês sem rendimento transformar-se-ia imediatamente em dívida.",
        Cle.ALERTE_LOGEMENT_TITRE to
            "Habitação acima do limiar sustentável",
        Cle.ALERTE_LOGEMENT_MSG to
            "Pagas %1\$s por mês acima do limiar de 33 %%. Em cinco anos isso representa %2\$s que não constroem qualquer património.",
        Cle.ALERTE_ENDETTEMENT_TITRE to
            "Taxa de endividamento acima de 35 %",
        Cle.ALERTE_ENDETTEMENT_MSG to
            "Com %1\$s estás acima do teto aplicado pelos credores. Uma consolidação de créditos ou um alargamento do prazo pode dar-te folga imediatamente.",
        Cle.ALERTE_DETTE_CHERE_TITRE to
            "Dívida cara: %1\$s",
        Cle.ALERTE_DETTE_CHERE_MSG to
            "A %1\$s por ano, cada unidade amortizada antecipadamente rende-te mais, e sem risco, do que qualquer aplicação. Custo atual: %2\$s por mês.",
        Cle.ALERTE_ABONNEMENTS_TITRE to
            "Subscrições em excesso",
        Cle.ALERTE_ABONNEMENTS_MSG to
            "Os teus compromissos não essenciais pesam %1\$s por mês, ou seja %2\$s do teu rendimento. É a bolsa de poupança mais rápida de mobilizar.",
        Cle.ALERTE_INFLATION_TITRE to
            "Inflação elevada em %1\$s",
        Cle.ALERTE_INFLATION_MSG to
            "A %1\$s por ano, o teu mínimo vital aumentará %2\$s por mês daqui a doze meses se nada mudar. O teu rendimento tem de acompanhar, senão a tua margem derrete.",
        Cle.ALERTE_DOUBLON_TITRE to
            "Risco de dupla contagem",
        Cle.ALERTE_DOUBLON_MSG to
            "Indicaste encargos de habitação no teu perfil e encargos de energia ou habitação na tua lista. Verifica que a mesma despesa não é contada duas vezes, caso contrário a análise julga-te mais limitado do que estás.",
        Cle.ALERTE_REVENUS_VARIABLES_TITRE to
            "Rendimentos muito variáveis",
        Cle.ALERTE_REVENUS_VARIABLES_MSG to
            "Uma parte importante dos teus rendimentos não está garantida. A análise retém apenas %1\$s dessa parte variável para não construir o teu orçamento sobre areia.",
        Cle.ALERTE_FONDS_COMPLET_TITRE to
            "Fundo de emergência completo",
        Cle.ALERTE_FONDS_COMPLET_MSG to
            "Cobres %1\$s de encargos. Já podes investir com tranquilidade: é esta reserva que te permitirá nunca vender no momento errado.",
        Cle.ALERTE_EPARGNE_CIBLE_TITRE to
            "Esforço de poupança no nível previsto",
        Cle.ALERTE_EPARGNE_CIBLE_MSG to
            "Transformas %1\$s do teu rendimento em património, ou seja %2\$s por mês. Mantido durante dez anos, este esforço muda a natureza da tua situação.",
        Cle.ALERTE_NIVEAU_VIE_TITRE to
            "Nível de vida confortável para %1\$s",
        Cle.ALERTE_NIVEAU_VIE_MSG to
            "O teu rendimento disponível excede em %1\$s a mediana local. Esse avanço é exatamente o que convém converter em património antes que se transforme em estilo de vida.",
        Cle.COMPARAISON_REVENU_BIEN_SUPERIEUR to
            "Ganhas bastante mais do que a mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_SUPERIEUR to
            "Ganhas um pouco mais do que a mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_MEDIAN to
            "Situas-te em torno da mediana de %1\$s. ",
        Cle.COMPARAISON_REVENU_INFERIEUR to
            "Ganhas menos do que a mediana de %1\$s. ",
        Cle.COMPARAISON_LOYER_CHER to
            "Em contrapartida, a tua habitação custa bastante mais do que a média local: é aí que se perde a tua vantagem.",
        Cle.COMPARAISON_LOYER_BON_MARCHE to
            "E a tua habitação custa bastante menos do que a média local, o que é uma vantagem estrutural considerável.",
        Cle.COMPARAISON_LOYER_ALIGNE to
            "O teu custo de habitação está alinhado com o mercado local.",
        Cle.SITUATION_ETUDIANT to
            "Estudante",
        Cle.SITUATION_SALARIE to
            "Trabalhador por conta de outrem",
        Cle.SITUATION_FONCTIONNAIRE to
            "Funcionário público",
        Cle.SITUATION_INDEPENDANT to
            "Trabalhador independente",
        Cle.SITUATION_ENTREPRENEUR to
            "Empresário",
        Cle.SITUATION_RETRAITE to
            "Reformado",
        Cle.SITUATION_SANS_EMPLOI to
            "Sem emprego",
        Cle.STABILITE_TRES_STABLE to
            "Muito estável",
        Cle.STABILITE_TRES_STABLE_DETAIL to
            "Muito estável (contrato sem termo, setor público)",
        Cle.STABILITE_STABLE to
            "Estável",
        Cle.STABILITE_STABLE_DETAIL to
            "Estável (contrato sem termo com prémios)",
        Cle.STABILITE_VARIABLE to
            "Variável",
        Cle.STABILITE_VARIABLE_DETAIL to
            "Variável (contrato a termo, trabalho temporário, comissões)",
        Cle.STABILITE_TRES_VARIABLE to
            "Muito variável",
        Cle.STABILITE_TRES_VARIABLE_DETAIL to
            "Muito variável (freelance, sazonal)",
        Cle.LOGEMENT_LOCATAIRE to
            "Arrendatário",
        Cle.LOGEMENT_COLOCATION to
            "Casa partilhada",
        Cle.LOGEMENT_PROPRIETAIRE_CREDIT to
            "Proprietário com crédito",
        Cle.LOGEMENT_PROPRIETAIRE_SANS_CREDIT to
            "Proprietário sem crédito",
        Cle.LOGEMENT_HEBERGE to
            "Alojado a título gratuito",
        Cle.RISQUE_PRUDENT to
            "Prudente",
        Cle.RISQUE_PRUDENT_DESC to
            "Acima de tudo, não quero perder nada",
        Cle.RISQUE_EQUILIBRE to
            "Equilibrado",
        Cle.RISQUE_EQUILIBRE_DESC to
            "Aceito variações moderadas",
        Cle.RISQUE_DYNAMIQUE to
            "Dinâmico",
        Cle.RISQUE_DYNAMIQUE_DESC to
            "Procuro o desempenho a longo prazo",
        Cle.RISQUE_OFFENSIF to
            "Agressivo",
        Cle.RISQUE_OFFENSIF_DESC to
            "Suporto fortes variações",
        Cle.PERIODICITE_MENSUELLE to
            "Mensal",
        Cle.PERIODICITE_BIMESTRIELLE to
            "A cada 2 meses",
        Cle.PERIODICITE_TRIMESTRIELLE to
            "Trimestral",
        Cle.PERIODICITE_SEMESTRIELLE to
            "Semestral",
        Cle.PERIODICITE_ANNUELLE to
            "Anual",
        Cle.CATEGORIE_LOGEMENT to
            "Habitação",
        Cle.CATEGORIE_ENERGIE to
            "Energia e água",
        Cle.CATEGORIE_ASSURANCE to
            "Seguros",
        Cle.CATEGORIE_SANTE to
            "Saúde e seguro",
        Cle.CATEGORIE_TRANSPORT to
            "Transportes",
        Cle.CATEGORIE_TELECOM to
            "Telefone e internet",
        Cle.CATEGORIE_ALIMENTATION to
            "Alimentação",
        Cle.CATEGORIE_IMPOTS to
            "Impostos e taxas",
        Cle.CATEGORIE_EDUCATION to
            "Educação e creche",
        Cle.CATEGORIE_CREDIT to
            "Créditos",
        Cle.CATEGORIE_ABONNEMENT to
            "Subscrições e lazer",
        Cle.CATEGORIE_SPORT to
            "Desporto e bem-estar",
        Cle.CATEGORIE_DONS to
            "Doações e apoio familiar",
        Cle.CATEGORIE_AUTRE to
            "Outro",
        Cle.DETTE_IMMOBILIER to
            "Crédito habitação",
        Cle.DETTE_CONSOMMATION to
            "Crédito ao consumo",
        Cle.DETTE_AUTO to
            "Crédito automóvel",
        Cle.DETTE_RENOUVELABLE to
            "Crédito renovável",
        Cle.DETTE_ETUDIANT to
            "Crédito estudantil",
        Cle.DETTE_DECOUVERT to
            "Descoberto bancário",
        Cle.DETTE_FAMILLE to
            "Dívida familiar ou privada",
        Cle.DETTE_AUTRE to
            "Outra dívida",
        Cle.OBJECTIF_FONDS_URGENCE to
            "Fundo de emergência",
        Cle.OBJECTIF_DETTE to
            "Amortização antecipada",
        Cle.OBJECTIF_IMMOBILIER to
            "Entrada para habitação",
        Cle.OBJECTIF_PROJET to
            "Projeto (viagem, equipamento)",
        Cle.OBJECTIF_RETRAITE to
            "Reforma",
        Cle.OBJECTIF_AUTRE to
            "Outro",
        Cle.ENVELOPPE_INTOUCHABLE to
            "Intocável",
        Cle.ENVELOPPE_INTOUCHABLE_SOUS to
            "O que não podes deixar de pagar",
        Cle.ENVELOPPE_IMPREVUS to
            "Imprevistos",
        Cle.ENVELOPPE_IMPREVUS_SOUS to
            "A almofada que absorve os choques",
        Cle.ENVELOPPE_EPARGNE to
            "Para poupar",
        Cle.ENVELOPPE_EPARGNE_SOUS to
            "Seguro, disponível, sem risco",
        Cle.ENVELOPPE_INVESTISSEMENT to
            "Para investir",
        Cle.ENVELOPPE_INVESTISSEMENT_SOUS to
            "Longo prazo, rendimento, risco controlado",
        Cle.ENVELOPPE_LIBRE to
            "Livre para gastar",
        Cle.ENVELOPPE_LIBRE_SOUS to
            "O teu orçamento de prazer, sem culpa",
        Cle.ENVELOPPE_DECOUVERT to
            "Défice estrutural",
        Cle.ENVELOPPE_DECOUVERT_SOUS to
            "O buraco a fechar primeiro",
        Cle.PHASE_REDRESSEMENT to
            "Recuperação",
        Cle.PHASE_REDRESSEMENT_DESC to
            "As tuas despesas excedem os teus rendimentos. Prioridade absoluta: fechar a diferença.",
        Cle.PHASE_STABILISATION to
            "Estabilização",
        Cle.PHASE_STABILISATION_DESC to
            "Sem almofada. Um imprevisto transforma-se em dívida. Construímos o primeiro mês de reserva.",
        Cle.PHASE_SECURISATION to
            "Consolidação",
        Cle.PHASE_SECURISATION_DESC to
            "A almofada está a encher. Levamo-la ao nível que te protege de um contratempo.",
        Cle.PHASE_CONSTRUCTION to
            "Construção",
        Cle.PHASE_CONSTRUCTION_DESC to
            "A tua segurança está garantida. O dinheiro excedente vai trabalhar a longo prazo.",
        Cle.PHASE_OPTIMISATION to
            "Otimização",
        Cle.PHASE_OPTIMISATION_DESC to
            "O património está construído. Agora arbitra-se entre desempenho, fiscalidade e qualidade de vida.",
        Cle.PHASE_LIBERTE to
            "Liberdade financeira",
        Cle.PHASE_LIBERTE_DESC to
            "O teu património cobre de forma duradoura o teu estilo de vida. Trabalhar torna-se uma escolha.",
        Cle.NIVEAU_CRITIQUE to
            "Crítico",
        Cle.NIVEAU_ALERTE to
            "A vigiar",
        Cle.NIVEAU_CORRECT to
            "Correto",
        Cle.NIVEAU_EXCELLENT to
            "Excelente",
        Cle.GRAVITE_CRITIQUE to
            "Crítico",
        Cle.GRAVITE_IMPORTANTE to
            "Importante",
        Cle.GRAVITE_VIGILANCE to
            "Atenção",
        Cle.GRAVITE_POSITIVE to
            "Boa notícia",
        Cle.INDICATEUR_TAUX_EFFORT_LOGEMENT to
            "Taxa de esforço na habitação",
        Cle.INDICATEUR_TAUX_ENDETTEMENT to
            "Taxa de endividamento",
        Cle.INDICATEUR_POIDS_CHARGES_FIXES to
            "Peso dos encargos fixos",
        Cle.INDICATEUR_TAUX_EPARGNE to
            "Taxa de poupança",
        Cle.INDICATEUR_AUTONOMIE to
            "Autonomia financeira",
        Cle.INDICATEUR_RESTE_A_VIVRE to
            "Rendimento disponível por pessoa",
        Cle.INDICATEUR_RESILIENCE_INFLATION to
            "Resiliência à inflação",
        Cle.INDICATEUR_PATRIMOINE_RELATIF to
            "Património sobre rendimento anual",
        Cle.CONSEIL_CAT_URGENCE to
            "Tratar o mais urgente",
        Cle.CONSEIL_CAT_LOGEMENT to
            "Habitação",
        Cle.CONSEIL_CAT_DETTE to
            "Dívidas",
        Cle.CONSEIL_CAT_CHARGES to
            "Encargos fixos",
        Cle.CONSEIL_CAT_EPARGNE to
            "Poupança",
        Cle.CONSEIL_CAT_INVESTISSEMENT to
            "Investimento",
        Cle.CONSEIL_CAT_REVENU to
            "Rendimentos",
        Cle.CONSEIL_CAT_OPTIMISATION to
            "Otimização",
        Cle.THEME_SYSTEME to
            "Seguir o sistema",
        Cle.THEME_CLAIR to
            "Sempre claro",
        Cle.THEME_SOMBRE to
            "Sempre escuro",
        Cle.PDF_TITRE to
            "Diagnóstico financeiro",
        Cle.PDF_ENTETE to
            "%1\$s · %2\$s · agregado de %3\$d",
        Cle.PDF_SECTION_SYNTHESE to
            "Síntese",
        Cle.PDF_SECTION_REPARTITION to
            "Repartição mensal recomendada",
        Cle.PDF_SECTION_FONDS to
            "Fundo de emergência",
        Cle.PDF_SECTION_INDICATEURS to
            "Indicadores",
        Cle.PDF_SECTION_PLAN to
            "Plano de ação",
        Cle.PDF_SCORE to
            "Pontuação de saúde financeira",
        Cle.PDF_SCORE_VALEUR to
            "%1\$d / 100 — %2\$s",
        Cle.PDF_PHASE to
            "Fase",
        Cle.PDF_PHASE_VALEUR to
            "%1\$d/6 — %2\$s",
        Cle.PDF_MARGE to
            "Margem de manobra",
        Cle.PDF_RESERVE_ACTUELLE to
            "Reserva atual",
        Cle.PDF_CIBLE to
            "Objetivo",
        Cle.PDF_CIBLE_VALEUR to
            "%1\$s (%2\$s)",
        Cle.PDF_AUTONOMIE to
            "Autonomia constatada",
        Cle.PDF_CIBLE_ATTEINTE to
            "Objetivo alcançado em",
        Cle.PDF_ENVELOPPE_LIGNE to
            "%1\$s (%2\$s)",
        Cle.PDF_INDICATEUR_LIGNE to
            "%1\$s — %2\$s",
        Cle.PDF_CONSEIL_TITRE to
            "%1\$d. %2\$s",
        Cle.PDF_CONSEIL_ACTION to
            "A fazer: %1\$s",
        Cle.PDF_CONSEIL_GAIN to
            "Ganho estimado: %1\$s por mês (%2\$s por ano)",
        Cle.PDF_MENTIONS to
            "Documento produzido pelo MonBudget a partir das informações que introduziste e do referencial de custo de vida incorporado para %1\$s. É um auxílio à decisão, não um aconselhamento de investimento.",
        Cle.PARTAGE_SUJET to
            "O meu diagnóstico financeiro",
        Cle.PARTAGE_CHOISIR to
            "Partilhar o relatório",
        Cle.NAV_BORD to
            "Painel",
        Cle.NAV_ANALYSE to
            "Análise",
        Cle.NAV_BUDGET to
            "Gastos",
        Cle.NAV_PROJETER to
            "Projetar",
        Cle.NAV_PLAN to
            "Plano",
        Cle.ACTION_REDUIRE to
            "Recolher",
        Cle.ACTION_DEVELOPPER to
            "Expandir",
        Cle.ACTION_DIMINUER to
            "Diminuir",
        Cle.ACTION_AUGMENTER to
            "Aumentar",
        Cle.CHAMP_OBLIGATOIRE to
            "%1\$s *",
        Cle.MEDIANE_LOCALE to
            "Mediana local: %1\$s",
        Cle.BORD_SALUT to
            "Olá %1\$s",
        Cle.BORD_SANS_PRENOM to
            "A tua situação",
        Cle.BORD_LIEU_INFLATION to
            "%1\$s · inflação %2\$s",
        Cle.BORD_PHASE_PUCE to
            "Fase %1\$d/6 · %2\$s",
        Cle.BORD_REGLAGES to
            "Definições",
        Cle.BORD_REVENU_ENTETE to
            "Rendimento de referência · %1\$s",
        Cle.BORD_IL_TE_MANQUE to
            "FALTAM-TE",
        Cle.BORD_TU_PEUX_DEPENSER to
            "PODES GASTAR",
        Cle.BORD_PAR_JOUR to
            "ou seja %1\$s por dia",
        Cle.BORD_PART_REVENU to
            "%1\$s do rendimento",
        Cle.BORD_ENVELOPPES_TITRE to
            "Os teus cinco envelopes",
        Cle.BORD_ENVELOPPES_SOUS to
            "Abre um envelope para perceber como o seu montante foi calculado.",
        Cle.BORD_NOTE_REFERENTIEL to
            "As referências de custo de vida provêm do referencial incorporado para %1\$s. Podes alterá-las nas definições.",
        Cle.FONDS_TITRE to
            "Fundo de emergência",
        Cle.FONDS_SOUS_TITRE to
            "O que te separa do crédito ao consumo no dia em que tudo se complica.",
        Cle.FONDS_COUVERTS_SUR to
            "cobertos de %1\$s previstos",
        Cle.FONDS_RESERVE_ACTUELLE to
            "Reserva atual",
        Cle.FONDS_CIBLE_SITUATION to
            "Objetivo para a tua situação",
        Cle.FONDS_EFFORT_ALLOUE to
            "Esforço mensal atribuído",
        Cle.FONDS_OBJECTIF_DANS to
            "Objetivo alcançado em %1\$s",
        Cle.FONDS_OBJECTIF_MSG to
            "A este ritmo, a tua reserva atingirá %1\$s sem que tenhas de pensar nisso.",
        Cle.ALERTE_ENJEU to
            "Em jogo: %1\$s por mês",
        Cle.BORD_PROCHAINE_ACTION to
            "A tua próxima ação",
        Cle.BORD_PLAN_PESE to
            "O teu plano completo vale %1\$s por mês.",
        Cle.BORD_LEVIER_RENTABLE to
            "A alavanca mais rentável para ti hoje.",
        Cle.BORD_GAIN_PUCE to
            "+ %1\$s por mês",
        Cle.BORD_VOIR_PLAN to
            "Ver o plano completo",
        Cle.ANALYSE_SANTE to
            "Saúde financeira",
        Cle.ANALYSE_SUR_100 to
            "em 100",
        Cle.ANALYSE_PHASE_PUCE to
            "Fase %1\$d/6",
        Cle.ANALYSE_PILIERS_TITRE to
            "Perfil em seis pilares",
        Cle.ANALYSE_PILIERS_SOUS to
            "A forma importa mais do que a área: uma cava marcada é um ponto de rutura.",
        Cle.ANALYSE_SCORE_SUR_100 to
            "%1\$d/100",
        Cle.ANALYSE_INDICATEURS_TITRE to
            "Indicadores detalhados",
        Cle.ANALYSE_INDICATEURS_SOUS to
            "O traço vertical marca o limiar a partir do qual a situação muda de natureza.",
        Cle.ANALYSE_CIBLE to
            "objetivo %1\$s",
        Cle.ANALYSE_REPERE_TITRE to
            "O que o MonBudget detetou",
        Cle.ANALYSE_REPERE_SOUS_UN to
            "%1\$d sinal detetado na tua situação.",
        Cle.ANALYSE_REPERE_SOUS to
            "%1\$d sinais detetados na tua situação.",
        Cle.ANALYSE_FACE_A to
            "Face a %1\$s",
        Cle.ANALYSE_FACE_A_SOUS to
            "Tudo é expresso por unidade de consumo, para comparar o que é comparável.",
        Cle.ANALYSE_TON_REVENU to
            "O teu rendimento",
        Cle.ANALYSE_TON_LOGEMENT to
            "A tua habitação",
        Cle.ANALYSE_TON_RESTE to
            "O teu rendimento disponível",
        Cle.ANALYSE_POSITION_REVENU to
            "Posição no rendimento",
        Cle.ANALYSE_POSITION_LOGEMENT to
            "Posição na habitação",
        Cle.ANALYSE_POSITION_RESTE to
            "Posição no rendimento disponível",
        Cle.ANALYSE_FOIS_MEDIANE to
            "%1\$s × a mediana",
        Cle.PLAN_TITRE to
            "O teu plano de ação",
        Cle.PLAN_SOUS_TITRE_UN to
            "%1\$d alavanca identificada na tua situação.",
        Cle.PLAN_SOUS_TITRE to
            "%1\$d alavancas identificadas na tua situação, ordenadas por prioridade.",
        Cle.PLAN_GAIN_ANNUEL to
            "por mês, ou seja %1\$s por ano se aplicares todo o plano.",
        Cle.PLAN_SCORE_ACTUEL to
            "Pontuação atual",
        Cle.PLAN_SCORE_VALEUR to
            "%1\$d / 100",
        Cle.PLAN_PHASE to
            "Fase",
        Cle.PLAN_VIDE_TITRE to
            "Nada a corrigir de imediato",
        Cle.PLAN_VIDE_MSG to
            "A tua situação não revela qualquer alavanca significativa. Continua a registá-la todos os meses para vigiar a trajetória.",
        Cle.PLAN_A_FAIRE to
            "A FAZER",
        Cle.PLAN_GAIN_ESTIME to
            "Ganho estimado",
        Cle.PLAN_PAR_MOIS to
            "%1\$s / mês",
        Cle.PLAN_PAR_AN to
            "%1\$s / ano",
        Cle.PLAN_EXPORTER_PDF to
            "Exportar o diagnóstico em PDF",
        Cle.PLAN_MENTION to
            "O MonBudget é um auxílio à decisão baseado nas informações que introduzes. Não é aconselhamento de investimento personalizado.",
        Cle.PROJ_SERIE_PATRIMOINE to
            "Património líquido",
        Cle.PROJ_SERIE_EPARGNE to
            "Poupança líquida",
        Cle.PROJ_TITRE to
            "Para onde leva a tua trajetória",
        Cle.PROJ_SOUS_TITRE to
            "Projeção a %1\$s, inflação de %2\$s e rendimentos indexados parcialmente.",
        Cle.PROJ_PATRIMOINE_AUJOURDHUI to
            "Património líquido hoje",
        Cle.PROJ_PATRIMOINE_DANS to
            "Património líquido em %1\$s",
        Cle.PROJ_COUT_INFLATION to
            "Custo acumulado da inflação",
        Cle.PROJ_SORTIE_DETTE to
            "Última dívida liquidada em",
        Cle.PROJ_BASCULE_TITRE to
            "Ponto de viragem em %1\$s",
        Cle.PROJ_BASCULE_MSG to
            "Se nada mudar, a indexação das tuas despesas ultrapassará o crescimento dos teus rendimentos no mês %1\$d. É esse o prazo que tens para agir sem pressão.",
        Cle.PROJ_HYPOTHESES_TITRE to
            "Pressupostos utilizados",
        Cle.PROJ_HYPOTHESES_SOUS to
            "Uma projeção vale o que valem os seus pressupostos. Eis tudo o que a sustenta.",
        Cle.PROJ_INFLATION_ANNUELLE to
            "Inflação anual",
        Cle.PROJ_RENDEMENT_EPARGNE to
            "Rendimento da poupança líquida",
        Cle.PROJ_RENDEMENT_PLACEMENTS to
            "Rendimento das aplicações",
        Cle.PROJ_PROGRESSION_REVENUS to
            "Crescimento dos rendimentos",
        Cle.PROJ_EFFET_CARRIERE to
            "%1\$s + efeito de carreira",
        Cle.PROJ_NOTE_INDEXATION to
            "Assume-se que os rendimentos seguem 70 % da inflação: a indexação integral é rara e supor o contrário produziria uma projeção demasiado favorável.",
        Cle.PROJ_AXE_AUJOURDHUI to
            "hoje",
        Cle.PROJ_AXE_UN_AN to
            "+1 ano",
        Cle.PROJ_AXE_ANS to
            "+%1\$d anos",
        Cle.SIM_TITRE to
            "E se…?",
        Cle.SIM_SOUS_TITRE to
            "Muda um pressuposto: tudo é recalculado instantaneamente, sem alterar os teus dados.",
        Cle.SIM_REINITIALISER to
            "Repor",
        Cle.SIM_REVENU to
            "O meu rendimento varia",
        Cle.SIM_REVENU_AIDE to
            "Um aumento, uma mudança de função, passar a tempo parcial.",
        Cle.SIM_LOGEMENT to
            "A minha habitação varia",
        Cle.SIM_LOGEMENT_AIDE to
            "Mudança, casa partilhada, renegociação do crédito.",
        Cle.SIM_CHARGES to
            "Os meus encargos variam",
        Cle.SIM_CHARGES_AIDE to
            "Cancelamentos, comparar ofertas, uma nova subscrição.",
        Cle.SIM_INFLATION to
            "Inflação simulada",
        Cle.SIM_INFLATION_AIDE to
            "Atualmente %1\$s onde vives. Testa um choque de preços para medir a tua resistência real.",
        Cle.SIM_PERTE_REVENU to
            "Perco o meu rendimento principal",
        Cle.SIM_PERTE_REVENU_AIDE to
            "O teste de resistência mais útil: quanto tempo aguentas?",
        Cle.SIM_ECART_TITRE to
            "O que isso muda",
        Cle.SIM_ECART_SOUS to
            "Situação atual comparada com o teu pressuposto.",
        Cle.SIM_MARGE to
            "Margem de manobra",
        Cle.SIM_LIBRE to
            "Livre para gastar",
        Cle.SIM_MIS_DE_COTE to
            "Posto de lado todos os meses",
        Cle.SIM_TOUT_VERS_URGENCE to
            "Tudo vai atualmente para reconstituir o teu fundo de emergência.",
        Cle.SIM_SCORE_SANTE to
            "Pontuação de saúde",
        Cle.SIM_CHANGEMENT_PHASE to
            "Passas para a fase «%1\$s»",
        Cle.SIM_ECART_DETAIL to
            "%1\$s por mês, ou seja %2\$s por ano",
        Cle.HISTO_SERIE_MARGE to
            "Margem real registada",
        Cle.HISTO_TITRE to
            "A tua trajetória real",
        Cle.HISTO_SOUS_TITRE to
            "%1\$d meses registados. É o único gráfico que nada pressupõe.",
        Cle.HISTO_SCORE_MOIS to
            "Pontuação %1\$s",
        Cle.BUDGET_ONGLET_CHARGES to
            "Encargos",
        Cle.BUDGET_ONGLET_DETTES to
            "Dívidas",
        Cle.BUDGET_ONGLET_OBJECTIFS to
            "Objetivos",
        Cle.CHARGES_TITRE to
            "Encargos recorrentes",
        Cle.CHARGES_SOUS_TITRE to
            "A renda e os encargos de habitação são introduzidos no teu perfil: não os repitas aqui.",
        Cle.CHARGES_ESSENTIELLES to
            "Essenciais",
        Cle.CHARGES_CONFORT to
            "Conforto",
        Cle.CHARGES_CONFORT_LOISIRS to
            "Conforto e lazer",
        Cle.CHARGES_TOTAL to
            "Total mensualizado",
        Cle.CHARGES_AJOUTER to
            "Adicionar um encargo",
        Cle.CHARGES_VIDE_TITRE to
            "Nenhum encargo registado",
        Cle.CHARGES_VIDE_MSG to
            "Sem os teus encargos recorrentes, a análise sobrestima o que podes gastar. Começa pelos três mais pesados.",
        Cle.CHARGE_LIGNE_META to
            "%1\$s · %2\$s",
        Cle.CHARGE_LIGNE_PERIODIQUE to
            "%1\$s / %2\$s",
        Cle.CHARGE_NOUVELLE to
            "Novo encargo",
        Cle.CHARGE_MODIFIER to
            "Modificar o encargo",
        Cle.CHAMP_INTITULE to
            "Designação",
        Cle.CHAMP_MONTANT to
            "Montante",
        Cle.CHAMP_CATEGORIE to
            "Categoria",
        Cle.CHAMP_PERIODICITE to
            "Periodicidade",
        Cle.CHARGE_INCOMPRESSIBLE to
            "Encargo incompressível",
        Cle.CHARGE_INCOMPRESSIBLE_AIDE to
            "Um encargo incompressível entra no teu mínimo vital. Caso contrário, é financiado pelo teu envelope livre.",
        Cle.DETTES_TITRE to
            "Dívidas em curso",
        Cle.DETTES_SOUS_TITRE to
            "A taxa importa mais do que o montante: é ela que decide a ordem de amortização.",
        Cle.DETTES_CAPITAL_TOTAL to
            "Capital em dívida",
        Cle.DETTES_MENSUALITES to
            "Prestações totais",
        Cle.DETTES_INTERETS_MOIS to
            "Dos quais juros este mês",
        Cle.DETTES_INTERETS_AN to
            "Em doze meses, os juros representam %1\$s que nada amortizam.",
        Cle.DETTES_AJOUTER to
            "Adicionar uma dívida",
        Cle.DETTES_VIDE_TITRE to
            "Nenhuma dívida registada",
        Cle.DETTES_VIDE_MSG to
            "Ainda bem. Se tens um crédito, um descoberto ou um empréstimo familiar, adiciona-o: a análise usa-o para dimensionar o teu fundo de emergência.",
        Cle.DETTE_CAPITAL_RESTANT to
            "Capital remanescente",
        Cle.DETTE_MENSUALITE to
            "Prestação",
        Cle.DETTE_DONT_INTERETS to
            "Dos quais juros",
        Cle.DETTE_PART_CAPITAL to
            "A parte da tua prestação que amortiza realmente capital.",
        Cle.DETTE_NOUVELLE to
            "Nova dívida",
        Cle.DETTE_MODIFIER to
            "Modificar a dívida",
        Cle.CHAMP_TYPE to
            "Tipo",
        Cle.CHAMP_TAUX_ANNUEL to
            "Taxa anual",
        Cle.CHAMP_TAUX_AIDE to
            "TAEG. Em caso de dúvida: cerca de 20 % para um crédito renovável, 5 % para um empréstimo pessoal.",
        Cle.OBJECTIFS_TITRE to
            "Os teus objetivos",
        Cle.OBJECTIFS_SOUS_TITRE to
            "Um montante, uma data, um nome: é isso que faz durar um esforço de poupança.",
        Cle.OBJECTIFS_CAPACITE to
            "Capacidade de poupança mensal",
        Cle.OBJECTIFS_RESTE_FINANCER to
            "Falta financiar no total",
        Cle.OBJECTIFS_AJOUTER to
            "Adicionar um objetivo",
        Cle.OBJECTIFS_VIDE_TITRE to
            "Nenhum objetivo definido",
        Cle.OBJECTIFS_VIDE_MSG to
            "Poupar sem destino não se aguenta: o primeiro arbítrio difícil leva tudo.",
        Cle.OBJECTIF_AVANCEMENT to
            "Progresso",
        Cle.OBJECTIF_SUR to
            "%1\$s de %2\$s",
        Cle.OBJECTIF_ATTEINT_DANS to
            "Ao ritmo da tua poupança atual, alcançado em %1\$s se dedicares tudo.",
        Cle.OBJECTIF_NOUVEAU to
            "Novo objetivo",
        Cle.OBJECTIF_MODIFIER to
            "Modificar o objetivo",
        Cle.CHAMP_MONTANT_VISE to
            "Montante alvo",
        Cle.CHAMP_DEJA_REUNI to
            "Já reunido",
        Cle.ACTION_ENREGISTRER to
            "Guardar",
        Cle.ACTION_SUPPRIMER to
            "Eliminar",
        Cle.ACTION_ANNULER to
            "Cancelar",
        Cle.ACTION_RETOUR to
            "Voltar",
        Cle.POURCENT_ENTIER to
            "%1\$d %%",
        Cle.REGLAGES_TITRE to
            "Definições",
        Cle.REGLAGES_IDENTITE to
            "Identidade e agregado",
        Cle.CHAMP_PRENOM to
            "Nome próprio",
        Cle.CHAMP_AGE to
            "Idade",
        Cle.CHAMP_ADULTES to
            "Adultos",
        Cle.CHAMP_ENFANTS to
            "Filhos",
        Cle.CHAMP_SITUATION to
            "Situação",
        Cle.REGLAGES_VILLE_TITRE to
            "Cidade de referência",
        Cle.REGLAGES_VILLE_SOUS to
            "Atualmente %1\$s, inflação %2\$s.",
        Cle.REGLAGES_CHANGER_VILLE to
            "Mudar de cidade",
        Cle.REGLAGES_REVENUS to
            "Rendimentos",
        Cle.CHAMP_REVENU_NET to
            "Rendimento líquido regular",
        Cle.CHAMP_REVENUS_COMPLEMENTAIRES to
            "Rendimentos complementares",
        Cle.CHAMP_REVENUS_VARIABLES to
            "Rendimentos variáveis",
        Cle.CHAMP_STABILITE to
            "Estabilidade",
        Cle.REGLAGES_LOGEMENT to
            "Habitação",
        Cle.CHAMP_LOYER to
            "Renda ou prestação",
        Cle.REGLAGES_PATRIMOINE to
            "Poupança e património",
        Cle.CHAMP_EPARGNE_DISPONIBLE to
            "Poupança disponível",
        Cle.CHAMP_PATRIMOINE_INVESTI to
            "Património investido",
        Cle.CHAMP_PROFIL_RISQUE to
            "Perfil de risco",
        Cle.REGLAGES_RISQUE_DETAIL to
            "%1\$s. Rendimento aplicado: %2\$s.",
        Cle.CHAMP_AGE_RETRAITE to
            "Idade de fim de atividade",
        Cle.REGLAGES_INFLATION_TITRE to
            "Inflação personalizada",
        Cle.REGLAGES_INFLATION_SOUS to
            "Deixa vazio para usar o referencial local (%1\$s).",
        Cle.REGLAGES_INFLATION_AIDE to
            "Útil se o teu cabaz de consumo evolui de forma diferente da média.",
        Cle.REGLAGES_APPARENCE to
            "Aparência",
        Cle.REGLAGES_ENREGISTRER to
            "Guardar as minhas alterações",
        Cle.REGLAGES_ENREGISTRE to
            "Alterações guardadas, a tua análise foi recalculada.",
        Cle.REGLAGES_SUIVI_TITRE to
            "Acompanhamento mensal",
        Cle.REGLAGES_SUIVI_SOUS to
            "Guardado automaticamente sempre que abres a aplicação: a tua curva real constrói-se mês após mês.",
        Cle.REGLAGES_SUIVI_BOUTON to
            "Atualizar este mês agora",
        Cle.REGLAGES_RESET_TITRE to
            "Recomeçar do zero",
        Cle.REGLAGES_RESET_SOUS to
            "Apaga o perfil, os encargos, as dívidas, os objetivos, as despesas e o histórico.",
        Cle.REGLAGES_RESET_BOUTON to
            "Repor tudo",
        Cle.REGLAGES_RESET_CONFIRM_TITRE to
            "Apagar tudo?",
        Cle.REGLAGES_RESET_CONFIRM_MSG to
            "O teu perfil, encargos, dívidas, objetivos, despesas e histórico serão eliminados definitivamente. Esta ação é irreversível.",
        Cle.REGLAGES_RESET_CONFIRM_BOUTON to
            "Eliminar definitivamente",
        Cle.REGLAGES_VERSION to
            "Versão",
        Cle.REGLAGES_DONNEES to
            "Dados",
        Cle.REGLAGES_DONNEES_VALEUR to
            "Armazenados apenas neste dispositivo",
        Cle.REGLAGES_HORS_CONNEXION to
            "O MonBudget funciona integralmente offline. Nenhum dado financeiro sai do teu telemóvel.",
        Cle.ONB_ETAPE_SUR to
            "Etapa %1\$d de %2\$d",
        Cle.ONB_COMMENCER to
            "Começar",
        Cle.ONB_CONTINUER to
            "Continuar",
        Cle.ONB_LANCER to
            "Lançar a minha análise",
        Cle.ONB_REVENU_REQUIS to
            "Introduz pelo menos o teu rendimento líquido mensal para continuar.",
        Cle.ONB_BIENVENUE_TITRE to
            "O teu dinheiro merece melhor do que uma folha de cálculo",
        Cle.ONB_BIENVENUE_TEXTE to
            "O MonBudget calcula o que podes realmente gastar, o que não deves tocar, o que deves poupar e o que deves investir — tendo em conta a tua cidade, a inflação que aí se aplica e a composição do teu agregado.",
        Cle.ONB_BIENVENUE_LISTE to
            "Em oito perguntas obterás:",
        Cle.ONB_PROMESSE_1 to
            "O montante exato que podes gastar este mês, sem culpa",
        Cle.ONB_PROMESSE_2 to
            "A almofada de segurança de que a tua situação precisa, quantificada",
        Cle.ONB_PROMESSE_3 to
            "A tua posição real face ao nível de vida da tua cidade",
        Cle.ONB_PROMESSE_4 to
            "Um plano de ação ordenado por ganho mensal",
        Cle.ONB_PRENOM to
            "O teu nome (opcional)",
        Cle.ONB_VILLE_TITRE to
            "Onde vives?",
        Cle.ONB_VILLE_TEXTE to
            "O custo de vida, as rendas e a inflação nada têm em comum entre duas cidades. É isso que permite comparar-te com a referência certa e não com uma média nacional que não se parece contigo.",
        Cle.ONB_VILLE_RECHERCHE to
            "Procurar uma cidade ou país",
        Cle.ONB_VILLE_META to
            "%1\$s · índice %2\$d",
        Cle.ONB_VILLE_REPERES to
            "Referências para %1\$s",
        Cle.ONB_VILLE_LOYER_MEDIAN to
            "Renda mediana (1 pessoa)",
        Cle.ONB_VILLE_PANIER to
            "Cabaz vital mensal",
        Cle.ONB_VILLE_REVENU_MEDIAN to
            "Rendimento líquido mediano",
        Cle.ONB_VILLE_INFLATION to
            "Inflação anual",
        Cle.ONB_VILLE_ESTIMATION to
            "Estimativa a partir de estatísticas nacionais. Os teus valores reais terão prioridade.",
        Cle.ONB_FOYER_TITRE to
            "Quem vive deste orçamento?",
        Cle.ONB_FOYER_TEXTE to
            "Um agregado de quatro pessoas não gasta quatro vezes o que gasta uma pessoa sozinha. O MonBudget aplica a escala de unidades de consumo para dimensionar o teu mínimo vital com precisão.",
        Cle.ONB_TON_AGE to
            "A tua idade",
        Cle.ONB_ADULTES to
            "Adultos no agregado",
        Cle.ONB_ENFANTS to
            "Filhos a cargo",
        Cle.ONB_SITUATION_PRO to
            "A tua situação profissional",
        Cle.ONB_UC_TITRE to
            "Unidades de consumo",
        Cle.ONB_UC_VALEUR to
            "%1\$s UC",
        Cle.ONB_UC_EXPLICATION to
            "O primeiro adulto conta como 1, cada adulto adicional como 0,5 e cada criança como 0,3.",
        Cle.ONB_REVENUS_TITRE to
            "O que entra todos os meses",
        Cle.ONB_REVENUS_TEXTE to
            "Separamos o que está garantido do que não está. Um orçamento construído sobre prémios incertos desmorona-se no primeiro trimestre fraco.",
        Cle.ONB_REVENU_NET_AIDE to
            "Salário, pensão: o que chega todos os meses.",
        Cle.ONB_REVENU_COMPL_AIDE to
            "Prestações, pensão de alimentos, renda recebida.",
        Cle.ONB_REVENU_VARIABLE to
            "Rendimentos variáveis (média)",
        Cle.ONB_REVENU_VARIABLE_AIDE to
            "Prémios, trabalhos, comissões: média mensualizada.",
        Cle.ONB_STABILITE_QUESTION to
            "Qual é a estabilidade dos teus rendimentos?",
        Cle.ONB_STABILITE_DETAIL to
            "Apenas %1\$s dos teus rendimentos variáveis serão retidos na análise, e o teu fundo de emergência visará %2\$s de encargos.",
        Cle.ONB_LOGEMENT_TITRE to
            "A tua habitação",
        Cle.ONB_LOGEMENT_TEXTE to
            "É quase sempre a rubrica que decide tudo o resto. Acima de 33 % do rendimento, nenhum ajuste noutras linhas consegue compensar.",
        Cle.ONB_TA_SITUATION to
            "A tua situação",
        Cle.ONB_LOYER to
            "Renda ou prestação do crédito",
        Cle.ONB_CHARGES_LOGEMENT_AIDE to
            "Água, energia, condomínio, imposto sobre imóveis diluído. Não os repitas nos teus encargos detalhados.",
        Cle.ONB_EPARGNE_TITRE to
            "O que já tens",
        Cle.ONB_EPARGNE_TEXTE to
            "A tua poupança existente determina se deves primeiro proteger-te ou se já podes pôr o teu dinheiro a trabalhar. É isso que decide toda a estratégia.",
        Cle.ONB_EPARGNE_AIDE to
            "O que podes mobilizar em 48 h: contas, depósitos.",
        Cle.ONB_PATRIMOINE_INVESTI to
            "Património já investido",
        Cle.ONB_PATRIMOINE_AIDE to
            "Aplicações de longo prazo: ações, fundos, seguro de vida, imobiliário de arrendamento líquido.",
        Cle.ONB_RISQUE_TITRE to
            "A tua relação com o risco",
        Cle.ONB_RISQUE_TEXTE to
            "Não se trata de coragem mas de horizonte. Quanto mais distante for a data em que precisarás desse dinheiro, mais indiferentes se tornam as variações de curto prazo.",
        Cle.ONB_RISQUE_QUESTION to
            "Quando pensas nas tuas aplicações",
        Cle.ONB_RISQUE_DETAIL to
            "%1\$s. Rendimento anual aplicado à projeção: %2\$s.",
        Cle.ONB_AGE_RETRAITE to
            "Idade prevista de fim de atividade",
        Cle.ONB_HORIZON_TITRE to
            "Horizonte de investimento",
        Cle.ONB_HORIZON_CONFORTABLE to
            "Horizonte confortável: podes aceitar variações do mercado sem nunca seres obrigado a vender no momento errado.",
        Cle.ONB_HORIZON_COURT to
            "Horizonte curto: a exposição ao risco será deliberadamente reduzida na alocação proposta.",
        Cle.ONB_RECAP_TITRE to
            "Tudo pronto",
        Cle.ONB_RECAP_TEXTE to
            "Eis o que o MonBudget reteve. Poderás ajustar tudo a qualquer momento no separador Orçamento.",
        Cle.ONB_RECAP_VILLE to
            "Cidade de referência",
        Cle.ONB_RECAP_FOYER to
            "Agregado",
        Cle.ONB_RECAP_FOYER_VALEUR to
            "%1\$d %2\$s · %3\$s UC",
        Cle.ONB_PERSONNE to
            "pessoa",
        Cle.ONB_PERSONNES to
            "pessoas",
        Cle.ONB_RECAP_INFLATION to
            "Inflação aplicada",
        Cle.ONB_PREREMPLIR_TITRE to
            "Pré-preencher os meus encargos",
        Cle.ONB_PREREMPLIR_TEXTE to
            "O MonBudget propõe montantes calibrados para %1\$s e a dimensão do teu agregado. Corrigir um número é bem mais rápido do que inventá-lo.",
        Cle.CONS_DEFICIT_TITRE to
            "Fechar uma diferença de %1\$s por mês",
        Cle.CONS_DEFICIT_EXPL to
            "Enquanto as tuas despesas excederem os teus rendimentos, nenhum método de orçamento pode funcionar. Só três alavancas atuam a essa escala: a habitação, as prestações de crédito e o rendimento.",
        Cle.CONS_DEFICIT_ACTION to
            "Esta semana, quantifica o que renderia alargar o prazo dos teus créditos, partilhar casa ou mudar, e pedir um aumento. Fica com a combinação que cubra os %1\$s.",
        Cle.CONS_REVOLVING_TITRE to
            "Extinguir «%1\$s» como prioridade absoluta",
        Cle.CONS_REVOLVING_EXPL to
            "A %1\$s, esta dívida custa-te %2\$s por mês de juros puros. Sobre o capital em dívida de %3\$s, são %4\$s por ano que nada amortizam.",
        Cle.CONS_REVOLVING_ACTION to
            "Pede o refinanciamento desta linha com um empréstimo pessoal clássico: a taxa é estruturalmente três a quatro vezes mais baixa.",
        Cle.CONS_PREMIER_MOIS_TITRE to
            "Constituir um primeiro mês de reserva",
        Cle.CONS_PREMIER_MOIS_EXPL to
            "Passar de zero a um mês de encargos é o ganho de segurança mais rentável de todo o teu percurso financeiro: elimina o recurso automático ao crédito ao primeiro imprevisto.",
        Cle.CONS_PREMIER_MOIS_ACTION to
            "Abre uma conta poupança dedicada e programa uma transferência automática de %1\$s no dia seguinte ao teu salário. Objetivo: %2\$s.",
        Cle.CONS_DETTE_CHERE_TITRE to
            "Amortizar «%1\$s» antecipadamente",
        Cle.CONS_DETTE_CHERE_EXPL to
            "Amortizar uma dívida a %1\$s equivale a uma aplicação garantida à mesma taxa, isenta de imposto e sem risco. A tua carteira investida visa %2\$s, com risco.",
        Cle.CONS_DETTE_CHERE_ACTION to
            "Redireciona o envelope de investimento para a amortização antecipada enquanto a taxa desta dívida exceder o teu rendimento esperado.",
        Cle.CONS_LOGEMENT_TITRE to
            "Reduzir a habitação abaixo de 33 % do teu rendimento",
        Cle.CONS_LOGEMENT_EXPL to
            "A tua habitação pesa %1\$s. O excedente de %2\$s por mês representa %3\$s por ano inteiramente consumidos, sem contrapartida patrimonial.",
        Cle.CONS_LOGEMENT_ACTION_PROPRIETAIRE to
            "Pede orçamento para refinanciar ou alargar o prazo: num crédito habitação, alguns anos a mais libertam liquidez de imediato.",
        Cle.CONS_LOGEMENT_ACTION_LOCATAIRE to
            "Compara o mercado local: em %1\$s, a renda mediana por unidade de consumo é de %2\$s.",
        Cle.CONS_ABONNEMENTS_TITRE to
            "Auditar as tuas subscrições",
        Cle.CONS_ABONNEMENTS_EXPL to
            "Os teus compromissos não essenciais representam %1\$s por mês. Uma auditoria elimina tipicamente um terço sem sensação de perda, porque parte já não é realmente usada.",
        Cle.CONS_ABONNEMENTS_ACTION to
            "Lista cada subscrição e anota a data da última utilização. Cancela tudo o que ultrapasse dois meses: cerca de %1\$s por mês recuperados.",
        Cle.CONS_CONCURRENCE_TITRE to
            "Voltar a concorrer os teus contratos",
        Cle.CONS_CONCURRENCE_EXPL to
            "Seguros, energia e telecomunicações representam %1\$s por mês no teu caso. São contratos pouco diferenciados, onde a fidelidade é sistematicamente pior tratada do que uma nova adesão.",
        Cle.CONS_CONCURRENCE_ACTION_UN to
            "Pede três orçamentos para este contrato. Ganho médio observado: %1\$s por mês, sem alterar o nível de serviço.",
        Cle.CONS_CONCURRENCE_ACTION to
            "Pede três orçamentos para cada um destes %1\$d contratos. Ganho médio observado: %2\$s por mês, sem alterar o nível de serviço.",
        Cle.CONS_PROVISION_TITRE to
            "Provisionar os teus encargos não mensais",
        Cle.CONS_PROVISION_EXPL to
            "%1\$s por mês correspondem a vencimentos anuais ou trimestrais. Sem provisão, criam meses catastróficos que dão a impressão de um orçamento fora de controlo.",
        Cle.CONS_PROVISION_ACTION to
            "Abre uma conta de provisão e transfere %1\$s todos os meses. Os grandes vencimentos tornam-se não-acontecimentos.",
        Cle.CONS_AUTOMATISER_TITRE to
            "Automatizar a poupança no dia do salário",
        Cle.CONS_AUTOMATISER_EXPL to
            "Faltam-te %1\$s por mês para atingir a tua taxa de poupança alvo. A poupança de fim de mês quase sempre falha: o que sobra depois de viver é estruturalmente nulo.",
        Cle.CONS_AUTOMATISER_ACTION to
            "Programa uma transferência automática no dia do teu salário. Viverás com o que sobra e ao fim de dois meses não darás por isso.",
        Cle.CONS_LIQUIDITE_TITRE to
            "Pôr a trabalhar %1\$s que estão parados",
        Cle.CONS_LIQUIDITE_EXPL to
            "A tua poupança líquida excede largamente a tua necessidade de segurança. Aplicada a %1\$s quando o teu perfil visa %2\$s, essa soma custa-te %3\$s por mês de lucro cessante.",
        Cle.CONS_LIQUIDITE_ACTION to
            "Transfere o excedente progressivamente para o teu envelope de investimento, em entregas escalonadas para suavizar o ponto de entrada.",
        Cle.CONS_PREMIER_INVEST_TITRE to
            "Abrir o teu primeiro envelope de investimento",
        Cle.CONS_PREMIER_INVEST_EXPL to
            "A tua segurança está garantida e restam-te %1\$s de horizonte. É a duração que faz o desempenho, não o timing: cada ano de espera é um ano de capitalização perdido para sempre.",
        Cle.CONS_PREMIER_INVEST_ACTION to
            "Começa com uma entrega programada de %1\$s por mês num produto diversificado de baixos custos.",
        Cle.CONS_REVALORISATION_TITRE to
            "Pedir um aumento de pelo menos %1\$s",
        Cle.CONS_REVALORISATION_EXPL to
            "Em %1\$s, a inflação encarece o teu mínimo vital em %2\$s ao longo de doze meses. Um rendimento não revalorizado é um rendimento que desce.",
        Cle.CONS_REVALORISATION_ACTION to
            "Prepara o teu pedido com o número exato: não pedes um aumento, pedes a manutenção da tua remuneração real.",
        Cle.CONS_BASCULE_TITRE to
            "O teu orçamento vira em %1\$s",
        Cle.CONS_BASCULE_EXPL to
            "Prolongando a tendência atual — inflação de %1\$s, rendimentos a crescer %2\$s — a tua margem torna-se negativa no mês %3\$d. Tens portanto %4\$s para agir sem pressão.",
        Cle.CONS_BASCULE_ACTION to
            "Trata já a rubrica mais pesada do teu mínimo vital em vez de esperar por seres obrigado.",
        Cle.CONS_RETRAITE_TITRE to
            "Acelerar a preparação da tua reforma",
        Cle.CONS_RETRAITE_EXPL to
            "Restam-te %1\$s de capitalização. Na tua idade, a janela em que o tempo faz o grosso do trabalho está a fechar-se: o esforço mensal torna-se o fator dominante.",
        Cle.CONS_RETRAITE_ACTION to
            "Aponta a %1\$s por mês de investimento adicional para atingir dois anos de rendimento em capital investido.",
        Cle.CONS_OBJECTIF_TITRE to
            "Dar um destino à tua poupança",
        Cle.CONS_OBJECTIF_EXPL to
            "Poupar sem um objetivo com nome não dura: o primeiro arbítrio difícil leva tudo. Um montante, uma data, um nome.",
        Cle.CONS_OBJECTIF_ACTION to
            "Cria um primeiro objetivo no separador Objetivos. A %1\$s por mês, reúnes %2\$s num ano.",
        Cle.CONS_TAMPON_TITRE to
            "Pagares-te um salário fixo a partir de uma conta tampão",
        Cle.CONS_TAMPON_EXPL to
            "Os teus rendimentos variam de mês para mês. Gerir um orçamento sobre um fluxo irregular é quase impossível: os bons meses financiam hábitos que os maus já não conseguem sustentar.",
        Cle.CONS_TAMPON_ACTION to
            "Faz aterrar os teus recebimentos numa conta tampão e transfere para ti um montante fixo de %1\$s por mês para a tua conta à ordem.",
        Cle.VILLE_MOYENNE to
            "Cidade média",
        Cle.ZONE_RURALE to
            "Zona rural",
        Cle.SUGG_ALIMENTATION to
            "Compras de supermercado",
        Cle.SUGG_TRANSPORT to
            "Transportes",
        Cle.SUGG_TELECOM to
            "Telefone e internet",
        Cle.SUGG_ENERGIE to
            "Eletricidade, gás e água",
        Cle.SUGG_ASSURANCE to
            "Seguro de habitação",
        Cle.SUGG_SANTE to
            "Seguro de saúde",
        Cle.SUGG_ABONNEMENTS to
            "Subscrições e lazer",
        Cle.REGLAGES_LANGUE_TITRE to
            "Idioma",
        Cle.REGLAGES_LANGUE_SOUS to
            "O MonBudget fala quatro línguas. A escolha aplica-se a toda a aplicação, independentemente da língua do teu telemóvel.",
        Cle.LANGUE_SYSTEME to
            "Seguir o sistema",
        Cle.LANGUE_FRANCAIS to
            "Français",
        Cle.LANGUE_ANGLAIS to
            "English",
        Cle.LANGUE_ESPAGNOL to
            "Español",
        Cle.LANGUE_PORTUGAIS to
            "Português",
        Cle.REGLAGES_LICENCE to
            "Licença",
        Cle.REGLAGES_LICENCE_VALEUR to
            "Livre e gratuita, GPL-3.0",
        Cle.REGLAGES_SOURCE to
            "Dados dos países",
        Cle.REGLAGES_SOURCE_VALEUR to
            "Banco Mundial, CC BY 4.0",
        Cle.SAUV_TITRE to
            "Cópia de segurança",
        Cle.SAUV_SOUS to
            "Guarda todos os teus dados num ficheiro, para mudares de telemóvel ou reinstalares a aplicação.",
        Cle.SAUV_EXPORTER to
            "Guardar uma cópia",
        Cle.SAUV_IMPORTER to
            "Restaurar uma cópia",
        Cle.SAUV_DEJA to
            "Já tenho uma cópia",
        Cle.SAUV_EN_CLAIR to
            "Este ficheiro contém os teus rendimentos e despesas, sem palavra-passe. Guarda-o num local seguro e não o partilhes.",
        Cle.SAUV_EXPORT_OK to
            "Cópia guardada.",
        Cle.SAUV_EXPORT_ECHEC to
            "Não foi possível guardar a cópia. Experimenta outra pasta.",
        Cle.SAUV_IMPORT_OK to
            "Os teus dados foram restaurados.",
        Cle.SAUV_INVALIDE to
            "Este ficheiro não é uma cópia do MonBudget ou está danificado. Nada foi alterado.",
        Cle.SAUV_TROP_RECENTE to
            "Esta cópia vem de uma versão mais recente. Atualiza primeiro o MonBudget.",
        Cle.SAUV_SANS_SELECTEUR to
            "Este telemóvel não tem uma aplicação para escolher ficheiros.",
        Cle.SAUV_CONFIRM_TITRE to
            "Restaurar esta cópia?",
        Cle.SAUV_CONFIRM_MSG to
            "Os dados atuais da aplicação serão substituídos. Esta ação é irreversível.",
        Cle.SAUV_CONFIRM_BOUTON to
            "Restaurar",
        Cle.SAUV_DATE to
            "Data",
        Cle.CATDEP_RESTAURANT to
            "Restaurantes e cafés",
        Cle.CATDEP_SORTIES to
            "Saídas",
        Cle.CATDEP_ACHATS to
            "Compras",
        Cle.CATDEP_LOISIRS to
            "Lazer",
        Cle.CATDEP_TRAJETS to
            "Deslocações",
        Cle.CATDEP_CADEAUX to
            "Presentes",
        Cle.CATDEP_AUTRE to
            "Outro",
        Cle.JOUR_RESTE to
            "Resta-te para hoje",
        Cle.JOUR_DEPASSE to
            "Hoje passaste em",
        Cle.JOUR_ENSUITE to
            "A partir de amanhã: %1\$s por dia para ficares no orçamento.",
        Cle.JOUR_MOIS_SUR to
            "%1\$s gastos de %2\$s",
        Cle.JOUR_COMPTE_DEPUIS to
            "Contado desde %1\$s, o teu primeiro registo.",
        Cle.JOUR_BOUTON to
            "Registar uma despesa",
        Cle.JOUR_DETAIL to
            "Ver o detalhe",
        Cle.RYTHME_VIDE to
            "Regista saídas, compras e lazer. Renda, supermercado e contas já estão incluídos: não é preciso acrescentá-los.",
        Cle.RYTHME_OBSERVATION to
            "Mais alguns dias de registos e o MonBudget poderá prever o teu fim de mês.",
        Cle.RYTHME_MAITRISE to
            "A este ritmo, acabas o mês com cerca de %1\$s de folga.",
        Cle.RYTHME_JUSTE to
            "A este ritmo, acabas o mês mesmo dentro do orçamento.",
        Cle.RYTHME_RISQUE to
            "A este ritmo, o teu orçamento livre esgota-se por volta de %1\$s. Fica abaixo de %2\$s por dia para aguentar.",
        Cle.RYTHME_DEPASSE to
            "Orçamento livre ultrapassado em %1\$s. O que gastares agora sai da tua poupança.",
        Cle.RYTHME_DEFICIT to
            "Os teus encargos já ultrapassam o teu rendimento: não há orçamento livre este mês. Registar despesas ajuda-te a ver onde agir.",
        Cle.DEPENSE_NOUVELLE to
            "Nova despesa",
        Cle.DEPENSE_MODIFIER to
            "Editar a despesa",
        Cle.DEPENSE_NOTE to
            "Nota (opcional)",
        Cle.DEPENSE_QUAND to
            "Quando",
        Cle.DEPENSE_HABITUELLES to
            "As tuas habituais",
        Cle.QUAND_AUJOURDHUI to
            "Hoje",
        Cle.QUAND_HIER to
            "Ontem",
        Cle.QUAND_AVANT_HIER to
            "Anteontem",
        Cle.BUDGET_ONGLET_DEPENSES to
            "Dia a dia",
        Cle.DEPENSES_TITRE to
            "O teu mês em curso",
        Cle.DEPENSES_BUDGET to
            "Orçamento livre",
        Cle.DEPENSES_TOTAL to
            "Já gasto",
        Cle.DEPENSES_PREVISION to
            "Previsão para o fim do mês",
        Cle.DEPENSES_MOIS_PRECEDENT to
            "Mês passado",
        Cle.DEPENSES_VIDE_TITRE to
            "Nada registado este mês",
    )
}
