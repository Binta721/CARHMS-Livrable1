# Préparation technique — Marie Youla, groupe 20

Périmètre : CU02 RegisterHiker, CU05 SignUpForHike, CU06 CancelSignUp et CU07 UpdateHiker, ainsi que la configuration CI partagée. Aucun travail métier supplémentaire sur les autres cas d’utilisation.

## Inventaire des scénarios

### `register_hiker.feature` — 6 scénarios

- Ligne 5 : Un adulte s'enregistre avec un code d'invitation valide.
- Ligne 11 : Un mineur doit être représenté par un tuteur légal.
- Ligne 17 : Rejet d'un code invalide.
- Ligne 22 : Enregistrement d'un mineur avec acceptation du tuteur.
- Ligne 29 : Décharge non acceptée.
- Ligne 35 : Courriel déjà utilisé.

### `sign_up_for_hike.feature` — 5 scénarios

- Ligne 5 : Dernière place confirmée.
- Ligne 13 : Inscription sur liste d'attente en randonnée complète.
- Ligne 20 : Refus pour adhésion suspendue.
- Ligne 26 : Refus si la difficulté dépasse le seuil.
- Ligne 33 : S'inscrire à une randonnée plus facile que son niveau.

### `cancel_sign_up.feature` — 4 scénarios

- Ligne 4 : La première personne en attente est promue.
- Ligne 12 : Réouverture lorsqu'aucun randonneur n'attend.
- Ligne 20 : Annuler une inscription en attente.
- Ligne 26 : Refus après date limite.

### `update_hiker_profile.feature` — 2 scénarios

- Ligne 4 : Modifier ses propres coordonnées.
- Ligne 9 : Refus d'une modification non autorisée.

### `update_membership_status.feature` — 2 scénarios

- Ligne 4 : Un administrateur suspend une adhésion.
- Ligne 10 : Un non-administrateur est refusé.

### `approve_hiking_organizer.feature` — 2 scénarios

- Ligne 4 : Certification correctement enregistrée.
- Ligne 11 : Date de fin antérieure à la date de délivrance.

**Total : six contrats, 21 scénarios, quatre interfaces et six commandes applicatives.**

Les contrats contiennent 89 occurrences d'étapes, soit 73 textes distincts. Les quatre méthodes préparées couvrent neuf textes distincts (onze occurrences); les 64 autres textes restent à raccorder après fourniture de la conception.

## Préparation des étapes

`MarieCommandSteps.kt` prépare quatre méthodes `@Quand` correspondant à neuf formulations distinctes des contrats : soumission d’une demande complète d’enregistrement, inscription à une randonnée (quatre formulations), annulation d’une inscription (trois formulations) et soumission du profil.

Ces méthodes utilisent les DTO existants et appellent les squelettes `*Impl` sans créer de dépendance de domaine. Elles conservent le résultat ou l’exception pour les futures assertions. `NotImplementedError` et les autres `Error` ne sont pas interceptées. Une exception technique conservée ne devra pas être acceptée comme un refus métier : les assertions devront vérifier le type attendu après validation de la conception.

Les requêtes sont volontairement absentes à la construction de chaque instance Cucumber : les futures étapes de préparation devront les renseigner. Aucun identifiant, acteur, compte, randonnée ou résultat attendu n’est inventé. Les méthodes existantes ne sont donc pas encore des tests complets et les étapes `Soit` et `Alors` restent à écrire.

Les autres étapes `Quand` demandent notamment la préparation des variantes des requêtes, du consentement du tuteur, du contexte d’autorisation et des données de certification. Elles attendent les fixtures et les conventions validées par l’équipe. Les commandes administratives de `UpdateHiker` restent des `TODO(...)` dans le squelette existant.

## Informations attendues de l’équipe

| Cas | Éléments nécessaires pour raccorder les stubs et compléter les étapes |
|---|---|
| CU02 | Validation des invitations, unicité du courriel, création/lecture du compte et du profil, consentement/tuteur, date de référence pour l’âge, représentation des refus. |
| CU05 | Contexte authentifié, consultation adhésion/niveau et randonnée, capacité et échéance, état des inscriptions et de la file, notifications et observations des transitions. |
| CU06 | Inscription et propriétaire, échéance, ordre d’attente, observation de la promotion/réouverture, courriel et absence de modification en cas de refus. |
| CU07 | Contexte authentifié et droits sur les champs, lecture du profil avant/après, statuts et conventions de chaînes, certification/dates/niveau et accès aux données conservées. |

Pour ces quatre cas, les signatures validées des opérations, les interfaces des dépendances retenues par l’équipe, le raccordement des objets, les événements attendus et la façon de les observer restent à fournir. Cette liste recense des besoins de test; elle ne définit ni façade, ni fabrique, ni dépôt, ni agrégat.

Voir aussi les sections CU02, CU05, CU06 et CU07 de [TODO_CONCEPTION.md](TODO_CONCEPTION.md).

## Runner et commandes

Le runner commun `ContractsTest` conserve la sélection des onze contrats. La suite `MarieContractsTest` sélectionne explicitement les six fichiers ci-dessus. Elle est exclue de la tâche globale `test` pour éviter une seconde exécution de ces 21 scénarios. La tâche `testMarie` sélectionne uniquement cette suite. Le glue commun `seg3102.carhms.contracts` inclut son sous-paquetage `marie`; les en-têtes `# language: fr` restent inchangés.

```powershell
.\gradlew.bat clean compileTestKotlin
.\gradlew.bat discoverMarieContracts
.\gradlew.bat testMarie
.\gradlew.bat discoverContracts
```

La découverte ne lance aucune étape et ne valide pas le comportement métier. Le rapport de `testMarie` se trouve dans `build/reports/tests/testMarie/index.html`; les rapports Cucumber dédiés sont `build/reports/cucumber/marie.html` et `marie.json`.

## Workflow partagé

`.github/workflows/contracts.yml` conserve `workflow_dispatch` seul, `timeout-minutes: 15`, Java 21 et `./gradlew test`, avec conservation des rapports en cas d’échec. Il n’est pas réduit à la partie de Marie : le bonus concerne les contrats du projet entier. La vérification ici est locale; aucun workflow distant, commit ou push n’est déclenché.

La phase RED fonctionnelle restera à valider une fois les préparations et assertions complètes : un échec pour étape non définie ou fixture absente n’est pas un échec fonctionnel.

## Résultats réels

| Vérification | Résultat |
|---|---|
| `clean compileTestKotlin` | `BUILD SUCCESSFUL`, 35 secondes, sources principales et de test compilées. |
| `discoverMarieContracts discoverContracts` | `BUILD SUCCESSFUL`, 6 secondes; 21 scénarios pour Marie et 43 dans le runner commun. |
| `testMarie` | `BUILD FAILED`, 6 secondes; 21 scénarios, 0 réussite, 21 échecs pour `UndefinedStepException`, 0 scénario ignoré. |
| Workflow | Contrôle local de `workflow_dispatch`, du timeout à 15 minutes, de `./gradlew test` et de l'absence de masquage des échecs. Aucun lancement distant. |

Avant la compilation, le wrapper pointait vers Gradle 9.7.1 avec le SHA-256 de Gradle 8.14.3. Le premier essai a échoué au contrôle d'intégrité. L'URL a été rétablie vers 8.14.3, conformément à l'empreinte déjà configurée et à la préparation précédente; le contrôle d'intégrité reste actif.

Fichiers créés : ce suivi, `MarieContractsTest.kt` et `MarieCommandSteps.kt`. Fichiers modifiés : `build.gradle.kts` (tâches ciblées et exclusion du double lancement), `DiscoverContracts.kt` (sélection facultative d'une suite), `gradle-wrapper.properties` (correction de l'URL) et `.gitignore` (sorties IDE `bin/`). Les quatre implémentations vides existaient déjà et restent inchangées. Aucun contrat ni source métier des autres cas n'a été modifié.
