# 04: Qualify an assistant provider

**What to build:** Evaluate an OpenAI-compatible development candidate without using real Trekr user data.

**Blocked by:** None (can start immediately)

**Status:** resolved

**Assignee:** Petar Srbinovski

**Sprint:** 1 — Foundation & infrastructure

- [x] Use synthetic tracking fixtures to show a contextual response and structured tool requests, including invalid requests and provider errors.
- [x] Record cost and usage limits, prompt/context minimization, retention, permitted use, and tool-call behavior. Distinguish a workable development endpoint from a provider approved for pilot data.
- [x] Record the recommended development endpoint/model and a path to change providers through server configuration.

## Answer

Qualified NVIDIA Build (`https://integrate.api.nvidia.com/v1`, model
`nvidia/nemotron-3.5-lightning-30b-a3b`) as a workable **development-only** candidate;
its trial terms record input/output for NVIDIA product improvement, so it is **not**
approved for real pilot data (see `.scratch/phase-2/assistant-provider.md` for the full
record: limits, retention, minimization, tool-call behavior, sources).

Contextual responses, structured tool requests, invalid requests, and provider errors
(429/500) are qualified by `AssistantProviderTests` (7 tests) against a synthetic
tracking fixture through a stub HTTP boundary — no real provider calls in CI. Provider
switching is server-config only: `ASSISTANT_BASE_URL` / `ASSISTANT_API_KEY` /
`ASSISTANT_MODEL` (spec story 53). Backend verification: `./mvnw test` → 8/8 pass.
