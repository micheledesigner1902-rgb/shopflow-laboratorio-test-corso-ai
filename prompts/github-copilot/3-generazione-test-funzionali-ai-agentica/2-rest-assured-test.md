Implementa gli stessi scenari di wishlist.feature con glue REST Assured
anziché Selenium, in steps/api/. Autenticazione: token ottenuto da
POST /api/v1/auth/login con l'utente di seed. Asserzioni su status code
e body (jsonPath). Niente UI: se uno scenario è verificabile solo via UI,
segnalamelo invece di forzarlo.
