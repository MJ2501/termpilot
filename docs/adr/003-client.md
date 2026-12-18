# ADR 003: Evaluate LangChain4j inside the OpenAI adapter

**Status:** Proposed

## Context

The application must retain control over structured replies and tool dispatch.

## Decision

Prefer LangChain4j only if schema enforcement, unexecuted calls, refusals and cancellation remain explicit. No selection yet.

## Alternatives considered

Use a direct OpenAI client if the framework obscures those controls.

## Rationale

The adapter must not bypass local decisions.

## Consequences

Evaluate in Phase 2 and maintain one integration, not two. Neither is present today.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
