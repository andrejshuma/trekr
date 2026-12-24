# 15: Connect Garmin and auto-import a new Training Session

**What to build:** Let users authorize Garmin and see a newly synced Training Session while keeping manual logging available.

**Blocked by:** 06 — Decide how scheduled jobs and secrets run

**Status:** ready-for-agent

**Assignee:** Andrej Shumanovski

**Sprint:** 4 — Garmin, assistant & mobile

- [ ] Use the community `python-garminconnect` SDK: users sign in with their Garmin email/password, Trekr stores a session token per user (never the password). Show connection and sync status in the UI with Jane. Never ask for a personal Garmin API key.
- [ ] Demonstrate automatic new-activity delivery against provider stubs, including retries, token refresh, and one session per account and Garmin activity.
- [ ] Disconnect removes usable credentials and prevents future sync. Andrej Stojanovski verifies scheduled delivery and secret handling in development.
