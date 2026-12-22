---
name: requesting-code-review
description: Request and triage code review after delegated tasks, after major features, or before PR handoff. Use for early feedback on complex fixes, refactors, and stalled work.
---

# Requesting Code Review

Review early and often. Give reviewers a focused brief and the exact change, not your session history.

## When to review

- Required: after each task in subagent-driven development, after completing a major feature, and before PR handoff.
- When executing a batched plan, review after each batch (typically three tasks) unless a task already requires its own review.
- Useful when stuck, before a refactor to establish a baseline, or after a complex bug fix.

## Request a review

1. Identify the actual baseline and target. For a one-commit change use `git rev-parse HEAD~1` and `git rev-parse HEAD`; for a branch review use the merge base with the intended target branch (for example, `git merge-base origin/master HEAD`). If the target includes uncommitted work, say so and include staged, unstaged, and relevant untracked changes.
2. Read [code-reviewer.md](code-reviewer.md) and fill in the brief. Supply the exact diff inline or as a readable artifact: Pi's built-in `reviewer` cannot run Git to retrieve a committed range. Disclose omissions; split large diffs rather than silently truncating them.
3. When delegation is authorized and available, send the brief to a read-only reviewer in a fresh context. Otherwise, self-review using the same template and the [code review skill](../code-review/SKILL.md); label it as a self-review.
4. Request human review through the [PR process](../../../docs/agents/pull-requests.md). Agent review and self-review do not count as approval.

## Act on feedback

Verify each finding against the code and requirements. If the built-in reviewer uses its own priority labels, classify its findings by impact using the template's four levels, not by mechanically translating its labels.

- **Critical:** Stop and fix immediately; do not proceed or merge.
- **Important:** Fix before proceeding or merging.
- **Mild:** Fix if practical; otherwise record a follow-up.
- **Minor:** Optional polish; defer or skip.

Disagree with evidence, not intuition. If a finding is unclear, ask the reviewer to clarify. Recheck blocking fixes before proceeding; if any remain, report the review as blocked.
