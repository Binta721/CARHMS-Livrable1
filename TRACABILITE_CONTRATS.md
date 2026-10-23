# Traçabilité des commandes et contrats — CAR-HMS (livrable 1)

**Fondement :** SEG3102_Livrable1_FR.pdf, page 2 ; CAR-Req-01, section 3.2 (pages 7-8).

| Cas d'utilisation | Interface | Méthode / commande | Fichier Cucumber |
|---|---|---|---|
| Parcourir les randonnées | `BrowseHikes` | `browseHikes` | `browse_hikes.feature` |
| Enregistrer un randonneur | `RegisterHiker` | `registerHiker` | `register_hiker.feature` |
| S'inscrire à une randonnée | `SignUpForHike` | `signUpForHike` | `sign_up_for_hike.feature` |
| Annuler une inscription | `CancelSignUp` | `cancelSignUp` | `cancel_sign_up.feature` |
| Mettre à jour un randonneur | `UpdateHiker` | `updateHikerProfile` | `update_hiker_profile.feature` |
| Mettre à jour un randonneur | `UpdateHiker` | `updateMembershipStatus` | `update_membership_status.feature` |
| Mettre à jour un randonneur | `UpdateHiker` | `approveHikingOrganizer` | `approve_hiking_organizer.feature` |
| Fermer une randonnée | `CloseHike` | `closeHike` | `close_hike.feature` |
| Envoyer un rappel | `SendHikeReminder` | `sendHikeReminder` | `send_hike_reminder.feature` |
| Créer une randonnée | `CreateHike` | `createHike` | `create_hike.feature` |
| Annuler une randonnée | `CancelHike` | `cancelHike` | `cancel_hike.feature` |

**Exclus des interfaces/contrats par l'énoncé :** Se connecter, Se déconnecter, Générer un rapport d'utilisation des sentiers. Ces trois cas restent décrits dans le rapport.

## Statut des livrables

- Les interfaces Kotlin n'ont volontairement **pas d'implémentation**; leur compilation reste à vérifier dans le projet de l'équipe.
- Les scénarios Cucumber sont **des contrats initiaux**, sans définitions d'étapes. Ils ne constituent pas des tests exécutables tant que le reste de l'application et les liaisons Cucumber ne sont pas fournis.
- Les [hypothèses H02, H03, H04 et H05](HYPOTHESES_CONTRATS.md) motivent des scénarios distincts dans les fichiers `.feature`; elles doivent être validées avec l'équipe/enseignant.
- Selon le document, chaque DTO de la requête se trouve dans `application.dtos.queries`; le fichier `Results.kt` définit uniquement les réponses.
