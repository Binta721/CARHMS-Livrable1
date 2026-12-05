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

  Scénario: Enregistrement d'un mineur avec acceptation du tuteur
    Soit un code d'invitation valide
    Quand un membre de 17 ans fournit les informations obligatoires et le nom de son tuteur légal
    Et ce tuteur accepte la décharge de responsabilité
    Alors un randonneur est créé avec une adhésion "active"
    Et le nom du tuteur est conservé

  Scénario: Décharge non acceptée
    Soit un code d'invitation valide
    Quand je fournis les informations obligatoires sans accepter la décharge
    Alors l'enregistrement est refusé
    Et aucun compte n'est créé

  Scénario: Courriel déjà utilisé
    Soit un randonneur existant avec le courriel "membre@example.org"
    Et un code d'invitation valide
    Quand je demande un enregistrement avec ce courriel et des informations autrement valides
    Alors l'enregistrement est refusé
    Et aucun compte supplémentaire n'est créé
