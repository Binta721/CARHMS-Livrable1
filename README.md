# CAR-HMS — Système de gestion des événements de randonnée du Club Cairn

**SEG 3502 — Automne 2026 | Groupe 20**

CAR-HMS (*Cairn Hiking Management System*) est un système de gestion des événements de randonnée développé dans le cadre du cours SEG 3502 à l'Université d'Ottawa. Le projet vise à faciliter la gestion des randonnées, des membres du club, des inscriptions, des listes d'attente et des informations relatives aux sentiers.

Ce dépôt regroupe le travail réalisé dans le cadre des **livrables 1 et 2**, depuis l'analyse initiale du domaine jusqu'à sa modélisation, son implémentation et la vérification des fonctionnalités à l'aide de contrats exécutables.

---

## Équipe

| Membre | Numéro étudiant | GitHub |
|---|---|---|
| Binta Chérif Bah | 300329692 | [@Binta721](https://github.com/Binta721) |
| Marie Youla | 300388603 | 

## Livrable 1 — Domaine initial

Le premier livrable portait sur l'analyse du domaine du système CAR-HMS à partir du document d'exigences initiales CAR-Req-01.

Les principaux éléments réalisés sont :

- Identification et classification des sept sous-domaines.
- Analyse des hypothèses et des décisions de modélisation.
- Élaboration du diagramme de contexte.
- Identification des concepts principaux du domaine et de leurs associations.
- Analyse détaillée des douze cas d'utilisation.
- Préparation des interfaces Kotlin correspondant aux cas d'utilisation.
- Création de contrats Cucumber décrivant les comportements attendus.

### Structure initiale

- `src/main/kotlin/seg3102/carhms/domain/` : sept sous-domaines documentés individuellement.
- `src/main/kotlin/seg3102/carhms/application/usecases/` : neuf interfaces Kotlin pour les cas d'utilisation.
- `src/main/kotlin/seg3102/carhms/application/dtos/queries/` : objets de transfert des requêtes et des résultats.
- `src/test/resources/contracts/` : onze fichiers de scénarios Cucumber.
- `diagramme_contexte.dot` : source modifiable du diagramme de contexte.
- `HYPOTHESES_CONTRATS.md` : hypothèses et décisions utilisées pour les contrats.
- `TRACABILITE_CONTRATS.md` : correspondance entre les commandes, les interfaces et les contrats.

## Livrable 2 — Modèle du domaine et implémentation

Le deuxième livrable poursuit le travail du premier en complétant la modélisation du domaine et en développant les fonctionnalités de l'application.

Il comprend deux volets principaux.

### 1. Documentation et conception

- Description des hypothèses et des décisions de conception.
- Diagrammes de classes UML pour chacun des sous-domaines.
- Identification des entités, objets-valeurs et agrégats.
- Définition des associations et des multiplicités.
- Diagrammes de séquence UML de niveau 1 et de niveau 2 pour les cas d'utilisation concernés.
- Documentation des réalisations des cas d'utilisation.
- Déclaration de l'utilisation des outils d'intelligence artificielle générative.
- Références utilisées.

Le document du livrable 2 est disponible dans le dossier `docs/`.

### 2. Implémentation technique

L'implémentation est réalisée en Kotlin et s'appuie sur une architecture organisée en sous-domaines.

Les éléments développés comprennent :

- Entités et objets-valeurs du domaine.
- Événements de domaine.
- Fabriques et dépôts.
- Services de domaine.
- Façades exposant les opérations des sous-domaines.
- Réalisations des cas d'utilisation dans la couche application.
- Interfaces des services externes, notamment les notifications par courriel et les prévisions météorologiques.
- Définitions d'étapes Cucumber et stubs pour les tests.

Les contrats Cucumber sont exécutés à l'aide de Gradle afin de vérifier le comportement attendu des fonctionnalités.

## Sous-domaines du système

Le domaine CAR-HMS est organisé en sept sous-domaines :

| Sous-domaine | Classification |
|---|---|
| Gestion des randonnées | Cœur |
| Inscriptions et liste d'attente | Cœur |
| Comptes, profils et certifications | Support |
| Référentiel des sentiers CCN | Support |
| Notifications et météo | Support |
| Rapports d'utilisation | Support |
| Identité et contrôle d'accès | Générique |

## Technologies et outils

- **Langage :** Kotlin
- **Environnement de développement :** Visual Studio Code
- **Gestion de compilation :** Gradle
- **Tests comportementaux :** Cucumber
- **Tests automatisés :** JUnit
- **Contrôle de version :** Git et GitHub
- **Modélisation UML :** Mermaid, draw.io ou outil équivalent

## Exécution du projet

### Prérequis

- JDK 17
- Gradle
- Visual Studio Code

### Cloner le dépôt

```bash
git clone https://github.com/Binta721/CARHMS-Livrable1.git
cd CARHMS-Livrable1
```

### Compiler et exécuter les tests

```bash
gradle build
```

Pour exécuter les contrats et les tests :

```bash
gradle test
```

Les tests nécessitent que les définitions d'étapes, les stubs et les implémentations correspondantes soient présents et correctement configurés.

## Organisation du dépôt

```text
CAR-HMS/
│
├── docs/
│   └── Livrable2.md
│
├── src/
│   ├── main/
│   │   └── kotlin/
│   │       └── seg3102/carhms/
│   │           ├── application/
│   │           └── domain/
│   │
│   └── test/
│       ├── kotlin/
│       └── resources/
│           └── contracts/
│
├── diagramme_contexte.dot
├── HYPOTHESES_CONTRATS.md
├── TRACABILITE_CONTRATS.md
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Répartition du travail

Le projet est réalisé en collaboration par les deux membres de l'équipe. Les contributions comprennent l'analyse des exigences, la conception du domaine, la documentation, l'implémentation Kotlin, les tests et la validation des fonctionnalités.

## Références

- Club de randonnée Cairn — CAR-Req-01 : Document des exigences initiales du système CAR-HMS.
- SEG 3502 — Livrable 1 : Domaine initial.
- SEG 3502 — Livrable 2 : Domaine.

---

**Université d'Ottawa — SEG 3502 — Automne 2026**

*Groupe 20 | Projet CAR-HMS*
