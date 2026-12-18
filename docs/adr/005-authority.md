# ADR 005: Models propose; local code decides

**Status:** Accepted — future requirement

## Context

A plausible model response does not authorize a machine action.

## Decision

Keep validation, policy, approval, execution and verification local. Simulate in Phase 3, test approval in Phase 4 and defer live operations to Phase 5.

## Alternatives considered

Dispatch arbitrary shell text or allow automatic tool execution.

## Rationale

Make safety behavior testable before real effects.

## Consequences

Live demos come later. Real operations require bounded typed tools, audit and independent verification.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
