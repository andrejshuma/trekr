# Record income

A user sets up Finance by saving a budget split, then adds income and sees the persisted amount in the Incomes table.

## Sub-features

- `finance-start`: Save a distribution of five percentages totaling 100.
- `finance-add-income`: Save a dated amount and reopen the list.
- `finance-cancel-income`: Leave the form without creating a record.

## How to get to it (user POV)

- In the dashboard sidebar, choose **Finance**. New users see **Start tracking**; existing users go to their Finance tracking page.
- On the tracking page, choose **Add income** above the **Incomes** table.

## Driving it with Playwright CLI

Preconditions: Doctor passes and a new synthetic account is signed in. Run in the skill's browser session. Use an unused date/amount if repeating the recipe.

- **Set the budget.** Run `pw click 'role=link[name="Finance"s]'` then `pw click 'role=button[name="Start tracking"s]'`. In **Set your budget distribution**, fill the five spinbuttons with `pw fill 'role=spinbutton[name="Spending (%)"s]' 50` and the same selector pattern for `Saving (%)` = 20, `Investing (%)` = 20, `Donation (%)` = 5, and `Credit (%)` = 5. Confirm **Total: 100.00%** and click **Start tracking** again. Expect `/dashboard/finance/tracking` and **Incomes**.
- **Save income.** Run `pw click 'role=button[name="Add income"s]'`, `pw fill 'input[type="date"]' 2026-01-15`, and `pw fill 'role=spinbutton[name="Amount"s]' 125.75`. Capture the filled form with `pw snapshot --filename="$PROOF/finance-income-form.md"`, then run `pw click 'role=button[name="Save"s]'`. The Incomes table shows the selected date and **125.75**.
- **Confirm persistence.** Run `pw reload`, wait for the same row, and capture `pw snapshot --filename="$PROOF/finance-income-persisted.md"`. Confirm that date/amount is still listed, not just that the URL returned to tracking.
- **Cancel.** Open **Add income** again, enter a different amount, then run `pw click 'role=button[name="Cancel"s]'`. Reload and confirm the second amount is absent and **125.75** is still listed.

## Gotchas

- Do not expect Finance settings or income in a newly registered account. If onboarding fails, report it; don't use a preconfigured account to pass the end-to-end recipe.
- The table uses a localized date display; compare the displayed calendar date, not the literal ISO string.
