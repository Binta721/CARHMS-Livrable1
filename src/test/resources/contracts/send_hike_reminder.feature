# language: fr
Fonctionnalité: Envoyer un rappel de randonnée

  Scénario: Avertissement en cas de pluie prévue
    Soit une randonnée non annulée ayant lieu demain
    Et deux inscriptions confirmées et une inscription en attente
    Et le service météo prévoit de la pluie au point de départ
    Quand le système lance les rappels
    Alors seuls les deux randonneurs confirmés reçoivent le rappel
    Et le rappel inclut un avertissement de pluie
    Et le rappel contient la date, l'heure de début, le sentier et le point de départ

  Scénario: Avertissement en cas de neige prévue
    Soit une randonnée non annulée ayant lieu demain et une inscription confirmée
    Et le service météo prévoit de la neige au point de départ pour la date de la randonnée
    Quand le système lance les rappels
    Alors le randonneur confirmé reçoit le rappel avec un avertissement de neige

  Scénario: Service météo indisponible
    Soit une randonnée non annulée ayant lieu demain et une inscription confirmée
    Et le service météo est indisponible
    Quand le système lance les rappels
    Alors le rappel est envoyé sans avertissement météorologique
