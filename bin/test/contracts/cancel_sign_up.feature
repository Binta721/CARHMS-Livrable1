# language: fr
Fonctionnalité: Annuler une inscription

  Scénario: La première personne en attente est promue
    Soit une randonnée complète avant sa date limite d'inscription
    Et un randonneur confirmé et deux randonneurs en attente dans cet ordre
    Quand le randonneur confirmé annule son inscription
    Alors son inscription devient "annulée"
    Et le premier randonneur en attente devient "confirmé"
    Et ce dernier est averti par courriel

  Scénario: Réouverture lorsqu'aucun randonneur n'attend
    Soit une randonnée complète avant sa date limite d'inscription
    Et un randonneur confirmé et aucune inscription en attente
    Quand le randonneur confirmé annule son inscription
    Alors son inscription devient "annulée"
    Et la randonnée redevient "ouverte"
    Et une place est disponible

  Scénario: Annuler une inscription en attente
    Soit un randonneur ayant une inscription "en liste d'attente" avant l'échéance
    Quand il annule cette inscription
    Alors elle devient "annulée"
    Et l'ordre des autres demandes en attente est préservé

  Scénario: Refus après date limite
    Soit une randonnée dont la date limite est atteinte
    Et un randonneur avec une inscription confirmée
    Quand il tente de l'annuler
    Alors l'annulation est refusée
