# language: fr
Fonctionnalité: Fermer une randonnée

  Scénario: Fermeture automatique à la date limite
    Soit une randonnée "ouverte" dont la date limite vient d'être atteinte
    Quand le système déclenche la commande de fermeture
    Alors la randonnée devient "fermée"
    Et l'acteur de la transition enregistrée est "SYSTEM"
    Et aucune nouvelle inscription ni annulation d'inscription n'est acceptée

  Scénario: Idempotence sur une randonnée déjà fermée
    Soit une randonnée "fermée"
    Quand le système redemande sa fermeture
    Alors le statut demeure "fermée"
    Et aucune transition supplémentaire n'est enregistrée

  Scénario: Fermer une randonnée complète à son échéance
    Soit une randonnée "complète" qui atteint sa date limite d'inscription
    Quand le système déclenche la commande de fermeture
    Alors la randonnée devient "fermée"
    Et les inscriptions confirmées ne sont pas annulées
