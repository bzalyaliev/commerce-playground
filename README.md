# Commerce Service

A small Java 21 / Spring Boot commerce backend. It models order pricing,
customer membership, inventory reservations, payment attempts, shipping and returns.
The domain layer is independent of Spring; the HTTP adapter is deliberately thin.
In-memory stores are intended for local development, not production persistence.

## Run locally

Requires Java 21 and Maven 3.9+.

```bash
mvn test
mvn spring-boot:run
curl http://localhost:8080/api/catalog
```

The project is a synthetic commerce service, not a real merchant system.
All monetary values are in cents (USD). Dates are UTC calendar dates.
