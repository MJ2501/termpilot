# ADR 001: OpenAI first, local inference later

**Status:** Accepted — future requirement

## Context

The original sequence started with Ollama.

## Decision

Start reasoning with OpenAI; keep local inspection and future monitoring independent.

## Alternatives considered

Host a local model first.

## Rationale

Learn orchestration separately from model hosting and reduce initial setup.

## Consequences

Cloud inference introduces disclosure, connectivity and cost concerns. Offline inference comes later.

[Decision index](../DECISIONS.md) · [Architecture](../ARCHITECTURE.md)
