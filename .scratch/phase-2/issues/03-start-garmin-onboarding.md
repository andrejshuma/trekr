# 03: Settle the Garmin integration route

**What to build:** Settle how Trekr talks to Garmin and give implementers a concrete integration contract. Decision 2026-12-24 (Petar, revised same day): use Garmin's free Personal API with per-user API keys (demo scope) — no application approval, no Python sidecar; see the contract for rationale and accepted risks.

**Blocked by:** None (can start immediately)

**Status:** resolved

**Assignee:** Petar Srbinovski

**Sprint:** 1 — Foundation & infrastructure

- [x] Choose the Garmin integration route (official API, community SDK, per-user Personal API keys); record the decision, rationale, and accepted risks.
- [x] Document the sign-in flow, readable data and fields, history/backfill reach, update mechanism, disconnect behavior, and HTTP stub assumptions.
- [x] Record how two separate test accounts will be signed in for live verification. This ticket does not imply any access has been granted.

## Answer

Integration contract recorded in [garmin-onboarding.md](../garmin-onboarding.md): per-user Garmin Personal API keys pasted by the user, stored encrypted per Trekr user, full history backfill, polling updates, key deletion on disconnect, stub and two-account live-verification plans, plus the open curl check that Personal keys authenticate against the Connect endpoints. Spec, behavior doc, and tickets 15/16/25 reworked to match.
