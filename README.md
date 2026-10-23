# CAR-HMS — SEG 3102 — Livrable 1 (base de travail)

## Contenu

- `src/main/kotlin/seg3102/carhms/domain/` : **7 sous-domaines** chacun documenté par un `README.md`.
- `src/main/kotlin/seg3102/carhms/application/usecases/` : **9 interfaces** Kotlin pour les 9 cas d'utilisation requis (12 au total moins `Sign In`, `Sign Out` et `Generate Trail Usage Report`).
- `src/main/kotlin/seg3102/carhms/application/dtos/queries/` : DTO de requête et réponses des contrats.
- `src/test/resources/contracts/` : **11 fichiers `.feature`** (un par fonction de commande, y compris les 3 fonctions de `UpdateHiker`).
- `diagramme_contexte.dot` : source Graphviz modifiable du diagramme du rapport.
- `TRACABILITE_CONTRATS.md` : correspondance des 11 commandes, interfaces et contrats.

## Attention — avant la remise

Ce dépôt est un **squelette de contrats**, pas une application fonctionnelle. Les interfaces n'ont pas d'implémentation et les fonctionnalités Cucumber n'ont pas de définitions d'étapes; elles ne peuvent donc pas encore être exécutées comme tests. Intégrer ces fichiers dans le projet Kotlin/Spring Boot de l'équipe et **vérifier les hypothèses H01–H13** du rapport. Respecter les conventions de paquetages exigées par votre dépôt GitHub, si elles diffèrent de cet exemple.

Les requêtes de l'API utilisent des `String` pour certains statuts/niveaux, à remplacer si utile par des objets valeur / énumérations validés dans le domaine.

## Justifications d'interface

Le cas `BrowseHikes` est techniquement une lecture mais est conservé comme interface car l'énoncé demande une interface pour chaque cas d'utilisation sauf les trois exclusions. `UpdateHiker` contient trois commandes : profil, statut d'adhésion, approbation d'organisateur. Les deux automatisations `CloseHike` et `SendHikeReminder` ont une interface comme demandé.

## Référence

- CAR-Req-01 : exigences initiales du CAR-HMS (8 pages).
- SEG 3102, automne 2026 : spécification du livrable 1 (3 pages).

## Validation préalable

Les 9 interfaces ont été compilées avec `kotlinc` sans erreur. Chaque commande est couverte par un `.feature`. La validité sémantique des scénarios et les décisions de modélisation restent à vérifier avec les responsables du projet.
