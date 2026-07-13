# ShopFlow

Mini e-commerce didattico con backend Spring Boot e frontend React.

## Prerequisiti

Derivati dai file del progetto:

- Java 17 (`backend/pom.xml`, `backend/Dockerfile`)
- Node.js + npm (`frontend/Dockerfile`, `frontend/package.json`)
- Docker + Docker Compose (`docker-compose.yml`)

## Setup

### Frontend (locale)

Comandi verificati (Node.js v22, npm 10). Posizionarsi prima nella directory del frontend:

```bash
cd frontend
npm ci
npm run dev
```

Riferimenti:

- `npm ci` in `frontend/Dockerfile`
- script `dev: "vite"` in `frontend/package.json`

Nota: il comando `vite` da solo **non funziona** da shell perché il binario non è sul `PATH` (vive in `node_modules/.bin`). Usare `npm run dev` (o `npx vite`), che avvia il dev server su `http://localhost:5173`.

### Backend (locale)

Il repository include il Maven Wrapper (`mvnw` per Unix/macOS, `mvnw.cmd` per Windows) per consentire la compilazione e l'esecuzione anche senza aver installato Maven globalmente. Verificato con JDK 25 (target di compilazione Java 17).

Posizionarsi prima nella directory del backend:

```bash
cd backend
```

Avviare l'applicazione in modalità sviluppo (utilizzando `./mvnw` su Unix/macOS o `.\mvnw.cmd` su Windows):

```bash
# Unix/macOS
./mvnw spring-boot:run

# Windows
.\mvnw.cmd spring-boot:run
```

Il servizio si avvia su `http://localhost:8080`.

In alternativa, generare il jar ed eseguirlo direttamente (sotto Windows usare `.\mvnw.cmd` anziché `./mvnw`):

```bash
./mvnw package -DskipTests
java -jar target/shopflow-backend-0.1.0.jar
```

Nota: il comando `java -jar app.jar` (visto in `backend/Dockerfile`, `ENTRYPOINT ["java", "-jar", "app.jar"]`) **fallisce se eseguito localmente così com'è** (`Unable to access jarfile app.jar`): quel nome esiste solo dentro l'immagine Docker, dove lo stage di build rinomina l'artefatto in fase di `COPY`. Il jar prodotto da `mvn package` si chiama `target/shopflow-backend-<versione>.jar` (versione da `backend/pom.xml`, attualmente `0.1.0`) ed è situato nella directory `backend/target/`.

## Come lanciare backend e frontend

### Opzione A - Docker Compose

Esiste la configurazione in `docker-compose.yml`:

- backend esposto su `8080:8080`
- frontend esposto su `3000:80`

Comando verificato (Docker 29, Docker Compose v5):

```bash
docker compose up --build
```

(equivalente legacy `docker-compose up --build`, anch'esso presente e funzionante). Al termine dei test, arrestare con `docker compose down`.

### Opzione B - Processi locali separati

- Backend: `./mvnw spring-boot:run` (o `.\mvnw.cmd` su Windows) da `backend/`, oppure `java -jar target/shopflow-backend-0.1.0.jar` dopo `./mvnw package -DskipTests` (vedi sezione "Backend (locale)")
- Frontend: `npm run dev` da `frontend/` (porta `5173` da `frontend/vite.config.ts`, proxy `/api` -> `http://localhost:8080`)

## Architettura in breve

- `backend/`: API REST (`/api/v1/...`), security JWT stateless, servizi business, persistenza JPA su H2 in-memory.
- `frontend/`: React + TypeScript + Vite, API client su base `/api/v1`.
- `docker-compose.yml`: orchestration locale di backend + frontend.
- `frontend/nginx.conf`: reverse proxy `/api/` verso servizio `backend:8080` in ambiente container.

## Documentazione API

- Endpoint REST: `docs/api.md`
