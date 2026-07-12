Scrivi .gitlab-ci.yml con:
- stage "test": image maven:3.9-eclipse-temurin-17, esecuzione
  `mvn -B test -Dcucumber.filter.tags="@wishlist"` in headless,
  report JSON cucumber come artifact anche in caso di fallimento
- stage "report" (when: always): import del report su Xray Cloud via curl
  (endpoint /api/v2/import/execution/cucumber, auth Bearer)
Le credenziali NON vanno nel file: elencami le variabili CI/CD da
configurare su GitLab (mascherate) e dove ottenerle su Xray.