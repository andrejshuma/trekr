# Log daily calorie intake

A user sets a weight goal and logs a calorie total for today. The entry persists in Daily intakes and Trekr disables a second entry for the same day.

## Sub-features

- `weight-start`: Save a weight profile and calorie goal.
- `weight-add-header`: Open intake from the tracking header.
- `weight-add-empty`: Open intake from the empty Daily intakes table.
- `weight-save`: Save today's calorie total and confirm persistence.

## How to get to it (user POV)

- Choose **Weight** in the dashboard sidebar. On a new account choose **Start Tracking Weight** to set up a profile.
- On the Weight tracking screen choose **+ Add today's intake** in the header, or **Add your first daily intake** if the table is empty.

## Driving it with Playwright CLI

Preconditions: Doctor passes, the synthetic account is signed in, and today's intake is not already logged. Use another newly registered account to test the second entry point.

- **Start tracking.** Run `pw click 'role=link[name="Weight"s]'`, then `pw click 'role=button[name="Start Tracking Weight"s]'`. In **Start tracking weight**, use `pw fill 'label:text-is("Current weight (kg)") + input' 80` and the same selector pattern for `Height (cm)` = 180 and `Goal weight (kg)` = 75. Uncheck **Auto-calculate goal time and calories** with `pw uncheck 'role=checkbox[name="Auto-calculate goal time and calories"s]'`, then fill `Goal time (weeks)` = 12 and `Goal calories (kcal)` = 2200 using those labels in the same selector. Run `pw click 'role=button[name="Start Tracking"s]'`. Expect `/dashboard/weight/tracking` and **Daily intakes**.
- **Open today's form.** Run `pw click "role=button[name=\"+ Add today's intake\"s]"` or `pw click 'role=button[name="Add your first daily intake"s]'`. Confirm the **Add today's intake** heading.
- **Save and verify.** Run `pw fill 'input[placeholder="2200"]' 1950` and capture `pw snapshot --filename="$PROOF/weight-intake-form.md"`. Run `pw click 'role=button[name="Save intake"s]'`. Back in Weight tracking, run `pw reload` and wait for today's row with **1950** calories and the disabled **Today's intake already logged** button. Save `pw snapshot --filename="$PROOF/weight-intake-persisted.md"`.

## Gotchas

- The empty-table entry point requires zero intakes, not merely no intake today. Test it with a fresh account instead of deleting rows to reset the UI.
- For the setup form, the visible labels are not programmatically associated with their inputs; the selectors use the label and its adjacent field. If markup changes, re-snapshot and use the current refs.
- The browser and backend should agree on the day. Avoid verifying at a date rollover.
