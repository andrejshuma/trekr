# Assistant provider qualification (ticket 04)

**Recorded:** 2026-12-25 · **Endpoint qualified:** NVIDIA Build (OpenAI-compatible chat completions)
**Status:** workable development candidate — **not approved for pilot data.**

This note records the evaluation, limits, and configuration path for the assistant provider.
All evidence below was gathered against public NVIDIA pages and a public model-availability
probe dated 2026-12-24; no real Trekr user data was sent to any provider.

## Recommended development endpoint and model

- **Endpoint:** `https://integrate.api.nvidia.com/v1` — OpenAI-compatible REST
  (`POST /chat/completions`, `GET /models`), Bearer `nvapi-…` key.
- **Model:** `nvidia/nemotron-3.5-lightning-30b-a3b`.
  Why this one (model page, build.nvidia.com, checked 2026-12-24):
  - Function Calling: supported; Structured Output: supported — required by spec story 82
    ("defined action surface", tool calls) and the provider-stub test matrix in spec.md.
  - Reasoning supported, 1M-token context window, positioned by NVIDIA for agentic workflows.
  - 30B A3B MoE: small enough for the free tier's rate limits and latency budget.
- **Alternatives** (same endpoint, swap via config): `z-ai/glm-5.3-flash`,
  `moonshotai/kimi-k3.1-pro`, `nvidia/nemotron-3-nano-omni-30b-a3b-reasoning`,
  `nvidia/nemotron-3.5-bolt-e4b`. Some "free" models are flagged unavailable at probe
  time (`thinkingmachines/inkling-2-mini`, `inkling-2-small`) — re-probe before swapping.
- **Not offered in ~14 countries** (incl. RU, PK, BD, IR, KZ, UZ, KG + 6 more) — pilot
  deployment geography matters if we switch providers later.

## Cost and usage limits (free tier)

- Published ceiling: **40 requests/min, 10,000 requests/day per account** (nvidia.com Build
  pricing, checked 2026-12-25). Per-model limits vary and throttling can occur.
- 1,000 inference credits on signup; up to 5,000 available on request (community reports,
  treat as unofficial).
- Known operational quirks: some newly issued keys return 404 on chat; an issued key does
  not guarantee working inference — verify with a real call before wiring anything up.

## Retention and permitted use — the decisive distinction

- NVIDIA Build records trial input and output "to provide you with this trial experience and
  to improve NVIDIA products and services, including AI models" (model page disclaimer).
- Therefore this endpoint is a **development candidate only**: synthetic fixtures and
  throwaway data are fine; **real Trekr pilot user data must not be sent** to it.
- A provider is approved for pilot data only when its terms explicitly exclude training on
  customer data and the live-integration gate (spec.md "verify-live-integration-gates",
  ticket 25) confirms the terms. Until then, consent-gated pilot traffic has no provider.

## Prompt/context minimization

Per spec stories 47/84: send only the data the current request needs — scoped retrieval
results and the action surface (tool specs), never the whole record store or the schema.
The tool-call definitions in `ToolSpec` are the complete action vocabulary; open-ended
database/HTTP access is out of scope by design.

## Tool-call behavior and error qualification

Qualified in code, without real provider calls (CI-safe stub boundary):

- `backend/src/main/java/com/trekr/backend/service/AssistantClient.java` — OpenAI-compatible
  chat-completions client; provider base URL/key/model come from server config only.
- `backend/src/test/java/com/trekr/backend/AssistantProviderTests.java` (7 tests, JDK
  `com.sun.net.httpserver` stub):
  - **Contextual response** with a synthetic tracking fixture
    (`backend/src/test/resources/fixtures/synthetic-tracking-week.json`) — fixture content,
    model, and `Authorization: Bearer` header all verified on the wire.
  - **Structured tool request** parsed: id, name, and JSON arguments (`log_expense` example);
    object-shaped `arguments` (a JSON object instead of a string) are accepted as-is;
    `tools` array only sent when defined.
  - **Invalid requests:** malformed tool-call arguments JSON → `AssistantInvalidResponseException`;
    tool call without `function.name` → rejected; unreadable 2xx body → rejected;
    response without `choices[0].message` → rejected.
  - **Provider errors:** HTTP 429 → `AssistantProviderException(429)` (rate-limit surface for
    spec's "timeout and rate limits" matrix); HTTP 500 → `AssistantProviderException(500)`.
  - **Timeouts:** 10 s connect / 60 s read; a hung provider surfaces as
    `ResourceAccessException` (qualified by `hungProviderTimesOut` against a delayed stub).
- Live provider behavior (auth failures, real rate limiting, model availability) is
  deliberately **not** tested in CI; ticket 25 (verify live integration gates) owns that,
  and the real-provider check must happen before launch per spec.md.

## Changing providers via server configuration (spec story 53)

`backend/src/main/resources/application.properties`:

```properties
assistant.base-url=${ASSISTANT_BASE_URL:https://integrate.api.nvidia.com/v1}
assistant.api-key=${ASSISTANT_API_KEY:}
assistant.model=${ASSISTANT_MODEL:nvidia/nemotron-3.5-lightning-30b-a3b}
```

Switching providers = set the three environment variables to any OpenAI-compatible
endpoint/key/model; no code change. Bound to `AssistantProperties`
(`backend/src/main/java/com/trekr/backend/config/AssistantProperties.java`).

## Sources

- build.nvidia.com model page for `nvidia/nemotron-3.5-lightning-30b-a3b` (capabilities,
  context window, trial-data recording notice) — checked 2026-12-24.
- NVIDIA Build free-tier pricing/limits (40 req/min, 10,000 req/day) — checked 2026-12-25.
- Free-model availability probe: mvalentsev.github.io/awesome-free-ai-coding/providers/nvidia-nim — 2026-12-24.
- Spec anchors: `.scratch/phase-2/spec.md` stories 47, 53, 82, 84; provider-stub test matrix.
