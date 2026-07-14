# USER STORY 3 - Checkout
PROJ-107 - Fase di checkout
Come utente devo poter pagare i prodotti aggiunti al carrello tramite una fase di checkout che mi richiede i dati fondamentali e mi consente di pagare con vari metodi di pagamento mainstream (PayPal, Stripe, Klarna, Scalapay)

Criteri di accettazione:
- Devo poter vedere i prodotti aggiunti al carrello
- Il checkout deve richiedermi i dati necessari e di pagamento
- Devo poter pagare rapidamente con Google Play o PayPal
- Devo poter pagare a rate con Klarna
- A fine pagamento voglio la fattura sulla mia mail e un riepilogo dell'ordine in un'altra mail
- (Negativo) Se i dati obbligatori del checkout sono incompleti o invalidi, il pagamento non può essere avviato e il sistema indica i campi da correggere.
- (Negativo) Se il pagamento viene rifiutato dal provider (PayPal, Stripe, Klarna o Scalapay), l'ordine non viene confermato e il carrello resta disponibile per un nuovo tentativo.
- (Caso limite) Se durante il checkout l'ultimo pezzo disponibile di uno SKU viene acquistato da un altro utente, il sistema blocca la conferma dell'ordine e richiede l'aggiornamento del carrello.