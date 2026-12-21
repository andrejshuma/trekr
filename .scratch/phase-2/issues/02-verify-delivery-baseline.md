# 02: Verify and update the delivery baseline

**What to build:** Give developers a supported, reproducible stack with tests and a working development deployment.

**Blocked by:** None (can start immediately)

**Status:** ready-for-agent

**Assignee:** Andrej Stojanovski

**Sprint:** 1 — Foundation & infrastructure

- [ ] Move Spring Boot to a supported line; align Java build and runtime. Assess React/Vite/Node, dependencies, and CI actions against current support and patch PostgreSQL 16; record upgrade and deferral decisions.
- [ ] Run the existing JUnit smoke test and a real PostgreSQL migration/API smoke check in CI; failed checks prevent publishing release images.
- [ ] Verify image publishing and a dev Kubernetes smoke run, with no committed secrets or pilot reliance on legacy seed passwords or fallback secrets. Coordinate backend upgrades with Andrej Shumanovski and frontend upgrades with Jane.
