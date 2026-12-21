# Issue tracker: Local Markdown

Specs and tickets for Trekr live under `.scratch/`, not in GitHub Issues.

## Conventions

- Use one directory per feature: `.scratch/<feature-slug>/`.
- Publish the spec at `.scratch/<feature-slug>/spec.md`.
- Publish each ticket as a separate `.scratch/<feature-slug>/issues/<NN>-<slug>.md` file, numbered from `01`.
- When a skill requests a triage status, record it on a `Status:` line near the top. Append discussion under `## Comments`.
- To fetch a ticket, read its file by path or resolve its number within the feature directory.

## Wayfinder

Use `map.md` and one numbered file per child ticket. Record `Type:`, `Status:`, and dependencies as `Blocked by: NN, NN`. Start with the lowest-numbered open ticket whose dependencies are resolved. Claim it with `Status: claimed`; add the result under `## Answer`, set `Status: resolved`, and link the result from the map.
