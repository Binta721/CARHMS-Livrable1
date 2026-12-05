# Éléments attendus de la conception de l'équipe — livrable 2

La conception du livrable 2 n'est pas encore réalisée, selon la confirmation de l'équipe. Ce fichier inventorie les informations nécessaires aux tests; il ne propose ni modèle UML, ni agrégat, ni façade, ni fabrique, ni dépôt, ni choix de conception.

## Préparation disponible

- Les neuf interfaces et leurs onze méthodes définissent les entrées et sorties applicatives.
- Les onze fichiers Cucumber contiennent 43 scénarios et 153 textes d'étapes distincts (187 occurrences).
- Le runner JUnit/Cucumber sélectionne les contrats français. La tâche `discoverContracts` découvre les scénarios sans les exécuter.
- Neuf classes `*Impl` sont présentes dans `application.usecases.implementation`. Leurs onze méthodes utilisent `TODO(...)` : elles ne contiennent aucune logique métier et n'inventent aucune dépendance. Leurs constructeurs et dépendances devront être adaptés à la conception validée.
- Le workflow est manuel (`workflow_dispatch`), avec `timeout-minutes: 15` et `./gradlew test`. Sa configuration est vérifiée localement; aucune exécution GitHub distante n'a été lancée.

Les définitions d'étapes ne sont pas ajoutées sous forme d'étapes vides, d'assertions forcées ou de `PendingException`. Elles devront préparer un état vérifiable, appeler les commandes réelles et vérifier leurs effets. Les DTO seuls ne donnent pas accès à cet état. Un `NotImplementedError` ne doit pas être traité comme un refus métier attendu.

## Informations transversales à fournir

L'équipe doit fournir la conception validée des concepts et de leurs relations, les signatures des opérations utilisées dans les réalisations de cas d'utilisation et la manière d'assembler les objets pour les tests. Elle doit notamment préciser :

- comment initialiser et consulter l'état avant/après une commande, avec les identifiants et statuts retenus;
- les interfaces validées des façades, fabriques et dépôts, puis les opérations que leurs stubs devront reproduire;
- comment transmettre le contexte authentifié et le contexte système, absents des DTO;
- comment contrôler la date/heure et les identifiants dans les tests;
- les interfaces des services externes et de l'émission des événements de domaine, ainsi que les observations attendues;
- comment représenter un refus métier et vérifier qu'aucune modification indue n'a eu lieu;
- les événements attendus pour les changements d'état décrits par les postconditions, sans en inventer les types ou le contenu.

La mention d'une capacité nécessaire ci-dessous n'impose aucune nouvelle interface, classe ou organisation du domaine. Les noms et signatures restent à fournir par l'équipe.

## Informations manquantes par cas d'utilisation

### CU01 — Parcourir les randonnées

Existant : `BrowseHikes.browseHikes(BrowseHikesQuery): List<HikeSummary>`, `browse_hikes.feature`, 4 scénarios.

À fournir : comment préparer et consulter les randonnées et les informations de sentier/organisateur; représenter leurs états et dates; établir le niveau de l'utilisateur connecté; exprimer la correspondance des niveaux et la visibilité des événements complets. Les données nécessaires aux filtres et au tri doivent être accessibles aux stubs selon les signatures validées.

Observations attendues : ordre et contenu des résultats, places restantes, compatibilité avec le niveau, visibilité de la liste d'attente. Ces résultats peuvent ensuite être vérifiés par les champs de `HikeSummary`.

### CU02 — Enregistrer un randonneur

Existant : `RegisterHiker.registerHiker(RegisterHikerQuery): HikerRegistered`, `register_hiker.feature`, 6 scénarios.

À fournir : validation des invitations et de leur utilisation; accès à l'unicité du courriel; création et consultation d'un compte/profil; représentation du consentement et du tuteur; détermination de l'âge à une date contrôlée; protection des données d'authentification; représentation des refus. Le processus d'émission des invitations reste hors portée.

Observations attendues : compte créé ou absent, adhésion active, unicité du courriel et nom du tuteur conservé. `HikerRegistered` seul ne permet pas de vérifier toutes ces propriétés.

### CU05 — S'inscrire à une randonnée

Existant : `SignUpForHike.signUpForHike(SignUpForHikeQuery): RegistrationOutcome`, `sign_up_for_hike.feature`, 5 scénarios.

À fournir : identification du randonneur connecté; état de son adhésion et de son niveau; accès aux capacités, états et échéances de randonnée; création et consultation des inscriptions horodatées et de la file; opérations de notification et de suivi des changements de statut. La définition des frontières du domaine appartient à l'équipe.

Observations attendues : inscription confirmée ou en attente, position, absence d'inscription après refus, passage à complète et demande de courriel. Le résultat retourné ne suffit pas à vérifier le changement de randonnée ou l'absence d'effets secondaires.

### CU06 — Annuler une inscription

Existant : `CancelSignUp.cancelSignUp(CancelSignUpQuery): CancellationOutcome`, `cancel_sign_up.feature`, 4 scénarios.

À fournir : accès à une inscription, à son propriétaire et à la randonnée concernée; contrôle de l'échéance; consultation de la file dans l'ordre; représentation et observation de l'annulation, de la promotion et de la réouverture; notification de la personne promue.

Observations attendues : statuts des inscriptions, première personne promue, ordre préservé, courriel, nombre de places et état ouverte. Un identifiant de promotion retourné ne vérifie pas à lui seul ces effets.

### CU07 — Mettre à jour un randonneur

Existant : `UpdateHiker`, trois commandes, 6 scénarios répartis dans trois contrats.

| Commande / DTO | Contrat | Informations nécessaires aux stubs et aux étapes |
|---|---|---|
| `updateHikerProfile(UpdateHikerProfileQuery)` | `update_hiker_profile.feature` (2) | Accès au profil initial/final, association à l'acteur connecté, droits sur les champs administratifs, représentation d'une tentative hors permissions. Le scénario de modification du statut devra appeler la commande administrative correspondante avec un acteur non autorisé. |
| `updateMembershipStatus(UpdateMembershipStatusQuery)` | `update_membership_status.feature` (2) | Contexte administrateur/non-administrateur, consultation et modification du statut de la personne ciblée, états valides et représentation d'un refus. |
| `approveHikingOrganizer(ApproveHikingOrganizerQuery)` | `approve_hiking_organizer.feature` (2) | Représentation et consultation de la certification, des dates et du niveau, contexte administrateur, validation des dates, observation du rôle approuvé et conservation des données. |

Les résultats `ProfileUpdated`, `MembershipStatusUpdated` et `OrganizerApproved` ne permettent pas seuls de vérifier les champs conservés ou les changements d'autorisation.

### CU08 — Fermer une randonnée

Existant : `CloseHike.closeHike(CloseHikeQuery): HikeClosed`, `close_hike.feature`, 3 scénarios.

À fournir : instant courant contrôlé; accès à l'échéance et au statut; représentation du contexte SYSTEM et de l'historique; observation de l'idempotence et des inscriptions conservées. L'équipe doit préciser comment les étapes vérifieront effectivement le refus des inscriptions et annulations après fermeture.

Observations attendues : état fermée, auteur SYSTEM, historique non dupliqué, inscriptions préexistantes conservées et refus des commandes ultérieures. `HikeClosed` ne contient pas l'historique.

### CU09 — Envoyer un rappel

Existant : `SendHikeReminder.sendHikeReminder(SendHikeReminderQuery): ReminderDispatch`, `send_hike_reminder.feature`, 3 scénarios.

À fournir : accès aux inscriptions confirmées, destinataires, date/heure, sentier et point de départ; interprétation de `runDate`; interfaces météo et courriels validées, représentation de la pluie/neige et de l'indisponibilité; moyen d'inspecter destinataires et messages envoyés par les stubs.

Observations attendues : seuls les confirmés reçoivent le rappel, contenu obligatoire présent, avertissement pluie/neige ou absence d'avertissement si météo indisponible. `recipientCount` seul ne vérifie pas les destinataires ou le contenu.

### CU10 — Créer une randonnée

Existant : `CreateHike.createHike(CreateHikeQuery): HikeCreated`, `create_hike.feature`, 7 scénarios.

À fournir : contexte organisateur et accès à sa certification et son niveau; consultation des données CCN et de la copie locale dans les cas de panne; représentation des saisons, permissions et difficultés; validation des échéances; création, identification et consultation de la randonnée; observation de l'auteur et de l'historique.

Observations attendues : randonnée créée ou absente, identifiant, état ouverte, auteur et transition conservés, comportement avec copie CCN. Le DTO ne définit pas les opérations nécessaires pour initialiser ou observer ces données.

### CU11 — Annuler une randonnée

Existant : `CancelHike.cancelHike(CancelHikeQuery): HikeCancelled`, `cancel_hike.feature`, 5 scénarios.

À fournir : contexte organisateur/administrateur, relation avec l'organisateur responsable, contrôle du début; accès aux inscriptions confirmées/en attente; consultation de leurs statuts et de celui de la randonnée; stockage/observation du motif et de l'auteur; interface de notification et représentation de l'échec d'envoi à reprendre.

Observations attendues : randonnée et inscriptions annulées, motif communiqué aux bons destinataires, auteur conservé, refus sans modification, annulation maintenue en cas de panne et notification en échec enregistrée. `cancelledRegistrations` seul ne vérifie pas ces effets.

### Cas exclus de l'implémentation demandée

CU03 Se connecter, CU04 Se déconnecter et CU12 Générer le rapport d'utilisation des sentiers n'ont pas d'interface ni de contrat à implémenter dans ce périmètre. Les tests des autres cas nécessitent néanmoins un moyen validé de fournir le contexte d'authentification.

## Condition de passage à une phase RED fonctionnelle

Après réception de la conception validée, l'équipe pourra raccorder des stubs aux interfaces retenues et écrire chaque étape avec une préparation et des assertions réelles. L'exécution devra alors découvrir les 43 scénarios, sans erreur de compilation ni étape non définie/ambiguë/en attente. Les échecs devront être inspectés pour s'assurer qu'ils reflètent le comportement manquant et non une erreur d'infrastructure. Aucun total d'échecs seul ne suffit à établir cette condition.

En attendant, les échecs pour étapes non définies doivent rester signalés comme tels; ils ne constituent pas la phase RED fonctionnelle demandée initialement.

## Résultats de la vérification technique

Commandes exécutées sous Windows avec Java 21, en utilisant le cache local `.gradle-user-home` :

| Commande | Résultat réel |
|---|---|
| `.\gradlew.bat compileTestKotlin` | Réussite, `BUILD SUCCESSFUL`, 27 secondes. Les neuf squelettes et les sources de test compilent. |
| `.\gradlew.bat clean test` | Compilation réussie puis `BUILD FAILED`, 16 secondes. 43 scénarios exécutés par le runner : 0 réussite, 43 échecs, 0 scénario ignoré. |

Les 43 échecs ont tous le type `io.cucumber.junit.platform.engine.UndefinedStepException`. Les rapports confirment 11 fonctionnalités. Aucune erreur de compilation n'est à l'origine des échecs; les Step Definitions et stubs de domaine restent à réaliser après validation de la conception. Les squelettes de cas d'utilisation ne sont pas encore appelés par ces tests.

Rapports locaux : `build/reports/tests/test/index.html`, `build/test-results/test/TEST-seg3102.carhms.contracts.ContractsTest.xml` et `build/reports/cucumber/contracts.json`.
