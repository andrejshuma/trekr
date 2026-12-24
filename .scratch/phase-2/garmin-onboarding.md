# Garmin integration contract (community SDK)

Deliverable of [ticket 03](issues/03-start-garmin-onboarding.md). Trekr's Garmin sync uses the **unofficial `python-garminconnect` SDK** ([github.com/cyberjunky/python-garminconnect](https://github.com/cyberjunky/python-garminconnect)), not Garmin's official Connect Developer Program. Decision 2026-12-24 (Petar): this is a demo app and the SDK is free, while official Enterprise access costs money and needs an approval we cannot control.

## 1. Decision, rationale, and accepted risks

**Chosen:** community SDK, per-user Garmin email + password sign-in, server-held session tokens.
**Rejected:** official API (Enterprise tier) — fees, application approval, 1-month history cap on Starter, review uncertainty; Personal API — single-user only, and the spec excludes personal API keys.

Accepted risks, on the record:

- **No Garmin support or stability guarantee.** The SDK drives Garmin's private web-app endpoints; Garmin can change them or add bot checks without notice. Breakage is ours to fix, and the library has already had to rework auth once (0.3.0 dropped `garth`).
- **Account risk.** Automated sign-in and polling could get pilot users' Garmin accounts rate-limited or flagged. Keep polling gentle (see §5).
- **Stack mismatch.** The SDK is Python 3.12+; Trekr's backend is Spring Boot/Java. Ticket 15 must add a small Python sidecar service (or port the few calls) — an implementation decision, not a blocker here.
- **Credentials.** Users hand Trekr their Garmin email/password once; Trekr stores only the session token file, never the password, and must delete it on disconnect. This is a demo-scope trade-off, recorded as such.

## 2. Sign-in flow (what "OAuth-free" means here)

- `Garmin(email, password)` → `login(tokenstore)`: Garmin SSO, MFA supported (`resume_login(client_state, mfa_code)` for the second factor).
- Tokens are cached to `garmin_tokens.json` in the tokenstore (`GARMINTOKENS` env, default `~/.garminconnect`); later logins load tokens and never see the password again.
- Per Trekr user: one tokenstore on the sidecar, keyed by Trekr user id. Token expiry/refresh is handled by the library; a refused refresh means the user must sign in again.
- Never commit tokens, raw payloads, or GPS data (CONTRIBUTING.md).

## 3. Data we can read (enough for tickets 15/16)

- **Activities:** `get_activities(start, limit, activitytype=...)` — newest-first pages with `activityId`, sport/type, start time, distance, duration, calories, HR, etc.; `get_activities_by_date` / date-range queries for backfill; `download`/FIT for full detail.
- **Health extras** (sleep, HRV, stress, Body Battery, weight, nutrition) exist in the SDK but are out of scope; Trekr's spec covers Training Sessions only.
- Field names and units come from the library's typed responses (`garminconnect/typed.py`, `docs/API_ENDPOINTS.md`); treat them as the contract and pin the library version.
- **Dedup key:** `activityId` per Trekr user (spec story 27).

## 4. History and backfill

The SDK reaches the user's **full Connect history** via date-range paging — better than the official Enterprise tier's "1 month +". Backfill walks activities newest→oldest (or by date), importing each once; flag probable overlaps with manual sessions for review, never merge or overwrite (ticket 16).

## 5. Automatic updates

The SDK has **no push/notifications** — updates are polling. Poll `get_activities(start=0, limit=small)` per connected user on a schedule (ticket 06 decides the scheduler), import anything with an unseen `activityId`, and back off on errors/retries (the library ships a retry decorator). Keep the cadence gentle to limit account-flagging risk; data appears only after the user syncs their device to Garmin Connect.

## 6. Disconnect

`logout(tokenstore)` + delete the user's token file: sync stops, future access ends. Retain imported sessions and corrections unless the user deletes them or we decide otherwise (spec story 31). No Garmin write-back at any point (non-goal).

## 7. HTTP stub assumptions (tickets 15/16, spec "Provider HTTP stubs")

Stub at the SDK's HTTP boundary: SSO login (success, MFA, failure), token load/refresh (success, refusal), `get_activities` paging (empty, duplicate `activityId` across pages/restarts, unknown sport), date-range backfill, FIT download. Prove: one session per `activityId` per account; a correction surviving resync; disconnect ending sync while retaining history; two accounts importing independently.

## 8. Live verification with two test accounts

Per spec "Live gates": at least **two separately signed-in Garmin accounts** (two different people, not two logins of one person), each completing the email/password sign-in against the same Trekr backend; record both Garmin user ids; each syncs a real device activity, imported once; disconnect exercised on one account. Stub-based development is not live verification.

## Sources

- `cyberjunky/python-garminconnect`: README, `docs/API_ENDPOINTS.md`, `docs/reference.ipynb`, `garminconnect/client/sso.py` (checked 2026-12-24).
- Garmin official program (rejected alternative): <https://developer.garmin.com/gc-developer-program/overview/>; OAuth 2.0 PKCE spec and Program Agreement PDFs on developerportal.garmin.com.