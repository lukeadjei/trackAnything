# Page Watcher Plan

Last updated: 2026-12-27

A Spring Boot web app where a signed-in user pastes a URL and describes in plain English what to track. An AI sets it up once, and cheap scheduled checks notify them when the condition is met.

## Core idea
- The AI runs once at setup (and on repair) to produce a saved extraction rule, such as a CSS selector.
- Every scheduled check afterward is plain code with no AI, so cost scales with setups, not checks.
- If a request is not trackable, the AI says no.

## Decisions
- Java with Spring Boot.
- User accounts from version 1, each limited to one active tracker for now.
- Layered fetching: plain HTML first, headless browser only as a fallback.
- Docker for packaging, especially the headless browser.
- First notification channel: webhook, such as a Discord webhook. SMS is out for now: carrier email-to-text gateways are shut down and Twilio costs money.
- Version 1 runs on one server with Docker Compose. No Kubernetes and no sideways scaling yet.
- The number of checks running at once is capped, headless-browser checks included. Extra jobs wait in the queue.
- Checks can't run more often than the scheduler tick (no faster per-watch timers in version 1).
- Hosting: Oracle Cloud Always Free VM first (2 OCPUs, 12 GB RAM). Fallbacks if signup or capacity fails: AWS new-account credits, or a home machine.
- AI model: start with Google's free Gemini tier. The AI call sits behind one swappable interface, and every rule is tested against the fetched page before it is saved. Retry once, then try a stronger model, then say it can't be tracked. Paid cost, if needed, is about 2 cents per setup.
- Database and login: Supabase (hosted Postgres plus sign-in). The dashboard signs the user in through Supabase and sends the signed token with every API request. Spring Security checks the token, so each request is tied to one user id. We store no passwords.
- Spring connects to the database with a normal connection string kept in an environment variable, not with Supabase's API keys. Use the Session pooler address (port 5432). The direct address is IPv6-only on the free plan, and the Transaction pooler (port 6543) is avoided because Hibernate relies on prepared statements.
- Postgres is no longer on our own server, so Docker Compose covers the app, the queue, and the headless browser.

## Flow
1. User submits URL, request, and frequency.
2. App fetches the page and the AI returns a rule or a no.
3. Scheduler queues due checks; workers fetch, extract, and compare.
4. Notifier sends the alert when the condition is met.

## Tables
- users: kept by Supabase (id, email, sign-in). We add no users table of our own.
- watches: id, user_id (the Supabase user id), url, request_text, rule, fetch_mode (plain or browser), condition, frequency_seconds, webhook_url, status, next_check_at (indexed), last_checked_at, last_value.
- check_history: id, watch_id (links to watches), checked_at, value_seen, condition_met, duration_ms, error.
- Column names are a first draft.

## Scheduler loop
1. Every tick, find active watches whose next_check_at is now or earlier.
2. Queue each one and set its next_check_at to now plus frequency_seconds.
3. Workers fetch, extract, compare, and save a check_history row.
4. If the condition is met, the notifier sends the webhook.

Suggested starting limits: tick every 10 seconds, plain HTTP no faster than every 30 seconds, headless browser no faster than every 5 minutes.

## How the AI finds the value
The AI never visits the site. Our code fetches the page and sends the HTML text to the AI, which only reads it.
1. Fetch the page the regular way (plain HTML).
2. The AI reads it and looks for what the user described.
3. If found, test the selector against the page and let the user confirm the result.
4. If not found, try a headless browser: load the page, wait for scripts, grab the finished HTML, and ask the AI again.
5. If that works, confirm it with the user the same way.
6. If it still fails, tell the user it can't be tracked.

The winning method is saved on the watch as plain or browser, so later checks never repeat the decision.

## Build order
1. Project skeleton and one endpoint.
2. Hardcoded fetch and extract with Jsoup.
3. Condition checking.
4. Database and API for watches, plus accounts.
5. Scheduler.
6. Queue and workers.
7. First notification channel.
8. AI extraction step.
9. Headless browser fallback with Playwright, for pages that need JavaScript to show their content.
10. Next.js frontend: sign-in, creating a watch, and confirming the value found.
11. Measure: latency percentiles, scheduling drift, cost per check.
12. Deploy.

## Open questions
- Supabase's free plan pauses a project after a week of low database activity. The scheduler should keep it active, but confirm after the first week of running. The Pro plan never pauses.
- Local development database: a separate Supabase project (the free plan allows two active) or a local Docker Postgres. Decide at build step 4.
