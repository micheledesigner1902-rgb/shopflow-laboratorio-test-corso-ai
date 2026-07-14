# language: it
Funzionalità: Fase di checkout
  Per completare l'acquisto dei prodotti nel carrello
  Come utente ecommerce
  Voglio inserire i dati necessari e pagare con i metodi supportati

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-30 @smoke
  Scenario: Visualizzazione prodotti presenti nel carrello
    Dato un utente autenticato con prodotti nel carrello
    Quando l'utente apre la fase di checkout
    Allora l'utente visualizza i prodotti aggiunti al carrello

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-36 @regression
  Scenario: Blocco pagamento con indirizzo di spedizione mancante
    Dato un utente autenticato nella fase di checkout
    Quando l'utente conferma il checkout con "indirizzo di spedizione mancante"
    Allora il pagamento non viene avviato
    E il sistema evidenzia i campi da correggere

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-37 @regression
  Scenario: Blocco pagamento con email non valida
    Dato un utente autenticato nella fase di checkout
    Quando l'utente conferma il checkout con "email non valida"
    Allora il pagamento non viene avviato
    E il sistema evidenzia i campi da correggere

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-32 @regression
  Scenario: Blocco pagamento con metodo di pagamento non selezionato
    Dato un utente autenticato nella fase di checkout
    Quando l'utente conferma il checkout con "metodo di pagamento non selezionato"
    Allora il pagamento non viene avviato
    E il sistema evidenzia i campi da correggere

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-28 @smoke
  Scenario: Pagamento completato con PayPal
    Dato un utente autenticato con checkout valido
    Quando l'utente paga con "PayPal"
    Allora il pagamento viene autorizzato
    E l'ordine viene confermato

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-31 @smoke
  Scenario: Pagamento completato con Google Pay
    Dato un utente autenticato con checkout valido
    Quando l'utente paga con "Google Pay"
    Allora il pagamento viene autorizzato
    E l'ordine viene confermato

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-25 @smoke
  Scenario: Pagamento completato con Klarna
    Dato un utente autenticato con checkout valido
    Quando l'utente paga con "Klarna"
    Allora il pagamento viene autorizzato
    E l'ordine viene confermato

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-26 @regression
  Scenario: Pagamento rifiutato dal provider PayPal
    Dato un utente autenticato con checkout valido
    Quando il provider "PayPal" rifiuta il pagamento
    Allora l'ordine non viene confermato
    E il carrello resta disponibile per un nuovo tentativo

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-33 @regression
  Scenario: Pagamento rifiutato dal provider Stripe
    Dato un utente autenticato con checkout valido
    Quando il provider "Stripe" rifiuta il pagamento
    Allora l'ordine non viene confermato
    E il carrello resta disponibile per un nuovo tentativo

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-35 @regression
  Scenario: Pagamento rifiutato dal provider Klarna
    Dato un utente autenticato con checkout valido
    Quando il provider "Klarna" rifiuta il pagamento
    Allora l'ordine non viene confermato
    E il carrello resta disponibile per un nuovo tentativo

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-34 @regression
  Scenario: Pagamento rifiutato dal provider Scalapay
    Dato un utente autenticato con checkout valido
    Quando il provider "Scalapay" rifiuta il pagamento
    Allora l'ordine non viene confermato
    E il carrello resta disponibile per un nuovo tentativo

  @checkout @REQ_SCRUM-3 @TEST_SCRUM-27 @regression
  Scenario: Blocco conferma ordine quando l'ultimo SKU non è più disponibile
    Dato un utente autenticato con un carrello valido
    E durante il checkout l'ultimo pezzo di uno SKU viene acquistato da un altro utente
    Quando l'utente conferma l'ordine
    Allora la conferma ordine viene bloccata
    E il sistema richiede l'aggiornamento del carrello

  # TODO: chiarire con il PO — fattura e riepilogo ordine devono essere inviati a due indirizzi email diversi o allo stesso indirizzo con due comunicazioni separate?
  @checkout @REQ_SCRUM-3 @TEST_SCRUM-29 @regression
  Scenario: Invio comunicazioni email dopo pagamento completato
    Dato un utente completa con successo il pagamento
    Quando l'ordine viene confermato
    Allora il sistema invia la fattura via email
    E il sistema invia anche il riepilogo ordine via email
