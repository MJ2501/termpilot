# TermPilot progress

**Status: revised architecture awaiting review. Phase 1 has not started.**

## Repository baseline

At inspection, commit `c6fcea1` on `main` tracked only the [README](../README.md)
and [Java ignore rules](../.gitignore). The README describes aspirations, not
available capabilities. OpenJDK 21 and Maven 3.8.7 were observed on Linux amd64.
No Maven project, wrapper, application sources, tests or license were present.

## Documentation prepared

- [Contributor instructions](../AGENTS.md) and [architecture](ARCHITECTURE.md)
- [Eleven-phase roadmap](ROADMAP.md) and [security requirements](SECURITY.md)
- [Decision record](DECISIONS.md) distinguishing requirements from proposals

No application build, automated application tests, model calls or execution
experiments have been performed. No provider is integrated.

## Next review

Confirm the single-module layout, provider boundary and simulated-to-live tool
sequence. After explicit implementation approval, begin only Phase 1. Select
the concrete OpenAI model and client during Phase 2, not during CLI setup.

For future updates, record the phase, delivered behavior, checks actually run,
platform coverage and remaining limitations.
