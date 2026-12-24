# Trekr Phase 2 sprint plan

Source: [Phase 2 spec](spec.md) and the [historical delivery plan (redacted PDF)](../../docs/trekr-delivery-plan.pdf). These are the PDF's five cycles, not committed dates. Keep Sprint 2 light for the holidays and set the feature freeze in Sprint 5 before final bug fixes and presentation.

**[Open the Kanban board](board.html).** From a local checkout, open `board.html` in your browser; no server is needed. On GitHub, use **Download raw file** and open the HTML locally (the GitHub file viewer cannot run it). Keep the repo checkout if you also want the relative links to the Markdown tickets and PDF to work.

Drag a card to preview a move between columns; nothing is saved and reload restores the ticket files. Change statuses, assignees, or other details in the Markdown tickets, then run `python3 .scratch/phase-2/build_board.py` from the repository root and commit the regenerated HTML with your edits. A card enters the Blocked lane while any prerequisite is still open; the ticket-file status is shown in its details. See the repository's [CONTRIBUTING.md](../../CONTRIBUTING.md) for branch/PR and commit rules.

Ticket dependencies are hard blockers, not a suggestion that unrelated tickets wait for a sprint boundary. Garmin entitlement blocks live verification, not stub-based development. Start provider decisions early and build phone support alongside the core features to reduce Sprint 4 pressure.

## Sprint 1 — Foundation & infrastructure

- [01: Close out the Phase 1 baseline](issues/01-close-out-phase-1.md) — Andrej Shumanovski
- [02: Verify and update the delivery baseline](issues/02-verify-delivery-baseline.md) — Andrej Stojanovski
- [03: Settle the Garmin integration route](issues/03-start-garmin-onboarding.md) — Petar Srbinovski
- [04: Qualify an assistant provider](issues/04-qualify-assistant-provider.md) — Petar Srbinovski

## Sprint 2 — Design & groundwork

- [05: Qualify market-data feeds](issues/05-qualify-market-data-feeds.md) — Andrej Shumanovski
- [06: Decide how scheduled jobs and secrets run](issues/06-decide-scheduled-jobs-and-secrets.md) — Andrej Stojanovski
- [07: Prove phone navigation on one module](issues/07-prove-phone-navigation.md) — Jane Biljanoski
- [08: Admit an invited user](issues/08-admit-an-invited-user.md) — Andrej Shumanovski

## Sprint 3 — Finance, Discipline & charts

- [09: Log and correct MKD Expenses](issues/09-log-mkd-expenses.md) — Andrej Shumanovski
- [10: Record a foreign-currency Expense](issues/10-record-foreign-currency-expenses.md) — Andrej Shumanovski
- [11: Compare spending against monthly Category Limits](issues/11-compare-monthly-category-limits.md) — Jane Biljanoski
- [12: Make chart values match the records](issues/12-reconcile-chart-values.md) — Jane Biljanoski
- [13: Close each Discipline Day automatically](issues/13-close-discipline-day.md) — Andrej Stojanovski
- [14: Restore daily Portfolio Value](issues/14-restore-daily-portfolio-value.md) — Andrej Shumanovski

## Sprint 4 — Garmin, assistant & mobile

- [15: Connect Garmin and auto-import a new Training Session](issues/15-connect-garmin-and-import.md) — Andrej Shumanovski
- [16: Backfill and correct Garmin Training Sessions](issues/16-backfill-and-correct-garmin-sessions.md) — Andrej Shumanovski
- [17: Open opt-in chat and ask about tracked data](issues/17-open-opt-in-chat.md) — Petar Srbinovski
- [18: Apply Finance changes from chat](issues/18-apply-finance-changes-in-chat.md) — Petar Srbinovski
- [19: Apply Training, Weight, and Nutrition changes from chat](issues/19-apply-training-and-health-changes-in-chat.md) — Petar Srbinovski
- [20: Apply Investing, Discipline, and custom-board changes from chat](issues/20-apply-investing-discipline-and-board-changes-in-chat.md) — Petar Srbinovski
- [21: Manage private Assistant Memory](issues/21-manage-assistant-memory.md) — Petar Srbinovski
- [22: Summarize chart correlations with Analyze Trends](issues/22-analyze-chart-trends.md) — Petar Srbinovski
- [23: Finish core tracking journeys on phones](issues/23-finish-core-phone-journeys.md) — Jane Biljanoski
- [24: Finish Garmin and assistant journeys on phones](issues/24-finish-connected-phone-journeys.md) — Jane Biljanoski

## Sprint 5 — Integration, testing & delivery

- [25: Verify live integration launch gates](issues/25-verify-live-integration-gates.md) — Andrej Stojanovski
- [26: Run release regression and real-device QA](issues/26-run-release-regression.md) — Andrej Stojanovski
- [27: Deploy and present the private pilot](issues/27-deploy-and-present-private-pilot.md) — Andrej Shumanovski
