# 03: Settle the Garmin integration route

**What to build:** Settle how Trekr talks to Garmin and give implementers a concrete integration contract. Decision 2026-12-24: use the community `python-garminconnect` SDK (free, demo scope) instead of the official API; see the contract for rationale and accepted risks.

**Blocked by:** None (can start immediately)

**Status:** resolved

**Assignee:** Petar Srbinovski

**Sprint:** 1 — Foundation & infrastructure

- [x] Choose the Garmin integration route (official API vs community SDK); record the decision, rationale, and accepted risks.
- [x] Document the sign-in flow, readable data and fields, history/backfill reach, update mechanism, disconnect behavior, and HTTP stub assumptions.
- [x] Record how two separate test accounts will be signed in for live verification. This ticket does not imply any access has been granted.

## Answer

Integration contract recorded in [garmin-onboarding.md](../garmin-onboarding.md): community SDK with per-user Garmin email/password sign-in and server-held tokens, full history backfill, polling updates, logout + token deletion on disconnect, stub and two-account live-verification plans. Spec, behavior doc, and tickets 15/16/25 reworked to match.
