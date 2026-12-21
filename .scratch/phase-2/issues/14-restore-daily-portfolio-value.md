# 14: Restore daily Portfolio Value

**What to build:** Let users find instruments and review daily USD Portfolio Value even when some quotes are unavailable.

**Blocked by:** 05 — Qualify market-data feeds

**Status:** ready-for-agent

**Assignee:** Andrej Shumanovski

**Sprint:** 3 — Finance, Discipline & charts

- [ ] Separate lookup from quote availability; replace browser-held quote credentials and development fallbacks with backend-owned quote and FX ingestion.
- [ ] Support native daily equity closes for US-listed stocks/ETFs and Macedonian listings, daily USD crypto snapshots at a consistent UTC cutoff, and dated USD/MKD conversion.
- [ ] Show native price/currency/date and FX date, mark stale quotes, identify missing prices or rates, and label partial USD totals as subtotals. Verify the UI with Jane and use provider HTTP fixtures without assuming live rights.
