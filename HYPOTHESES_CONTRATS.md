# Hypothèses des contrats initiaux

Ces décisions complètent CAR-Req-01. Elles doivent être reprises et validées dans le rapport de l'équipe; elles ne sont pas des exigences explicitement imposées par le client.

| Référence | Décision et justification | Contrats concernés |
|---|---|---|
| H02 | Autoriser les difficultés inférieures au niveau du randonneur et au plus un niveau supérieur, selon le résumé de la section 3.2. Le glossaire de la section 1.5 est plus restrictif. Associer débutant/intermédiaire/avancé/expert à facile/modéré/difficile/très difficile. | `browse_hikes`, `sign_up_for_hike` |
| H03 | Afficher aussi les randonnées complètes avant leur échéance, afin de permettre l'inscription en liste d'attente décrite en section 3.2. | `browse_hikes`, `sign_up_for_hike` |
| H04 | En cas d'indisponibilité de la CCN, permettre la création à partir d'une copie locale précédemment obtenue et encore valide. La durée de validité reste à définir. | `create_hike` |
| H05 | Une panne de courriels ne défait pas une annulation enregistrée. Conserver les notifications en échec pour reprise. | `cancel_hike` |

Les identifiants des acteurs proviennent du contexte authentifié; les commandes automatiques utilisent un contexte système. Ils ne sont pas fournis dans les DTO de requête. Pour un mineur, `liabilityWaiverAccepted` désigne l'acceptation du tuteur identifié par `legalGuardianName`.

La fermeture à l'échéance est idempotente. L'utilisation d'un code d'invitation valide et non utilisé est une précondition du scénario nominal; le processus d'émission des invitations reste hors portée.

Le rapport de l'équipe n'est pas présent dans ce dépôt : la correspondance de ses sous-domaines avec les sept paquetages `domain` reste à vérifier.
