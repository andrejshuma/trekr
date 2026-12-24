# Garmin integration contract (per-user Personal API keys)

Deliverable of [ticket 03](issues/03-start-garmin-onboarding.md). Trekr's Garmin sync uses **Garmin's free Personal API** with **per-user API keys**: each user creates their own key in Garmin Connect settings and pastes it into Trekr. Decision 2026-12-24 (Petar), revised same day from the community-SDK option: the Personal API needs no application, no approval, and no Python sidecar, and each user accesses only their own data.

## 1. Decision, rationale, and accepted risks

**Chosen:** Garmin Personal API, per-user keys entered by the user, server-held (encrypted) per Trekr user.
**Rejected:** community `python-garminconnect` SDK — Python 3.12+ against a Spring Boot/Java backend, password SSO with MFA and Cloudflare/WAF evasion (`curl_cffi` browser impersonation), heavier and more fragile. Official business API (Enterprise) — paid, application approval, Starter has no history.

Accepted risks, on the record:

- **Terms grey area.** Garmin's FAQ frames the Personal API as individual access to one's own data, "not intended for commercial applications serving multiple end users." A demo where each user brings their own key is defensible (each user reads only their own data) but not clearly sanctioned. Recorded, accepted for demo scope.
- **Endpoint breakage.** The Personal API authenticates against Garmin's private Connect endpoints (the same ones the web app and the community SDK use). Garmin can change or block them without notice; no support channel.
- **Secret handling.** Keys are long-lived bearer secrets. Trekr must store them encrypted per user, never log them, never expose them in API responses, and delete them on disconnect.
- **User setup friction.** Each user must find the Personal API settings page, generate a key, and paste it into Trekr. No way around it at this tier.
- **No push.** Polling only (see §5).

## 2. Key lifecycle

1. **Create:** user signs in to Garmin Connect → settings → Personal API (`connect.garmin.com/app/settings/personalApiToken`) → generates a key → pastes it into Trekr's Connect Garmin screen.
2. **Store:** encrypted at rest per Trekr user (same secret-handling rules as `JWT_SECRET`-adjacent data; ticket 06 decides the mechanism). Never in logs, responses, or the repo.
3. **Use:** the key itself never touches data endpoints. Exchange it for a short-lived JWT: `POST https://personal.connectapi.garmin.com/personalapitoken-service/personal-api/personal-api-key/token` with `Authorization: ApiKey <key>` returns the access token as plain text (24 h, no refresh token); call data endpoints on `personal.connectapi.garmin.com` with `Authorization: Bearer <jwt>`. No OAuth dance, no passwords.
4. **Rotate/expire:** re-exchange the key when the JWT expires or a call answers 401; if the exchange itself fails (revoked key), mark the connection `needs_reauth` and ask the user for a fresh key.
5. **Disconnect:** delete the stored key; sync stops. Retain imported sessions and corrections unless the user deletes them or we decide otherwise (spec story 31). No Garmin write-back at any point (non-goal).

**Verified 2026-12-24** with a real key: token exchange + `GET /activitylist-service/activities/search/activities` returned HTTP 200 with live activities (`activityId`, `activityType`, `distance`, `duration`, `averageHR`, `beginTimestamp`, …). Sending the raw key as a Bearer fails with 401 "Token is not active" — always exchange first.

## 3. Data we can read (enough for tickets 15/16)

- **Activities:** activity list paging (newest first) with `activityId`, sport/type, start time, distance, duration, calories, HR, etc.; date-range queries for backfill; full-detail `.FIT`/`.GPX`/`.TCX` downloads.
- **Health extras** (sleep, HRV, stress, Body Battery, weight) exist on the same endpoints but are out of scope; Trekr's spec covers Training Sessions only.
- Field names/units: treat the live payloads as the contract; pin them in ticket 15's fixtures. The community SDK's `docs/API_ENDPOINTS.md` is a useful map of the same endpoints (checked 2026-12-24).
- **Dedup key:** `activityId` per Trekr user (spec story 27).

## 4. History and backfill

Personal API reaches the user's **full Connect history** via date-range paging — no 1-month cap. Backfill walks activities newest→oldest (or by date), importing each once; flag probable overlaps with manual sessions for review, never merge or overwrite (ticket 16).

## 5. Automatic updates

No push/notifications at this tier — **polling**. Poll the activity list per connected user on a schedule (ticket 06 decides the scheduler), import anything with an unseen `activityId`, and back off on errors. Keep the cadence gentle to limit endpoint-flagging risk; data appears only after the user syncs their device to Garmin Connect.

## 6. HTTP stub assumptions (tickets 15/16, spec "Provider HTTP stubs")

Stub at the HTTP boundary: activity list paging (empty, duplicate `activityId` across pages/restarts, unknown sport), date-range backfill, FIT download, auth failure (401/403 → `needs_reauth`), rate limiting (429 backoff). Prove: one session per `activityId` per account; a correction surviving resync; disconnect ending sync while retaining history; two accounts importing independently.

## 7. Live verification with two test accounts

Per spec "Live gates": at least **two accounts, each with its own Personal API key** (two different people, not two logins of one person); each pastes their key into the same Trekr backend; each syncs a real device activity, imported once; disconnect exercised on one account (key deleted, sync stops). Stub-based development is not live verification.

## Sources

- Garmin Personal API key page: <https://connect.garmin.com/app/settings/personalApiToken>
- Garmin Personal API program page (key → token flow, expiration choice): <https://developer.garmin.com/gc-developer-program/personal/personal-api>
- Community notes on the live Personal API (base URL, 24 h JWT, gotchas; checked 2026-12-24): <https://github.com/hannta/garmin-connect-personal-api-mcp/blob/main/docs/garmin-api-notes.md>
- Garmin Connect Developer Program overview (tiers; rejected alternatives): <https://developer.garmin.com/gc-developer-program/overview/>; Personal FAQ: <https://developer.garmin.com/gc-developer-program/personal/personal-faq/>
- `cyberjunky/python-garminconnect` `docs/API_ENDPOINTS.md` (endpoint map for the same Connect APIs; checked 2026-12-24)