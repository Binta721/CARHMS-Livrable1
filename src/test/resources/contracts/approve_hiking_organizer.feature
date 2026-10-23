# language: fr
Fonctionnalité: Approuver un organisateur de randonnée

  Scénario: Certification correctement enregistrée
    Soit un administrateur authentifié
    Et un randonneur existant
    Quand il enregistre le numéro, les dates valides et le niveau d'organisateur
    Alors ce randonneur devient organisateur approuvé
    Et les données de sa certification sont conservées

  Scénario: Date de fin antérieure à la date de délivrance
    Soit un administrateur authentifié
    Quand il fournit une certification expirant avant sa délivrance
    Alors la commande est refusée
