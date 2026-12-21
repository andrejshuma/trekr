# 17: Open opt-in chat and ask about tracked data

**What to build:** Let an opted-in user land in chat, ask about personal tracking data, and get useful suggestions.

**Blocked by:** 04 — Qualify an assistant provider; 06 — Decide how scheduled jobs and secrets run; 08 — Admit an invited user

**Status:** ready-for-agent

**Assignee:** Petar Srbinovski

**Sprint:** 4 — Garmin, assistant & mobile

- [ ] Offer separate, optional consent at signup and revocation in settings; use the normal dashboard when consent is absent or provider unavailable.
- [ ] With Jane, show contextual read-only answers and suggestions across modules. Conversations are session-only; module screens continue working independently.
- [ ] Use a server-side interchangeable OpenAI-compatible endpoint, maintain account isolation, and send only the request and minimum needed context. Provider-boundary checks cover timeouts, rate limits, and no raw Garmin files, GPS routes, or secrets.
