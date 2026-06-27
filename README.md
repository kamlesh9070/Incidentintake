# Incident Intake Service

A small Spring Boot backend for collecting and tracking incident reports.

## What it provides

- `POST /incidents` to create a new incident report
- `GET /incidents/{id}` to retrieve a single incident
- `GET /incidents` to list incidents with optional filters by severity, reporter, or lifecycle status
- `POST /incidents/{id}/events` to add a lifecycle event that captures what changed and when
- Structured error responses for validation and not-found failures
- Structured logging for downstream parsing

## Duplicate external reference handling

If a caller submits the same external reference ID more than once, the service returns the existing incident instead of creating a duplicate. This keeps retries idempotent and is easier for clients to recover from.

## Run locally

1. Ensure Java 21 and Maven are installed.
2. From the project root, run:

   ```bash
   mvn spring-boot:run
   ```

3. The service will start on `http://localhost:8080`.

## Example requests

Create an incident:

```bash
curl -X POST http://localhost:8080/incidents \
  -H "Content-Type: application/json" \
  -d '{"title":"Generator outage","severity":"HIGH","reportedBy":"Alex","externalReferenceId":"ref-100"}'
```

Add a lifecycle event:

```bash
curl -X POST http://localhost:8080/incidents/INC-1/events \
  -H "Content-Type: application/json" \
  -d '{"type":"STATUS_UPDATE","description":"Escalated to operations","newStatus":"IN_PROGRESS"}'
```

## Run tests

```bash
mvn test
```
