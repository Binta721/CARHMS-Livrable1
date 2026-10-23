# language: fr
Fonctionnalité: Créer une randonnée

  Scénario: Création valide
    Soit un organisateur certifié jusqu'à la date prévue et de niveau suffisant
    Et un sentier CCN autorisé à la randonnée, ouvert à la saison prévue
    Quand l'organisateur crée une randonnée avec titre, durée, capacité et date limite valide
    Alors la randonnée obtient un identifiant unique
    Et son statut initial est "ouverte"
    Et l'identifiant de l'organisateur créateur est conservé
    Et la transition vers "ouverte" est attribuée à cet organisateur

  Scénario: Niveau d'organisateur insuffisant
    Soit un organisateur dont la certification est valide à la date prévue
    Et un sentier dont la difficulté dépasse son niveau d'organisateur
    Quand l'organisateur soumet une création de randonnée sur ce sentier
    Alors aucune randonnée n'est créée

  Scénario: Randonnée interdite sur le sentier
    Soit un organisateur certifié de niveau suffisant
    Et un sentier CCN sur lequel la randonnée n'est pas permise
    Quand l'organisateur soumet une création de randonnée sur ce sentier
    Alors aucune randonnée n'est créée

  Scénario: Certification expirée avant la randonnée
    Soit une certification d'organisateur expirant avant le début de la randonnée
    Quand l'organisateur soumet une création de randonnée
    Alors aucune randonnée n'est créée

  Scénario: Sentier indisponible pendant la saison
    Soit un sentier CCN dont la saison d'ouverture exclut la date demandée
    Quand l'organisateur soumet une création de randonnée sur ce sentier
    Alors aucune randonnée n'est créée

  Scénario: Date limite trop éloignée
    Soit une date limite d'inscription située plus de quatorze jours avant la randonnée
    Quand l'organisateur soumet une création de randonnée
    Alors la commande est refusée

  # Hypothèse H04 : copie locale à jour au dernier relevé si la CCN est inaccessible.
  Scénario: Le service de données CCN est inaccessible
    Soit un organisateur approuvé avec une certification suffisante
    Et une copie locale valide du référentiel CCN obtenue auparavant
    Et le service de la CCN est momentanément indisponible
    Quand il crée une randonnée conforme au référentiel local
    Alors la randonnée est enregistrée comme "ouverte"
