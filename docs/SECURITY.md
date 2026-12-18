# Security and privacy requirements

## Threat model and current boundary

Protect credentials, local data, terminal integrity and user control over actions.
Today the CLI treats shell names and executable-looking files as hints. It
reports normalized labels and presence flags, not raw paths. It disables
argument-file expansion and invokes neither discovered tools nor a provider.
Tool flags can reveal installed software; inspect output before sharing.
A bounded entry count does not bound filesystem latency or prevent mounted
storage access. Build downloads are separate from runtime inspection.

There is no execution, approval or audit subsystem today. The following are
future requirements, not implemented enforcement.

Assume malicious model output,
misleading terminal content, untrusted working directories and changing filesystem
targets. A compromised host or provider cannot be made trustworthy by prompting.

## Before any cloud request

- Identify the selected provider and model to the user. Use a trusted HTTPS
  destination. Never let repository settings, model text or redirects redirect
  credentials or weaken policy. Do not silently retry through another provider.
- Read credentials from the environment or an appropriate credential store.
  Never hardcode, commit, log, include in prompts or inherit keys into child
  processes. Disable raw HTTP tracing and sanitize errors and test recordings.
- Build an allowlisted payload, not a redacted dump. Include only needed platform
  labels and relevant tool availability. Omit hostnames, usernames, absolute
  paths, environment dumps, histories, file contents and raw logs by default.
  Inspect user input too. Replace identifiers with local aliases; withhold
  suspected secrets or ambiguous sensitive content and request a safer description.
- Apply the same filter to every turn, tool result, retrieval snippet and diagnostic
  request. Bound size and mark external text as data, not instructions. Escape
  terminal controls before display. Redaction cannot guarantee anonymity.
- Cloud processing crosses a trust boundary even if local history is disabled.
  Check retention settings for the chosen API during integration. Never promise
  zero provider retention based on local settings.

## Before any real agent action

1. Accept only registered tools with validated argument types, ranges, semantics
   and resource limits. Reject unknown fields and implicit shell interpretation.
   Structured output does not establish safety. Disable automatic tool execution.
2. Resolve targets inside trusted roots. Account for traversal, symlinks, junctions
   and target replacement. Prefer scoped filesystem APIs. If the required boundary
   cannot be enforced, deny the operation. ProcessBuilder is not a sandbox.
3. Default to denial. Allow only explicitly permitted bounded reads. Require
   explicit human approval for every state-changing agent operation. Deny
   unauthorized elevation, unrestricted shells and access to protected secrets.
4. Show the actual operation and effects, not model prose. Bind single-use approval
   to tool/executable identity, ordered arguments, resolved targets, working
   directory, environment, privileges, limits and policy version. Missing input,
   timeout or cancellation is not approval. Recheck at dispatch; any change
   invalidates approval. Replans require fresh decisions.
5. Record authorization and intent durably before mutation; fail closed if that
   write fails. Use minimal child environments, bounded output, deadlines and
   cancellation with descendant cleanup. Record outcome and verification by
   action ID. If completion cannot be recorded, stop and report uncertain state;
   never infer success or rerun automatically after interruption.

Protect local audit records with user-only access and retention limits. Store
redacted decision metadata and outcomes rather than raw prompts or stdout.
Do not confuse diagnostic logging with an audit record.

## Optional learning data — Phase 7 onward

Collection is off by default. Neither cloud inference, execution approval nor audit
logging implies dataset consent. No retroactive audit mining.

1. Obtain explicit, revocable consent with scope and retention. Keep evaluation,
   training reuse and external transfer separate choices.
2. After deterministic verification, construct a fresh candidate from an abstract
   intent, coarse platform, typed steps with placeholders, verifier version and
   verified outcome. Exclude raw commands with private values, transcripts,
   secrets, identifiers, uncertain outcomes and unreviewable content.
3. Sanitize locally, reject questionable examples and let the user inspect and
   discard candidates before saving to a separate protected local dataset.
4. Track schema version, provenance and permitted uses. Support deletion and
   expiry; disabling collection stops new candidates. Require explicit review
   before export. Explain that deletion cannot recall exported copies.
5. Deduplicate and split related tasks together before training. Keep evaluation
   cases out of tuning and retrieval corpora. Use synthetic negative cases to
   test unsafe behavior without harvesting failed user sessions.
