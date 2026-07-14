# USER STORY 1 - Wishlist
PROJ-105 — Wishlist condivisibile
Come cliente registrato voglio salvare prodotti in una wishlist e condividerla
tramite link, per ricevere consigli da amici e familiari.

Criteri di accettazione:
1. Un cliente loggato può aggiungere e rimuovere prodotti dalla wishlist.
2. La wishlist è raggiungibile da un link pubblico generato dal cliente.
3. Chi apre il link vede i prodotti ma non può modificarli.
4. (Negativo) Un utente non autenticato che prova ad aggiungere/rimuovere prodotti dalla wishlist viene reindirizzato al sistema autenticazione.
5. (Negativo) Se il link pubblico della wishlist è inesistente, malformato o revocato, il sistema mostra un errore e non espone alcun prodotto.
6. (Caso limite) Se la wishlist condivisa è vuota, la pagina pubblica viene caricata correttamente mostrando stato vuoto senza errori.