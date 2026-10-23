# language: fr
Fonctionnalité: Enregistrer un randonneur
  En tant que membre invité, je veux créer un compte de randonneur.

  Scénario: Un adulte s'enregistre avec un code d'invitation valide
    Soit un code d'invitation valide et non utilisé
    Quand je fournis un courriel inédit, les informations obligatoires et une décharge acceptée
    Alors un randonneur est créé avec une adhésion "active"
    Et son courriel est unique

  Scénario: Un mineur doit être représenté par un tuteur légal
    Soit un code d'invitation valide
    Quand un membre mineur tente de s'enregistrer sans nom de tuteur
    Alors l'enregistrement est refusé
    Et aucun compte n'est créé

  Scénario: Rejet d'un code invalide
    Soit un code d'invitation invalide
    Quand je soumets une demande d'enregistrement complète
    Alors l'enregistrement est refusé
