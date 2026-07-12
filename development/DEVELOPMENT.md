# SHOPFLOW — Specifica del progetto didattico + prompt di scaffolding

Repo di partenza per i laboratori. Il repo nasce di proposito
SENZA test e con documentazione scarsa. Questa repository viene servita nel primo laboratorio della classe per l'esercitazione con l'Intelligenza Articiale per generaere i test.

Questo file markdown è il prompt per fare lo scaffolding di progetto. Questo prompt è stato dato al modello Claude Fable 5 tramite Claude Code (CLI) per l'avvio rapido del progetto e per avere un esempio concreto su cui esercitarsi.

L'obiettivo degli studenti è quello di generare i test tramite l'utilizzo dell'AI. Vedi cartella `/prompts` per vedere esempi di prompt da usare durante l'esercitazione.

---

## 1. SPECIFICA FUNZIONALE

**Dominio:** mini e-commerce. Entità: Product (sku, nome, prezzo, stock, rating),
User (email, password, ruolo CUSTOMER/ADMIN), Cart, Order, Wishlist, ShareLink.

**Backend (Java 17, Spring Boot 3, Maven, H2 in-memory con seed):**
- `POST /api/v1/auth/login` → JWT
- `GET /api/v1/products` (filtri: q, minPrice, maxPrice) / `GET /api/v1/products/{sku}`
- `POST/DELETE /api/v1/cart/items` , `GET /api/v1/cart`
- `POST /api/v1/orders` (checkout: sconto 10% sopra 100€, errore se stock insufficiente)
- `GET/POST/DELETE /api/v1/wishlist` (solo autenticati)
- `POST /api/v1/wishlist/share` → genera token pubblico; `DELETE .../share` lo revoca
- `GET /api/v1/shared/{token}` → wishlist in sola lettura (404 se revocato)

**Regole di business (le "trappole" per i test):**
- Sconto 10% con totale > 100.00 (strettamente maggiore: 100.00 non sconta)
- Prodotto duplicato in wishlist → 409
- Utente anonimo su wishlist → 401
- Ordine con quantità > stock → 422 e stock invariato
- Link condiviso revocato → 404 (non 403: non rivelare l'esistenza)

**Frontend (React 18 + TypeScript + Vite):**
- Pagine: Catalogo (griglia + ricerca), Dettaglio prodotto, Carrello, Checkout,
  Login, Wishlist, Wishlist condivisa (route pubblica `/shared/:token`)
- OGNI elemento interattivo ha `data-testid` con convenzione:
  `pagina-elemento-azione` → es. `catalog-search-input`, `product-add-to-wishlist`,
  `cart-checkout-submit`, `wishlist-share-button`, `login-email`, `login-submit`
- Stato: Context API o Zustand, niente librerie esotiche

**Seed (data.sql):** 12 prodotti (2 con stock 0, prezzi che attraversano la soglia
100€: 99.99 / 100.00 / 100.01), utenti `qa@example.com / S3cret!` (CUSTOMER)
e `admin@example.com / Adm1n!` (ADMIN).

**Volutamente assenti/scadenti (per il Lab 1):**
- Nessun test (né unit né E2E), nessun README utile (solo il titolo),
  nessun commento nei service, un metodo `OrderService.applyDiscount` scritto
  in modo poco leggibile (nested if) come esca per il refactoring.

---

## 2. STRUTTURA ATTESA DEL REPO

```
shopflow/
├─ README.md                  (solo "# ShopFlow" — vuoto di proposito)
├─ backend/
│  ├─ pom.xml
│  └─ src/main/java/com/shopflow/...   (controller, service, repo, model)
│  └─ src/main/resources/ (application.yml, data.sql)
├─ frontend/
│  ├─ package.json  vite.config.ts
│  └─ src/ (pages/, components/, api/, store/)
└─ docker-compose.yml         (opzionale: backend+frontend per aule miste)
```

---

## 3. PROMPT DI SCAFFOLDING (da incollare in Claude Code / agent mode)

```
Sei un senior full-stack engineer. Genera il progetto "ShopFlow" seguendo
ESATTAMENTE questa specifica: <riprendi i punti 1 e 2 da questo file>.

Requisiti di qualità del codice di produzione:
- Codice pulito, modulare, DTO separati dalle entity, validazione input,
  gestione errori con @ControllerAdvice e status code coerenti con la spec
- JWT reale (jjwt), password con BCrypt, CORS configurato per il frontend
- Frontend tipizzato (nessun any), componenti piccoli, chiamate API in src/api/

Requisiti DIDATTICI (contro-intuitivi ma obbligatori):
- NON generare alcun test
- README.md contiene SOLO "# ShopFlow"
- Nessun commento nei service
- OrderService.applyDiscount va scritto funzionante ma volutamente
  poco leggibile (if annidati, variabili con nomi scadenti)
- Tutti i data-testid della convenzione devono essere presenti nel frontend

Procedi in questo ordine, chiedendo conferma dopo ogni fase:
1. Backend: entità + seed → avvia e mostra che gli endpoint rispondono (curl)
2. Backend: regole di business → dimostra le 5 "trappole" con curl
3. Frontend: pagine + data-testid → avvia e verifica i flussi manualmente
4. docker-compose e verifica finale end-to-end (login → wishlist → share)
Al termine dammi l'elenco dei comandi per avviare tutto da zero.
```