# Progress

Last updated: 2026-12-27

## Current step
Step 3: condition checking. Not started.

## Stopped at
- Half finished: nothing. Step 2 is done and works at `GET /api/extract`.
- Do next: start Step 3.
- Covered so far: the `main` method, `@SpringBootApplication` and the component scan, packages, controllers compared to Express routes, imports. Step 2 code was written for Luke and summarized: `@Service`, constructor injection, records, `Optional`, checked exceptions, Jsoup.
- Worth revisiting: anything from Step 2 Luke has questions about.

## Done
- Design and plan finished (see docs/PLAN.md). Database and login moved to Supabase on 2026-12-26.
- Step 0: environment setup, finished 2026-12-26. First commit is on GitHub.
- Step 1: project skeleton and `GET /api/ping`, finished 2026-12-26.
- Step 2: fetch one hardcoded page and extract its price with Jsoup 1.24.1, finished 2026-12-27.

## Next
Step 4: database and API for watches, plus accounts.

## Later
At step 4, create a free Supabase project and add the dependencies Spring Data JPA, PostgreSQL Driver, and OAuth2 Resource Server (for checking Supabase tokens). Without a database configured, the app fails to start with the first two.

## Notes and problems
None yet.
