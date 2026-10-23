# language: fr
Fonctionnalité: Parcourir les randonnées
  En tant que visiteur ou randonneur, je veux trouver les randonnées ouvertes.

  Scénario: Les randonnées ouvertes sont triées par date
    Soit deux randonnées ouvertes aux dates "2026-11-20" et "2026-11-12"
    Quand je parcours les randonnées sans filtre
    Alors les deux randonnées sont affichées dans l'ordre chronologique
    Et les organisateurs et places restantes sont visibles

  Scénario: Filtrer par difficulté
    Soit des randonnées ouvertes de difficultés "facile" et "difficile"
    Quand je filtre avec la difficulté "facile"
    Alors seule la randonnée de difficulté "facile" est affichée

  Scénario: Signaler les randonnées adaptées à un randonneur connecté
    Soit un randonneur authentifié de niveau "intermédiaire"
    Et une randonnée ouverte de difficulté "difficile"
    Quand je parcours les randonnées
    Alors la randonnée est signalée comme compatible selon la règle des niveaux

  # Hypothèse H03 : les événements complets restent consultables pour la liste d'attente.
  Scénario: Voir une randonnée complète tant que les demandes d'attente sont possibles
    Soit une randonnée « complète » dont la date limite d'inscription n'est pas passée
    Quand un visiteur parcourt les randonnées ouvertes aux inscriptions
    Alors la randonnée complète est affichée comme accessible à la liste d'attente
    Et le nombre de places restantes est zéro
