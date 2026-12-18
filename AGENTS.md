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
- Add unit and integration coverage alongside behavior. Once the wrapper exists,
  run `./mvnw test` (Windows: `mvnw.cmd test`). Default tests must work with
  cached dependencies and no API key, model, network service or elevated privileges.
  Use synthetic fixtures, temporary directories and fake provider responses.
  Keep live, billable tests explicitly opt-in.
- Update [architecture](docs/ARCHITECTURE.md), [decisions](docs/DECISIONS.md) and
  progress as appropriate. Distinguish plans from verified behavior. Report actual
  checks, failures and untested platforms.
