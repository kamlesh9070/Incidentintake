# Incident Intake Service API Documentation

This document describes the public HTTP API for the Incident Intake Service.

## Base URL

`http://localhost:8080`

---

## 1. Create an incident

### Request

- Method: `POST`
- URL: `/incidents`
- Body:
```json
{
  "title": "Generator outage",
  "severity": "HIGH",
  "reportedBy": "Alex",
  "externalReferenceId": "ref-100"
}
```

### Notes

- `title`, `severity`, and `reportedBy` are required.
- `severity` must be one of: `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`.
- `externalReferenceId` is optional.
- If the same `externalReferenceId` is submitted again, the service returns the existing incident rather than creating a duplicate.

### Successful responses

#### New incident created
- Status: `201 Created`
- Body:
```json
{
  "id": "INC-1",
  "title": "Generator outage",
  "severity": "HIGH",
  "reportedBy": "Alex",
  "externalReferenceId": "ref-100",
  "status": "REPORTED",
  "createdAt": "2026-06-27T09:22:46.260346300Z",
  "updatedAt": "2026-06-27T09:22:46.260346300Z",
  "timeline": [
    {
      "type": "CREATED",
      "description": "Incident reported by Alex",
      "occurredAt": "2026-06-27T09:22:46.260346300Z",
      "newStatus": "REPORTED"
    }
  ],
  "duplicate": false
}
```

#### Duplicate external reference
- Status: `200 OK`
- Body:
```json
{
  "id": "INC-1",
  "title": "Generator outage",
  "severity": "HIGH",
  "reportedBy": "Alex",
  "externalReferenceId": "ref-100",
  "status": "REPORTED",
  "createdAt": "2026-06-27T09:22:46.260346300Z",
  "updatedAt": "2026-06-27T09:22:46.260346300Z",
  "timeline": [
    {
      "type": "CREATED",
      "description": "Incident reported by Alex",
      "occurredAt": "2026-06-27T09:22:46.260346300Z",
      "newStatus": "REPORTED"
    }
  ],
  "duplicate": true
}
```

### Error responses

#### Validation failure
- Status: `400 Bad Request`
- Body:
```json
{
  "timestamp": "2026-06-27T09:30:00.000Z",
  "status": 400,
  "error": "Bad Request",
  "code": "VALIDATION_ERROR",
  "message": "Validation failed",
  "path": "/incidents",
  "details": {
    "title": "title is required"
  }
}
```

#### Invalid JSON body
- Status: `400 Bad Request`
- Body:
```json
{
  "timestamp": "2026-06-27T09:30:00.000Z",
  "status": 400,
  "error": "Bad Request",
  "code": "INVALID_REQUEST_BODY",
  "message": "Request body could not be parsed",
  "path": "/incidents",
  "details": {
    "body": "..."
  }
}
```

---

## 2. Retrieve a single incident

### Request

- Method: `GET`
- URL: `/incidents/{id}`

### Example

`GET /incidents/INC-1`

### Successful response
- Status: `200 OK`
- Body:
```json
{
  "id": "INC-1",
  "title": "Generator outage",
  "severity": "HIGH",
  "reportedBy": "Alex",
  "externalReferenceId": "ref-100",
  "status": "REPORTED",
  "createdAt": "2026-06-27T09:22:46.260346300Z",
  "updatedAt": "2026-06-27T09:22:46.260346300Z",
  "timeline": [
    {
      "type": "CREATED",
      "description": "Incident reported by Alex",
      "occurredAt": "2026-06-27T09:22:46.260346300Z",
      "newStatus": "REPORTED"
    }
  ],
  "duplicate": false
}
```

### Error response
- Status: `404 Not Found`
- Body:
```json
{
  "timestamp": "2026-06-27T09:30:00.000Z",
  "status": 404,
  "error": "Not Found",
  "code": "RESOURCE_NOT_FOUND",
  "message": "Incident with id 'INC-999' was not found",
  "path": "/incidents/INC-999",
  "details": {}
}
```

---

## 3. List incidents

### Request

- Method: `GET`
- URL: `/incidents`
- Optional query parameters:
  - `severity` = `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`
  - `reportedBy` = string
  - `status` = `REPORTED`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`

### Example

`GET /incidents?severity=CRITICAL&reportedBy=Dana`

### Successful response
- Status: `200 OK`
- Body:
```json
[
  {
    "id": "INC-2",
    "title": "Data breach",
    "severity": "CRITICAL",
    "reportedBy": "Dana",
    "externalReferenceId": null,
    "status": "REPORTED",
    "createdAt": "2026-06-27T09:22:46.260346300Z",
    "updatedAt": "2026-06-27T09:22:46.260346300Z",
    "timeline": [
      {
        "type": "CREATED",
        "description": "Incident reported by Dana",
        "occurredAt": "2026-06-27T09:22:46.260346300Z",
        "newStatus": "REPORTED"
      }
    ],
    "duplicate": false
  }
]
```

---

## 4. Add a lifecycle event

### Request

- Method: `POST`
- URL: `/incidents/{id}/events`
- Body:
```json
{
  "type": "STATUS_UPDATE",
  "description": "Escalated to operations",
  "newStatus": "IN_PROGRESS"
}
```

### Notes

- `type` and `description` are required.
- `newStatus` is optional, but when provided the incident lifecycle status will also be updated.
- Each event is appended to the incident `timeline` and includes an `occurredAt` timestamp.

### Successful response
- Status: `200 OK`
- Body:
```json
{
  "id": "INC-1",
  "title": "Generator outage",
  "severity": "HIGH",
  "reportedBy": "Alex",
  "externalReferenceId": "ref-100",
  "status": "IN_PROGRESS",
  "createdAt": "2026-06-27T09:22:46.260346300Z",
  "updatedAt": "2026-06-27T09:25:00.000000000Z",
  "timeline": [
    {
      "type": "CREATED",
      "description": "Incident reported by Alex",
      "occurredAt": "2026-06-27T09:22:46.260346300Z",
      "newStatus": "REPORTED"
    },
    {
      "type": "STATUS_UPDATE",
      "description": "Escalated to operations",
      "occurredAt": "2026-06-27T09:25:00.000000000Z",
      "newStatus": "IN_PROGRESS"
    }
  ],
  "duplicate": false
}
```

---

## Common response fields

- `id`: internal incident identifier.
- `title`: incident title.
- `severity`: incident severity level.
- `reportedBy`: name of the person who reported the incident.
- `externalReferenceId`: optional caller-supplied external reference.
- `status`: current lifecycle status.
- `createdAt`: incident creation timestamp.
- `updatedAt`: last-modified timestamp.
- `timeline`: ordered list of lifecycle events.
- `duplicate`: indicates whether the response was returned from an existing incident because of a duplicate external reference.

## Event fields

- `type`: event type or category.
- `description`: description of the lifecycle update.
- `occurredAt`: timestamp when the event was recorded.
- `newStatus`: lifecycle status after the event.

---

## Sample curl commands

Create incident:
```bash
curl -X POST http://localhost:8080/incidents \
  -H "Content-Type: application/json" \
  -d '{"title":"Generator outage","severity":"HIGH","reportedBy":"Alex","externalReferenceId":"ref-100"}'
```

Get incident:
```bash
curl http://localhost:8080/incidents/INC-1
```

List incidents:
```bash
curl http://localhost:8080/incidents?severity=CRITICAL&reportedBy=Dana
```

Add lifecycle event:
```bash
curl -X POST http://localhost:8080/incidents/INC-1/events \
  -H "Content-Type: application/json" \
  -d '{"type":"STATUS_UPDATE","description":"Escalated to operations","newStatus":"IN_PROGRESS"}'
```
