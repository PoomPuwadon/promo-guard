# promo-guard

Spring Boot service that enforces a promo-code budget under flash-sale load:
the budget must never be overspent, however many requests arrive at once.
See README.md for the overview and roadmap.

## Stack
Java 21, Spring Boot 4.2 (Maven version `4.2.0`), PostgreSQL, Redis, Maven Wrapper,
Testcontainers, k6, Prometheus, Grafana, GitHub Actions.

## Commands
Not built yet. Planned: `./mvnw spring-boot:run` (needs Docker running),
`./mvnw verify` (tests against real Postgres via Testcontainers).

## Conventions
- Conventional Commits: `feat:`, `fix:`, `test:`, `docs:`, `chore:`.
- One GitHub issue -> one branch, merged into `main` without a pull request.
  CI runs on every push and must be green before merging into `main`.
- Decisions that could reasonably have gone another way get an ADR in `docs/adr/`.
- Load-test results go in `docs/BENCHMARKS.md`, with the setup they were measured on.
- `docs/DEVLOG.md` is intentionally rough and honest. Don't polish it.

## README rule
Everything in README.md above the "AI-generated" line is written by the author by hand.
Never edit it, not even spelling or grammar. Only the section below the line may be
changed by AI, and it must stay marked as AI-generated.

## Don't
- Don't commit secrets, `.env` files, or anything from outside this folder.
- Don't use `ddl-auto: update`; database schema changes go through migrations.
