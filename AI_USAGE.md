# AI Usage

## Tools used

- VS Code workspace tools for creating and editing the project files
- Maven for build, compile, and test execution
- Spring Boot runtime for API validation
- AI assistance for design exploration and edge-case reasoning

## Where AI helped and where it did not

AI helped with:
- evaluating API patterns for a small incident intake service
- suggesting structured error payload conventions and validation strategies
- sketching edge cases for duplicate external references and missing incident lookups
- generating initial controller, service, and exception-handling code
- drafting tests for happy path, validation failures, duplicate handling, and lifecycle tracking

AI did not replace the final design decisions. I used AI output as a starting point, then applied judgment to:
- choose idempotent duplicate external reference behavior
- decide how lifecycle events update status and timeline history
- keep the repository simple and avoid unnecessary persistence dependencies for this sample
- ensure logs are structured and meaningful for production debugging

## Edge cases where AI was particularly useful

The most valuable AI assistance was in surfacing and testing less obvious failure modes:
- duplicate `externalReferenceId` submissions
- invalid JSON or missing required fields
- requests for non-existent incident IDs
- filtering list results by severity, reporter, and status
- lifecycle event submissions that change incident state and append history

These were not merely happy-path concerns; they shaped how the API responds consistently across all failure cases.

## Example prompts/workflow

Example prompts included:
- "Create a Spring Boot incident intake service with validation, structured errors, and lifecycle events"
- "How should duplicate externalReferenceId submissions behave?"
- "Add tests for missing incident, request validation, and lifecycle event history"
- "Generate an error response schema for validation and not-found errors"

## What I changed or rejected from AI output

I refined the AI-generated output to reflect a realistic backend service rather than a purely generated sample:
- kept the implementation intentionally simple with an in-memory repository for this work sample
- made duplicate external reference submissions idempotent instead of failing immediately
- added an explicit lifecycle event endpoint to capture what changed and when
- documented the decision in the README so the behavior is clear to reviewers

## How I verified the result

I verified the service by:
- running `mvn test` and confirming all tests pass
- launching the Spring Boot app locally and exercising endpoints with real HTTP requests
- checking JSON responses for correct fields and consistent error structure
- validating duplicate handling, lifecycle updates, and list filtering behavior

## What I would do differently for production

For production readiness, I would:
- switch the in-memory repository to a durable database like PostgreSQL
- add authentication/authorization and request auditing
- add stronger lifecycle transition rules and business validation
- enhance logging with request IDs and structured event metadata
- add integration tests against the database and containerized environment
- include monitoring for incident creation rate, failure rate, and event history completeness
