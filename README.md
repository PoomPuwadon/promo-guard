# Promo Guard

(a self-challenged project to create a working spring boot backend with the help of AI)

During a flash sale, there's got to be a limit to how much people get those exclusive discounts, the issue comes when multiple people tries to grab them at the same time, the backend decides who gets it and keep the budget safe

The backend is created using spring boot and will be benchmarked (load tested) using k6, with Prometheus and Grafana to visualize the test

## goal
Never giveaway more discount than the budget, no matter how many people hit the button at once

## stack
- Java 21, Spring Boot 4.2
- PostgreSQL, Redis
- k6, Prometheus, Grafana
- Docker, GitHub Actions

## roadmap (draft)
- **Day 1** promo campaign API, the simple version that breaks under pressure, a test that proves it breaks, then fixes
- **Day 2** k6 load tests, Grafana dashboard, compare every fix (speed vs safety)
- **Day 3** multiple servers, Redis, write up the results and decisions

## extra
- Decisions written down in `docs/adr/`, results in `docs/BENCHMARKS.md`
- Daily notes in `docs/DEVLOG.md`

## claude skills
Claude is mainly used as a tutor and reviewer, and writes code for parts I can't really grasp
- [vibe-wise](https://github.com/nykooi1/vibe-wise)
- [grill-me](https://github.com/robmitt/grill-me-skill)
- [adhd](https://github.com/uditakhourii/adhd)
- [ponytail](https://github.com/dietrichgebert/ponytail)

## status
Completed, tested, and compared the Bad Fix and the Atomic Fix
a lot to go to really complete this, priority now is k6 loadtesting and Grafana 

---

> 🤖 **Everything from this line onwards is AI-generated (written by Claude).**
> Everything above it was manually written. This part is kept up to date as the project grows.
>
> ⚠️ There is no code yet, so the commands below are the **planned** setup. They will be
> tested and updated when the Day 1 code lands.

## Getting started

### Prerequisites
| Tool | Why | Check it's installed |
|---|---|---|
| Java 21 (JDK) | Runs the Spring Boot app | `java -version` |
| Docker Desktop | Runs PostgreSQL, Redis, Prometheus, Grafana and k6 in containers | `docker --version` |
| Git | Clone the repo | `git --version` |

Maven does **not** need to be installed: the project uses the Maven Wrapper (`mvnw`),
which downloads the right Maven version by itself.

### Run the app
```bash
git clone https://github.com/<username>/promo-guard.git
cd promo-guard

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```
Spring Boot starts the containers in `compose.yaml` (database, Redis, monitoring)
automatically, so Docker Desktop must be running first.

The API is then available at `http://localhost:8080`.

### Run the tests
```bash
./mvnw verify        # Windows: .\mvnw.cmd verify
```
Tests run against a real PostgreSQL in a throwaway Docker container (Testcontainers),
so Docker must be running here too.

### Run the load test
With the app running:
```bash
docker run --rm -i -e BASE_URL=http://host.docker.internal:8080 grafana/k6 run - < loadtest/flash-sale.js
```
Watch it live in Grafana at `http://localhost:3000`. Results are written up in
[`docs/BENCHMARKS.md`](docs/BENCHMARKS.md).

## Project structure (planned)
```
promo-guard/
├── src/main/java/...      the Spring Boot application
├── src/main/resources/    configuration + database migrations
├── src/test/java/...      tests, including the "can it be overspent?" concurrency test
├── loadtest/              k6 load test scripts
├── ops/                   Prometheus and Grafana configuration
├── docs/
│   ├── adr/               architecture decision records (why things are the way they are)
│   ├── BENCHMARKS.md      load test results
│   └── DEVLOG.md          daily notes
└── compose.yaml           local containers: PostgreSQL, Redis, Prometheus, Grafana
```

## API (draft)
| Method | Path | What it does |
|---|---|---|
| `POST` | `/api/campaigns` | Create a promo campaign with a code, discount and total budget |
| `GET` | `/api/campaigns/{code}` | See a campaign and how much budget is left |
| `POST` | `/api/redemptions` | Try to use a promo code. Succeeds only if budget is left |

The full API will be documented once it is built.
