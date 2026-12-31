# How Copilot Used the Project Instructions

Copilot used `SPEC.md` as the authoritative document for the project's requirements: student API endpoints, validation rules, expected HTTP statuses, and required test coverage. It used `AGENTS.md` to follow  the Java 17/Spring Boot setup, simple layered architecture, and in-memory `ArrayList` storage.

For the integration tests, Copilot included the relevant rule IDs in display names, tested the specified age boundaries, checked rejected requests for unchanged records, and based assertions on the specification. It then ran `mvn clean test` and reported the observed results.
