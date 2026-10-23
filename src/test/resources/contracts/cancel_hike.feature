# language: fr
Fonctionnalité: Annuler une randonnée

  Scénario: L'organisateur responsable annule avant le début
    Soit une randonnée non commencée de l'organisateur authentifié
    Et une inscription confirmée et une en attente
    Quand l'organisateur annule la randonnée avec un motif
    Alors la randonnée devient "annulée"
    Et les deux inscriptions deviennent "annulées"
    Et les deux randonneurs sont avisés avec le motif
    Et la transition vers "annulée" est attribuée à l'organisateur

  Scénario: Refus lorsque la randonnée a commencé
    Soit l'organisateur responsable authentifié
    Et sa randonnée dont l'heure de début est atteinte
    Quand l'organisateur demande son annulation avec un motif
    Alors la commande est refusée
    Et le statut de la randonnée et les inscriptions sont inchangés

  Scénario: Un administrateur peut annuler une randonnée
    Soit un administrateur authentifié
    Et une randonnée non commencée créée par un autre organisateur
    Quand l'administrateur l'annule avec un motif
    Alors la randonnée devient "annulée"

  Scénario: L'organisateur d'une autre randonnée n'a pas ce droit
    Soit un organisateur authentifié qui n'est pas responsable de la randonnée
    Quand il demande l'annulation
    Alors la commande est refusée

  # Hypothèse H05 : les notifications ne participent pas à la transaction métier.
  Scénario: Une panne d'envoi de courriels n'annule pas l'annulation de randonnée
    Soit un administrateur authentifié
    Et une randonnée non commencée comportant une inscription confirmée
    Et le service de courriels est momentanément indisponible
    Quand l'administrateur annule la randonnée avec un motif
    Alors la randonnée devient "annulée"
    Et l'inscription confirmée devient "annulée"
    Et la notification en échec est enregistrée pour reprise
