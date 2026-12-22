---
name: implement
description: Implement a requested change, spec, or ticket and verify it before PR handoff.
---

# Implement

1. Identify the acceptance criteria from the request, spec, or ticket. If given a ticket, resolve it and read its spec (if any) using the [local issue tracker](../../../docs/agents/issue-tracker.md), then state its title. Ask if the reference is ambiguous.
2. Follow the [agent workflow](../../../docs/agents/workflow.md), including creating a task branch before editing. Use [TDD](../tdd/SKILL.md) for new or changed behavior at agreed test boundaries where practical.
3. Run focused checks as you work and the applicable repo verification before handoff. Record failures and skipped checks.
4. Follow [requesting-code-review](../requesting-code-review/SKILL.md) to get feedback. For a self-review, use [code-review](../code-review/SKILL.md) to check the diff against both the standards and the acceptance criteria. Resolve blocking findings and recheck.
5. Commit only the task changes and follow the [PR process](../../../docs/agents/pull-requests.md).
