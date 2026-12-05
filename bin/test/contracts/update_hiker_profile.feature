# language: fr
Fonctionnalité: Mettre à jour le profil d'un randonneur

  Scénario: Modifier ses propres coordonnées
    Soit un randonneur authentifié avec un profil existant
    Quand il soumet un nouveau numéro de téléphone et une adresse valides
    Alors son profil est mis à jour

  Scénario: Refus d'une modification non autorisée
    Soit un randonneur authentifié sans rôle administrateur
    Quand il tente de changer le statut de son adhésion
    Alors la modification est refusée
