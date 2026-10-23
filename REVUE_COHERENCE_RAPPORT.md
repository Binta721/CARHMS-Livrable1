# Revue de cohérence du rapport et du dépôt

Comparaison du 23 octobre 2026 avec `CARHMS_Livrable1_Rapport_Brouillon.docx`, fourni depuis Downloads. Le document est traité comme une source à examiner. Cette revue ne modifie ni le rapport Word ni les interfaces ou contrats existants.

## Correspondances confirmées

Les sept sous-domaines de la section 5 correspondent aux paquetages et aux classifications de leurs README :

| Sous-domaine du rapport | Paquetage | Classification |
|---|---|---|
| Gestion des randonnées | `domain.hikes` | Cœur |
| Inscriptions et liste d'attente | `domain.registrations` | Cœur |
| Comptes, profils et certifications | `domain.members` | Support |
| Référentiel des sentiers CCN | `domain.trails` | Support |
| Notifications et météo | `domain.notifications` | Support |
| Rapports d'utilisation | `domain.reporting` | Support |
| Identité et contrôle d'accès | `domain.identity` | Générique |

Les douze cas d'utilisation du rapport donnent bien neuf interfaces après exclusion de CU03, CU04 et CU12. Les trois opérations de CU07 correspondent aux trois méthodes de `UpdateHiker`. Les onze méthodes disposent chacune d'un fichier Cucumber, comme indiqué dans `TRACABILITE_CONTRATS.md`.

Le diagramme `diagramme_contexte.dot` reprend les acteurs humains, la CCN, la météo et le service de courriels décrits en section 4. Il ne présente pas la base de données comme acteur externe. L'astérisque du service de courriels devrait être accompagné d'une légende H05 si le diagramme est utilisé seul.

## Écarts à corriger en priorité

| Référence du rapport | Constat dans le dépôt | Correction proposée |
|---|---|---|
| CU01, étape 4 | `HikeSummary` dans `application/dtos/queries/Results.kt` ne contient pas la description annoncée dans la consultation. | Ajouter `description` au DTO de résultat et vérifier sa restitution dans `browse_hikes.feature`. |
| H06 et CU10 | `create_hike.feature` refuse une échéance située plus de quatorze jours avant le début, mais ne couvre pas une échéance après le début ou déjà passée à la création. | Ajouter ces deux refus et un cas accepté à la borne de quatorze jours. Les dates nécessaires sont déjà dans `CreateHikeQuery`. |
| H11 et CU05 | Le contrat d'inscription ne vérifie pas l'unicité d'une inscription active par randonneur et randonnée ni le bris d'égalité par identifiant. | Ajouter un refus de doublon confirmé/en attente et un scénario de promotion avec horodatages identiques. Aucun identifiant d'acteur supplémentaire n'est nécessaire dans le DTO si le contexte authentifié le fournit. |
| H13 et CU09 | `send_hike_reminder.feature` vérifie pluie, neige et indisponibilité météo, mais pas l'absence de doublon lors d'une relance ni l'exclusion d'une randonnée annulée. | Ajouter des scénarios de relance et d'exclusion. Distinguer la reprise d'un envoi échoué d'un nouvel envoi à un destinataire déjà servi. |
| CU06, variantes | Le contrat d'annulation d'inscription ne couvre pas la tentative sur l'inscription d'une autre personne. | Ajouter un refus et vérifier que l'inscription et la file restent inchangées. |

Ces constats concernent les signatures et la couverture des contrats initiaux. En l'absence d'implémentation, ils ne prouvent pas un défaut de comportement à l'exécution.

## Hypothèses à harmoniser

- **H01–H13 :** le rapport fournit désormais toutes les définitions. `HYPOTHESES_CONTRATS.md` ne reprend explicitement que H02–H05; H01 est fusionnée dans H02. Conserver la numérotation du rapport et référencer les autres décisions pour éviter deux catalogues divergents.
- **H04 / B4 :** le rapport prévoit l'exploitation avec les dernières données CCN obtenues et un rafraîchissement quand possible. Le dépôt exige une copie « encore valide », dont la durée de validité reste indéfinie. Définir ensemble la fraîcheur acceptable et le comportement sans copie utilisable. Le scénario de consultation pendant une panne CCN annoncé par B4 est absent de `browse_hikes.feature`.
- **H05 / CU05 / CU09 :** la reprise des courriels est documentée dans le rapport pour les inscriptions et les rappels. Le scénario de panne avec reprise n'existe actuellement que pour l'annulation de randonnée. Étendre les contrats concernés si cette garantie est retenue partout.
- **H07 / H08 / B3 :** le rapport parle d'un état TERMINÉE dérivé, tout en annonçant des transitions techniques tracées. Préciser si cet état est calculé à la lecture ou enregistré avec une transition SYSTEM. Aucun contrat ne vérifie actuellement l'exclusion des randonnées terminées de la consultation ou des inscriptions. Ne pas ajouter automatiquement un nouveau cas d'utilisation : clarifier d'abord le choix de modélisation.
- **H12 :** `OffsetDateTime` conserve un décalage, mais n'impose pas les règles du fuseau `America/Toronto`. Définir ce fuseau pour le calcul de « demain » et la date `runDate` du rappel, puis couvrir une frontière de date ou un changement d'heure dans les contrats.
- **CU07 :** la non-rétroactivité des changements de certification est une hypothèse supplémentaire, présente dans les variantes mais absente de H01–H13 et des contrats. La numéroter et la couvrir, ou la retirer après décision de l'équipe.

H09 concerne CU12, explicitement exclu des interfaces et contrats de ce livrable. L'absence de contrat de rapport est donc cohérente avec le périmètre demandé.

## Points de remise

Le README et `HYPOTHESES_CONTRATS.md` indiquent encore que le rapport est absent du dépôt et que la correspondance des sous-domaines reste à vérifier. Le rapport est effectivement externe au dépôt, mais cette comparaison confirme maintenant la correspondance des sept sous-domaines avec le brouillon fourni.

Le rapport contient encore les champs de couverture et de contributions à compléter. La présente revue ne renseigne pas les noms, numéros étudiants, efforts ou date de remise à la place de l'équipe.

La comparaison est documentaire et structurelle. Elle ne constitue ni une compilation Kotlin ni une exécution Cucumber; le dépôt ne fournit pas la configuration de construction et les définitions d'étapes nécessaires.
