# TermPilot

> Your terminal. Your system. Your AI.

An AI-powered terminal agent for context-aware command generation, agentic execution, system monitoring, and intelligent troubleshooting, with extensible cloud and local model support.

Development Prompts:

Before Every Session:
Review AGENTS.md, docs/ROADMAP.md, docs/PROGRESS.md, and any relevant architecture documentation. Inspect the current repository state and identify the next incomplete milestone. Explain your implementation approach before making changes.


After Every Session:
Review the changes made during this session. Run relevant tests, update the project progress documentation, update any affected architecture documentation, and create ADRs for significant architectural decisions.

Document unresolved issues, blockers, and recommended next steps so another developer can continue this work without access to our conversation.

Prepare a pull request summary for my review.

## Phase 1: local environment inspection

Use JDK 21. The first build downloads Maven and dependencies; subsequent
tests can run offline with `./mvnw test -o`. On Windows use `mvnw.cmd`.

```sh
./mvnw test
./mvnw package
java -jar target/termpilot.jar --help
java -jar target/termpilot.jar --version
java -jar target/termpilot.jar context
java -jar target/termpilot.jar context --json
```

No API key or model is needed. Configured shell reflects SHELL (ComSpec on
Windows); invoking shell is a best-effort label for the immediate parent.
Unrecognized labels show as unknown. Tool availability checks git, java,
mvn, node, python and python3 without running them. Only absolute directories
among the first 64 PATH entries are considered; backslash UNC paths are skipped.
Windows checks .exe, .cmd, .bat and .com files; Unix checks executable files.
“Not found” means no match in this search, not necessarily uninstalled.
A match does not establish trust or prove the tool works.

## Stack and status

Java 21, Maven Wrapper (Maven 3.9.9), Picocli for commands, Gson for JSON,
JUnit Jupiter for tests and Maven Shade for a single executable JAR.
No separate Maven installation is needed. Linux was verified natively;
Windows and macOS have fixture coverage only. AI requests, command execution
and monitoring are future work. If the wrapper is missing, check the
[delivery status](docs/PROGRESS.md) before troubleshooting Java.

## Working together

Start with [onboarding](docs/ONBOARDING.md), [contributing](CONTRIBUTING.md)
and [agent instructions](AGENTS.md). See [progress](docs/PROGRESS.md) for
evidence, [roadmap](docs/ROADMAP.md) for plans, [architecture](docs/ARCHITECTURE.md)
for data flow, [decisions](docs/DECISIONS.md) for rationale and
[security](docs/SECURITY.md) for trust boundaries.
