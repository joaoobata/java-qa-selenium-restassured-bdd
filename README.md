# Java QA Automation — Selenium WebDriver, RestAssured, Cucumber BDD & JUnit 5

Framework enterprise de **Automação de Testes em Java 17 + Maven**, cobrindo **Testes E2E Web com Selenium WebDriver (Page Object Model + Cucumber BDD em Gherkin)** e **Testes de API REST com RestAssured + JUnit 5** (autenticação JWT, validações Hamcrest, SLA de tempo de resposta, cenários negativos e teardown automático).

[![LinkedIn](https://img.shields.io/badge/LinkedIn-João%20Obata-0A66C2?style=flat&logo=linkedin)](https://www.linkedin.com/in/joao-obata/)
[![Portfólio Principal](https://img.shields.io/badge/Portfólio-QA%20Hub-181717?style=flat&logo=github)](https://github.com/joaoobata/qa-portfolio)

---

## Estrutura do Projeto

```text
java-qa-selenium-restassured-bdd/
├── pom.xml                                                             # Dependências Maven (Java 17, Selenium 4, RestAssured, Cucumber 7, JUnit 5)
└── src/test/
    ├── java/br/com/joaoobata/qa/
    │   ├── api/ServeRestApiTest.java                                   # Testes de API REST (POST/GET/DELETE, JWT, 401, SLA e teardown)
    │   ├── pages/LoginPage.java                                        # Page Object Model com WebDriverWait explícito
    │   ├── steps/LoginSteps.java                                       # Step Definitions BDD em português (Cucumber)
    │   └── runners/CucumberTestRunner.java                             # Runner JUnit Platform Suite + relatório HTML Cucumber
    └── resources/features/
        └── login.feature                                               # Especificação viva em Gherkin (PT-BR) com Esquema do Cenário
```

---

## Como Executar

Pré-requisitos: **Java 17+** e **Apache Maven 3.8+**.

```bash
# Executar toda a suíte (API RestAssured + E2E Cucumber/Selenium)
mvn test

# Executar apenas testes de API (RestAssured)
mvn test -Dtest=ServeRestApiTest

# Executar apenas testes E2E BDD (Cucumber + Selenium)
mvn test -Dtest=CucumberTestRunner
```

Relatório HTML gerado automaticamente em `target/cucumber-report.html`.
