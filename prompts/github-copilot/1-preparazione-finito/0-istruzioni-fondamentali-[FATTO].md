# Convenzioni del progetto ShopFlow

## Stack
- Backend: Java 17, Spring Boot 3, Maven. Frontend: React 18 + TypeScript + Vite.
- Test funzionali: Cucumber 7 + JUnit 5 + Selenium 4 (UI) e REST Assured (API).

## Struttura dei test
- Feature file: src/test/resources/features/ — in italiano, stile dichiarativo
- Step definitions: src/test/java/steps/ — Page Object: src/test/java/pages/
- Supporto (hooks, driver factory, test context): src/test/java/support/

## Regole non negoziabili
- MAI Thread.sleep: solo WebDriverWait + ExpectedConditions
- Selettori: SOLO [data-testid=...]; vietati XPath posizionali
- Ogni scenario: tag @TEST_<chiave Jira> e uno tra @smoke / @regression
- Gli scenari Gherkin descrivono il COSA (niente click/selettori nel .feature)
- I test devono essere indipendenti: nessun ordine implicito, nessun dato condiviso
- Non modificare mai i file .feature per far passare un test: adatta il codice

## Linguaggio del dominio
- "wishlist" (non "lista desideri" nel codice), "carrello", "checkout", "SKU"
- "sistema autenticazione" per il login, "token di autenticazione" per sostituire il termine JWT (JSON WEB TOKEN) o altre parole complesse