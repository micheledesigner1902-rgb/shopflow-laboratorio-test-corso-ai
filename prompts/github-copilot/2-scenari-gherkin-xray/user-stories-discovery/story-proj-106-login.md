# USER STORY 2 - Login
PROJ-106 - Login e registrazione
Come utente che accede al sito ecommerce, devo potermi registrare in prima battuta e poi effettuare un login per accedere alla Wishlist, alla condivisione della stessa e al mio account personale

Criteri di accettazione:
1. Un utente guest (utente non loggato) non può usare la wishlist
2. Per accedere devo usare la pagina di login
3. Per registrarmi devo usare la pagina di registrazione
4. L'accesso avviene tramite token di autenticazione
5. (Negativo) Se inserisco credenziali non valide in login, l'accesso viene negato e ricevo un messaggio di errore esplicito.
6. (Negativo) Se provo a registrarmi con un'email già presente, la registrazione viene rifiutata con messaggio chiaro.
7. (Caso limite) Una password con lunghezza esattamente uguale al minimo richiesto dal sistema autenticazione deve essere accettata in registrazione.