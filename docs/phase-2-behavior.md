# Trekr Phase 2: pilot behavior

This records the product decisions from discovery for the six features in `Trekr Plan and Task Distribution.pdf` plus the Investing repair. It is not a sprint plan or a claim that an integration works.

## Release

- Launch an invite-only private pilot with a fresh database. Do not migrate old accounts or histories; this does not authorize deleting an existing database. All pre-launch deployments are development environments.
- Launch only when all agreed capabilities are ready, including Garmin auto-sync and the assistant's ordinary tracking actions across all modules. Rebaseline the PDF's sprint, freeze, and delivery dates when planning starts.

## Finance and charts

- Users log and correct expenses, manage spending categories, and see monthly actuals versus per-category limits. The overall planned budget is the sum of the limits, independent of income allocations. Copy the prior month's limits into a new month; edits apply to the selected month. Archive categories without changing historical expenses or limits. Archived categories are excluded from new expense entry, future budget setup, and monthly limit copying.
- Keep the original expense amount and currency. Compare actuals and limits in MKD. Record the latest official rate on or before the expense date and keep that conversion stable; if there is no official rate, require a manually entered rate and identify it as manual.
- Acceptance examples: raising February groceries from 8,000 to 9,000 MKD leaves January's 6,000 of 8,000 unchanged. A €50 expense contributes its recorded MKD conversion, not today's rate. Summary totals must cover the whole period, not just expenses on the loaded page.
- Verify chart values, periods, precision, and axes against known fixtures and SQL reports. Show zero for empty count buckets and a gap for missing observations (e.g., a weight measurement or quote). Do not report percentage growth when the baseline makes it undefined.

## Discipline

- Close each user's day at midnight in their saved timezone, defaulting to `Europe/Skopje`. Reset recurring discipline tasks, not custom boards. Close each day only once and preserve enough dated state to recover after downtime.
- Acceptance example: if the server misses midnight and the user completes a task the following morning, that completion belongs to the new day. Recover the previous score from the previous day's state; never invent a score if that state is unavailable.

## Training and Garmin

- A Connect Garmin screen asks the user to paste their own Garmin Personal API key (demo scope); Trekr stores it encrypted per user, never asks for a Garmin password, and deletes the key on disconnect. Backfill all accessible history, then poll for new activities. Show what came from Garmin and surface sync status.
- Repeated delivery of a Garmin activity never creates a second session. Flag possible overlaps with manual entries for user review instead of silently overwriting them. A Trekr correction preserves the original imported metric, survives resync, and does not write back to Garmin.
- Disconnect stops sync and removes access credentials. Retain imported history and Trekr corrections unless the user separately deletes them or the integration terms require removal. Continue to support manual logging.
- Acceptance example: correcting an imported 10 km run to 9.8 km changes Trekr reports to 9.8 km without changing the source or being reverted by resync. Verify approved access, available activity fields/history, and automatic sync with at least two separately authorized accounts before launch.

## Investing

- Cover US-listed stocks and ETFs at daily close, Macedonian Stock Exchange listings at daily close, and crypto with daily USD snapshots on a consistent UTC cutoff. Use a free API or public dataset only when the required use is permitted. Preserve the distinction between instrument lookup and quote availability.
- Display prices with native currency and date, the USD/MKD conversion rate and date, and the total portfolio value in USD. Label stale prices and identify any holdings missing a price or conversion; present a labeled subtotal rather than an apparently complete total.
- Start research with the [Macedonian Stock Exchange's attributed end-of-day republication terms](https://mse.mk/Rules/content/29/7/2010/distribution-data) and the [National Bank's exchange-rate service](https://www.nbrm.mk/KLServiceNOV/EN). Confirm the exact feed, automation terms, and allowed use. Free US and crypto sources are not selected yet.

## Assistant and phone UI

- Make chat the default signed-in home for users who opt in. Consent is separate, optional at signup, and revocable. Without consent or when the assistant is unavailable, the dashboard and direct tracking screens keep working.
- Chat answers questions, offers contextual suggestions, and can perform ordinary tracking actions across all modules at launch. Execute clear reversible edits and report the result. Ask before deletes, bulk or irreversible changes, and clarify ambiguous requests. Account security, consent, provider credentials, and external connections stay outside chat.
- Chat interprets charts from their underlying data and compares metrics across modules. For example, “Do I earn more when I work out more?” can compare weekly recorded income and Training Session counts over the same weeks. Show what was compared and over which dates, flag missing or insufficient data, and distinguish correlation from causation. An **Analyze Trends** button in the chart view shows this summary on demand for the charts being compared, without requiring a chat prompt.
- Example: “set my February groceries limit to 9,000 MKD” can execute directly when unambiguous; “delete every workout from last year” needs confirmation. Actions must use Trekr's normal authorization and validation. A model response does not itself authorize a change.
- Use a server-side, interchangeable OpenAI-compatible chat provider. NVIDIA Build is a development candidate, not a required launch provider. Send only the request and minimum relevant fields; no secrets, Garmin files or GPS routes. Verify terms, retention, and action/tool behavior for any hosted provider before sending real pilot data.
- Conversations are session-only. Per-user Markdown memory is private, never stored in the repository, and separate from the record of assistant actions. The assistant can suggest saving a note but saves only on explicit request or user confirmation. Users can inspect, edit, and delete notes. Do not save credentials or financial identifiers; revoking consent stops sending memory to the model.
- The responsive website must support every core workflow on phones, including module navigation, charts, custom boards, Garmin connection, and chat. No native app is required.

## Technical baseline to verify before scheduling

Keep Spring Boot, React, and PostgreSQL unless a concrete blocker justifies replacing them. The repo pins Spring Boot 4.0.2, targets Java 17 but builds and runs containers on Java 21, locks Vite 7.3.1 and React 19.2.4, and uses Node 22 and PostgreSQL 16 images. Spring Boot 4.0 reaches the end of [OSS support](https://api.spring.io/projects/spring-boot/generations/4.0.x) on December 31, 2026: prioritize moving to a supported 4.x line and standardizing Java. Evaluate a supported Vite/Node baseline and dependency/CI updates; patch PostgreSQL 16 and check compatibility with the actual deployment. Add tests as CI gates and verify migrations, reports, and discipline rollover on PostgreSQL, not just H2. Treat legacy seed passwords and fallback secrets as development-only; verify real pilot authentication and secret configuration before launch.

The repo and upstream documentation were inspected; no app, provider, device, CI, or deployment tests were run during discovery.
