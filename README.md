# MonBudget

**[Télécharger / Download / Descargar / Transferir](https://atac-apps.github.io/monbudget/)** · [Confidentialité / Privacy](https://atac-apps.github.io/monbudget/confidentialite.html)

> *English: MonBudget is a free, open source, offline budgeting app for Android. From your
> income, city and bills, it works out what you can actually spend each day. The interface is
> available in French, English, Spanish and Portuguese. Source comments are in French.*

<p>
<img src="docs/images/fr-1.webp" width="200" alt="Reste du jour">
<img src="docs/images/fr-3.webp" width="200" alt="Dépenses du mois">
<img src="docs/images/fr-4.webp" width="200" alt="Projection sur cinq ans">
</p>

Application Android de pilotage budgétaire. Elle ne se contente pas d'enregistrer des
dépenses : à partir du revenu, de la ville, de l'inflation locale, du logement et des
charges fixes, elle calcule et justifie **ce que l'on peut réellement dépenser**, ce
qu'il ne faut pas toucher, ce qu'il faut placer, ce qu'il faut investir et ce qu'il
faut provisionner pour l'imprévu.

Tout fonctionne hors connexion. Aucune donnée financière ne quitte l'appareil.

## Le principe

Le moteur applique une cascade de priorités, dans cet ordre :

| Enveloppe | Ce qu'elle contient |
|---|---|
| **Intouchable** | Loyer, charges du logement, charges fixes essentielles, vie courante incompressible, mensualités de dettes |
| **Imprévus** | Provision pour aléas + reconstitution du fonds d'urgence |
| **À placer** | Épargne liquide, sans risque, disponible sous 48 h |
| **À investir** | Capital long terme, calibré sur l'horizon et le profil de risque |
| **Libre** | Le solde — ce qui peut être dépensé sans compromettre le reste |

La dépense libre n'est jamais un objectif : c'est ce qui reste une fois la sécurité assurée.

## Ce qui rend le calcul spécifique à chacun

- **Unités de consommation** (échelle OCDE modifiée) : un foyer de quatre ne dépense pas
  quatre fois plus qu'une personne seule.
- **Référentiel géo-économique embarqué** : 541 villes dans 198 pays et territoires,
  avec loyer médian, panier vital, revenu médian, inflation et rendement sans risque, en devise
  locale. Hors des 51 villes d'origine, ce sont des estimations déduites des Indicateurs du
  développement dans le monde (Banque mondiale, CC BY 4.0), signalées comme telles à l'écran.
- **Sauvegarde dans un fichier** : export et import de toutes les données en JSON, par le
  sélecteur de fichiers d'Android, sans internet ni permission de stockage.
- **Phase financière** (6 niveaux, de Redressement à Liberté financière) : on n'investit pas
  quand on est à découvert, on ne thésaurise pas quand on a déjà dix ans de dépenses de côté.
- **Prudence sur les revenus variables** : seule une fraction des primes et missions entre
  dans le revenu de référence, selon la stabilité déclarée.
- **Fonds d'urgence calibré** : la cible dépend de la stabilité des revenus, de la propriété,
  du nombre d'enfants et du statut professionnel.
- **Neutralisation des doubles comptages** : détailler son alimentation ne fait pas gonfler
  le socle vital, le panier théorique est réduit d'autant.

## Ce que l'application produit

- **Tableau de bord** — anneau d'allocation, montant dépensable du jour, enveloppes
  dépliables avec justification chiffrée, état du fonds d'urgence.
- **Analyse** — score de santé financière sur 6 piliers pondérés, 8 indicateurs avec leur
  seuil (taux d'effort logement, endettement, autonomie, résilience à l'inflation…),
  comparaison au niveau de vie local, alertes hiérarchisées.
- **Dépenses du quotidien** — saisie rapide, reste du jour et prévision de fin de mois.
- **Budget** — charges récurrentes mensualisées, dettes avec part d'intérêts, objectifs.
- **Projection** — trajectoire sur 5 ans avec inflation composée, date de bascule du budget,
  date de sortie de dette, et simulateur « et si… » qui recalcule tout en direct.
- **Plan d'action** — recommandations classées par priorité puis par gain mensuel chiffré,
  exportables en PDF.

## Architecture

```
core/          Formatage monétaire, export PDF
domain/
  model/       Profil, charges, dettes, objectifs, résultats d'analyse
  engine/      ContexteFinancier → Allocation → Diagnostic → Projection → Conseils
data/
  reference/   Référentiel des villes, charges suggérées à l'installation
  local/       Magasin JSON des collections (DataStore)
  prefs/       Profil utilisateur (DataStore)
  repository/  Source de vérité unique, expose l'analyse recalculée en Flow
ui/
  theme/       Material 3, palette sémantique financière, clair et sombre
  components/  Cartes, jauges, anneau, radar, courbes (Canvas, sans dépendance externe)
  screens/     Onboarding, tableau de bord, analyse, budget, projection, plan, réglages
```

Le domaine est pur et synchrone : `AnalyseurFinancier.analyser(...)` n'effectue aucune
entrée/sortie, ce qui le rend directement testable et assez rapide pour être rejoué à
chaque mouvement de curseur du simulateur.

## Développement

```powershell
.\gradlew.bat :app:assembleDebug
```

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Kotlin · Jetpack Compose · Material 3 · DataStore · AGP 9 (Kotlin intégré) · minSdk 27.

Sans `keystore.properties`, la variante release se construit non signée. Les versions
publiées sont signées avec un certificat dont l'empreinte SHA-256 est :

```
618bc4888961d0814998660b702ecccff8f69dd33aa156b4e320f9257b8dd88e
```

## Contact

ataccompany01@gmail.com

## Licence

Copyright (C) 2026 ATAC

MonBudget est un logiciel libre : tu peux le redistribuer et le modifier selon les
termes de la licence publique générale GNU (GPL), version 3, publiée par la Free
Software Foundation. Toute version modifiée que tu distribues doit rester sous la
même licence, code source compris.

Il est fourni **sans aucune garantie**. Le texte complet est dans [LICENSE](LICENSE).

`SPDX-License-Identifier: GPL-3.0-only`
