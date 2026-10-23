# language: fr
Fonctionnalité: S'inscrire à une randonnée
  En tant que randonneur actif, je veux réserver ou attendre une place.

  Scénario: Dernière place confirmée
    Soit un randonneur actif et authentifié de niveau "intermédiaire"
    Et une randonnée ouverte "modéré" avec une place restante
    Quand je m'inscris à la randonnée
    Alors mon inscription est "confirmée"
    Et le statut de la randonnée devient "complète"
    Et une confirmation par courriel est demandée

  Scénario: Inscription sur liste d'attente en randonnée complète
    Soit un randonneur actif et authentifié admissible
    Et une randonnée complète dont le délai n'est pas expiré
    Quand je m'inscris à cette randonnée
    Alors mon inscription est "en liste d'attente"
    Et ma position dans la file est communiquée

  Scénario: Refus pour adhésion suspendue
    Soit un randonneur connecté dont l'adhésion est "suspendue"
    Et une randonnée ouverte avec des places disponibles
    Quand je demande une inscription
    Alors aucune inscription n'est créée

  Scénario: Refus si la difficulté dépasse le seuil
    Soit un randonneur actif de niveau "débutant"
    Et une randonnée de difficulté "difficile"
    Quand je demande une inscription
    Alors aucune inscription n'est créée

  # Hypothèse H02 : niveau moins difficile autorisé; une seule classe plus difficile maximum.
  Scénario: S'inscrire à une randonnée plus facile que son niveau
    Soit un randonneur actif et connecté de niveau "avancé"
    Et une randonnée "facile" ouverte avec une place disponible
    Quand le randonneur demande une inscription
    Alors son inscription est "confirmée"
