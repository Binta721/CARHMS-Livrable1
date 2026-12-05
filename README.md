# CAR-HMS — SEG 3102 — Livrable 1 (base de travail)

## Contenu

- `src/main/kotlin/seg3102/carhms/domain/` : **7 sous-domaines** chacun documenté par un `README.md`.
- `src/main/kotlin/seg3102/carhms/application/usecases/` : **9 interfaces** Kotlin pour les 9 cas d'utilisation requis (12 au total moins `Sign In`, `Sign Out` et `Generate Trail Usage Report`).
- `src/main/kotlin/seg3102/carhms/application/dtos/queries/` : DTO de requête et réponses des contrats.
- `src/test/resources/contracts/` : **11 fichiers `.feature`** (un par fonction de commande, y compris les 3 fonctions de `UpdateHiker`).
- `diagramme_contexte.dot` : source Graphviz modifiable du diagramme du rapport.
- `TRACABILITE_CONTRATS.md` : correspondance des 11 commandes, interfaces et contrats.
- `HYPOTHESES_CONTRATS.md` : décisions de modélisation utilisées par les contrats.

## Attention — avant la remise

Ce dépôt est un **squelette de contrats**, pas une application fonctionnelle. Les interfaces n'ont pas d'implémentation et les fonctionnalités Cucumber n'ont pas de définitions d'étapes; elles ne peuvent donc pas encore être exécutées comme tests. Intégrer ces fichiers dans le projet Kotlin/Spring Boot de l'équipe et vérifier les [hypothèses des contrats](HYPOTHESES_CONTRATS.md). Vérifier également que les sept sous-domaines correspondent à ceux du rapport de l'équipe, absent de ce dépôt.

Les requêtes de l'API utilisent des `String` pour certains statuts/niveaux, à remplacer si utile par des objets valeur / énumérations validés dans le domaine.

## Justifications d'interface

Le cas `BrowseHikes` est techniquement une lecture mais est conservé comme interface car l'énoncé demande une interface pour chaque cas d'utilisation sauf les trois exclusions. `UpdateHiker` contient trois commandes : profil, statut d'adhésion, approbation d'organisateur. Les deux automatisations `CloseHike` et `SendHikeReminder` ont une interface comme demandé.

## Référence

- CAR-Req-01 : exigences initiales du CAR-HMS (8 pages).
- SEG 3102, automne 2026 : spécification du livrable 1 (3 pages).

## Validation préalable

Chaque commande est associée à un `.feature` dans la table de traçabilité.

## Préparation technique — livrable 2, SEG 3502, groupe 20

Prérequis : JDK 21 et accès réseau au premier lancement pour les dépendances. Gradle est téléchargé par le wrapper; aucune installation globale n'est nécessaire. Les paquetages existants `seg3102.carhms` sont conservés.

Versions fixées : Gradle 8.14.3, Kotlin 2.2.21, Spring Boot 3.5.8, JUnit 5.12.2 et Cucumber 7.23.0. Le wrapper vérifie le SHA-256 officiel de la distribution. Le plugin Spring est configuré, mais aucun point d'entrée Spring Boot ni code métier n'est ajouté; `bootJar` est désactivé à ce stade.

Dans PowerShell, à la racine du dépôt :

```powershell
.\gradlew.bat clean compileKotlin
.\gradlew.bat discoverContracts
.\gradlew.bat test
```

Sous Linux/macOS, utiliser `./gradlew` à la place de `.\gradlew.bat` (au besoin, `chmod +x gradlew`).

`discoverContracts` utilise le plan de découverte JUnit/Cucumber sans exécuter les étapes. `test` exécute réellement les contrats sous `src/test/resources/contracts`. Le français est défini par l'en-tête existant `# language: fr` de chaque fichier. Les futures définitions d'étapes seront recherchées sous `seg3102.carhms.contracts`. Aucun mode dry-run ni mécanisme d'ignorance des échecs n'est activé pour `test`.

Les étapes métier ne sont pas encore définies : la découverte peut réussir alors que `test` échoue avec des étapes non définies. Les rapports d'exécution sont produits dans `build/reports/tests/test/` et `build/reports/cucumber/`.

Neuf squelettes `*Impl` avec onze méthodes `TODO(...)` sont maintenant disponibles dans `application.usecases.implementation`. Aucune logique métier n'est implémentée. La conception de l'équipe reste à fournir avant de réaliser les stubs et les définitions d'étapes : voir [les éléments manquants par cas d'utilisation et les résultats de vérification](docs/TODO_CONCEPTION.md).

Le workflow `.github/workflows/contracts.yml` est uniquement manuel (`workflow_dispatch`), limité à 15 minutes et lance `./gradlew test` avec Java 21. Il conserve les rapports même en cas d'échec. Pour apparaître dans l'onglet Actions, le workflow devra être présent sur la branche par défaut. Aucun lancement distant n'est effectué par cette préparation.

Si l'environnement d'exécution restreint l'accès au cache utilisateur Gradle, utiliser temporairement un cache local ignoré par Git :

```powershell
$env:GRADLE_USER_HOME = Join-Path $PWD '.gradle-user-home'
```

Vérifications réalisées le 5 décembre 2026 sous Windows, avec Temurin 21.0.4 et ce cache local :

| Commande | Résultat observé |
|---|---|
| `.\gradlew.bat --version` | Gradle 8.14.3 démarre sur Java 21.0.4. |
| `.\gradlew.bat clean compileKotlin` | `BUILD SUCCESSFUL`, 2 tâches exécutées, 41 s après configuration de la compilation Kotlin dans le processus Gradle. |
| `.\gradlew.bat discoverContracts` | `BUILD SUCCESSFUL`, 43 scénarios découverts, aucune étape exécutée. |
| `.\gradlew.bat test` | `BUILD FAILED`, 43 tests, 43 échecs dus aux étapes non définies, aucun test ignoré au niveau JUnit. |

Le rapport JSON Cucumber contient 11 fonctionnalités et 43 scénarios. La première étape de chaque scénario est non définie; les 144 étapes suivantes sont sautées par Cucumber. Ces échecs ne valident pas encore l'implémentation des commandes, puisqu'aucune définition d'étape ni implémentation métier n'a été ajoutée. Cette préparation seule ne satisfait donc pas encore la condition du bonus exigeant des définitions d'étapes et stubs compilables avec des implémentations de cas d'utilisation vides. Le workflow GitHub Actions n'a pas été exécuté à distance.
