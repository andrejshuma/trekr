# 06: Decide how scheduled jobs and secrets run

**What to build:** Make background work and provider credentials safe to operate in the Trekr deployment.

**Blocked by:** None (can start immediately)

**Status:** ready-for-agent

**Assignee:** Andrej Stojanovski

**Sprint:** 2 — Design & groundwork

- [ ] Record a scheduler ADR covering run ownership, retry/idempotency, missed runs, timezones, resource/connection limits, and failure visibility.
- [ ] Demonstrate a development job that can be retried without recording duplicate work.
- [ ] Document secret injection, rotation, and redaction for Garmin, AI, and market feeds; show that neither browser assets nor deployment logs expose credentials.
