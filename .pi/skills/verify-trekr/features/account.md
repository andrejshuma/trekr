# Account

A new user registers, reaches their empty Control Center, logs out, and signs in again with the same account.

## Sub-features

- `account-register-hero`: Register through the landing page's **Get started** link.
- `account-register-login`: Register via **Start Tracking → Register**.
- `account-logout`: Sign out and confirm a protected route sends the user to Login.
- `account-login`: Sign in with the saved account by username or email.

## How to get to it (user POV)

- On the landing page, **Get started** opens Register directly.
- In the landing navbar, **Start Tracking** opens Login. The **Register** link opens the same form. Register's **Login** link returns to Login.
- On the dashboard, **Log out** returns to the landing page. The landing navbar also offers **Logout** when signed in.

## Driving it with Playwright CLI

Preconditions: Doctor passes; `pw`, `APP`, `PROOF`, `STACK`, and `RUN` are set as in the [skill](../SKILL.md). Use a fresh browser profile and an unused synthetic username/email. For the hero entry use `verify_trekr` / `verify_trekr@example.test`.

- **Open the form.** Run `pw goto "$APP"` and `pw click 'role=link[name="Get started"s]'`. For the Login entry, use `pw click 'role=link[name="Start Tracking"s]'` then `pw click 'role=link[name="Register"s]'`. Confirm `/register`; run `pw snapshot --filename="$PROOF/account-register-form.md"` before entering credentials.
- **Register.** Use `pw fill 'input[placeholder="Email"]' verify_trekr@example.test`, `pw fill 'input[placeholder="Username"]' verify_trekr`, and `pw fill 'input[placeholder="Password"]' "$TEST_PASSWORD"` (set a disposable password of at least 6 characters). Submit with `pw click 'role=button[name="Register"s]'`. At `/dashboard/control-center`, wait for **Start tracking at least one area**; a heading by itself can mean the load failed. Run `pw snapshot --filename="$PROOF/account-registered.md"`.
- **Sign out.** Run `pw click 'role=button[name="Log out"s]'` on the dashboard. For the separate landing entry, visit `"$APP"` while signed in and click `role=button[name="Logout"s]`. Both return to the landing page. Run `pw goto "$APP/dashboard/control-center"` and confirm the Login form at `/login`. Capture `pw snapshot --filename="$PROOF/account-signed-out.md"`.
- **Sign in again.** Run `pw fill 'input[placeholder="Username or Email"]' verify_trekr`, `pw fill 'input[placeholder="Password"]' "$TEST_PASSWORD"`, then `pw click 'role=button[name="Login"s]'`. Wait for the empty Control Center after sign-in and save `pw screenshot --filename="$PROOF/account-signed-in.png"`. To cover email, sign out and repeat using the email in the same field.
- **Confirm the write.** Run `"$STACK" read-db "$RUN" "SELECT count(*) FROM trekr.users WHERE username='verify_trekr' AND email='verify_trekr@example.test'" > "$PROOF/account-row.txt"`. Expect one row to match; don't select password or token data.

## Gotchas

- Seed users have plaintext sample passwords; Login expects a hashed password from real registration.
- Use fresh credentials and separate proof filenames for another registration entry point; duplicate-user errors aren't a successful second run.
- At narrow viewports use the visible **Log out** control, not a hidden copy. Public landing artwork can load externally; credentials stay on the local Trekr instance.
