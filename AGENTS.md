# Trekr agent instructions

- **Branch:** Before editing, create a unique, descriptive work branch from up-to-date `origin/dev`. Reserve `master` for production. Follow the [agent workflow](docs/agents/workflow.md).
- **PR:** Deliver changes through a [pull request](docs/agents/pull-requests.md) targeting `dev`. Never push or merge directly into `dev` or `master`. Merge through GitHub only after at least one other human approves the current changes.
- **Conventions:** Follow [CONTRIBUTING.md](CONTRIBUTING.md) for commits, ticket statuses, and testing expectations.
- **Schema:** Keep JPA mappings and matching SQL migrations in `db-scripts/` in sync.
- **Tickets and specs:** Track them in [local Markdown](docs/agents/issue-tracker.md) under `.scratch/`.
- **Domain terms and decisions:** Read [the glossary](GLOSSARY.md) and any relevant ADRs in `docs/adr/`.

## Project skills

Read and follow each matching skill. In Pi, you can also run `/skill:<name>`.

- **Implement** a change, spec, or ticket → [implement](.agents/skills/implement/SKILL.md).
- **Request review** after delegated work or before PR handoff → [requesting-code-review](.agents/skills/requesting-code-review/SKILL.md).
- **Review** a diff, branch, or PR → [code-review](.agents/skills/code-review/SKILL.md).
- **Test first** or write integration tests → [tdd](.agents/skills/tdd/SKILL.md).
- **Diagnose** a bug or performance regression → [diagnosing-bugs](.agents/skills/diagnosing-bugs/SKILL.md).
- **Model** domain terms or record an ADR → [domain-modeling](.agents/skills/domain-modeling/SKILL.md).
- **Verify a Trekr journey in the browser** → [verify-trekr](.agents/skills/verify-trekr/SKILL.md) for the disposable stack and evidence, and [playwright-cli](.agents/skills/playwright-cli/SKILL.md) for browser commands.
