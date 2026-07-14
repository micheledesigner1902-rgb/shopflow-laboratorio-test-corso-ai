# Import dei feature file nel progetto Jira (Xray Cloud)

## 1) Autenticazione su Jira XRAY (devi prima generare le api key)
```bash
'{"client_id":"<client_id>","client_secret":"<client_secret>"}' | Out-File -Encoding ascii auth.json
$TOKEN = (curl.exe -s -H "Content-Type: application/json" -X POST --data "@auth.json" https://xray.cloud.getxray.app/api/v2/authenticate).Trim('"')
```

## 2) Chiamata per importare i file Gherkin usando il token di autenticazione ottenuto nello step 1
```bash
curl.exe -H "Authorization: Bearer $TOKEN" -F "file=@backend/src/test/resources/features/wishlist.feature" "https://xray.cloud.getxray.app/api/v2/import/feature?projectKey=SCRUM"
```

**NOTA**: potresti eseguire tutto su un altro client quale POSTMAN.