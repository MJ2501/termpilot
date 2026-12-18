# ADR 006: Separate inference, audit and learning

**Status:** Accepted — future requirement

## Context

Cloud requests, operational records and training examples serve different purposes.

## Decision

Minimize outbound context. Collect verified examples separately with explicit consent.

## Alternatives considered

Reuse audit history as a training corpus.

## Rationale

Operational permission is not consent to learning or export.

## Consequences

Opt-in samples are limited and biased toward success. Supplement them with synthetic failures and held-out tasks.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
