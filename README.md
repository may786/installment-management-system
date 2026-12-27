# Installment management system

Java installment schedule engine and MySQL JDBC persistence for learning transactional financial records.

## Features
- Exact integer-cent payment allocations
- Month-end due dates
- Transactional contract creation and idempotent paid flag
- Outstanding balance calculation

## Project structure
- `src/main/java/demo/Schedule.java` — schedule logic
- `src/main/java/demo/Repository.java` — JDBC repository
- `schema.sql` — database schema
- `src/test` — JUnit coverage

## Local setup and verification

```sh
mvn test
mvn exec:java -Dexec.mainClass=demo.Main
```

## Quality and scope

The CI workflow executes the included tests on pushes and pull requests. See the Actions tab for actual run results. This is an AI-assisted original portfolio demonstration or learning project; it uses synthetic data and does not claim production deployment.

Preview requires Java 21 and Maven. Optional MySQL: create a database, apply schema.sql, set DB_URL (jdbc:mysql://localhost:3306/installments), DB_USER and DB_PASSWORD in your environment. Production lending, authentication, audit trails and real payment integrations are out of scope.
