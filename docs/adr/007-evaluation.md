# ADR 007: Measure before specializing

**Status:** Accepted — future requirement

## Context

A specialized small model is a goal, not evidence of improvement.

## Decision

Establish a baseline before comparing providers, local inference, retrieval or tuning.

## Alternatives considered

Optimize or fine-tune without a baseline.

## Rationale

Measure quality and safety rather than assume specialization helps.

## Consequences

Build evaluation cases first. Reject safety regressions and keep privacy constraints ahead of routing preferences.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
