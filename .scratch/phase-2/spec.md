# Trekr Phase 2: invite-only tracking pilot

Status: ready-for-agent

## Problem Statement

Trekr users can already track income, workouts, weight and nutrition, discipline tasks, and investments, but they cannot manage actual spending against category budgets, automatically import Garmin workouts, or rely on Discipline to close the day without manual work. Some charts and period totals do not reliably reflect the records behind them, and Investing cannot reliably supply current valuations. Phone users cannot comfortably complete every workflow. Users also want to ask Trekr a question or tell it what to change instead of navigating several screens.

## Solution

Deliver an invite-only private pilot that starts on a fresh database. Give users accurate, phone-friendly tracking and make a personalized assistant the default signed-in home for users who enable AI. The assistant can answer questions, suggest next steps, and perform ordinary tracking actions across Trekr. Direct module screens remain available independently of AI. Launch requires the complete agreed scope, including Garmin auto-sync; development previews do not count as the pilot.

## User Stories

1. As an invited participant, I want to accept an invitation and create my own account, so that I can join without opening signup to the public.
2. As an invited participant, I want to opt in to AI separately during signup, so that I can use Trekr even if I decline AI processing.
3. As a pilot participant, I want to change my AI consent later, so that I can control whether my data is supplied to the assistant.
4. As a pilot participant, I want my records to be private to my account, so that other participants cannot see or change them through the UI, API, or assistant.
5. As a finance user, I want to create, rename, and archive Spending Categories, so that they reflect how I organize my finances.
6. As a finance user, I want to log an Expense against a Spending Category, so that I can see where my money went.
7. As a finance user, I want to review and correct Expense history, so that recording errors do not distort reports.
8. As a finance user, I want to set a Category Limit for a specific month, so that my spending plan can change over time.
9. As a finance user, I want active limits copied into a new month, so that I do not need to recreate my budget every month.
10. As a finance user, I want edits to one month's limits to leave earlier months unchanged, so that historical comparisons remain meaningful.
11. As a finance user, I want to see actuals against each Category Limit and the sum of my limits separately from income allocations, so that I can distinguish spending from my income plan.
12. As a finance user, I want to archive a Spending Category without losing its Expenses or old limits, so that removing it from future use does not rewrite history.
13. As a finance user, I want to retain an Expense's original amount and currency, so that I can compare Trekr with my receipt.
14. As a finance user, I want a foreign Expense converted to MKD at the applicable historical rate, so that later exchange-rate moves do not change my past spending.
15. As a finance user, I want to enter a rate manually when no official rate is available, so that I can still log the purchase and see which conversion was manual.
16. As a finance user, I want period totals to include Expenses beyond the visible history page, so that pagination does not understate spending.
17. As a finance user, I want category breakdowns and spending trends, so that I can see how spending changes over time.
18. As a discipline user, I want my Discipline Day tied to my saved timezone, so that travel or server location does not silently move my cutoff.
19. As a discipline user, I want recurring tasks reset when my Discipline Day closes, so that I do not need to run a manual reset.
20. As a custom-board user, I want my board tasks unaffected by Discipline Day close, so that ongoing work keeps its status.
21. As a discipline user, I want one score per closed day, so that retries do not duplicate results or reset a newer day.
22. As a discipline user, I want missed closes recovered from dated state when available, so that downtime does not incorrectly count a morning completion toward yesterday.
23. As a discipline user, I want unavailable historical state distinguished from a zero score, so that Trekr does not invent results.
24. As a training user, I want to connect Garmin by pasting my own Garmin Personal API key, so that Trekr reads only my data without my password and I never share a key.
25. As a training user, I want Trekr to import all activity history available through the authorized API, so that I do not have to re-enter old workouts.
26. As a training user, I want new activities to sync automatically and their status to be visible, so that I can distinguish a pending sync from an imported workout.
27. As a training user, I want repeated Garmin deliveries to leave one Training Session per activity, so that totals do not count the same workout twice.
28. As a training user, I want likely overlaps with manual Training Sessions flagged for my review, so that Trekr does not silently overwrite or merge my history.
29. As a training user, I want to correct an imported metric in Trekr without editing Garmin, so that my reports reflect my correction and preserve the original.
30. As a training user, I want corrections to survive resync, so that the same Garmin activity cannot undo my edits.
31. As a training user, I want to disconnect Garmin and stop syncing, so that future access ends without losing the history and corrections I am allowed to retain.
32. As a training user, I want to keep logging Training Sessions manually, so that I can track workouts Garmin did not record.
33. As an Investing user, I want to find US-listed stocks and ETFs, Macedonian listings, and supported crypto without depending on quote availability, so that a quote outage does not break instrument lookup.
34. As an Investing user, I want daily equity closes and daily USD crypto snapshots, so that holdings have clearly dated valuations.
35. As an Investing user, I want to see native prices and the dated USD/MKD rate alongside my USD Portfolio Value, so that I can understand how MKD holdings were converted.
36. As an Investing user, I want stale prices labeled and missing prices or conversions called out, so that I do not mistake a subtotal for a complete Portfolio Value.
37. As a tracker user, I want chart periods, totals, precision, and axes to agree with the underlying records, so that visual trends are trustworthy.
38. As a tracker user, I want empty counts shown as zero and unobserved measurements shown as gaps, so that a month with no workouts looks different from a missing weight measurement.
39. As a tracker user, I want undefined growth rates left undefined, so that a zero baseline does not produce a misleading percentage.
40. As an AI-enabled user, I want to land in chat after signing in, so that I can ask a question or make a change without looking for its screen.
41. As an AI-enabled user, I want personalized answers and suggestions across my tracking modules, so that I can get useful next steps based on my own records.
42. As an AI-enabled user, I want chat to carry out ordinary actions across Finance, Training, Weight and Nutrition, Investing, Discipline, and custom boards, so that I can use the same entry point for my core workflows.
43. As an AI-enabled user, I want a clear, reversible request carried out with a report of what changed, so that routine edits do not require extra clicks.
44. As an AI-enabled user, I want chat to clarify ambiguous requests, so that it does not guess which record, date, or amount I meant.
45. As an AI-enabled user, I want to confirm deletions, bulk edits, and irreversible changes before they run, so that a mistaken interpretation does not damage my history.
46. As an AI-enabled user, I want assistant changes reflected in the normal tracking screens, so that I can verify the result without keeping the conversation.
47. As a privacy-conscious user, I want only the information needed for my request passed to the model, so that unrelated data, secrets, raw Garmin files, and GPS routes are not exposed.
48. As an AI-enabled user, I want conversations to stay session-only, so that a transcript is not kept just because I used chat.
49. As an AI-enabled user, I want the assistant to remember something only when I ask or approve a suggestion, so that durable personalization is intentional.
50. As an AI-enabled user, I want to inspect, edit, or delete my private Assistant Memory, so that saved notes remain under my control.
51. As a user without AI access, I want the dashboard and module screens to work when I decline AI, withdraw consent, or the provider is unavailable, so that my tracking is not blocked.
52. As a phone user, I want to navigate and complete all core workflows on the responsive website, so that I can track and review my progress without a desktop.
53. As a pilot operator, I want to switch OpenAI-compatible model providers through server configuration, so that Trekr does not depend on a single vendor.
54. As a pilot operator, I want provider credentials kept server-side and provider terms verified, so that real user data is not sent to unapproved services.
55. As a pilot operator, I want reproducible builds, supported runtimes, and CI checks, so that the complete pilot can be deployed and rolled back with confidence.
56. As an AI-enabled user, I want the assistant to explain what my charts show using the underlying records, so that I can understand trends, unusual periods, and gaps.
57. As an AI-enabled user, I want to compare trends across modules, such as whether I tend to earn more in weeks when I work out more often, so that I can spot patterns without mistaking correlation for causation.
58. As an AI-enabled user, I want an **Analyze Trends** button where I view my charts, so that I can get a summary of how the charts relate without composing a chat prompt.

## Implementation Decisions

- **Release and platform:** Keep the React/Vite frontend, Spring Boot REST backend, and PostgreSQL database. Start the pilot on a fresh schema; do not delete an existing environment. Move to a supported Spring Boot release, align the Java compile/build/runtime versions, verify Vite and Node support and compatibility, patch PostgreSQL 16, review dependencies and CI actions, and gate delivery on tests. Legacy seed credentials and fallback secrets do not belong in the pilot.
- **Finance:** Model per-user Spending Categories, Expenses, and monthly Category Limits. Keep limits independent of existing income allocations. Copy only active categories' limits from the prior month, once per new month, without overwriting edits. Archived categories are excluded from new Expense entry and future budget setup while remaining in historical reports. Preserve original monetary values and dated conversions in decimal precision. Use the latest official rate on or before the Expense date; when unavailable, require and label a user-entered rate. Finance reporting is in MKD.
- **Discipline:** Save an IANA timezone per user, defaulting to `Europe/Skopje`. Use dated task state and an authoritative, idempotent server-side close. A closed date's score, today's task state, and custom board state are distinct. Scheduler retries and catch-up must not consume the wrong day's data. The existing manual computation is not evidence that server scheduling or historical recovery works.
- **Training:** Use Garmin's free Personal API with per-user API keys: each user pastes their own key, Trekr stores it encrypted per user, backfills all accessible history, and polls for updates (demo-scope decision; risks recorded in the [Garmin contract](garmin-onboarding.md)). Deduplicate repeated Garmin activity identities per account and surface probable manual overlap for review. Preserve original imported metrics and separate Trekr corrections; use corrected values in Trekr reports. Disconnect revokes or removes usable credentials and stops sync; retain imported sessions and their corrections unless separately deleted or the provider requires removal.
- **Market data:** Separate instrument identity and lookup from quote availability. Replace browser-dependent Yahoo/Twelve Data paths with backend-owned ingestion, keeping feed credentials out of the client. Qualify free APIs or public datasets for coverage and permitted pilot use; verify terms for automated retrieval and display. Preserve currency, quote time, source, and freshness. Use daily equity closes and a consistent UTC cutoff for daily crypto. Display dated USD/MKD FX and label stale, missing, and partial valuation states. Never silently substitute development prices or assume currency parity.
- **Reporting:** Make user-visible reports cover the full selected period, independently of paging. Keep period definitions, units, axes, and display rounding consistent with the underlying measures. Reconcile applicable figures with PostgreSQL reports; render empty counts as zero, missing observations as gaps, and undefined percentage changes as unavailable.
- **Assistant:** Route chat, scoped retrieval, and action requests through the backend. Configure an OpenAI-compatible endpoint and model; free NVIDIA Build is a development candidate rather than a hard dependency. The assistant must use authorized, validated Trekr operations for the signed-in user. Use a defined action surface rather than open-ended database/HTTP access. Tie confirmations to the actual requested change and test that ambiguous, unconfirmed, or retried requests do not apply unintended changes. Record applied actions separately from session transcripts; report actual operation results to the user.
- **Chart analysis:** Offer an **Analyze Trends** button in the chart view. On demand, show a plain-language correlation summary for the charts being compared and their selected date range. If AI consent is missing or the assistant is unavailable, keep the charts usable and explain why analysis is unavailable. Chat and the button use the same analysis rules. Use the charts' underlying values, not an image or a model's guess. Compute cross-module comparisons from authorized user records using aligned time buckets and consistent units. For example, compare weekly recorded income with weekly Training Session count. Explain the time range, measures, how many periods were comparable, and missing data; say when there is too little evidence or no clear relationship. Describe associations without claiming causation. Send only the aggregates needed to explain the result.
- **AI consent and memory:** Keep consent optional, explicit, and revocable. Send only the request and necessary data to the model; do not expose secrets, raw Garmin files, or GPS routes. Keep private, editable Markdown memory per user outside the repository. Save only on explicit request or confirmed suggestion, and do not store credentials or financial identifiers. Revocation stops model access to memory and tracking context. Security settings, consent, provider credentials, and external account connections stay in dedicated screens.
- **Mobile:** Build on the existing responsive web layout, adding accessible navigation and adapting charts, forms, tables, custom boards, Garmin, and chat for core phone workflows. Dashboard and module screens remain available without AI.

## Testing Decisions

- Test observable results at the highest useful seam, not private methods, internal call order, or incidental widget structure. Prefer browser journeys for cross-module and phone behavior; use authenticated REST tests backed by PostgreSQL for permission, time, persistence, and reporting rules. Stub providers only at the external HTTP boundary in routine CI; run separate real-provider checks before launch.
- **Browser journeys:** Invitation and signup, consent and fallback, Expense logging and budgeting, Discipline and board independence, Training and Garmin status/corrections, Investing freshness and partial values, charts, and chat queries, actions, confirmations, and memory. Exercise every module on a phone viewport, including touch/keyboard navigation, loading, and error recovery. Verify real devices before launch.
- **REST and PostgreSQL:** Verify user isolation, rate/precision and pagination rules, archived category behavior, and historic limits. Example: February's 9,000 MKD limit does not change January's 6,000 of 8,000; a €50 Expense uses its recorded conversion. Verify midnight and DST boundaries, missed and repeated Discipline closes, chart parity with report fixtures, and fresh schema deployment.
- **Provider HTTP stubs:** Cover Garmin key lifecycle (paste, invalid, expiry), backfill and duplicate activities, manual overlap, disconnect, and corrections that survive resync. Cover partial, stale, and absent quotes or FX. Cover valid and invalid assistant tool calls, authorization, risky-action confirmation, retry safety, timeouts and rate limits, minimum model context, and withdrawn consent. Confirm a 10 km imported workout can show 9.8 km in Trekr without changing the source. Confirm an ambiguous edit or unconfirmed bulk deletion does not mutate records.
- **Cross-module analysis:** In a browser journey, press **Analyze Trends** and verify the summary reflects the displayed chart comparison and date range without requiring a chat prompt. Verify the charts still work when consent is declined or the assistant is unavailable. Test with known income and Training Session trends, mismatched periods, and too few paired weeks. Verify a known zero is distinct from a missing observation; missing data must not be counted as zero. Verify chat uses the computed comparison, explains the evidence and gaps, and does not claim that working out caused higher income.
- **Live gates:** Verify Garmin auto-sync with at least two accounts, each holding its own Personal API key, real activity range/fields, usable permitted market and FX sources, and the selected AI provider's terms, retention and action reliability. Run deploy, health, and rollback checks before inviting users. Do not send real pilot data to unapproved development services.
- **Prior art:** The existing JUnit/Spring Boot `contextLoads` smoke test uses H2 and is a starting point, not PostgreSQL validation. Existing annual SQL reports provide reconciliation references where definitions align; existing CI image builds do not constitute behavioral coverage.

## Out of Scope

- Public self-signup, migrating legacy accounts or tracking history, or deleting existing data.
- Native mobile apps, trade execution, real-time/intraday market feeds, or market coverage beyond the agreed pilot.
- Garmin write-back, sharing one user's key with others, asking for Garmin passwords, or counting manual entry/file uploads as auto-sync.
- Persistent conversation transcripts, action execution outside the user's authorized Trekr tracking operations, and AI control of security settings, consent, credentials, or external connections.
- A wholesale stack rewrite, implementation tickets, and published sprint dates in this umbrella spec.

## Further Notes

- This spec covers the six PDF Phase 2 features plus the Investing repair. It supersedes the PDF calendar for planning purposes; assign a new calendar after estimating from the current baseline and external prerequisites.
- Market-data rights are a verification gate, not a reason to rely on a consumer endpoint. The Macedonian Stock Exchange publishes conditional attributed end-of-day republication terms, and the National Bank offers an exchange-rate service. Exact permitted US and crypto sources, coverage, validation, and the applicable feed terms are still to be confirmed.
- The Garmin integration uses the free Personal API with per-user keys by demo-scope decision; Garmin frames the Personal API for individual use, so multi-user key entry is a recorded grey area, as are endpoint breakage and secret handling, in the Garmin contract. A hosted AI provider must permit the intended use, handle pilot data appropriately, and pass action tests. These unresolved prerequisites do not reduce launch scope.
- External contracts, test fixtures, deployment checks, and a maintainer runbook should be explicit deliverables of the later work breakdown. No implementation or live validation is implied by this spec.
