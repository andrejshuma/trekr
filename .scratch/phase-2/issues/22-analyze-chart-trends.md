# 22: Summarize chart correlations with Analyze Trends

**What to build:** Give users a one-click correlation summary in the chart view without opening chat or typing a prompt.

**Blocked by:** 12 — Make chart values match the records; 17 — Open opt-in chat and ask about tracked data

**Status:** ready-for-agent

**Assignee:** Petar Srbinovski

**Sprint:** 4 — Garmin, assistant & mobile

- [ ] With Jane, add the Analyze Trends button and show a plain-language summary for the charts being compared and the selected date range; keep charts usable if consent is absent or the provider is unavailable.
- [ ] Use authorized underlying chart values, aligned time buckets, and consistent units for both chat and the button. Compare weekly recorded income with weekly Training Session counts as a reference case; send only necessary aggregates.
- [ ] Explain the time range, comparable observations and gaps; distinguish known zero from missing data, report too little evidence or no clear relationship, and never claim causation. Verify the button and chat against known and insufficient-data fixtures.
