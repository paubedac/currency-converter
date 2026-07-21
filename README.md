# E1 - Core Domain

E1 is a currency converter project. This repository contains the **Pure Domain Core**, completely isolated from any frameworks, databases, or external interfaces, following the principles of Clean Architecture / Hexagonal Architecture.

## Architecture Highlights

- **Pure Java**: No Spring, JPA, or web annotations. The domain depends only on itself.
- **Dependency Inversion**: All external interactions are modeled as interfaces and injected via the constructor.
- **English Nomenclature**: Clean, modular code entirely in English.

## Testing & Quality Assurance

This project uses **JUnit 5** and **Mockito** to ensure the highest standards of quality.

- **Rigorous AAA Pattern**: All tests are strictly structured using Arrange, Act, and Assert phases.
- **Business Exceptions**: Custom exceptions are verified thoroughly using `assertThrows`.
- **Over 80% Coverage**: The test suite guarantees over 80% Line and Branch coverage.

## How to Verify

To run the automated tests and generate the JaCoCo coverage report, execute the following command in the root of the project:

```bash
mvn clean test jacoco:report
```

After running the command, you can view the coverage evidence by opening the generated HTML report:
`target/site/jacoco/index.html`
