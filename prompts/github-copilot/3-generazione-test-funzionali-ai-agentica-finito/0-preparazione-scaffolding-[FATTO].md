Crea il modulo di test funzionali come da struttura definita in
copilot-instructions.md: dipendenze Maven (cucumber-java,
cucumber-junit-platform-engine, selenium-java, rest-assured), runner JUnit 5,
DriverFactory con opzione headless via variabile d'ambiente HEADLESS=true,
hook @After che salva screenshot in target/screenshots/ al fallimento.
Poi esegui `mvn test` (a vuoto) e sistema finché lo scaffold non compila.