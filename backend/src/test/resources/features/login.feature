# language: it
Funzionalità: Login e registrazione utente
  Per accedere alle funzionalità riservate
  Come utente del sito ecommerce
  Voglio registrarmi e autenticarmi correttamente

  @login @REQ_SCRUM-2 @TEST_SCRUM-23 @smoke
  Scenario: Utente guest bloccato dall'uso della wishlist
    Dato un utente non autenticato
    Quando l'utente prova ad accedere alla wishlist
    Allora l'accesso alla wishlist viene negato
    E l'utente viene reindirizzato al sistema autenticazione

  @login @REQ_SCRUM-2 @TEST_SCRUM-19 @smoke
  Scenario: Accesso tramite pagina di login con token di autenticazione
    Dato un utente registrato esiste nel sistema
    E l'utente si trova nella pagina di login
    Quando l'utente inserisce credenziali valide e conferma l'accesso
    Allora l'utente risulta autenticato
    E il sistema rilascia un token di autenticazione valido

  @login @REQ_SCRUM-2 @TEST_SCRUM-22 @regression
  Scenario: Accesso negato con password errata
    Dato un utente si trova nella pagina di login
    Quando l'utente inserisce email "utente@example.com" e password "PasswordErrata!"
    Allora l'accesso viene negato
    E il sistema mostra il messaggio "credenziali non valide"

  @login @REQ_SCRUM-2 @TEST_SCRUM-21 @regression
  Scenario: Accesso negato con email sconosciuta
    Dato un utente si trova nella pagina di login
    Quando l'utente inserisce email "sconosciuto@example.com" e password "Password123!"
    Allora l'accesso viene negato
    E il sistema mostra il messaggio "credenziali non valide"

  @login @REQ_SCRUM-2 @TEST_SCRUM-20 @regression
  Scenario: Accesso negato con email mancante
    Dato un utente si trova nella pagina di login
    Quando l'utente inserisce email "" e password "Password123!"
    Allora l'accesso viene negato
    E il sistema mostra il messaggio "credenziali obbligatorie"

  @login @REQ_SCRUM-2 @TEST_SCRUM-24 @regression
  Scenario: Registrazione rifiutata con email già esistente
    Dato un utente con email "utente@example.com" è già registrato
    E un utente si trova nella pagina di registrazione
    Quando l'utente prova a registrarsi con email "utente@example.com"
    Allora la registrazione viene rifiutata
    E il sistema mostra un messaggio chiaro di email già presente

  # TODO: chiarire con il PO — qual è la lunghezza minima ufficiale della password in registrazione?
  @login @REQ_SCRUM-2 @TEST_SCRUM-18 @regression
  Scenario: Registrazione accettata con password al limite minimo
    Dato un utente si trova nella pagina di registrazione
    E l'utente compila i dati obbligatori con password alla lunghezza minima consentita
    Quando l'utente conferma la registrazione
    Allora la registrazione viene accettata
    E l'utente può accedere tramite sistema autenticazione
