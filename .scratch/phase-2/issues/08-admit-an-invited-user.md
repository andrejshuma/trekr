# 08: Admit an invited user

**What to build:** Let an invited participant create an isolated account on the fresh pilot database without opening public sign-up.

**Blocked by:** None (can start immediately)

**Status:** ready-for-agent

**Assignee:** Andrej Shumanovski

**Sprint:** 2 — Design & groundwork

- [ ] An invited user can complete signup and reach their dashboard; invalid invitations or public signup do not create accounts.
- [ ] Authenticated REST checks on PostgreSQL demonstrate two users cannot access each other's records. Exercise the invitation journey in the browser with Jane.
- [ ] New database setup does not migrate, overwrite, or delete an existing environment.
