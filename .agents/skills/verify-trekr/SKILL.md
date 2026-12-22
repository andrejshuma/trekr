---
name: verify-trekr
description: Launch a disposable Trekr web app and verify changes through React’s real browser UI. Use for user journeys, demonstrations, and browser acceptance evidence.
---

# Verify Trekr

The primary surface is the React browser UI. Spring Boot's REST API and PostgreSQL provide read-only cross-checks; they do not replace the user journey. Start with the [feature map](features/README.md).

## Launch

Use a dedicated Linux checkout (WSL is fine), with JDK 21, Node 22/npm, PostgreSQL 16 server and client commands on `PATH` (`initdb`, `pg_ctl`, `psql`), Bash, tmux, iproute2 (`ss`), curl, OpenSSL, and [Playwright CLI](https://github.com/microsoft/playwright-cli) with Chromium installed. Run as a non-root user. This is a standalone local run, not the [Docker Compose quickstart](../../../README.md); it never uses an existing database or browser profile.

From the checkout root:

```bash
(cd backend && ./mvnw -q package -DskipTests)
(cd frontend && npm ci --legacy-peer-deps)
STACK="$PWD/.agents/skills/verify-trekr/stack.sh"
RUN=$(mktemp -d /tmp/trekr-verify.XXXXXXXX)
PROOF=$(mktemp -d /tmp/trekr-proof.XXXXXXXX)
SESSION=$(basename "$RUN")
APP=http://127.0.0.1:5173
git rev-parse HEAD > "$PROOF/revision.txt"
git status --short > "$PROOF/worktree.txt"
"$STACK" launch "$RUN"
```

Stop if a build fails. The npm flag matches the frontend Dockerfile's peer-dependency handling. Launch creates an empty PostgreSQL cluster, loads `db-scripts/ddl.sql` then `db-scripts/dml.sql`, and starts the current build and Vite. Wait for `Trekr ready: run-owned Vite, Spring Boot and seeded PostgreSQL`, not just a listening port. Use browser registration to create a synthetic account; the seed logins are not suitable for this workflow.

All listeners are loopback. Ports 5173, 18080 and 15432 are fixed in this recipe; a second run must use a separate host or network namespace. If occupied, stop here rather than killing or reusing a process. For a failed start, inspect `"$RUN"/*.log` before cleanup.

## Doctor

```bash
"$STACK" doctor "$RUN"
```

Run before driving and whenever the instance looks wrong. This read-only check matches listeners to the run's tmux panes and PostgreSQL cluster, checks the UI and API, and queries the seeded user table. It doesn't prove credentials: use the account journey and check that Control Center finishes loading after sign-in. Don't reset a user's session or substitute a seeded login to make a failed account journey pass.

## Drive

After Doctor succeeds, run the browser CLI **from the private run directory**:

```bash
cd "$RUN"
pw() { playwright-cli -s="$SESSION" "$@"; }
pw open "$APP"
```

Use the exact entry points in the [feature map](features/README.md). Prefer roles and accessible names, then real placeholders, then fresh snapshot refs for fields without accessible names. Re-snapshot after navigation; don't hard-code a ref from someone else's snapshot.

## Evidence

Record the feature ID and entry point, capture the user action and the resulting state (e.g. a form snapshot before filling and a screenshot or snapshot after saving), and prove writes via a fresh browser read and, where useful, a read-only database query. Don't use storage setters, injected tokens, or direct writes to arrange the outcome. For features with external dependencies, report explicitly what was real or mocked at the external boundary.

Save evidence under `$PROOF`, outside `$RUN`. Don't copy browser storage, credentials, raw auth/network traces or real user data. Report the evidence path and any failed or untested variants. Never count a failed or skipped entry point as covered by a different route.

## Cleanup

Run after success **or failure**. Inspect local logs first if needed; preserve only safe evidence.

```bash
(cd "$RUN" && playwright-cli -s="$SESSION" close)
cd /tmp
"$STACK" cleanup "$RUN" && rm -rf -- "$RUN"
ls -l "$PROOF"
```

A missing browser session is fine if it never opened or was already closed. Don't use `close-all`, kill by name, or remove `$PROOF`. The build products and installed dependencies remain in the checkout for normal development.

## Helpers

Executable [`stack.sh`](stack.sh) owns the temporary cluster and tmux server. Its `launch`, `doctor`, and `cleanup` invocations are shown above. To cross-check a write without returning private fields:

```bash
"$STACK" read-db "$RUN" "SELECT count(*) FROM trekr.users WHERE username = 'verify_trekr'"
```
