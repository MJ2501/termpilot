# Architecture decision index

The original directed requirements in commit `4de02ad` are **accepted**
constraints, not shipped features. ADR 004 reflects the approved Phase 1
implementation. **Proposed** means unapproved. See [progress](PROGRESS.md)
for delivery evidence; no ADR authorizes starting a phase.

| ID | Decision | Status |
| --- | --- | --- |
| 001 | [OpenAI first, local inference later](adr/001-provider.md) | Accepted — future requirement |
| 002 | [One provider behind a small contract](adr/002-boundary.md) | Accepted — future requirement |
| 003 | [Evaluate LangChain4j inside the OpenAI adapter](adr/003-client.md) | Proposed |
| 004 | [Single Java module](adr/004-cli.md) | Accepted — implemented in Phase 1 |
| 005 | [Models propose; local code decides](adr/005-authority.md) | Accepted — future requirement |
| 006 | [Separate inference, audit and learning](adr/006-consent.md) | Accepted — future requirement |
| 007 | [Measure before specializing](adr/007-evaluation.md) | Accepted — future requirement |

Alternatives describe the design contrasts in the original record, not
experiments or benchmark results. Keep IDs stable. Use the next unused ID,
link the replacement when superseding a decision and preserve the old rationale.
