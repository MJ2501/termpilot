# Working on TermPilot

TermPilot is a Java terminal assistant. OpenAI is the first reasoning provider;
the local application owns permissions and actions.

- Check [progress](docs/PROGRESS.md) and the [roadmap](docs/ROADMAP.md) before editing.
  Work only in the approved phase. A design document is not permission to implement.
- Do not commit or push without explicit permission. Preserve unrelated edits.
- Use Java 21, Maven and a standalone CLI. Prefer small concrete components,
  constructor injection and immutable records with defensive copies. Add interfaces
  at real boundaries, not for every class. Explain new dependencies.
- Keep OpenAI and LangChain4j types inside adapters. Do not add speculative
  providers, routing, training infrastructure or empty packages.
- Follow the [security requirements](docs/SECURITY.md). Never print, hardcode or
  commit credentials, including in fixtures. Never send real machine data in tests.
  Model responses are proposals, never authority to run a tool.
- Add unit and integration coverage alongside behavior. For code or build changes,
  run `./mvnw test` (Windows: `mvnw.cmd test`). Default tests must work with
  cached dependencies and no API key, model, network service or elevated privileges.
  Use synthetic fixtures, temporary directories and fake provider responses.
  Keep live, billable tests explicitly opt-in.
- Update [architecture](docs/ARCHITECTURE.md), [decisions](docs/DECISIONS.md) and
  progress as appropriate. Distinguish plans from verified behavior. Report actual
  checks, failures and untested platforms.

## Handoff between independent sessions

Use the repository and Git history as shared memory, not private conversation
history. Do not assume another developer has your local files or approvals.

1. Read [contributing](CONTRIBUTING.md), progress, roadmap, architecture,
   security and relevant [ADRs](docs/DECISIONS.md). Inspect branch, status,
   recent commits, source and tests. Separate local work from merged changes.
2. Explain scope before editing. Check for overlapping work. Flag conflicting
   evidence and ask about significant unresolved choices; never invent rationale.
3. Keep CLI rendering separate from platform detection. Never launch discovered
   tools. Future provider adapters translate data only; never grant them dispatch.
4. Whenever implementation or architecture changes, update relevant documentation
   and ADRs in the same change. Record verification, gaps, blockers and next steps
   in progress. Update README/onboarding for usage or setup, architecture for
   boundaries, security for trust changes and roadmap for sequencing. Record
   significant choices in individual ADRs and maintain the decision index.
   Preserve superseded records and link replacements.
5. Review the diff for unintended files and secrets. Report checks, failures,
   omissions and open decisions. Never claim a local change is merged.
