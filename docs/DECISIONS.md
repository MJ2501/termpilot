# Architecture decisions

**Directed** records a requirement from the revised brief. **Proposed** records
an implementation choice for review. Neither status means implemented. When a
choice changes, record the replacement and why.

## 001 — OpenAI first, local inference later · Directed

Replace the initial Ollama-first sequence. Learning orchestration separately
from model hosting reduces initial setup, at the cost of cloud disclosure,
network dependence and usage charges. Keep local inspection and monitoring
independent. Offline inference is not an early milestone.

## 002 — One provider behind a small contract · Directed

Keep model names and settings configurable. Isolate vendor types rather than
exposing an SDK throughout the application. Defer additional providers until
Phase 8 and routing until Phase 11; extend the contract only for proven needs.

## 003 — LangChain4j as an adapter detail · Proposed

Prefer LangChain4j if it preserves explicit control of tool calls and structured
responses. Otherwise use a direct client. Test one path against the criteria in
[architecture](ARCHITECTURE.md); avoid maintaining parallel implementations.

## 004 — Single Java module · Proposed

Start with Java 21, Maven, Picocli and JUnit 5. Prefer direct wiring to Spring Boot
or separate services. This reduces startup and build complexity but requires
discipline about package dependencies. Defer JLine, OSHI, SQLite and native-image
work until needed.

## 005 — Models propose; local code decides · Directed

Monitoring, validation, approval and execution cannot depend on model judgment.
Prefer typed tools over arbitrary shell dispatch. Simulate calls in Phase 3,
exercise approvals in Phase 4 and permit actual operations only in Phase 5 with
audit and verification. This delays live demos to make safety testable first.

## 006 — Separate inference, audit and learning · Directed

Minimize cloud context from the first request. Never treat operational history
as a training corpus. Opt-in verified examples reduce data volume and bias the
sample toward successes; supplement with synthetic failures and held-out tasks.

## 007 — Measure before specializing · Directed

Establish an evaluation baseline before comparing providers, local models,
retrieval or fine-tuning. A specialized SLM is the goal, not an assumption that
tuning will outperform simpler approaches. Routing never overrides privacy rules.
