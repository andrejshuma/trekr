# Agent workflow

1. **Scope the task.** Read its acceptance criteria and blockers. Check `git status --short --branch` and identify the repository's default branch. Trekr currently uses `master`; use the actual default if it changes.
2. **Create your branch before editing.** Start from the up-to-date default branch. Use `feat/<feature>`, `fix/<bug>`, `docs/<topic>`, or `chore/<task>`. If the name is taken, add the ticket number or an agent identifier. Every writing agent gets its own branch; use a separate worktree for concurrent agents. If existing changes are unrelated, leave them untouched and work in a clean worktree.
3. **Implement and verify.** Review the diff against the task, run the relevant checks, and record what passed, failed, or wasn't run. For backend changes, run the [backend verification](#backend-verification). For frontend changes, run `npm run lint` and `npm run build` in `frontend/`.
4. **Hand off.** Follow the [pull request process](pull-requests.md). Report the PR URL and validation results, or state what blocked opening it.

## Backend verification

Run `cd backend && ./mvnw test` as a non-root user with JDK 21. Linux x86-64 (including WSL) matches CI. Maven starts a disposable PostgreSQL 16 server on loopback, applies `db-scripts/ddl.sql` there, and checks an authenticated Finance income write and read through the REST endpoints. No Docker, `.env`, seed data, or existing database is needed. The same command in CI must pass before images are published.
