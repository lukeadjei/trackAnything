# Progress

Last updated: 2026-12-28

## Current step
Step 4: database and API for watches, plus accounts. Not started.

## Stopped at
- Half finished: nothing. Step 3 is done, and `GET /api/extract` now also returns the condition and whether it was met.
- Do next: start Step 4. Luke needs to create a free Supabase project first.
- Covered so far: the `main` method, `@SpringBootApplication` and the component scan, packages, controllers, imports, `private static final`, `@Service`, constructor injection, records, `Optional`, checked exceptions, Jsoup. Step 3 code was written for Luke and summarized: enums, `switch` expressions, `BigDecimal`, parameterized tests.
- Worth revisiting: anything from Step 3 Luke has questions about.

## Done
- Design and plan finished (see docs/PLAN.md). Database and login moved to Supabase on 2026-12-26.
- Step 0: environment setup, finished 2026-12-26. First commit is on GitHub.
- Step 1: project skeleton and `GET /api/ping`, finished 2026-12-26.
- Step 2: fetch one hardcoded page and extract its price with Jsoup 1.24.1, finished 2026-12-27.
- Step 3: condition checking (below, above, contains, changed), finished 2026-12-28.

## Next
Step 5: scheduler.

## Later
At step 4, create a free Supabase project and add the dependencies Spring Data JPA, PostgreSQL Driver, and OAuth2 Resource Server (for checking Supabase tokens). Without a database configured, the app fails to start with the first two.

## Notes and problems
None yet.
