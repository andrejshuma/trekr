# 16: Backfill and correct Garmin Training Sessions

**What to build:** Bring over available Garmin history and let Trekr users correct it without changing their Garmin records.

**Blocked by:** 15 — Connect Garmin and auto-import a new Training Session

**Status:** ready-for-agent

**Assignee:** Andrej Shumanovski

**Sprint:** 4 — Garmin, assistant & mobile

- [ ] Backfill all history the Personal API can reach; show import origin and status. Flag probable overlaps with manual sessions instead of merging or overwriting.
- [ ] Keep the original metric and separate correction. A run imported at 10 km and corrected to 9.8 km is shown as 9.8 km in Trekr reports and survives resync without Garmin write-back.
- [ ] With Petar and Jane, verify field normalization, deduplication and UI correction. Disconnect retains history and corrections unless the user deletes them or integration terms require removal.
