# TermPilot architecture

## Implemented: local CLI (Phase 1)

See [progress](PROGRESS.md) for checks and [ADRs](DECISIONS.md) for decisions.

1. TermPilot.main wires PlatformDetector.current as a lazy supplier, registers
   ContextCommand with Picocli and returns its exit code to the OS. Argument-file
   expansion is disabled. Invalid arguments produce a generic diagnostic (exit 2).
2. Help and version bypass detection. For context, ContextCommand requests one
   snapshot. PlatformDetector reads JVM OS and architecture properties, the
   immediate parent command when available, SHELL or ComSpec, and PATH.
3. Detection maps recognized names to labels and checks a fixed list of tools
   using file metadata. See [lookup limits](../README.md). No process is started.
4. EnvironmentSnapshot defensively copies tool flags into an unmodifiable sorted
   map. ContextCommand writes text or Gson JSON to the configured output writer.
   JSON fields are os, architecture, configuredShell, invokingShell and tools
   (a name-to-boolean object). No raw paths are included.

## Package boundaries

Only the first row exists. Other rows describe future responsibilities.

Phase 1 uses one standalone Java 21 Maven module, Picocli at the edge, no Spring Boot.
Under `io.github.mj2501.termpilot`, introduce packages only when needed:

| Packages | Owner and boundary |
| --- | --- |
| `cli`, `context`, `platform` | Parse and render; discover OS, architecture, shell and selected tools locally. Distinguish configured shell from invoking shell; report unknown rather than guess. |
| `config`, `prompt` | Validate trusted settings; construct a minimal outbound view, never serialize the local snapshot wholesale. |
| `model`, `model.openai` | TermPilot's inference contract and its first adapter. Only the adapter translates provider and framework types. |
| `agent`, `plan`, `tool` | Own turn state, step dependencies and registered operation schemas. A tool description is not a callable executor. |
| `policy`, `approval`, `audit` | Decide locally, capture authorization for a specific action, record decisions and outcomes. |
| `execution`, `observation`, `verification` | Perform authorized operations, bound evidence and test postconditions independently. |
| `persistence` | Store local history and audit events; evaluate SQLite when durable storage is needed. |
| `monitoring`, `notification` | Collect events and deliver rule-based alerts without an inference dependency. |
| `evaluation` | Score frozen examples and manage separately consented exports. |

## Planned: first provider (Phase 2)

Start with one small model interface. Phase 2 needs a bounded prompt, a response
schema and a structured suggestion or explicit failure. Include command text,
target shell, explanation and assumptions. Phase 3 adds tool descriptions, call
IDs, proposed arguments and correlated results. Do not design a universal SDK.
The orchestrator owns history, retries and stopping; the adapter owns transport,
authentication and response translation. No adapter receives an executor.

Use configurable provider ID, model name, timeout and output budget. Initially
only OpenAI is valid. Resolve the key at request time from `OPENAI_API_KEY` or a
credential store. Local commands must not initialize a client or require a key.
Reject unsupported settings and incompatible models explicitly; never silently
downgrade schema enforcement or switch providers.

Evaluate LangChain4j inside the OpenAI adapter against schema support, access to
unexecuted calls, refusal handling and cancellation. Use a direct OpenAI client
instead if those controls are obscured. Choose one integration, not two.
See the [OpenAI quickstart](https://developers.openai.com/api/docs/quickstart),
[structured outputs](https://developers.openai.com/api/docs/guides/structured-outputs)
and [function calling](https://developers.openai.com/api/docs/guides/function-calling).

## Planned: suggestion and agent lifecycle (Phases 2–5)

1. **Understand and inspect.** Collect the user's goal and relevant local facts.
   For “list the largest files here,” the cloud may need Linux, Bash and available
   tool names, not the absolute working directory or file listing. Use a logical
   target such as WORKSPACE and resolve it only locally.
2. **Plan.** A suggestion is display-only text. An agent plan instead names typed
   operations, e.g. list-largest-files with a bounded count and logical root.
   Never feed suggestion text to a shell. Reject refusals, incomplete responses,
   unknown operations, invalid arguments and cyclic dependencies before dispatch.
3. **Validate and approve.** Resolve each step just in time, including dependencies.
   Apply [local policy](SECURITY.md) to the concrete operation. Denial stops the
   step; approval cannot override a prohibition.
4. **Execute and observe.** Run only the authorized specification. Record bounded
   results, including cancellation, timeout, truncation and partial effects.
5. **Verify and complete or replan.** Check actual postconditions, not just exit
   status. Report inconclusive outcomes distinctly. Never blindly replay a mutation.
   A new plan goes through validation and authorization again.

Rebuild each cloud request from the goal, relevant sanitized facts, current step
and necessary result summaries. Treat summaries as untrusted too. Bound turns,
steps, retries, tokens and elapsed time. Stop on cancellation, exhausted budget
or unresolved ambiguity. A provider outage must not disable local inspection or
monitoring. Before Phase 5, use simulated results only for agent tool calls.

## Future: independent paths (Phases 6–11)

Monitoring collectors feed deterministic rules, local events and notifications.
Optional diagnosis receives sanitized evidence after detection; it cannot suppress
alerts or initiate repairs. A cron wrapper observes an explicitly configured job,
not arbitrary model text.

Evaluation is not a consumer of unrestricted audit logs. Use the separate
[consent flow](SECURITY.md). Add other adapters only after a repeatable baseline.
Later routing must filter by privacy and offline restrictions before comparing
capability, quality, latency and cost. Offline mode forbids cloud fallback,
including retrieval and diagnostics; report unavailable capabilities explicitly.
