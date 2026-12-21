# 21: Manage private Assistant Memory

**What to build:** Let users control what the assistant remembers across sessions without persisting chat transcripts.

**Blocked by:** 17 — Open opt-in chat and ask about tracked data

**Status:** ready-for-agent

**Assignee:** Petar Srbinovski

**Sprint:** 4 — Garmin, assistant & mobile

- [ ] Save a private Markdown note only on explicit request or after approval of a suggestion; users can inspect, edit, and delete their own notes.
- [ ] Keep memory outside the repository and separate from action records. Do not store credentials or financial identifiers or expose another user's memory.
- [ ] Revoking AI consent stops model access to memory and tracking context. With Jane, verify management UI, canceled saves, and deletion in a browser journey.
