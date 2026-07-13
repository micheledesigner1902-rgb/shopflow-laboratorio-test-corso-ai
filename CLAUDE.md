# Convenzioni del progetto ShopFlow

## Stack
- Backend: Java 17, Spring Boot 3.5.x, Maven.
- Frontend: React 18 + TypeScript 5 + Vite 5.
- Test funzionali: non ancora presenti nel repository; quando introdotti usare Cucumber 7 + JUnit 5 + Selenium 4 (UI) e REST Assured (API).

## Struttura dei test
- Struttura attesa (non ancora presente in `backend/`):
  - Feature file: `backend/src/test/resources/features/` — in italiano, stile dichiarativo
  - Step definitions: `backend/src/test/java/steps/`
  - Page Object: `backend/src/test/java/pages/`
  - Supporto (hooks, driver factory, test context): `backend/src/test/java/support/`

## Regole non negoziabili
- MAI `Thread.sleep`: solo `WebDriverWait` + `ExpectedConditions`
- Selettori: SOLO `[data-testid=...]`; vietati XPath posizionali
- Ogni scenario: tag `@TEST_<chiave Jira>` e uno tra `@smoke` / `@regression`
- Gli scenari Gherkin descrivono il COSA (niente click/selettori nel `.feature`)
- I test devono essere indipendenti: nessun ordine implicito, nessun dato condiviso
- Non modificare mai i file `.feature` per far passare un test: adatta il codice

## Linguaggio del dominio
- "wishlist" (non "lista desideri" nel codice), "carrello", "checkout", "SKU"
- "sistema autenticazione" per il login, "token di autenticazione" per sostituire il termine JWT (JSON WEB TOKEN) o altre parole complesse
