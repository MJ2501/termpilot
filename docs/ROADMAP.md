# TermPilot roadmap

This is the proposed delivery sequence, not a completion checklist. See
[progress](PROGRESS.md) for actual status. Each phase builds on the previous
one; approval of the design does not start implementation.

| Phase | Build | Demonstrate before advancing |
| --- | --- | --- |
| 1. CLI and environment | Maven Wrapper, Java 21, Picocli, help, version, context and JSON output. Detect platform and bounded tool availability without executing discovered binaries. | Test unknown shells, missing tools, platform fixtures and CLI output without credentials or network. |
| 2. OpenAI suggestions | Configure one adapter, sanitize context and request structured platform-specific commands. | Inspect synthetic outbound payloads; test missing key, refusal, malformed output, rate limits and timeouts. Suggestions never run. |
| 3. Agent and tool calling | Add typed schemas, plan dependencies, correlated tool results and a bounded orchestration loop. | Simulate multi-step plans with fake tools. Reject unknown calls, cycles and excessive turns. No live dispatch. |
| 4. Policy and approval | Resolve immutable specifications, enforce local rules, preview effects and record decisions. | Prove denial, cancellation, stale approvals and changed arguments prevent simulated dispatch. No live execution. |
| 5. Controlled execution | Start with a narrow registered operation; add limits, audit results, history, observation, verification and bounded replanning. | In temporary workspaces test confinement, timeouts, partial failure, audit failure and zero exit with unmet postconditions. |
| 6. Monitoring and alerts | CPU, memory, disk capacity and I/O, processes, services, file changes, events, logs and cron run tracking. | With no model or key, detect threshold breaches, exceptions, failed and missed jobs; test alert deduplication and recovery with a fake clock. |
| 7. Evaluation and datasets | Build a synthetic benchmark first, then opt-in verified example collection and reviewed export. | Compare schema validity, tool choice, verified success, unsafe proposals, latency and cost. Test consent, redaction, deletion and split isolation. |
| 8. Additional cloud providers | Add a second adapter for a concrete need using the same contract. | Compare against the frozen baseline; verify credential isolation and explicit selection. No automatic routing. |
| 9. Local SLMs | Introduce Ollama, learn local inference and benchmark a small coder model such as Qwen2.5-Coder 3B. | Run local tasks without cloud credentials; measure quality, memory use and latency on documented hardware. |
| 10. RAG and optimization | Evaluate local manuals and troubleshooting guides, then prompt/quantization changes and specialized SLM fine-tuning where data supports it. | Compare retrieval and LoRA/QLoRA candidates against untuned baselines on held-out tasks; reject safety regressions. |
| 11. Hybrid and offline | Route eligible requests by capability, privacy, quality, latency and cost. Package required local resources. | Test disconnected operation after installation, unavailable models and zero cloud requests under offline or local-only policy. |

## Across phases

Keep platform assumptions isolated from Phase 1. Test Linux, macOS and Windows as
runners become available; record actual coverage. Maintain usage documentation
and security regression tests with each feature. Evaluate native packaging and
release automation separately when the CLI stabilizes; neither blocks early learning.

## Dependencies and approval gates

- **Phase 1 implemented locally:** see [progress](PROGRESS.md) for checks and gaps.
- **Phase 2 next, not approved:** consume a minimal view of Phase 1 facts.
  Choose the client and model only after approval. See [ADR 003](adr/003-client.md).
- **Phases 3–5 future:** structured proposals precede simulation; demonstrate
  policy against simulated dispatch before introducing any real operation.
- **Phases 6–7 future:** monitoring must work independently of inference.
  Verified examples require verification and separate consent; the synthetic
  benchmark does not require collection.
- **Phases 8–11 future:** compare providers and local models against the
  baseline before optimization or routing. Local inspection must never require cloud access.
