# Joining TermPilot

TermPilot aims to help people understand and operate their terminals. Today
it only describes the local environment. The long-term rule is that a model
can suggest an action, but the local application controls what happens.

## First checkout

Install Git and JDK 21. Ensure both java and javac resolve to that JDK.
Use a shell with a supported wrapper downloader (curl or wget on Unix).
The first build requires Maven Central access. No API account, local model,
database, system Maven or elevated privileges are required.

```sh
git clone https://github.com/MJ2501/termpilot.git
cd termpilot
git status -sb
git log -3 --oneline
java -version
javac -version
```

Check [progress](PROGRESS.md) before building. If you only see documents,
you may have the design baseline. Check the shared Phase 1 branch or PR
with your teammate; uncommitted work cannot be fetched. Do not regenerate
the wrapper or start a competing implementation.

## First build

From the repository root containing pom.xml:

```sh
./mvnw test
./mvnw package
java -jar target/termpilot.jar --help
java -jar target/termpilot.jar context
java -jar target/termpilot.jar context --json
./mvnw test -o
```

In Windows PowerShell replace ./mvnw with .\mvnw.cmd. If compilation rejects
release 21, compare the JDK reported by the wrapper's -version option with
JAVA_HOME. If offline resolution fails, populate the cache with an online build
first. The generated target directory is not source.

Expect a human summary and then one JSON object for the same kinds of facts.
Look for boolean tool values, not paths. Unknown shells are valid: an IDE
can be the immediate parent even if a login shell is configured.

## Trace your first request

The [build](../pom.xml) selects dependencies and the executable entry point.
Follow the production package under src/main/java/io/github/mj2501/termpilot:

1. [TermPilot](../src/main/java/io/github/mj2501/termpilot/TermPilot.java)
   constructs Picocli and supplies detection lazily. Compare help with context.
2. [ContextCommand](../src/main/java/io/github/mj2501/termpilot/cli/ContextCommand.java)
   asks for one snapshot, then selects text or JSON.
3. [PlatformDetector](../src/main/java/io/github/mj2501/termpilot/platform/PlatformDetector.java)
   separates live inputs in current() from fixture-friendly detect(). Trace
   the configured shell and parent separately, then follow the PATH loop.
4. [EnvironmentSnapshot](../src/main/java/io/github/mj2501/termpilot/context/EnvironmentSnapshot.java)
   freezes the sorted tool map before returning it to the renderer.

The matching test package under src/test/java contains
[PlatformDetectorTest](../src/test/java/io/github/mj2501/termpilot/PlatformDetectorTest.java)
for synthetic platforms and file probes, and
[CliTest](../src/test/java/io/github/mj2501/termpilot/CliTest.java)
for in-process command parsing and captured output. The JAR checks above
exercise packaging separately.

## Before your first change

Read in order: [usage](../README.md), [progress](PROGRESS.md),
[roadmap](ROADMAP.md), [architecture](ARCHITECTURE.md), [decision index](DECISIONS.md),
[security](SECURITY.md), [contributing](../CONTRIBUTING.md) and
[agent instructions](../AGENTS.md). Confirm the issue scope and branch with
your teammate. Give a fresh coding session the issue, branch and relevant
repository links, not a transcript. Leave the next developer a reproducible
check and an explicit description of what remains.
