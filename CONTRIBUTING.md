# Contributing to TermPilot

Start with [onboarding](docs/ONBOARDING.md). Use [progress](docs/PROGRESS.md)
to identify the current handoff and [roadmap](docs/ROADMAP.md) to check scope.
A milestone description is not implementation approval.

## Branches and pull requests

Proposed team workflow (not a claim about GitHub branch protection):

1. Coordinate scope in an issue or draft PR. Name the phase, owner, expected
   behavior and files likely to overlap. Use a separate checkout or worktree
   for each concurrent editing session.
2. Start a short-lived branch from updated main. For example, with a clean
   checkout, run `git fetch origin` then
   `git switch -c docs/onboarding origin/main`. Prefer focused names such as
   feat/context-output or fix/shell-detection. Preserve existing branch work.
3. Keep changes focused. Inspect status and the diff, including newly added
   files. Exclude generated output, secrets and unrelated local changes.
4. Open a PR targeting main. Include purpose, scope, issue/ADR links, behavior
   before and after, security impact, checks with platforms, gaps and follow-up.
   Use synthetic examples. Ask the other developer to review before merging.
5. Resolve feedback and conflicts, rerun affected checks and reconcile progress
   and ADR numbering against main. Record remaining work in the repository,
   not only in chat. Agents need explicit permission to commit or push.

## Code and tests

Use Java 21, Maven and the existing package root. Prefer small concrete classes,
constructor injection and immutable records with defensive copies. Introduce
interfaces at real boundaries. Explain dependency benefits and alternatives.
Keep platform details out of command rendering and vendor types inside adapters.
Follow [security requirements](docs/SECURITY.md); never run model output.

Add unit and integration tests alongside behavior. Run `./mvnw test`
(Windows: `mvnw.cmd test`). With cached dependencies verify `./mvnw test -o`.
For packaging or CLI changes run `./mvnw package` and exercise the affected
JAR commands from the [README](README.md). Include negative cases and security
regressions. Use synthetic inputs, temporary directories and fake responses.
Default tests need no secrets, model, network service or elevation. Keep live
billable checks explicitly opt-in. Distinguish fixtures from native OS runs.

## Documentation is part of the change

Use relative Markdown links and reproducible commands. Keep setup and usage in
README and onboarding, component flow in architecture, trust requirements in
security, sequencing in roadmap and delivery evidence in progress. Update
[agent instructions](AGENTS.md) when development conventions change.

For significant choices add a numbered file in [adr](docs/adr/) and update
the [index](docs/DECISIONS.md). Include status, context, decision, alternatives
considered, rationale and consequences. Mark unresolved choices proposed;
record acceptance only with evidence. Supersede rather than erase history.
Separate verified behavior, partial work, approved direction and future ideas.
