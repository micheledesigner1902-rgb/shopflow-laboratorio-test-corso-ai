Fai la review di questo/i feature file:

- backend/src/test/resources/features/* (seleziona tutti i file feature)
<OPPURE SELEZIONA UN SINGOLO FILE PER VOLTA METTENDO IL PERCORSO>

Segui questa checklist come vincolo di review: 

1) Il test può fallire? (rompi il codice a mano: diventa rosso? — mutation testing "artigianale")
2) Verifica il criterio di accettazione o solo l'implementazione?
3) Le assert sono specifiche (valori attesi) o generiche (not null)?
4) È indipendente e ripetibile? (ordine, dati, stato condiviso)
5) Selettori e API citati esistono davvero?
6) Il naming racconta il comportamento? Il naming segue la convenzione metodo_condizione_risultato?
7) Girerebbe in CI? (niente path assoluti, credenziali, sleep)

Per ogni scenario indica: leggibile dal PO? dichiarativo? può fallire?
copre un criterio o duplica un altro scenario? Proponi correzioni, non riscritture.

Applica le modifiche emerse durante la fase di review ai singoli file feature.