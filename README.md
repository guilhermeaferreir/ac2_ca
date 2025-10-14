# Subscription (Spring Boot + Maven + Cucumber + JUnit Platform Suite + HTML Reports)

## Import
- File → Import → Maven → Existing Maven Projects → selecione esta pasta
- Java 17 (ou 21)

## Como rodar
- **BDD apenas (Suite):** `mvn -P bdd clean verify`
  - Runner: `com.example.subscription.bdd.CucumberSuite`
  - Gera relatórios:
    - JSON: `target/cucumber/cucumber.json`
    - HTML (Cucumber): `target/cucumber/cucumber.html`
    - HTML (masterthought): `target/cucumber-report-html/index.html`
- **Unit apenas:** `mvn -P unit clean test`
- **Tudo (default):** `mvn clean verify`

## Por que JUnit Platform Suite?
- Seleciona `src/test/resources/features` sem usar `cucumber.features` no properties
- **Elimina o aviso** “Discovering tests using the cucumber.features property...”
