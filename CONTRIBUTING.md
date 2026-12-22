# Contributing

Trekr is a Vite React frontend talking to a Spring Boot REST API over PostgreSQL. This document covers workflow, branch and PR rules, testing expectations, commit style, and ticket conventions. See [`docs/trekr-delivery-plan.pdf`](docs/trekr-delivery-plan.pdf) for the sprint plan, [`docs/phase-2-behavior.md`](docs/phase-2-behavior.md) for product behavior, [`GLOSSARY.md`](GLOSSARY.md) for domain terms, and [`CONTRIBUTING-ajde-reference.md`](CONTRIBUTING-ajde-reference.md) for the Ajde source we adapted. Workflow, ticket, and PR rules follow the same structure as the Ajde `CONTRIBUTING.md`, adapted to Trekr's development workflow and local Markdown tickets.

## Development workflow

1. **Branch first.** From an up-to-date `origin/dev`, create a branch named after the work: `feat/<ticket>-<topic>`, `fix/<topic>`, or `docs/<topic>`.
2. **One task per branch.** Keep the diff focused. Unrelated cleanups go in a separate commit or PR.
3. **Verify.** Run the checks below for the areas you touched.
4. **Open a PR** against `dev` when the change is reviewable. Never push directly to `dev` or `master`.
5. **Get approval and merge.** At least one other human approves; merge through the GitHub PR.

## Branch and PR rules

- [docs/agents/workflow.md](docs/agents/workflow.md) and [docs/agents/pull-requests.md](docs/agents/pull-requests.md) are the source of truth for agent workflow and PR gates.
- `dev` is the base for work branches and the target for work PRs. `master` is reserved for production.
- Branch protection (required review, no bypass) is a repository-admin setting, not enforced by these docs.

## Commits

We use [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/):

```
feat: add discipline auto-reset
fix(finance): guard monthly totals against paged loads
docs: clarify ticket status vocabulary
```

Allowed types: `feat`, `fix`, `docs`, `test`, `refactor`, `chore`, `perf`, `ci`, `build`. Keep the subject short; explain the why in the body when it is not obvious.

## Ticket workflow

- Tickets live as Markdown under `.scratch/` (for example `.scratch/phase-2/issues/`). The Kanban snapshot is generated with `python3 .scratch/phase-2/build_board.py`.
- `Status:` values are `ready-for-agent`, `claimed`, `resolved` (plus draft/triage states from [docs/agents/issue-tracker.md](docs/agents/issue-tracker.md)). The board derives Done from `resolved`.
- The board's drag-and-drop is a browser-only preview; it never writes ticket files. Update the Markdown ticket to change its status.
- Record prerequisites as `Blocked by:`; a ticket with an open prerequisite renders as Blocked.

## Testing

- Backend: `cd backend && ./mvnw test` (JUnit with H2; production uses PostgreSQL). Keep JPA entities and `db-scripts/` migrations in sync.
- Frontend: `cd frontend && npm run build` for type/compile safety; add or update tests where the project has a test runner.
- New behavior needs a test or a documented manual check. Do not mark a ticket done without running the relevant checks.

## Security and data

- Never commit secrets, tokens, Garmin raw payloads, GPS data, or financial IDs. `.env` files stay local.
- Do not delete a live database to make development easier.
- Schema changes: update entities and `db-scripts/` together.

## Environment

Backend: Java 17 target (Temurin 21 in Docker), Spring Boot 4.0.x, PostgreSQL. Dev env via repo-root or `backend/` `.env` (`SPRING_DATASOURCE_*`, `JWT_SECRET`). Frontend: Node 22, Vite 7, React 19; `VITE_API_BASE_URL` defaults to `http://localhost:8080/api`.

## Agent instructions

See [`AGENTS.md`](AGENTS.md) for the short onboarding checklist and links to the agent workflow docs.
