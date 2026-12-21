# 13: Close each Discipline Day automatically

**What to build:** Close each user's Discipline Day at local midnight without touching custom boards or corrupting a newer day.

**Blocked by:** 06 — Decide how scheduled jobs and secrets run

**Status:** ready-for-agent

**Assignee:** Andrej Stojanovski

**Sprint:** 3 — Finance, Discipline & charts

- [ ] Use the saved IANA timezone (default Europe/Skopje). Close once, store the dated score, and reset only recurring Discipline tasks; show the new day and prior results in the existing workflow.
- [ ] Recover missed closes from dated state only. A next-morning completion never counts toward yesterday, and unavailable state is not scored as zero.
- [ ] With Andrej Shumanovski, verify daylight-saving and retry/restart cases in PostgreSQL and demonstrate the scheduled close in development.
