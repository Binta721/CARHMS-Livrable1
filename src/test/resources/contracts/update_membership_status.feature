# language: fr
Fonctionnalité: Mettre à jour le statut d'adhésion

  Scénario: Un administrateur suspend une adhésion
    Soit un administrateur authentifié
    Et un randonneur dont l'adhésion est "active"
    Quand l'administrateur choisit le nouveau statut "suspendue"
    Alors le statut d'adhésion enregistré devient "suspendue"

  Scénario: Un non-administrateur est refusé
    Soit un randonneur connecté sans rôle administrateur
    Quand il demande la modification du statut d'adhésion d'un membre
    Alors la commande est refusée
