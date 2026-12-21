# 10: Record a foreign-currency Expense

**What to build:** Let users log a foreign-currency Expense while keeping its original amount and a stable value in MKD.

**Blocked by:** 05 — Qualify market-data feeds; 09 — Log and correct MKD Expenses

**Status:** ready-for-agent

**Assignee:** Andrej Shumanovski

**Sprint:** 3 — Finance, Discipline & charts

- [ ] Keep original amount and currency; record the latest official FX rate available on or before the Expense date and its effective date.
- [ ] If no official rate is available, require a user-entered rate and visibly identify it as manual. An existing €50 Expense does not change value when later FX rates arrive.
- [ ] Verify decimal precision, own-account validation, provider boundary errors, and the Finance entry and history UI with Jane.
