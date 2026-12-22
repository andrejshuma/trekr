# Trekr agent instructions

- **Branch:** Before editing, create a unique, descriptive branch for your agent and task. Follow the [agent workflow](docs/agents/workflow.md).
- **PR:** Deliver changes through a [pull request](docs/agents/pull-requests.md) to the repository's default branch. Never push or merge directly into it. Merge through GitHub only after at least one other human approves the current changes.
- **Conventions:** Follow [CONTRIBUTING.md](CONTRIBUTING.md) for commits, ticket statuses, and testing expectations.
- **Verify a user-facing change in the browser:** Use [verify-trekr](.pi/skills/verify-trekr/SKILL.md) to launch a disposable stack, drive the relevant journey, and capture evidence.
- **Schema:** Keep JPA mappings and matching SQL migrations in `db-scripts/` in sync.
- **Tickets and specs:** Track them as Markdown under `.scratch/`; follow `docs/agents/issue-tracker.md` when present.
- **Domain terms and decisions:** Read `GLOSSARY.md` and relevant `docs/adr/` entries when present.
