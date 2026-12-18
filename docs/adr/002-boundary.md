# ADR 002: One provider behind a small contract

**Status:** Accepted — future requirement

## Context

Suggestions and later tool proposals require different capabilities.

## Decision

Isolate vendor types in one adapter. Keep settings configurable and extend the contract only for demonstrated needs.

## Alternatives considered

Expose SDK types throughout the application or design a universal provider API now.

## Rationale

Keep vendor translation separate from orchestration without speculative abstractions.

## Consequences

Additional adapters and routing are deferred. The adapter must translate failures as well as results.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
